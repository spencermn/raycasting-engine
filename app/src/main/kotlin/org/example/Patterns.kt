package org.example

private const val BLACK = 0xFFFFFF
private const val WHITE = 0x000000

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
