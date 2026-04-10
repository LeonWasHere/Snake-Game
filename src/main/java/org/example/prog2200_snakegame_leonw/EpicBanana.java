/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: EpicBanana.java
 * Description: Class that represents a special fruit type that provides enhanced benefits.
 * It grants additional score points without causing the snake to grow additionally.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;

/**
 * THe EpicBanana is a high-value fruit that extends the Fruit base class.
 * When collected, it increases the player's score by 3 and grows the snake normally.
 * It is visually represented as a yellow downside arc resembling a banana.
 */
public class EpicBanana extends Fruit {

    /**
     * Parameterized constructor for EpicBanana.
     * Calls the parent Fruit constructor to initialize position and size.
     * @param x
     * @param y
     * @param unitSize
     */
    public EpicBanana(int x, int y, int unitSize) {
        super(x, y, unitSize);
    }

    /**
     * Draws the EpicBanana on the screen using a yellow arc shape.
     * @param g
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.yellow);
        g.fillArc(x, y, unitSize, unitSize, 180, 180);
    }

    /**
     * Defines the behavior when the player collides with the EpicBanana.
     * The snake grows by one segment and gains 3 points.
     * @param player
     */
    @Override
    public void onCollision(Player player) {
        player.grow();
        player.addScore(3);
    }
}