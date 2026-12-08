package org.example

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TileMapTest {
    // 7 columns wide and 5 rows tall, so swapping x and y (or width and height) breaks a test.
    // Inner wall at (x = 3, y = 1).
    private val tileMap =
        TileMap(
            arrayOf(
                intArrayOf(1, 1, 1, 1, 1, 1, 1),
                intArrayOf(1, 0, 0, 1, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 1, 1, 1, 1, 1, 1),
            ),
        )

    @Test fun testIsWall() {
        assertTrue(tileMap.isWall(0, 0))
        assertFalse(tileMap.isWall(1, 1))
    }

    @Test fun testIsWallReadsXAsColumnAndYAsRow() {
        // The inner wall is in column 3, row 1. With x and y swapped, both of these fail.
        assertTrue(tileMap.isWall(3, 1))
        assertFalse(tileMap.isWall(1, 3))
    }

    @Test fun testIsWallBounds() {
        assertFalse(tileMap.isWall(5, 3))
        assertTrue(tileMap.isWall(-1, 2))
        assertTrue(tileMap.isWall(7, 2))
        assertTrue(tileMap.isWall(2, -1))
        assertTrue(tileMap.isWall(2, 5))
    }
}
