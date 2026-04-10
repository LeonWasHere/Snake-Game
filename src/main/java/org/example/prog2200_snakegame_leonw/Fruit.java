/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-12
 * File Name: Fruit.java
 * Description: Abstract parent class for all fruit types in the Snake Game.
 * Provides shared collision logic, default drawing behavior, and enforces fruit-specific collision logic.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;

/**
 * The Fruit class represents any collectible item that the player can collide with.
 * It extends DrawableObject for position and rendering attributes.
 * It implements Collidable to define collision behavior.
 * Subclasses override onCollision() to provide unique effects.
 */
public abstract class Fruit extends DrawableObject implements Collidable{

    /**
     * Parameterized constructor for Fruit.
     * Calls the DrawableObject constructor to initialize shared attributes.
     * @param x
     * @param y
     * @param unitSize
     */
    public Fruit(int x, int y, int unitSize) {
        super(x, y, unitSize);
    }

    /**
     * Checks whether the snake's head coordinates collide with this fruit.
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
     * Defines the behavior that occurs when the player collides with this fruit.
     * Each fruit type must implement its own effect.
     * @param player
     */
    @Override
    public abstract void onCollision(Player player);

    /**
     * Draws the fruit on the screen using a default red circle.
     * Subclasses may override this method to provide custom visuals.
     * @param g
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(x, y, unitSize, unitSize);
    }
}