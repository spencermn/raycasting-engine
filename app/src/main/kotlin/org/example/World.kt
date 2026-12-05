package org.example

class World {
    val gameMap = arrayOf(
        intArrayOf(1, 1, 1, 1, 1, 1),
        intArrayOf(1, 0, 0, 0, 0, 1),
        intArrayOf(1, 0, 0, 0, 0, 1),
        intArrayOf(1, 0, 0, 0, 0, 1),
        intArrayOf(1, 0, 1, 0, 0, 1),
        intArrayOf(1, 1, 1, 1, 1, 1),
    )
    
    fun isWall(x: Int, y: Int): Boolean {
        if (x < 0 || x > gameMap[0].lastIndex || y < 0 || y > gameMap.lastIndex) {
            return true
        }
        
        return gameMap[y][x] != 0
    }
}
