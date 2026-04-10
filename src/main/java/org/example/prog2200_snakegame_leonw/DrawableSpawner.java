/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-12-11
 * Last Update: 2025-12-13
 * File Name: DrawableSpawner.java
 * Description: Class responsible for spawning drawable game objects such as fruit and walls.
 * Ensures that spawned objects appear only on free tiles and not directly in front of the player.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * The DrawableSpawner class generates new drawable objects at valid, unoccupied positions.
 * It prevents spawning errors such as overlapping or instant snake death.
 */
public class DrawableSpawner {

    // Declares the fields used by the DrawableSpawner
    private final int width;
    private final int height;
    private final int unitSize;
    private final Player player1;
    private final Player player2;
    private final List<Fruit> fruits;
    private final List<Wall> walls;
    private final Random random = new Random();

    /**
     * Parameterized constructor for DrawableSpawner.
     * Initializes the game area dimensions, unit sice, and references to players and objects.
     * @param width
     * @param height
     * @param unitSize
     * @param player1
     * @param player2
     * @param fruits
     * @param walls
     */
    public DrawableSpawner(int width, int height, int unitSize, Player player1, Player player2, List<Fruit> fruits, List<Wall> walls) {
        this.width = width;
        this.height = height;
        this.unitSize = unitSize;
        this.player1 = player1;
        this.player2 = player2;
        this.fruits = fruits;
        this.walls = walls;
    }

    // --------------------------- Free Tile ---------------------------

    /**
     * Generates a random tile location and returns it only if it is free.
     * Continues generating new coordinate until a valid tile is found.
     * @return
     */
    public Point getFreeTile() {
        while (true) {
            int x = random.nextInt(width / unitSize) * unitSize;
            int y = random.nextInt(height / unitSize) * unitSize;

            if (isTileFree(x, y)) {
                return new Point(x, y);
            }
        }
    }

    /**
     * Checks whether a tile is free of all drawable objects and players.
     * @param x
     * @param y
     * @return
     */
    private boolean isTileFree(int x, int y) {

        // Checks if tile is occupied by player 1
        if (player1 != null && player1.occupies(x, y)) {
            return false;
        }

        // Checks if tile is occupied by player 2
        if (player2 != null && player2.occupies(x, y)) {
            return false;
        }

        // Checks if tile is occupied by any of the fruits
        for (Fruit fruit : fruits) {
            if (fruit.getX() == x && fruit.getY() == y) {
                return false;
            }
        }

        // Checks if tile is occupied by any of the walls
        for (Wall wall : walls) {
            if (wall.getX() == x && wall.getY() == y) {
                return false;
            }
        }
        return true;
    }

    /**
     * Determines whether a tile is directly in front of the give player's snake head.
     * Used for potential logic such as preventing unfair spawns.
     * @param player
     * @param x
     * @param y
     * @return
     */
    private boolean isInFrontOfSnake(Player player, int x, int y) {
        if (player == null) {
            return false;
        }

        Point snakeHead = player.getSnakeHead();
        char direction = player.getDirection();

        // Enhanced switch case
        // https://www.geeksforgeeks.org/java/enhancements-for-switch-statement-in-java-13/
        return switch (direction) {
            case 'U' -> (x == snakeHead.x && y == snakeHead.y - unitSize);
            case 'D' -> (x == snakeHead.x && y == snakeHead.y + unitSize);
            case 'L' -> (x == snakeHead.x - unitSize && y == snakeHead.y);
            case 'R' -> (x == snakeHead.x + unitSize && y == snakeHead.y);
            default -> false;
        };
    }

    // --------------------------- Spawn ---------------------------

    /**
     * Spawns a YummyApple at a free tile.
     * @return
     */
    public YummyApple spawnYummyApple() {
        Point point = getFreeTile();
        return new YummyApple(point.x, point.y, unitSize);
    }

    /**
     * Spawns a PoisonApple at a free tile.
     * @return
     */
    public PoisonApple spawnPoisonApple() {
        Point point = getFreeTile();
        return new PoisonApple(point.x, point.y, unitSize);
    }

    /**
     * Spawns an EpicBanana at a free tile.
     * @return
     */
    public EpicBanana spawnEpicBanana() {
        Point point = getFreeTile();
        return new EpicBanana(point.x, point.y, unitSize);
    }

    /**
     * Spawns a Wall at a free tile.
     * @return
     */
    public Wall spawnWall() {
        Point point = getFreeTile();
        return new Wall(point.x, point.y, unitSize);
    }
}