/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: YummyApple.java
 * Description: Class that represents a standard beneficial fruit in the Snake Game.
 * When collected, the YummyApple (gala personally) increases the player's score and grows the snake.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;

/**
 * The YummyApple class extends the Fruit base class and implements the Apple marker interface.
 * When collected, the player will gain 1 point to their score and increases the snake's length by 1.
 * It is visually represented as a red circle.
 */
public class YummyApple extends Fruit implements Apple {

    /**
     * Parameterized constructor for YummyApple.
     * Calls the parent Fruit constructor to initialize position and size.
     * @param x
     * @param y
     * @param unitSize
     */
    public YummyApple(int x, int y, int unitSize) {
        super(x, y, unitSize);
    }

    /**
     * Draws the YummyApple on the screen as a red circle.
     * @param g
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(x, y, unitSize, unitSize);
    }

    /**
     * Defines the behavior when the player collides with the YummyApple.
     * The snake grows by one segment and gains 1 point.
     * @param player
     */
    @Override
    public void onCollision(Player player) {
        player.grow();
        player.addScore(1);
    }
}