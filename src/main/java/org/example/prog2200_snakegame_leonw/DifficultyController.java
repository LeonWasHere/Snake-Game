/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-11-29
 * Last Update: 2025-12-13
 * File Name: DifficultyController.java
 * Description: Class that manages dynamic difficulty scaling for the Snake Game.
 * The controller adjusts fruit and wall counts based on the highest score.
 */

package org.example.prog2200_snakegame_leonw;

/**
 * The DifficultyController class adjusts gameplay difficulty based on player score.
 * This game class is used by GamePanel during each game tick.
 */
public class DifficultyController {

    // Tracks the current difficulty level
    private int currentDifficulty = 1;

    /**
     * Retrieves the current difficulty level.
     * @return
     */
    public int getCurrentDifficulty() {
        return currentDifficulty;
    }

    /**
     * Updates the difficulty based on the highest score between player 1 and player 2.
     * Difficulty increases at set thresholds.
     * @param player1
     * @param player2
     */
    public void updateDifficulty(Player player1, Player player2) {
        int maxScore;

        // Finds the max score between player 1 and player 2
        if (player2 != null && player2.getScore() > player1.getScore()) {
            maxScore = player2.getScore();
        } else {
            maxScore = player1.getScore();
        }

        if (maxScore >= 35) {
            currentDifficulty = 4;
        } else if (maxScore >= 25) {
            currentDifficulty = 3;
        } else if (maxScore >= 10) {
            currentDifficulty = 2;
        }
    }

    /**
     * Applied difficulty-related riles by spawning fruits and walls according to difficulty profile.
     * @param panel
     * @param drawableSpawner
     */
    public void applyRules(GamePanel panel, DrawableSpawner drawableSpawner) {
        switch (currentDifficulty) {
            case 1:
                applyDifficulty1(panel, drawableSpawner);
                break;
            case 2:
                applyDifficulty2(panel, drawableSpawner);
                break;
            case 3:
                applyDifficulty3(panel, drawableSpawner);
                break;
            case 4:
                applyDifficulty4(panel, drawableSpawner);
                break;
        }
    }

    /**
     * Applie difficulty profile 1.
     * @param panel
     * @param drawableSpawner
     */
    private void applyDifficulty1(GamePanel panel, DrawableSpawner drawableSpawner) {
        maintainFruitCount(panel, drawableSpawner, 1, 1, 1);
        maintainWallCount(panel, drawableSpawner, 2);
    }

    /**
     * Applies difficulty profile 2.
     * @param panel
     * @param drawableSpawner
     */
    private void applyDifficulty2(GamePanel panel, DrawableSpawner drawableSpawner) {
        maintainFruitCount(panel, drawableSpawner, 1, 2, 1);
        maintainWallCount(panel, drawableSpawner, 2);
    }

    /**
     * Applies difficulty profile 3.
     * @param panel
     * @param drawableSpawner
     */
    private void applyDifficulty3(GamePanel panel, DrawableSpawner drawableSpawner) {
        maintainFruitCount(panel, drawableSpawner, 1, 3, 1);
        maintainWallCount(panel, drawableSpawner, 2);
    }

    /**
     * Applies difficulty profile 4.
     * @param panel
     * @param drawableSpawner
     */
    private void applyDifficulty4(GamePanel panel, DrawableSpawner drawableSpawner) {
        maintainFruitCount(panel, drawableSpawner, 1, 3, 1);
        maintainWallCount(panel, drawableSpawner, 3);
    }

    /**
     * Ensures the correct number of each fruit type is present on the board.
     * Missing fruits are spawned until the required count is met.
     * @param panel
     * @param drawableSpawner
     * @param yummyCount
     * @param poisonCount
     * @param epicCount
     */
    private void maintainFruitCount(GamePanel panel, DrawableSpawner drawableSpawner, int yummyCount, int poisonCount, int epicCount) {
        int yummy = 0;
        int poison = 0;
        int epic = 0;

        // Counts the variant of fruits in the fruits list
        for (Fruit fruit : panel.fruits) {
            if (fruit instanceof YummyApple) {
                yummy++;
            } else if (fruit instanceof PoisonApple) {
                poison++;
            } else if (fruit instanceof EpicBanana) {
                epic++;
            }
        }

        // Adds YummyApple if the counters do not match
        while (yummy < yummyCount) {
            panel.fruits.add(drawableSpawner.spawnYummyApple());
            yummy++;
        }

        // Adds PoisonApple if the counters do not match
        while (poison < poisonCount) {
            panel.fruits.add(drawableSpawner.spawnPoisonApple());
            poison++;
        }

        // Adds EpicBanana if the counters do not match
        while (epic < epicCount) {
            panel.fruits.add(drawableSpawner.spawnEpicBanana());
            epic++;
        }
    }

    /**
     * Ensures the corrct number of walls are present on the board.
     * Missing walls are spawned until the required count is met.
     * @param panel
     * @param drawableSpawner
     * @param wallCount
     */
    private void maintainWallCount(GamePanel panel, DrawableSpawner drawableSpawner, int wallCount) {
        int currentWallCount = panel.walls.size();

        // Adds Wall if the counters do not match
        while (currentWallCount < wallCount) {
            panel.walls.add(drawableSpawner.spawnWall());
            currentWallCount++;
        }
    }

    /**
     * Occasionally spawns an EpicBanana with a 1% chance if there are less than 2 on the board.
     * @param panel
     * @param drawableSpawner
     */
    private void spawnEpicBananaOccasionally(GamePanel panel, DrawableSpawner drawableSpawner) {

        // Filters EpicBanana from the list of fruits
        // https://codingtechroom.com/question/java-8-stream-api-filtering-and-casting
        long currentBananaCount = panel.fruits.stream().filter(fruit -> fruit instanceof EpicBanana).count();

        // Gives the EpicBanana a 1% chance of spawning per tick if the banana count is less than 2
        if (currentBananaCount > 2) {
            if (Math.random() < 0.01) {
                panel.fruits.add(drawableSpawner.spawnEpicBanana());
            }
        }
    }
}