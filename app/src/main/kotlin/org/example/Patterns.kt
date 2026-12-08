package org.example

import kotlin.math.ceil
import kotlin.math.hypot
import kotlin.math.roundToInt

private const val WHITE = 0xFFFFFF
private const val BLACK = 0x000000
private const val BLUE = 0x0000FF
private const val GREEN = 0x00ab66
private const val RED = 0xFF0000
private const val DARK_GRAY = 0x5b5b5b
private const val LIGHT_GRAY = 0x999999
private const val LIGHT_GREEN = 0x93c47d
private const val DARK_GREEN = 0x6aa84f

fun drawCheckerboard(
    frameBuffer: FrameBuffer,
    offset: Int,
    tileSize: Int = 8,
) {
    for (y in 0..<frameBuffer.height) {
        for (x in 0..<frameBuffer.width) {
            val tileColor = ((x + offset) / tileSize + y / tileSize) % 2
            if (tileColor == 0) {
                frameBuffer.setPixel(x, y, BLACK)
            } else {
                frameBuffer.setPixel(x, y, WHITE)
            }
        }
    }
}

fun drawMap(
    frameBuffer: FrameBuffer,
    map: TileMap,
    cellSize: Int,
) {
    for (y in 0..<frameBuffer.height) {
        for (x in 0..<frameBuffer.width) {
            if (map.isWall(x / cellSize, y / cellSize)) {
                frameBuffer.setPixel(x, y, BLACK)
            } else {
                frameBuffer.setPixel(x, y, WHITE)
            }
        }
    }
}

fun drawPlayer(
    frameBuffer: FrameBuffer,
    player: Player,
    cellSize: Int,
) {
    val playerSize = 8

    val playerX = player.positionX * cellSize
    val playerY = player.positionY * cellSize

    val loopY = (playerY - playerSize / 2).roundToInt()
    val loopX = (playerX - playerSize / 2).roundToInt()

    for (y in loopY..<loopY + playerSize) {
        for (x in loopX..<loopX + playerSize) {
            if (frameBuffer.containsCoordinate(x, y)) {
                frameBuffer.setPixel(x, y, BLUE)
            }
        }
    }
}

fun drawDirectionLine(
    frameBuffer: FrameBuffer,
    player: Player,
    cellSize: Int,
) {
    val playerX = player.positionX
    val playerY = player.positionY

    for (i in 1..16) {
        val distance = i / 16.0
        val pointX = playerX + player.dirX * distance
        val pointY = playerY + player.dirY * distance
        val pixelX = (pointX * cellSize).roundToInt()
        val pixelY = (pointY * cellSize).roundToInt()

        if (frameBuffer.containsCoordinate(pixelX, pixelY)) {
            frameBuffer.setPixel(pixelX, pixelY, GREEN)
        }
    }
}

fun drawFan(
    frameBuffer: FrameBuffer,
    tileMap: TileMap,
    player: Player,
    cellSize: Int,
) {
    val columns = frameBuffer.width // one ray per screen column (320)

    for (x in 0..<columns) {
        // We're only drawing every 10th ray for debugging, so we can see the actual rays
        if (x % 10 != 0 && x != columns - 1) continue

        // Where this column sits on the camera plane: -1 (left) to about +1 (right)
        val cameraX = 2.0 * x / columns - 1

        // This column's ray: the direction, nudged sideways along the plane
        val rayDirX = player.dirX + player.cameraPlaneX * cameraX
        val rayDirY = player.dirY + player.cameraPlaneY * cameraX

        val hit = castRay(tileMap, player.positionX, player.positionY, rayDirX, rayDirY)

        // Hit point uses this ray's direction, not player.dir
        val hitX = player.positionX + rayDirX * hit.distance
        val hitY = player.positionY + rayDirY * hit.distance

        drawWorldLine(frameBuffer, player.positionX, player.positionY, hitX, hitY, cellSize, RED)
    }
}

fun drawGame(
    frameBuffer: FrameBuffer,
    tileMap: TileMap,
    player: Player,
) {
    val topHalf = frameBuffer.height / 2

    for (y in 0..<topHalf) {
        for (x in 0..<frameBuffer.width) {
            frameBuffer.setPixel(x, y, DARK_GRAY)
        }
    }

    // Works if the height is odd
    for (y in topHalf..<frameBuffer.height) {
        for (x in 0..<frameBuffer.width) {
            frameBuffer.setPixel(x, y, LIGHT_GRAY)
        }
    }

    for (x in 0..<frameBuffer.width) {
        // Calculates where the column is on the camera plane: -1 (left) to +1 (right)
        val cameraX = 2.0 * x / frameBuffer.width - 1

        // TODO: Document how this works
        val rayDirX = player.dirX + player.cameraPlaneX * cameraX
        val rayDirY = player.dirY + player.cameraPlaneY * cameraX

        val hit = castRay(tileMap, player.positionX, player.positionY, rayDirX, rayDirY)

        val color: Int =
            if (hit.side == 1) {
                DARK_GREEN
            } else {
                LIGHT_GREEN
            }

        val wallHeight = (frameBuffer.height / hit.distance).roundToInt()

        // Maximum height of our drawing is the frameBuffer height
        val drawStart = (frameBuffer.height / 2 - wallHeight / 2).coerceIn(0, frameBuffer.height - 1)
        val drawEnd = (frameBuffer.height / 2 + wallHeight / 2).coerceIn(0, frameBuffer.height - 1)

        for (y in drawStart..drawEnd) {
            frameBuffer.setPixel(x, y, color)
        }
    }
}

private fun drawWorldLine(
    frameBuffer: FrameBuffer,
    startX: Double,
    startY: Double,
    endX: Double,
    endY: Double,
    cellSize: Int,
    color: Int,
) {
    // Convert coordinates to pixel space
    val pixelStartX = startX * cellSize
    val pixelStartY = startY * cellSize
    val deltaX = endX * cellSize - pixelStartX
    val deltaY = endY * cellSize - pixelStartY

    // Use Pythagorean theorem to find the length of the line in pixels. Making it at least one avoids a NaN error
    val steps = maxOf(1, ceil(hypot(deltaX, deltaY)).toInt())

    for (i in 0..steps) {
        val distance = i.toDouble() / steps
        val pixelX = (pixelStartX + deltaX * distance).roundToInt()
        val pixelY = (pixelStartY + deltaY * distance).roundToInt()
        if (frameBuffer.containsCoordinate(pixelX, pixelY)) {
            frameBuffer.setPixel(pixelX, pixelY, color)
        }
    }
}
