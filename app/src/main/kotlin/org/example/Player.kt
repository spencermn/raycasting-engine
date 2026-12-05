package org.example

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

class Player {
    // Puts player in center of a cell
    var positionX: Double = 2.5
    var positionY: Double = 2.5
    
    // Starts the player facing up
    var angle: Double = -PI / 2
    
    // Kotlin "computed properties"
    val dirX: Double get() = cos(angle)
    val dirY: Double get() = sin(angle)
    
    fun moveForward(movementSpeed: Double) {
        positionX += dirX * movementSpeed
        positionY += dirY * movementSpeed
    }
    
    fun moveBackward(movementSpeed: Double) {
        positionX -= dirX * movementSpeed
        positionY -= dirY * movementSpeed
    }
    
    fun rotateLeft(rotationSpeed: Double) {
        angle -= rotationSpeed
    }
    
    fun rotateRight(rotationSpeed: Double) {
        angle += rotationSpeed
    }
}
