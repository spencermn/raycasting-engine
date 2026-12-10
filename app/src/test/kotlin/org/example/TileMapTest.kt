package org.example

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TileMapTest {
    private val tileMap =
        TileMap(
            arrayOf(
                intArrayOf(1, 1, 1, 1, 1, 1, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 1, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 1, 1, 1, 1, 1, 1),
            ),
        )

    @Test fun testIsWall() {
        assertTrue(tileMap.isWall(0, 0))
        assertFalse(tileMap.isWall(1, 1))
        assertTrue(tileMap.isWall(6, 4))
        assertTrue(tileMap.isWall(6, 5))
        assertTrue(tileMap.isWall(0, -1))
    }

    @Test fun testIsWallChecksColumnAndRowCorrectly() {
        assertTrue(tileMap.isWall(3, 2))
        assertFalse(tileMap.isWall(2, 3))
    }
}
