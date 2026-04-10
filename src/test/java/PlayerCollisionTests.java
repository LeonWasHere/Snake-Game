/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-12-13
 * Last Update: 2025-12-13
 * File Name: PlayerCollisionTests.java
 * Description: Unit tests for verifying collision-related behaviors in the Player, Fruit and Wall classes.
 * Ensures correct detection of tile occupancy, self-collision, boundary collision, fruit collision, and wall collision.
 */

import org.example.prog2200_snakegame_leonw.Fruit;
import org.example.prog2200_snakegame_leonw.Player;
import org.example.prog2200_snakegame_leonw.Wall;
import org.example.prog2200_snakegame_leonw.YummyApple;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The PlayerCollisionTests class contains JUnit test cases that validate collision logic.
 */
public class PlayerCollisionTests {

    // --------------------------- Occupies() Test ---------------------------

    /**
     * Tests that the occupancy() method is working as intended and identifies when a snake occupies a tile.
     */
    @Test
    void testOccupiesTrue() {
        Player player1 = new Player(200, 200, 15, "LW");
        player1.grow();
        assertTrue(player1.occupies(200, 200));
    }

    // --------------------------- Self Collision Test ---------------------------

    /**
     * Tests that a newly created snake does not collide with itself.
     */
    @Test
    void testSelfCollision() {
        Player player1 = new Player(200, 200, 15, "LW");
        assertFalse(player1.checkSelfCollision());
    }

    // --------------------------- Boundary Collision Tests ---------------------------

    /**
     * Tests collision when a snake head goes past the right boundary.
     */
    @Test
    void testBoundaryCollisionRight() {
        Player player1 = new Player(600, 200, 15, "LW");
        assertTrue(player1.checkBoundaryCollision(600, 600));
    }

    /**
     * Tests collision when a snake head goes past the left boundary.
     */
    @Test
    void testBoundaryCollisionLeft() {
        Player player1 = new Player(-1, 200, 15, "LW");
        assertTrue(player1.checkBoundaryCollision(600, 600));
    }

    /**
     * Tests collision when a snake head goes past the bottom boundary.
     */
    @Test
    void testBoundaryCollisionBottom() {
        Player player1 = new Player(200, 600, 15, "LW");
        assertTrue(player1.checkBoundaryCollision(600, 600));
    }

    // --------------------------- Fruit Collision Test ---------------------------

    /**
     * Tests that a fruit correctly detects collision with matching coordinates.
     */
    @Test
    void testFruitCollision() {
        Fruit gala = new YummyApple(200, 200, 15);
        assertTrue(gala.checkCollision(200, 200));
    }

    // --------------------------- Wall Collision Test ---------------------------

    /**
     * Tests that a wall correctly detects collision with matching coordinates.
     */
    @Test
    void testWallCollision() {
        Wall wall = new Wall(200, 200, 15);
        assertTrue(wall.checkCollision(200, 200));
    }
}