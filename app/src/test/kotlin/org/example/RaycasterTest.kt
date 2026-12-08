package org.example

import kotlin.test.Test
import kotlin.test.assertEquals

class RaycasterTest {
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

    private fun assertHit(
        expected: RayHit,
        actual: RayHit,
    ) {
        assertEquals(expected.mapCellX, actual.mapCellX)
        assertEquals(expected.mapCellY, actual.mapCellY)
        assertEquals(expected.side, actual.side)
        assertEquals(expected.distance, actual.distance, absoluteTolerance = 1e-9)
    }

    @Test
    fun `ray pointing right hits the right wall`() {
        val hit = castRay(tileMap, 2.5, 2.5, 1.0, 0.0)
        assertHit(RayHit(5, 2, 2.5, 0), hit)
    }

    @Test
    fun `ray pointing up hits the top wall`() {
        val hit = castRay(tileMap, 2.5, 2.5, 0.0, -1.0)
        assertHit(RayHit(2, 0, 1.5, 1), hit)
    }

    @Test
    fun `diagonal ray hits the right wall`() {
        val hit = castRay(tileMap, 2.5, 2.5, 1.0, -0.5)
        assertHit(RayHit(5, 1, 2.5, 0), hit)
    }

    @Test
    fun `standing on a grid line does not break`() {
        val hit = castRay(tileMap, 2.0, 2.5, 0.0, -1.0)
        assertHit(RayHit(2, 0, 1.5, 1), hit)
    }
}
