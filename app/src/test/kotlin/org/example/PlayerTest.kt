package org.example

import kotlin.math.PI
import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerTest {
    @Test fun testMove() {
        // Default position is (2.5, 2.5), direction is (0, -1)
        val player = Player()

        player.moveForward(1.0)
        assertEquals(2.5, player.positionX)
        assertEquals(1.5, player.positionY)

        player.moveBackward(2.0)
        assertEquals(2.5, player.positionX)
        assertEquals(3.5, player.positionY)
    }

    @Test fun testRotate() {
        val player = Player()

        player.rotateLeft(PI / 2)
        // Absolute tolerance because PI is an approximate value here
        assertEquals(-1.0, player.dirX, absoluteTolerance = 1e-9)
        assertEquals(0.0, player.dirY, absoluteTolerance = 1e-9)

        player.rotateRight(PI)
        assertEquals(1.0, player.dirX, absoluteTolerance = 1e-9)
        assertEquals(0.0, player.dirY, absoluteTolerance = 1e-9)
    }

    @Test fun testMoveAfterRotate() {
        val player = Player()
        player.rotateRight(PI / 2) // Facing right
        player.moveForward(1.0)

        assertEquals(3.5, player.positionX)
        assertEquals(2.5, player.positionY)
    }

    @Test fun testCameraPlane() {
        val player = Player()

        assertEquals(0.66, player.cameraPlaneX, absoluteTolerance = 1e-9)
        assertEquals(0.0, player.cameraPlaneY, absoluteTolerance = 1e-9)

        player.rotateRight(PI / 2)

        assertEquals(0.0, player.cameraPlaneX, absoluteTolerance = 1e-9)
        assertEquals(0.66, player.cameraPlaneY, absoluteTolerance = 1e-9)
    }
}
