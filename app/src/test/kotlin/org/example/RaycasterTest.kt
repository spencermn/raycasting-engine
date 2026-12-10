package org.example

import kotlin.test.Test
import kotlin.test.assertEquals

// REWRITE
class RaycasterTest {
    private val tileMap =
        TileMap(
            arrayOf(
                intArrayOf(1, 1, 1, 1, 1, 1),
                intArrayOf(1, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 1, 1),
                intArrayOf(1, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 1),
                intArrayOf(1, 1, 1, 1, 1, 1),
            ),
        )

    private fun assertCollision(
        expected: RayCollision,
        actual: RayCollision,
    ) {
        assertEquals(expected.cellX, actual.cellX)
        assertEquals(expected.cellY, actual.cellY)
        assertEquals(expected.side, actual.side)
        assertEquals(expected.distance, actual.distance)
    }

    @Test fun testCastRay() {
        val collision = castRay(tileMap, 2.5, 2.5, 1.0, 0.0)
        assertCollision(RayCollision(4, 2, 1.5, 0), collision)

        val collision2 = castRay(tileMap, 2.5, 2.5, 0.0, -1.0)
        assertCollision(RayCollision(2, 0, 1.5, 1), collision2)

        val collision3 = castRay(tileMap, 2.5, 2.5, 1.0, -0.5)
        assertCollision(RayCollision(5, 1, 2.5, 0), collision3)
    }

    // test that rays starting on a grid line don't break
    @Test fun testStandingOnGridLines() {
        val collision = castRay(tileMap, 2.0, 2.5, 0.0, -1.0)
        assertCollision(RayCollision(2, 0, 1.5, 1), collision)

        val collision2 = castRay(tileMap, 2.5, 2.0, 1.0, 0.0)
        assertCollision(RayCollision(4, 2, 1.5, 0), collision2)
    }

    // test that rays stop at inner walls
    @Test fun testInnerWall() {
        // The inner wall at (4, 2) is hit
        val collision = castRay(tileMap, 2.5, 2.5, 1.0, 0.0)
        assertCollision(RayCollision(4, 2, 1.5, 0), collision)
    }
}
