package org.example

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FrameBufferTest {
    @Test fun testContainsCoordinate() {
        val frameBuffer = FrameBuffer(100, 100)

        assertTrue(frameBuffer.containsCoordinate(0, 0))
        assertTrue(frameBuffer.containsCoordinate(99, 99))
        assertFalse(frameBuffer.containsCoordinate(100, 100))
        assertFalse(frameBuffer.containsCoordinate(-1, -1))
    }
}
