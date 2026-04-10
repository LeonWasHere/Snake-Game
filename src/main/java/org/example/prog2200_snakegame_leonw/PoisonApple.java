/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: PoisonApple.java
 * Description: Class that represents a harmful fruit type in the Snake Game.
 * When collected, the PoisonApple immediately kills the player's snake.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;

/**
 * The PoisonApple class extends from the Fruit base class and implements the Apple marker interface.
 * Unlike its good sibling (YummyApple), this objects causes instant death upon collision.
 * It is visually represented as an orange circle on the game board.
 */
public class PoisonApple extends Fruit implements Apple {

    /**
     * Parameterized constructor for PoisonApple.
     * Calls the parent Fruit constructor to initialize position and size.
     * @param x
     * @param y
     * @param unitSize
     */
    public PoisonApple(int x, int y, int unitSize) {
        super(x, y, unitSize);
    }

    /**
     * Draws the PoisonApple on the screen as an orange circle.
     * @param g
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.orange);
        g.fillOval(x, y, unitSize, unitSize);
    }

    /**
     * Defines the behaviour when the player collides with the PoisonApple.
     * Collision results in immediate snake death.
     * @param player
     */
    @Override
    public void onCollision(Player player) {
        player.snakeDeath();
    }
}