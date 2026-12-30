package dev.windock.windows

import androidx.compose.ui.graphics.toPixelMap
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.HICON
import com.sun.jna.ptr.PointerByReference
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class WindowIconTest {
    @Test
    fun shellItemImageFactoryLoadsExecutableIcon() {
        if (!Win32.isWindows) return
        val path = "${System.getenv("WINDIR")}\\explorer.exe"
        val index = AppIndex()
        val until = System.nanoTime() + 5_000_000_000L
        var bitmap = index.fileIcon(path)
        while (bitmap == null && System.nanoTime() < until) {
            Thread.sleep(50)
            bitmap = index.fileIcon(path)
        }
        assertNotNull(bitmap)
        assertTrue(bitmap.width > 0 && bitmap.height > 0)
    }

    @Test
    fun smallNativeIconCanBeRenderedForTheDock() {
        if (!Win32.isWindows) return
        val handle = PointerByReference()
        val shell = "${System.getenv("WINDIR")}\\System32\\shell32.dll"
        assertTrue(Shell32Ex.INSTANCE.SHDefExtractIcon(shell, 0, 0, handle, null, 32) >= 0)
        val icon = HICON(assertNotNull(handle.value))
        try {
            val bitmap = assertNotNull(iconBitmap(icon))
            assertEquals(128, bitmap.width)
            assertEquals(128, bitmap.height)
            val pixels = bitmap.toPixelMap()
            assertTrue((0 until bitmap.height).any { y ->
                (0 until bitmap.width).any { x -> pixels[x, y].alpha > 0f }
            })
        } finally {
            User32.INSTANCE.DestroyIcon(icon)
        }
    }
}
