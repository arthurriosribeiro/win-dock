package dev.windock.windows

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class TaskbarGroupingTest {
    private val sharedExe = "C:\\Apps\\host.exe"

    @Test
    fun distinctExplicitAppIdsDoNotMergeUnderOneExecutable() {
        val first = taskbarGroupId(sharedExe, 10, "Vendor.First", emptyMap(), emptyMap())
        val second = taskbarGroupId(sharedExe, 11, "Vendor.Second", emptyMap(), emptyMap())
        assertNotEquals(first, second)
        assertEquals(first, taskbarGroupId(sharedExe, 12, "vendor.first", emptyMap(), emptyMap()))
    }

    @Test
    fun windowWithPinnedAppIdJoinsItsShortcut() {
        assertEquals("first-pin", taskbarGroupId(sharedExe, 10, "Vendor.First", mapOf("vendor.first" to "first-pin"), emptyMap()))
    }

    @Test
    fun windowsWithoutExplicitAppIdKeepExistingGrouping() {
        assertEquals(sharedExe.lowercase(), taskbarGroupId(sharedExe, 10, null, emptyMap(), emptyMap()))
        assertEquals("hwnd:10", taskbarGroupId("C:\\Windows\\ApplicationFrameHost.exe", 10, null, emptyMap(), emptyMap()))
    }

    @Test
    fun browserWebAppKeepsItsOwnPinnedShortcut() {
        assertEquals("music-pin", taskbarGroupId("C:\\Apps\\chrome.exe", 10, "Chrome._crx_abcdefghijklmnopabcdefghijklmnop",
            emptyMap(), mapOf("abcdefghijklmnopabcdefghijklmnop" to "music-pin")))
    }

    @Test
    fun shortcutsSharingAnExecutableKeepSeparateIdentity() {
        val first = nativeShortcutId(sharedExe.lowercase(), "C:\\Pins\\First.lnk", "Vendor.First", 2)
        val second = nativeShortcutId(sharedExe.lowercase(), "C:\\Pins\\Second.lnk", "Vendor.Second", 2)
        assertNotEquals(first, second)
        assertEquals(sharedExe.lowercase(), nativeShortcutId(sharedExe.lowercase(), "C:\\Pins\\First.lnk", "Vendor.First", 1))
    }
}
