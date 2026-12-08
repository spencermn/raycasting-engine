package org.example

import kotlin.math.PI
import kotlin.math.hypot
import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerTest {
    @Test fun testMove() {
        val player = Player()

        // Default position is (2.5, 2.5), facing up
        player.moveForward(1.0)
        // absoluteTolerance needed since cos(-PI / 2) is tiny but not exactly 0
        assertEquals(2.5, player.positionX, absoluteTolerance = 1e-9)
        assertEquals(1.5, player.positionY, absoluteTolerance = 1e-9)
    }

    @Test fun testMoveBackward() {
        val player = Player()

        // Facing up, so moving backward goes down (y increases). dirX is about 0 here, so this
        // only really checks y; testMoveWhileFacingRight checks x.
        player.moveBackward(1.0)
        assertEquals(2.5, player.positionX, absoluteTolerance = 1e-9)
        assertEquals(3.5, player.positionY, absoluteTolerance = 1e-9)
    }

    @Test fun testMoveWhileFacingRight() {
        val player = Player()
        player.rotateRight(PI / 2)

        // Facing right, moving forward increases x
        player.moveForward(1.0)
        assertEquals(3.5, player.positionX, absoluteTolerance = 1e-9)
        assertEquals(2.5, player.positionY, absoluteTolerance = 1e-9)

        // Moving backward decreases x, back to the start
        player.moveBackward(1.0)
        assertEquals(2.5, player.positionX, absoluteTolerance = 1e-9)
        assertEquals(2.5, player.positionY, absoluteTolerance = 1e-9)
    }

    @Test fun testRotateLeft() {
        val player = Player()

        // Facing up, a quarter turn left faces left
        player.rotateLeft(PI / 2)
        assertEquals(-1.0, player.dirX, absoluteTolerance = 1e-9)
        assertEquals(0.0, player.dirY, absoluteTolerance = 1e-9)
    }

    @Test fun testCameraPlanePointsRightWhenFacingUp() {
        val player = Player()

        // Facing up, the player's right is +x on screen
        assertEquals(0.66, player.cameraPlaneX, absoluteTolerance = 1e-9)
        assertEquals(0.0, player.cameraPlaneY, absoluteTolerance = 1e-9)
    }

    @Test fun testCameraPlanePointsDownWhenFacingRight() {
        val player = Player()

        // Facing right, the player's right is down (+y, since y increases downward)
        player.rotateRight(PI / 2)
        assertEquals(0.0, player.cameraPlaneX, absoluteTolerance = 1e-9)
        assertEquals(0.66, player.cameraPlaneY, absoluteTolerance = 1e-9)
    }

    @Test fun testCameraPlaneStaysPerpendicularAtSeveralAngles() {
        // Turns that aren't quarter turns, so x and y are both non-zero, one in each quadrant
        for (turn in listOf(0.7, 2.0, 3.5, 5.0)) {
            val player = Player()
            player.rotateRight(turn)

            // Perpendicular vectors have a dot product of 0
            val dot = player.dirX * player.cameraPlaneX + player.dirY * player.cameraPlaneY
            assertEquals(0.0, dot, absoluteTolerance = 1e-9, message = "dot product after turning $turn")

            // The plane's length sets the field of view, so it must not change as the player turns
            val length = hypot(player.cameraPlaneX, player.cameraPlaneY)
            assertEquals(0.66, length, absoluteTolerance = 1e-9, message = "plane length after turning $turn")
        }
    }
}
