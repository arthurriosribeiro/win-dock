package dev.windock.windows

import kotlin.test.Test
import kotlin.test.assertEquals

class TrayOverflowPositionTest {
    @Test
    fun panelOpensAboveTheDockArrow() {
        assertEquals(PopupPosition(1500, 580), trayOverflowPosition(1600, 800, 200, 212, 0, 0, 1920, 1080))
    }

    @Test
    fun panelStaysOnTheDockMonitor() {
        assertEquals(PopupPosition(1082, 8), trayOverflowPosition(1300, 100, 230, 300, 0, 0, 1320, 768))
        assertEquals(PopupPosition(-1272, 280), trayOverflowPosition(-1260, 500, 230, 212, -1280, 0, 0, 1024))
    }
}
