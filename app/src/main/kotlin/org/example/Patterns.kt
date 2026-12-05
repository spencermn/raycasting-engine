package org.example

import kotlin.math.roundToInt

private const val WHITE = 0xFFFFFF
private const val BLACK = 0x000000
private const val BLUE = 0x0000FF
private const val GREEN = 0x00ab66

fun drawCheckerboard(frameBuffer: FrameBuffer, offset: Int, tileSize: Int = 8) {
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

fun drawMap(frameBuffer: FrameBuffer, map: World, cellSize: Int) {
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

fun drawPlayer(frameBuffer: FrameBuffer, player: Player, cellSize: Int) {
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

fun drawDirectionLine(frameBuffer: FrameBuffer, player: Player, cellSize: Int) {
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
