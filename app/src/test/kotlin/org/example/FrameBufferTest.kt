package org.example

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FrameBufferTest {
    private val frameBuffer = FrameBuffer(4, 3)

    @Test fun testContainsCoordinate() {
        assertTrue(frameBuffer.containsCoordinate(0, 0))
        assertTrue(frameBuffer.containsCoordinate(2, 1))
        assertTrue(frameBuffer.containsCoordinate(3, 1))
        assertFalse(frameBuffer.containsCoordinate(4, 3))
        assertFalse(frameBuffer.containsCoordinate(5, 1))
        assertFalse(frameBuffer.containsCoordinate(1, 5))
    }

    @Test fun setPixel() {
        val color = 0xFF0000
        frameBuffer.setPixel(2, 1, color)

        // getRGB return the color in ARGB format, so we mask off the alpha byte
        assertEquals(color, frameBuffer.image.getRGB(2, 1) and 0xFFFFFF)
    }
}
