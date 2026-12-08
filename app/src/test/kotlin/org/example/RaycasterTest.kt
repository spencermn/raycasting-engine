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
    fun `standing on a vertical grid line does not break`() {
        // x = 2.0 is on a grid line and rayDirX is 0. A NaN here would land in sideDistX, which
        // loses every comparison, so the ray would still step in y. That makes this case safe
        // either way; the horizontal test below is the one that guards against NaN.
        val hit = castRay(tileMap, 2.0, 2.5, 0.0, -1.0)
        assertHit(RayHit(2, 0, 1.5, 1), hit)
    }

    @Test
    fun `standing on a horizontal grid line does not break`() {
        // y = 2.0 is on a grid line and rayDirY is 0, so deltaDistY is Infinity. If setup
        // computed 0 * Infinity = NaN for sideDistY, then sideDistX < sideDistY would always be
        // false, and the ray would step in y instead of x and hit the wrong wall.
        val hit = castRay(tileMap, 2.5, 2.0, 1.0, 0.0)
        assertHit(RayHit(5, 2, 2.5, 0), hit)
    }

    // The next three tests start off-center at (2.25, 2.75). From a cell center, the two setup
    // formulas for each axis both give 0.5, so a ray could use the wrong one and still pass.

    @Test
    fun `ray pointing left hits the left wall`() {
        // stepX = -1, so sideDistX starts at (2.25 - 2) * 1 = 0.25 (the wrong formula gives 0.75)
        val hit = castRay(tileMap, 2.25, 2.75, -1.0, 0.0)
        assertHit(RayHit(0, 2, 1.25, 0), hit)
    }

    @Test
    fun `ray pointing down hits the bottom wall`() {
        // stepY = +1, so sideDistY starts at (2 + 1 - 2.75) * 1 = 0.25 (the wrong formula gives 0.75)
        val hit = castRay(tileMap, 2.25, 2.75, 0.0, 1.0)
        assertHit(RayHit(2, 5, 2.25, 1), hit)
    }

    @Test
    fun `diagonal ray down and left hits the left wall`() {
        // sideDistX starts at 0.25 and sideDistY at (3 - 2.75) * 2 = 0.5. The ray steps x left
        // to (1, 2), then y down to (1, 3), then x left into the wall at (0, 3).
        val hit = castRay(tileMap, 2.25, 2.75, -1.0, 0.5)
        assertHit(RayHit(0, 3, 1.25, 0), hit)
    }

    @Test
    fun `ray stops at an inner wall`() {
        val mapWithInnerWall =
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

        // The inner wall at (4, 2) is hit before the outer wall at (5, 2)
        val hit = castRay(mapWithInnerWall, 2.5, 2.5, 1.0, 0.0)
        assertHit(RayHit(4, 2, 1.5, 0), hit)
    }
}
