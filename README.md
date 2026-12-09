# Raycasting Engine

A game engine that uses [raycasting](https://en.wikipedia.org/wiki/Ray_casting) to construct a 3D rendering of a space,
the same method used by early 3D video games like [Wolfenstein 3D](https://en.wikipedia.org/wiki/Wolfenstein_3D). The engine
is built in Kotlin and uses the Java Swing library to construct the GUI.

Controls:
- Move forward/backward with W/S
- Rotate with A/D
- Toggle the map view with M

## How it works

The game world is represented as a 2D grid of cells, stored in a 2D array, with the x direction increasing horizontally to the
right, and the y direction increasing vertically down. The player's position is stored as a pair of coordinates, and an angle
is stored in radians. This angle is used to calculate a direction vector, which is just a [point on the unit circle](https://en.wikipedia.org/wiki/Unit_circle), which is used for movement and rendering the 3D space. Because the y direction is 'flipped' from what it would be
in a standard math setting, a direction vector of (-1, 0) cooresponds to facing up on the screen.

To build the 3D render, we use use a "Digital differential analyzer", or DDA algorithm, a type of algorithm that can be used to draw lines
on grids of pixels. First, a camera plane that is perpendicular to the player's direction vector is calculated. Each column of pixels on the
screen maps to a point on that camera plane, and we then calculate a direction vector from the player to each of those points. Using the DDA
algorithm, we can the draw a line, or "ray", from the player, through the point on the camera plane, stopping at the nearest wall. The algorithm
steps through the gridlines of the cells in the 2D space, and each time it crosses into a new cell, checks if it is a wall. For each column of pixels, we use the distance that each ray has to travel to the gridline of the first wall cell to calculate the height of the wall for that column.

## Development

- `./gradlew run` to run the project
- `./gradlew test` to run tests
- `./gradlew ktlintCheck` for linting
