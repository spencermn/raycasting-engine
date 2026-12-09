package org.example

import java.awt.event.KeyEvent
import javax.swing.JFrame
import javax.swing.SwingUtilities
import javax.swing.Timer

class App {
    // The render width and height define the size of the area we can draw to. The GamePanel will
    // scale the image up to the size of the window. This is more efficient and also gives us a
    // 'chunky' look that is part of the Wolfenstein 3D style.
    private val frameBuffer = FrameBuffer(RENDER_WIDTH, RENDER_HEIGHT)
    private val panel = GamePanel(frameBuffer, SCALE)
    private val frame = JFrame()
    private val timer = Timer(TIMER_DELAY_MS) { tick() }
    private val keyInput = KeyInput()

    private val tileMap = TileMap()
    private val player = Player()

    // Used to toggle the map view on and off
    private var showMap = false
    private var wasMKeyDown = false

    fun run() {
        frame.title = "Raycasting Engine"
        frame.add(panel)
        frame.pack()
        frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        frame.setLocationRelativeTo(null)
        frame.isResizable = false
        frame.isVisible = true

        panel.addKeyListener(keyInput)
        panel.isFocusable = true
        panel.requestFocusInWindow()

        timer.start()
    }

    private fun tick() {
        if (keyInput.isKeyDown(KeyEvent.VK_W)) {
            player.moveForward(MOVEMENT_SPEED)
        }
        if (keyInput.isKeyDown(KeyEvent.VK_S)) {
            player.moveBackward(MOVEMENT_SPEED)
        }
        if (keyInput.isKeyDown(KeyEvent.VK_A)) {
            player.rotateLeft(ROTATION_SPEED)
        }
        if (keyInput.isKeyDown(KeyEvent.VK_D)) {
            player.rotateRight(ROTATION_SPEED)
        }

        val isMKeyDown = keyInput.isKeyDown(KeyEvent.VK_M)
        if (isMKeyDown && !wasMKeyDown) {
            showMap = !showMap
        }
        wasMKeyDown = isMKeyDown

        if (showMap) {
            drawMap(frameBuffer, tileMap, CELL_SIZE)
            drawPlayer(frameBuffer, player, CELL_SIZE)
            drawFan(frameBuffer, tileMap, player, CELL_SIZE)
        } else {
            drawGame(frameBuffer, tileMap, player)
        }

        // Repaint the GamePanel every time there is a 'tick'
        panel.repaint()
    }

    companion object {
        const val RENDER_WIDTH = 320
        const val RENDER_HEIGHT = 200
        const val SCALE = 4

        // 1000ms / 60 = 16.7
        const val TIMER_DELAY_MS = 16 // ~60 FPS
        const val CELL_SIZE = 16
        const val MOVEMENT_SPEED = 0.07
        const val ROTATION_SPEED = 0.05
    }
}

fun main() {
    // Runs everything on the Event Dispatch Thread (EDT), which is the only thread that's
    // allowed to touch Swing components
    SwingUtilities.invokeLater {
        App().run()
    }
}
