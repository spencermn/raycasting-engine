package org.example

import java.awt.image.BufferedImage
import java.awt.image.DataBufferInt

// This class represents a buffer (block of memory) that holds one frame (image shown on screen)
class FrameBuffer(val width: Int, val height: Int) {
    val image = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)

    // Pixels in the image are represented as an array of pixels, sorted in rows
    private val pixelArray: IntArray = (image.raster.dataBuffer as DataBufferInt).data

    fun setPixel(
        x: Int,
        y: Int,
        color: Int,
    ) {
        require(x in 0..<width && y in 0..<height) {
            "Pixel ($x, $y) is outside the frame."
        }
        pixelArray[x + y * width] = color
    }

    fun containsCoordinate(
        x: Int,
        y: Int,
    ): Boolean {
        return if (x in 0..<width && y in 0..<height) {
            true
        } else {
            false
        }
    }
}
