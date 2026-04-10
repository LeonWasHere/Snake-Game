/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: GamePanel.java
 * Resource: Bro Code. (2020, July 20). Java snake game 🐍. Www.youtube.com. https://www.youtube.com/watch?v=bI6e6qjJ8JQ
 * Description: Core gameplay panel for the Snake Game.
 * Handles rendering, game loop updates, player movement, collisions, difficulty scaling,
 * object spawning, and game-over transitions.
 * Supports both single-player and two-player modes.
 */

package org.example.prog2200_snakegame_leonw;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;

/**
 * The GamePanel class manages the main gameplay environment.
 * It uses a Swing Timer to drive the game loop at a fixed interval.
 */
public class GamePanel extends JPanel implements ActionListener {
    // Defines constants
    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 600;
    static final int DELAY = 75;

    // Defines game settings
    private int unitSize;
    private int gameMode;

    // Defines game objects
    private Player player1;
    private Player player2;

    // Default access modifier to allow DifficultyController access
    List<Fruit> fruits;
    List<Wall> walls;

    private DrawableSpawner drawableSpawner;
    private DifficultyController difficultyController;
    private Timer timer;

    // Directions
    private char p1Direction = 'R';
    private char p2Direction = 'R';

    /**
     * Parameterized constructor for GamePanel.
     * Initializes game settings, UI properties, and starts the game.
     * @param gameMode
     * @param p1Initials
     * @param p2Initials
     */
    public GamePanel(int gameMode, String p1Initials, String p2Initials) {
        this.gameMode = gameMode;
        this.unitSize = 15;

        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());

        startGame(p1Initials, p2Initials);
    }

    // --------------------------- Start Game ---------------------------

    /**
     * Initializes players, objects, difficulty controller, and the game loop timer.
     * @param p1Initials
     * @param p2Initials
     */
    private void startGame(String p1Initials, String p2Initials) {

        // Creates players
        player1 = new Player(0, 0, unitSize, p1Initials == null ? "P1" : p1Initials);

        if (gameMode == 2) {
            player2 = new Player(0, SCREEN_HEIGHT - unitSize, unitSize, p2Initials == null ? "P2" : p2Initials);
        }

        // Initializes object lists
        fruits = new ArrayList<>();
        walls = new ArrayList<>();

        // Instantiates DrawableSpawner
        drawableSpawner = new DrawableSpawner(SCREEN_WIDTH, SCREEN_HEIGHT, unitSize, player1, player2, fruits, walls);

        // Instantiates DifficultyController
        difficultyController = new DifficultyController();

        // Adds fruit objects
        fruits.add(drawableSpawner.spawnYummyApple());
        fruits.add(drawableSpawner.spawnPoisonApple());
        fruits.add(drawableSpawner.spawnEpicBanana());

        // Adds wall objects
        walls.add(drawableSpawner.spawnWall());
        walls.add(drawableSpawner.spawnWall());

        // Initializes timer
        // Starts the game loop
        timer = new Timer(DELAY, this);
        timer.start();
    }

    // --------------------------- Game Loop ---------------------------

    /**
     * Called automatically by the Swing Timer.
     * Updates players, checks collision, applies difficulty rules, and triggers game-over logic.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isGameOver()) {
            // Checks if the players are alive
            if (player1.isAlive()) {
                updatePlayer(player1);
            }
            if (gameMode == 2 && player2.isAlive()) {
                updatePlayer(player2);
            }

            // Manages difficulty scaling
            difficultyController.updateDifficulty(player1, player2);
            difficultyController.applyRules(this, drawableSpawner);
        } else {
            // Stops the game and saves records
            timer.stop();
            saveRecords();
            notifyGameOver();
        }
        repaint();
    }

    /**
     * Saves player score to the leaderboard.
     */
    private void saveRecords() {
        // Saves player 1 by default
        LeaderboardManager.saveRecord(player1.getInitials(), player1.getScore());

        // Saves player 2 if multiplayer mode
        if (gameMode == 2 && player2 != null) {
            LeaderboardManager.saveRecord(player2.getInitials(), player2.getScore());
        }
    }

    // --------------------------- Update a Single Player ---------------------------

    /**
     * Updates movement, collision, and state for a single player.
     * @param player
     */
    private void updatePlayer(Player player) {
        player.move();
        Point snakeHead = player.getSnakeHead();

        // Fruit collisions
        for (Fruit fruit : new ArrayList<>(fruits)) {
            if (fruit.checkCollision(snakeHead.x, snakeHead.y)) {
                fruit.onCollision(player);
                fruits.remove(fruit);
            }
        }

        // Wall collisions
        for (Wall wall : walls) {
            if (wall.checkCollision(snakeHead.x, snakeHead.y)) {
                player.snakeDeath();
            }
        }

        // Self collision
        if (player.checkSelfCollision()) {
            player.snakeDeath();
        }

        // Boundary collision
        if (player.checkBoundaryCollision(SCREEN_WIDTH, SCREEN_HEIGHT)) {
            player.snakeDeath();
        }

        // Checks for player1 and player2 collision
        if (gameMode == 2) {
            checkPlayerVsPlayerCollision();
        }
    }

    // --------------------------- Respawn Fruit ---------------------------

//    /**
//     * Respawns a fruit using the custom DrawableSpawner
//     * @param fruit
//     */
//    private void respawnFruit(Fruit fruit) {
//        fruits.remove(fruit);
//        fruits.add(drawableSpawner.spawnYummyApple());
//    }

    // --------------------------- Player vs Player Collision ---------------------------

    /**
     * Checks for collisions between player 1 and player 2.
     * Handles head-on collisions and head-to-body collisions.
     */
    private void checkPlayerVsPlayerCollision() {
        // Checks if player1 and player2 are initialized / not null
        if (player1 == null || player2 == null) {
            return;
        }

        // Retrieves the snake head of each player
        Point snakeHead1 = player1.getSnakeHead();
        Point snakeHead2 = player2.getSnakeHead();

        // Checks head-on collision
        if (snakeHead1.equals(snakeHead2)) {
            player1.snakeDeath();
            player2.snakeDeath();
        }

        // Checks if player1 hits player2 body
        if (player2.occupies(snakeHead1.x, snakeHead1.y)) {
            player1.snakeDeath();
        }

        // Checks if player2 hits player1 body
        if (player1.occupies(snakeHead2.x, snakeHead2.y)) {
            player2.snakeDeath();
        }
    }

    // --------------------------- Drawing ---------------------------

    /**
     * Paints all game objects, including players, fruits, walls, scores, and difficulty.
     * @param g the <code>Graphics</code> object to protect
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Paints the player1 snake if it is alive
        if (player1.isAlive()) {
            player1.draw(g);
        }

        // Paints the player2 snake if it is alive and it is multiplayer
        if (gameMode == 2 && player2.isAlive()) {
            player2.draw(g);
        }

        // Paints the fruits
        for (Fruit fruit : fruits) {
            fruit.draw(g);
        }

        // Paints the walls
        for (Wall wall : walls) {
            wall.draw(g);
        }

        // Paints the scores
        drawScores(g);

        // Paints the difficulty
        drawDifficulty(g);

//        if (isGameOver()) {
//            drawGameOver(g);
//        }
    }

    /**
     * Determines whether the game is over.
     * @return
     */
    private boolean isGameOver() {
        // Checks if player1 is not alive
        if (!player1.isAlive()) {
            return true;
        }
        // Checks if it is multiplayer and player2 is not alive
        if (gameMode == 2 && !player2.isAlive()) {
            return true;
        }
        return false;
    }

    /**
     * Draws the score of display for one or two players.
     * @param g
     */
    private void drawScores(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 25));
        g.drawString(player1.getInitials() + ": " + player1.getScore(), 10, 20);
        if (gameMode == 2) {
            g.drawString(player2.getInitials() + ": " + player2.getScore(), SCREEN_WIDTH - 100, 20);
        }
    }

    /**
     * Draws the current difficulty level.
     * @param g
     */
    private void drawDifficulty(Graphics g) {
        g.setColor(Color.yellow);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        String text = "Difficulty: " + difficultyController.getCurrentDifficulty();
        g.drawString(text, SCREEN_WIDTH / 2 - 60, 20);
    }

//    /**
//     * Draws the game over screen
//     * @param g
//     */
//    private void drawGameOver(Graphics g) {
//        g.setColor(Color.red);
//        g.setFont(new Font("Ink Free", Font.BOLD, 75));
//        FontMetrics metrics2 = getFontMetrics(g.getFont());
//        g.drawString("Game Over", (SCREEN_WIDTH - metrics2.stringWidth("Game Over")) / 2, SCREEN_HEIGHT / 2);
//    }

    /**
     * Notifies the GameFrame that the game has ended.
     * Triggers transition to the Game Over screen.
     */
    private void notifyGameOver() {
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window instanceof GameFrame frame) {
            frame.showGameOverScreen(gameMode, player1.getInitials(), player2 != null ? player2.getInitials() : null);
        }
    }


    /**
     * Inner Class that handles keyboard input for both players.
     */
    public class MyKeyAdapter extends KeyAdapter {

        /**
         * Handles key presses for controlling player movement.
         * @param e the event to be processed
         */
        @Override
        public void keyPressed(KeyEvent e) {
            switch(e.getKeyCode()) {

                // Player 1 starts at the top left - therefore controls WASD keys
                case KeyEvent.VK_A:
                    if (p1Direction != 'R') {
                        p1Direction = 'L';
                        player1.setDirection(p1Direction);
                    }
                    break;
                case KeyEvent.VK_D:
                    if (p1Direction != 'L') {
                        p1Direction = 'R';
                        player1.setDirection(p1Direction);
                    }
                    break;
                case KeyEvent.VK_W:
                    if (p1Direction != 'D') {
                        p1Direction = 'U';
                        player1.setDirection(p1Direction);
                    }
                    break;
                case KeyEvent.VK_S:
                    if (p1Direction != 'U') {
                        p1Direction = 'D';
                        player1.setDirection(p1Direction);
                    }
                    break;

                // Player 2 starts at the bottom right - therefore controls Arrow keys
                case KeyEvent.VK_LEFT:
                    if(gameMode == 2 && p2Direction != 'R') {
                        p2Direction = 'L';
                        player2.setDirection(p2Direction);
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if(gameMode == 2 && p2Direction != 'L') {
                        p2Direction = 'R';
                        player2.setDirection(p2Direction);
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (gameMode == 2 && p2Direction != 'D') {
                        p2Direction = 'U';
                        player2.setDirection(p2Direction);
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (gameMode == 2 && p2Direction != 'U') {
                        p2Direction = 'D';
                        player2.setDirection(p2Direction);
                    }
                    break;
            }
        }
    }
}