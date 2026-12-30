package dev.windock.windows

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AppIndexProcessTest {
    @Test
    fun completedCommandReturnsItsOutput() {
        if (!Win32.isWindows) return
        val lines = readProcessOutput(listOf("powershell.exe", "-NoProfile", "-NonInteractive", "-Command", "Write-Output ready"), 5_000)
        assertEquals(listOf("ready"), lines)
    }

    @Test
    fun stalledCommandStopsAtTimeout() {
        if (!Win32.isWindows) return
        val start = System.nanoTime()
        val lines = readProcessOutput(listOf("powershell.exe", "-NoProfile", "-NonInteractive", "-Command", "Start-Sleep -Seconds 10"), 100)
        val elapsedMillis = (System.nanoTime() - start) / 1_000_000
        assertNull(lines)
        assertTrue(elapsedMillis < 5_000, "PowerShell took ${elapsedMillis}ms after the timeout")
    }
}
