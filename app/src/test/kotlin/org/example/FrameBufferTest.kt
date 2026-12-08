package org.example

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FrameBufferTest {
    @Test fun testContainsCoordinate() {
        // 4 wide and 3 tall, so checking x against the height (or y against the width) fails
        val frameBuffer = FrameBuffer(4, 3)

        assertTrue(frameBuffer.containsCoordinate(0, 0))
        assertTrue(frameBuffer.containsCoordinate(3, 2))

        // Each coordinate out of range on its own, with the other one in range
        assertFalse(frameBuffer.containsCoordinate(-1, 0))
        assertFalse(frameBuffer.containsCoordinate(4, 0))
        assertFalse(frameBuffer.containsCoordinate(0, -1))
        assertFalse(frameBuffer.containsCoordinate(0, 3))
    }

    @Test fun testSetPixelWritesToTheRightPosition() {
        // 4 wide and 3 tall, so a wrong index formula fails: x + y * height writes the wrong
        // pixel, and y + x * width runs past the end of the array
        val frameBuffer = FrameBuffer(4, 3)
        val color = 0x123456

        frameBuffer.setPixel(3, 1, color)

        // getRGB returns ARGB, so mask off the alpha byte to compare against 0xRRGGBB
        assertEquals(color, frameBuffer.image.getRGB(3, 1) and 0xFFFFFF)

        // Every other pixel is still black (0x000000), the starting color
        for (y in 0..<frameBuffer.height) {
            for (x in 0..<frameBuffer.width) {
                if (x == 3 && y == 1) continue
                assertEquals(0x000000, frameBuffer.image.getRGB(x, y) and 0xFFFFFF, "pixel ($x, $y)")
            }
        }
    }
}
