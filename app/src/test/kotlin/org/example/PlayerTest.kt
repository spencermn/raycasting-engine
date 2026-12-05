package org.example

import kotlin.math.PI
import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerTest {
    @Test fun testMove() {
        val player = Player()
        
        //Default position is (2.5, 2.5), facing up
        player.moveForward(1.0)
        assertEquals(2.5, player.positionX)
        assertEquals(1.5, player.positionY)
    }
    
    @Test fun testRotate() {
        val player = Player()
        
        player.rotateRight(PI / 2)
        // absoluteTolerance needed since PI isn't exact
        assertEquals(1.0, player.dirX, absoluteTolerance = 1e-9)
        assertEquals(0.0, player.dirY, absoluteTolerance = 1e-9)
        
    }
}