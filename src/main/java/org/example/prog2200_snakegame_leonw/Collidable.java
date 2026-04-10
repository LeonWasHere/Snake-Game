/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: Collidable.java
 * Description: Interface that defines collision behavior for game objects.
 * Classes implementing this interface can be checked for collision with a snake head.
 */

package org.example.prog2200_snakegame_leonw;

/**
 * Interface for objects that can collide with a Player (snake).
 * Implementing classes must define how collision detection works.
 */
public interface Collidable {

    /**
     * Checks if the object collides with the snake head's coordinates.
     * @param snakeHeadX
     * @param snakeHeadY
     * @return
     */
    boolean checkCollision(int snakeHeadX, int snakeHeadY);

    /**
     * Defines the behavior that happens when a collision occurs.
     * @param player
     */
    void onCollision(Player player);
}
