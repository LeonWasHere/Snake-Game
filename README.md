# Final Project - Snake Game

* Name: Leon Wasiliew
* Course: PROG2200 - Advanced Topics in Programming
* Last Updated: 2025-12-13


## Prerequisites

* Use an IDE such as IntelliJ IDEA
* Have the project PROG2200_SnakeGame_LeonW open in the IDE
* Ensure the project compiles and runs successfully


## Step by Step - 1 Player

1. Run SnakeGame Launcher
2. Click 1 Player
3. Enter initials for Player 1
4. Click Start 1 Player

### Note:

* Player 1 is the top snake (top-left cornor) with (WASD)


## Step by Step - 2 Players

1. Run SnakeGame Launcher
2. Click 2 Player
3. Enter initials for Player 1 and Player 2
4. Click Start 2 Player

### Note:
* Player 1 is the top snake (top-left cornor) with (WASD)
* Player 2 is the bottom snake (bottom-left cornor) with (Arrows)


## Logic

* Red Circle – YummyApple
Increases score by 1 and grows the snake by 1 segment.
* Green Circle – PoisonApple
Instantly kills the snake on collision.
* Yellow Oval – EpicBanana
Grants a larger score bonus and grows the snake more than a normal apple.
* Gray Square – Wall
A solid obstacle. Colliding with a wall results in instant death.
* Player vs Player Collision (2‑Player Mode)
* Head‑on collision: both players die
* Player 1 hits Player 2’s body: Player 1 dies
* Player 2 hits Player 1’s body: Player 2 dies
* Boundary Collision
If a snake moves outside the screen, it dies.
* Self‑Collision
If a snake runs into its own body, it dies.
* Difficulty Scaling
The game becomes harder over time through:
* Additional PoisonApple
* Additional Wall 
* Smaller Space


## RESOURCES:

### Tutorial

* https://www.youtube.com/watch?v=bI6e6qjJ8JQ

### Java Swing

* https://docs.oracle.com/javase/tutorial/uiswing/layout/visual.html
* https://docs.oracle.com/javase/8/docs/api/javax/swing/JPanel.html

### List and ArrayList

* https://www.geeksforgeeks.org/java/difference-between-list-and-arraylist-in-java/

### Point class

* https://www.javaspring.net/blog/java-point-class/
* https://docs.oracle.com/javase/8/docs/api/java/awt/Point.html

### Marker Interface

* https://www.geeksforgeeks.org/java/marker-interface-in-java/

### Enhanced Switch Case

* https://www.geeksforgeeks.org/java/enhancements-for-switch-statement-in-java-13/

### Filter Instances

* https://codingtechroom.com/question/java-8-stream-api-filtering-and-casting
* https://softwareengineering.stackexchange.com/questions/264106/is-there-an-alternative-to-instanceof-when-filtering-a-java-stream-by-class

## Sort Function

* https://www.geeksforgeeks.org/java/sorting-in-java/

### JUnit Tests
* https://www.geeksforgeeks.org/advance-java/introduction-of-junit/
* https://www.tutorialspoint.com/junit/index.htm


## Commit History

9. Add DrawableSpawner with collision-safe spawning and prevent spawns in front of player
10. Update GamePanel to use DrawableSpawner, a cleaner collision logic, and separate fruits/walls
11. Plan out DifficultyController that manages the different difficulties, being the spawn rate
12. Update GamePanel to use DifficultyController, remove manual respawn logic
13. Update GameFrame to be more modular and less messy
15. Implemented the Initials Screen for Player 1 and integrated collision unit tests
16. Updated the comments, implemented final touches, recorded video and included reflection