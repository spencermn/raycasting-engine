@file:Suppress("ktlint:standard:filename")

package org.example

import kotlin.math.abs
import kotlin.math.floor

// TODO: Document this class to make sure I know what's going on

data class RayHit(
    // Wall cell that ray hit
    val mapCellX: Int,
    val mapCellY: Int,
    val distance: Double,
    // 0 = vertical grid line, 1 = horizontal
    val side: Int,
)

/**
 * Takes the map, a position, and a direction vector, and returns a RayHit, which contains
 * the coordinates of the cell that was hit, the distance from the position, and whether
 * a vertical or horizontal grid line is hit.
 */
fun castRay(
    tileMap: TileMap,
    positionX: Double,
    positionY: Double,
    rayDirX: Double,
    rayDirY: Double,
): RayHit {
    // Used to track which cell the ray is currently passing through
    var mapX = floor(positionX).toInt()
    var mapY = floor(positionY).toInt()

    // How far along the ray you have to travel to cross one whole cell in the x direction
    val deltaDistX = abs(1.0 / rayDirX)
    val deltaDistY = abs(1.0 / rayDirY)

    val stepX: Int
    var sideDistX: Double
    if (rayDirX < 0) {
        stepX = -1
        sideDistX = (positionX - mapX) * deltaDistX
    } else {
        stepX = 1
        sideDistX = (mapX + 1.0 - positionX) * deltaDistX
    }

    val stepY: Int
    var sideDistY: Double
    if (rayDirY < 0) {
        stepY = -1
        sideDistY = (positionY - mapY) * deltaDistY
    } else {
        stepY = 1
        sideDistY = (mapY + 1.0 - positionY) * deltaDistY
    }

    var side = 0
    while (true) {
        if (sideDistX < sideDistY) {
            sideDistX += deltaDistX
            mapX += stepX
            side = 0
        } else {
            sideDistY += deltaDistY
            mapY += stepY
            side = 1
        }
        if (tileMap.isWall(mapX, mapY)) break
    }

    val distance =
        if (side == 0) {
            sideDistX - deltaDistX
        } else {
            sideDistY - deltaDistY
        }

    return RayHit(mapX, mapY, distance, side)
}
