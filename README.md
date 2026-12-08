# Raycasting Engine

A raycasting engine built in Kotlin, using Java Swing/AWT.

The world is represented as a 2D grid of cells. The player moves around that grid of cells.
Their direction is stored as an angle.

The player's position is stored as coordinates, (x, y). Aditionally, we store the player's angle,
and from that compute their direction (x, y) as a vector

Facing up is (-1, 0)
Facing right is (0, 1)
Facing down is (1, 0)
Facing left is (0, -1)

Notice Y is flipped from a traditional graph, this is just because of how the pixels are stored.

https://en.wikipedia.org/wiki/Unit_circle

This allows us to easily calculate the x and y coorinates of a point 1 cell length away from
the player by taking player.x + directio.x and player.y + direction.y

## Usage

Run the project with `./gradlew run` from inside the project directory.
