@file:Suppress("ktlint:standard:filename")

package org.example

import kotlin.math.abs
import kotlin.math.floor

data class RayCollision(
    // Cell that ray hit
    val cellX: Int,
    val cellY: Int,
    val distance: Double,
    // 0 = vertical grid line, 1 = horizontal
    val side: Int,
)

/**
 * Takes the map, a position, and a direction vector, and returns a RayCollision, which contains
 * the coordinates of the cell that was hit, the distance from the position, and whether
 * a vertical or horizontal grid line is hit.
 */
fun castRay(
    tileMap: TileMap,
    posX: Double,
    posY: Double,
    dirX: Double,
    dirY: Double,
): RayCollision {
    // What cell the ray is currently passing through
    var cellX = floor(posX).toInt()
    var cellY = floor(posY).toInt()

    // How far along the ray you have to travel to cross one whole cell in the x or y direction
    val deltaDistanceX = abs(1.0 / dirX)
    val deltaDistanceY = abs(1.0 / dirY)

    val stepX: Int
    var sideDistanceX: Double
    if (dirX < 0) {
        stepX = -1
        sideDistanceX = (posX - cellX) * deltaDistanceX
    } else {
        stepX = 1
        sideDistanceX = (cellX + 1.0 - posX) * deltaDistanceX
    }

    val stepY: Int
    var sideDistanceY: Double
    if (dirY < 0) {
        stepY = -1
        sideDistanceY = (posY - cellY) * deltaDistanceY
    } else {
        stepY = 1
        sideDistanceY = (cellY + 1.0 - posY) * deltaDistanceY
    }

    var side = 0
    while (true) {
        if (sideDistanceX < sideDistanceY) {
            sideDistanceX += deltaDistanceX
            cellX += stepX
            side = 0
        } else {
            sideDistanceY += deltaDistanceY
            cellY += stepY
            side = 1
        }
        if (tileMap.isWall(cellX, cellY)) break
    }

    val distance =
        if (side == 0) {
            sideDistanceX - deltaDistanceX
        } else {
            sideDistanceY - deltaDistanceY
        }

    return RayCollision(cellX, cellY, distance, side)
}
