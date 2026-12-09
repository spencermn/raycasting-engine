package org.example

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

class Player {
    // The player's position is stored as coordinates on a plane
    var positionX: Double = 2.5
        private set
    var positionY: Double = 2.5
        private set

    // The player's angle, measured in radians. An angle of 0 radians points right. Note that the
    // y-axis is "flipped" from what it normally would be in math, since y increases down.
    // -PI / 2 rotates the angle 90 degress counter clockwise, so the player starts facing up.
    var angle: Double = -PI / 2
        private set

    // A direction vector is calculated from the angle. These coordinates are a point on the
    // unit circle, so the direction vector is always length 1 away from the player, which
    // translates to 1 cell length. For an angle of 0, cos(0) = 1 and sin(0) = 0, so the
    // direction vector would be (1, 0), which points right
    val dirX: Double get() = cos(angle)
    val dirY: Double get() = sin(angle)

    // The camera plane is rotated 90 degress clockwise from the player's direction, so
    // that it's perpendicular.
    val cameraPlaneX: Double get() = -dirY * FOV_SCALE
    val cameraPlaneY: Double get() = dirX * FOV_SCALE

    fun moveForward(movementSpeed: Double) {
        positionX += dirX * movementSpeed
        positionY += dirY * movementSpeed
    }

    fun moveBackward(movementSpeed: Double) {
        positionX -= dirX * movementSpeed
        positionY -= dirY * movementSpeed
    }

    // Sin and cos are periodic, so the angle can keep growing past +/-2 PI, and the
    // angle will still be the same. Basically cos(PI/2) = cos((5 * PI)/2). Since PI
    // is an approximation, there's some tiny drift if we rotate a lot, but it doesn't
    // matter practically
    fun rotateLeft(rotationSpeed: Double) {
        angle -= rotationSpeed
    }

    fun rotateRight(rotationSpeed: Double) {
        angle += rotationSpeed
    }

    companion object {
        private const val FOV_SCALE = 0.66
    }
}
