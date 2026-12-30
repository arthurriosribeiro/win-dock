package dev.windock

import dev.windock.windows.powerUserMenuLeft
import kotlin.test.Test
import kotlin.test.assertEquals

class MenuPlacementTest {
    @Test
    fun nativeMenuAlignsWithStartButtonInsteadOfPointer() {
        assertEquals(120, powerUserMenuLeft(120, 230, 0, 1920))
    }

    @Test
    fun startMenuStaysInsideScreen() {
        assertEquals(8, powerUserMenuLeft(0, 230, 0, 1920))
        assertEquals(1082, powerUserMenuLeft(1280, 230, 0, 1320))
    }
}
