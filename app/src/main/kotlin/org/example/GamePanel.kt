package org.example

import java.awt.Dimension
import java.awt.Graphics
import javax.swing.JPanel

class GamePanel(private val frameBuffer: FrameBuffer, scale: Int) : JPanel() {
    init {
        preferredSize = Dimension(frameBuffer.width * scale, frameBuffer.height * scale)
    }

    override fun paintComponent(g: Graphics) {
        super.paintComponent(g)
        // This stretches the original image to fit the scale that's defined
        g.drawImage(frameBuffer.image, 0, 0, this.width, this.height, null)
    }
}
