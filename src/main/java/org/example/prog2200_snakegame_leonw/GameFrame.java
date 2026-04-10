/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: GameFrame.java
 * Resource: Bro Code. (2020, July 20). Java snake game 🐍. Www.youtube.com. https://www.youtube.com/watch?v=bI6e6qjJ8JQ
 * Description: Main application window for the Snake Game.
 * Manages all UI screens using CardLayout, including the menu, initials input screens,
 * leaderboard, gameplay, and game over screens.
 */

package org.example.prog2200_snakegame_leonw;

import javax.swing.*;
import java.awt.*;

/**
 * The GameFrame class extends JFrame abd serves as the primary container.
 * It uses a CardLayout to switch between different UI panels.
 * This includes the menu, initials screens, leaderboard, gameplay, and game over.
 */
public class GameFrame extends JFrame {
    // Declares the Layout Manager
    private CardLayout cardLayout;

    // Declares the main GUI container
    private JPanel mainPanel;

    /**
     * Default constructor for GameFrame.
     * Initializes the window, builds the menu screens, and prepares the UI.
     */
    GameFrame() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        buildMenuScreen();
        add(mainPanel);

        setTitle("Snake Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(600, 600);
        setResizable(false);
        pack();
        setVisible(true);
        setLocationRelativeTo(null);
    }

    // --------------------------- Menu Screen ---------------------------

    /**
     * Builds and displays the main menu screen.
     * Provides navigation to single-player, multiplayer, and leaderboard screens.
     */
    private void buildMenuScreen() {

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(80, 80, 80, 80));

        JLabel title = new JLabel("Snake Game", JLabel.CENTER);
        title.setFont(new Font("Ink Free", Font.BOLD, 50));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton onePlayerButton = new JButton("1 Player");
        JButton twoPlayerButton = new JButton("2 Player");
        JButton leaderboardButton = new JButton("Leaderboard");

        onePlayerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        twoPlayerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        leaderboardButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        menuPanel.add(title);
        menuPanel.add(Box.createRigidArea(new Dimension (0, 40)));
        menuPanel.add(onePlayerButton);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        menuPanel.add(twoPlayerButton);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        menuPanel.add(leaderboardButton);

        mainPanel.add(menuPanel, "Menu");

        onePlayerButton.addActionListener(e -> showSinglePlayerInitialsScreen());
        twoPlayerButton.addActionListener(e -> showMultiplayerInitialsScreen());
        leaderboardButton.addActionListener(e -> showLeaderboardScreen());
    }

    // --------------------------- Single Player ---------------------------

    /**
     * Launches a single-player game using default initials (deprecated).
     */
    private void launchSinglePlayer() {
        GamePanel gamePanel = new GamePanel(1, "P1", null);
        mainPanel.add(gamePanel, "Game");
        cardLayout.show(mainPanel, "Game");

        pack();
        setLocationRelativeTo(null);

        gamePanel.requestFocusInWindow();
    }

    // --------------------------- Single Player Initials Screen ---------------------------

    /**
     * Displays the initials input screen for single-player mode.
     */
    private void showSinglePlayerInitialsScreen() {
        JPanel initialsPanel = new JPanel();
        initialsPanel.setLayout(new BoxLayout(initialsPanel, BoxLayout.Y_AXIS));
        initialsPanel.setBorder(BorderFactory.createEmptyBorder(60, 100, 60, 100));

        JLabel prompt = new JLabel("Enter Initials for Player 1", JLabel.CENTER);
        prompt.setFont(new Font("Ink Free", Font.BOLD, 20));
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField p1Field = new JTextField();
        p1Field.setMaximumSize(new Dimension(200, 30));

        JButton startButton = new JButton("Start 1 Player");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        initialsPanel.add(prompt);
        initialsPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        initialsPanel.add(p1Field);
        initialsPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        initialsPanel.add(startButton);

        mainPanel.add(initialsPanel, "Initials1");
        cardLayout.show(mainPanel, "Initials1");

        startButton.addActionListener(e -> {
            String p1Initials = p1Field.getText().trim();
            if (p1Initials.isEmpty()) {
                p1Initials = "P1";
            }
            GamePanel gamePanel = new GamePanel(1, p1Initials, null);
            mainPanel.add(gamePanel, "Game");
            cardLayout.show(mainPanel, "Game");

            pack();
            setLocationRelativeTo(null);

            gamePanel.requestFocusInWindow();
        });
    }

    // --------------------------- Multiplayer Initials Screen ---------------------------

    /**
     * Displays the initials input screen for two-player mode.
     */
    private void showMultiplayerInitialsScreen() {
        JPanel initialsPanel = new JPanel();
        initialsPanel.setLayout(new BoxLayout(initialsPanel, BoxLayout.Y_AXIS));
        initialsPanel.setBorder(BorderFactory.createEmptyBorder(60, 100, 60, 100));

        JLabel prompt = new JLabel("Enter Initials for Player 1 and Player 2", JLabel.CENTER);
        prompt.setFont(new Font("Ink Free", Font.BOLD, 20));
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField p1Field = new JTextField();
        JTextField p2Field = new JTextField();
        p1Field.setMaximumSize(new Dimension(200, 30));
        p2Field.setMaximumSize(new Dimension(200, 30));

        JButton startButton = new JButton("Start 2 Player");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        initialsPanel.add(prompt);
        initialsPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        initialsPanel.add(p1Field);
        initialsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        initialsPanel.add(p2Field);
        initialsPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        initialsPanel.add(startButton);

        mainPanel.add(initialsPanel, "Initials2");
        cardLayout.show(mainPanel, "Initials2");

        startButton.addActionListener(e -> {
            String p1Initials = p1Field.getText().trim();
            String p2Initials = p2Field.getText().trim();

            if (p1Initials.isEmpty()) {
                p1Initials = "P1";
            }
            if (p2Initials.isEmpty()) {
                p2Initials = "P2";
            }

            GamePanel gamePanel = new GamePanel(2, p1Initials, p2Initials);
            mainPanel.add(gamePanel, "Game");
            cardLayout.show(mainPanel, "Game");

            pack();
            setLocationRelativeTo(null);

            gamePanel.requestFocusInWindow();
        });
    }

    // --------------------------- Leaderboard Screen ---------------------------

    /**
     * Shows the leaderboard screen showing the top 10 high scores.
     */
    private void showLeaderboardScreen() {
        JPanel leaderboardPanel = new JPanel();
        leaderboardPanel.setLayout(new BoxLayout(leaderboardPanel, BoxLayout.Y_AXIS));
        leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(60, 100, 60, 100));

        JLabel title = new JLabel("Leaderboard", JLabel.CENTER);
        title.setFont(new Font("Ink Free", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextArea leaderboardTextArea = new JTextArea();
        leaderboardTextArea.setEditable(false);
        leaderboardTextArea.setFont(new Font("", Font.PLAIN, 20));
        leaderboardTextArea.setText(LeaderboardManager.loadRecords());

        JScrollPane leaderboardScrollPane = new JScrollPane(leaderboardTextArea);
        leaderboardScrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backButton = new JButton("Back");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        leaderboardPanel.add(title);
        leaderboardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leaderboardPanel.add(leaderboardScrollPane);
        leaderboardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leaderboardPanel.add(backButton);

        mainPanel.add(leaderboardPanel, "Leaderboard");
        cardLayout.show(mainPanel, "Leaderboard");

        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));
    }


    // --------------------------- Game Over Screen ---------------------------

    /**
     * Displays the Game Over screen, allowing the player to restart or return to the menu.
     * @param gameMode
     * @param p1Initials
     * @param p2Initials
     */
    public void showGameOverScreen(int gameMode, String p1Initials, String p2Initials) {
        JPanel gameOverPanel = new JPanel();
        gameOverPanel.setLayout(new BoxLayout(gameOverPanel, BoxLayout.Y_AXIS));
        gameOverPanel.setBorder(BorderFactory.createEmptyBorder(60, 100, 60, 100));

        JLabel title = new JLabel("Game Over", JLabel.CENTER);
        title.setFont(new Font("Ink Free", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playAgainButton = new JButton("Play Again");
        JButton menuButton = new JButton("Return to Menu");

        playAgainButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        gameOverPanel.add(title);
        gameOverPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        gameOverPanel.add(playAgainButton);
        gameOverPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        gameOverPanel.add(menuButton);

        mainPanel.add(gameOverPanel, "GameOver");
        cardLayout.show(mainPanel, "GameOver");

        playAgainButton.addActionListener(e -> {
            GamePanel gamePanel = new GamePanel(gameMode, p1Initials, p2Initials);
            mainPanel.add(gamePanel, "Game");
            cardLayout.show(mainPanel, "Game");
            gamePanel.requestFocusInWindow();
        });

        menuButton.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));
    }
}