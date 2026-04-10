/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: Wall.java
 * Description: Class that represents a solid obstacle in the Snake Game.
 * Walls block movement and cause instant death when the snake head collides with it.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;

/**
 * The Wall class extends DrawableObject and implements Collidable.
 * Walls are static obstacles placed on the grid that the player must avoid.
 * It is visually represented as a white square.
 */
public class Wall extends DrawableObject implements Collidable {

    /**
     * Parameterized constructor for Wall.
     * Calls the DrawableObject constructor to initialize position and size.
     * @param x
     * @param y
     * @param unitSize
     */
    public Wall(int x, int y, int unitSize) {
        super(x, y, unitSize);
    }

    /**
     * Draws the Wall on the screen as a white square.
     * @param g
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.white);
        g.fillRect(x, y, unitSize, unitSize);
    }

    /**
     * Checks whether the snake's head coordinates collide with this wall.
     * @param snakeHeadX
     * @param snakeHeadY
     * @return
     */
    @Override
    public boolean checkCollision(int snakeHeadX, int snakeHeadY) {
        if (snakeHeadX == x && snakeHeadY == y) {
            return true;
        }
        return false;
    }

    /**
     * Defines the behavior when the player collides with the wall.
     * Collision results in immediate snake death.
     * @param player
     */
    @Override
    public void onCollision(Player player) {
        player.snakeDeath();
    }
}