package org.example

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TileMapTest {
    @Test fun testIsWall() {
        val tileMap =
            TileMap(
                arrayOf(
                    intArrayOf(1, 1, 1, 1, 1, 1),
                    intArrayOf(1, 0, 0, 0, 0, 1),
                    intArrayOf(1, 0, 0, 0, 0, 1),
                    intArrayOf(1, 0, 0, 0, 0, 1),
                    intArrayOf(1, 0, 0, 0, 0, 1),
                    intArrayOf(1, 1, 1, 1, 1, 1),
                ),
            )

        assertTrue(tileMap.isWall(0, 0))
        assertTrue(tileMap.isWall(-1, 0))
        assertTrue(tileMap.isWall(6, 6))
        assertFalse(tileMap.isWall(1, 1))
    }
}
