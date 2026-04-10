/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: DrawableObject.java
 * Description: Abstract base class for all drawable entities in the Snake Game.
 * Provides shared position and sizing attributes, along with draw method for the subclasses.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;

/**
 * Abstract base class representing an object that can be drawn on the board.
 * Stores common attributes which are shared across all drawable game entities.
 */
public abstract class DrawableObject {

    // Declares attributes used by the derived classes
    protected int x;
    protected int y;
    protected int unitSize;

    /**
     * Parameterized constructor for DrawableObject.
     * Initializes the common attributes shared by all drawable game objects.
     * @param x
     * @param y
     * @param unitSize
     */
    public DrawableObject(int x, int y, int unitSize) {
        this.x = x;
        this.y = y;
        this.unitSize = unitSize;
    }

    /**
     * Retrieves the x-coordinate of the object.
     * @return x
     */
    public int getX() {
        return x;
    }

    /**
     * Retrieves the y-coordinate of the object.
     * @return y
     */
    public int getY() {
        return y;
    }

    /**
     * Retrieves the unit size used for drawing the object.
     * @return unitSize
     */
    public int getUnitSize() {
        return unitSize;
    }

    /**
     * Draws the object on the screen.
     * All subclasses must implement this method to define their own visual appearance.
     * @param g
     */
    public abstract void draw(Graphics g);
}
