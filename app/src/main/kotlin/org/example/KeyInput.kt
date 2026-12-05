package org.example

import java.awt.event.KeyAdapter
import java.awt.event.KeyEvent

class KeyInput: KeyAdapter() {
    private val keysDown = mutableSetOf<Int>()

    override fun keyPressed(e: KeyEvent) {
        keysDown.add(e.keyCode)
    }

    override fun keyReleased(e: KeyEvent) {
        keysDown.remove(e.keyCode)
    }
    
    fun isKeyDown(keyCode: Int): Boolean {
        return keysDown.contains(keyCode)
    }
    
    fun clear() = keysDown.clear()
}
