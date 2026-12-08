package org.example

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WorldTest {
    @Test fun testIsWall() {
        val world = TileMap()

        assertTrue(world.isWall(0, 0))
        assertFalse(world.isWall(1, 1))
        assertTrue(world.isWall(-1, 0))
        // TODO: Remove after default world is not 6x6 cells
        assertTrue(world.isWall(6, 6))
    }
}
