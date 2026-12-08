package org.example

class TileMap(private val gameMap: Array<IntArray> = DEFAULT_MAP) {
    fun isWall(
        x: Int,
        y: Int,
    ): Boolean {
        if (x < 0 || x > gameMap[0].lastIndex || y < 0 || y > gameMap.lastIndex) {
            return true
        }

        return gameMap[y][x] != 0
    }

    companion object {
        val DEFAULT_MAP =
            arrayOf(
                intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 1, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 1, 0, 1),
                intArrayOf(1, 0, 1, 0, 0, 0, 0, 1),
                intArrayOf(1, 0, 0, 0, 0, 0, 0, 1),
                intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
            )
    }
}
