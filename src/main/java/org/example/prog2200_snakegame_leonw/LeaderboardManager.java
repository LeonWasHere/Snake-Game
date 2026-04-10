/**
 * Author: Leon Wasiliew
 * Student W#: W0496661
 * Class: PROG2200 - Advanced Topics in Programming
 * Start Date: 2025-12-12
 * Last Update: 2025-12-13
 * File Name: LeaderboardManager.java
 * Description: Class that handles loading, saving, sorting, formatting leaderboard records for the Snake Game.
 * Stores player initials and scores in a text file ("leaderboard.txt") and ensures it is just the top 10.
 */

package org.example.prog2200_snakegame_leonw;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * The LeaderboardManager class provides static utility methods for managing persistent record data.
 * It loads records from a file, updates them, trims the list to top 10, and then formats it for display.
 */
public class LeaderboardManager {

    // Initializes constants used throughout the LeaderboardManager class
    private static final String FILE_NAME = "leaderboard.txt";
    private static final int MAX_SCORES = 10;


    // --------------------------- Load Records ---------------------------

    /**
     * Loads all leaderboard records from the leaderboard file.
     * If the file dows not exist, an empty list is returned.
     * @return
     */
    private static List<PlayerRecord> loadLeaderboard() {
        // Initializes empty list of PlayerRecord
        List<PlayerRecord> records = new ArrayList<>();

        // Attempts to read all the PlayerRecord from the leaderboard file
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_NAME));

            for (String line : lines) {
                String[] sections = line.split(" -> ");
                if (sections.length == 2) {
                    String initials = sections[0];
                    int score = Integer.parseInt(sections[1]);
                    records.add(new PlayerRecord(initials, score));
                }
            }
        // Handles Input/Output exceptions (ignored since the file does not exist the first time around)
        } catch (IOException e) {
//            e.printStackTrace();
        }
        return records;
    }

    // --------------------------- Save Records ---------------------------

    /**
     * Writes the provided list of PlayerRecord objects to the leaderboard.
     * @param records
     */
    private static void updateLeaderboard(List<PlayerRecord> records) {
        // Initializes empty list of String representing the lines
        List<String> lines = new ArrayList<>();

        // Adds each player record associated String to a list separately
        for (PlayerRecord record : records) {
            lines.add(record.toString());
        }

        // Attempts to write all the necessary records to the leaderboard file
        try {
            Files.write(Paths.get(FILE_NAME), lines);
            // Handles Input/Output exceptions
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // --------------------------- Adds Player Record ---------------------------

    /**
     * Adds a new player record to the leaderboard and sorts all records in descending order.
     * It also trims the list to the top 10 records, and saves the result.
     * @param playerInitials
     * @param gameScore
     */
    public static void saveRecord(String playerInitials, int gameScore) {
        List<PlayerRecord> records = loadLeaderboard();

        // Adds a new record
        records.add(new PlayerRecord(playerInitials, gameScore));

        // Sorts list in descending order
        records.sort((a, b) -> Integer.compare(b.gameScore, a.gameScore));

        // Trims to top 10
        if (records.size() > MAX_SCORES) {
            records = records.subList(0, MAX_SCORES);
        }

        // Saves change to file
        updateLeaderboard(records);
    }

    // --------------------------- Insert Player Record ---------------------------

    /**
     * Loads and formats leaderboard records into a human-readable string.
     * If no records exist, a default message is returned.
     * @return
     */
    public static String loadRecords() {

        // Initializes a List to store the records in the leaderboard file
        List<PlayerRecord> records = loadLeaderboard();

        // Checks id the leaderboard is empty
        if (records.isEmpty()) {
            return "No high scores found.\n";
        }

        // Initializes a new List to store String values
        List<String> lines = new ArrayList<>();
        int rank = 1;

        // Adds formatted String to the List of String
        for (PlayerRecord record : records) {
            lines.add(String.format("%2d. %-5s %d", rank, record.playerInitials, record.gameScore));
            rank++;
        }

        // Adds one string after joining it by the delimiter
        return String.join("\n", lines) + "\n";
    }

    // --------------------------- Internal PlayerRecord class ---------------------------

    /**
     * Defines an internal class used to cache a single leaderboard record.
     * It is used internally for sorting and formatting.
     */
    private static class PlayerRecord {
        String playerInitials;
        int gameScore;

        /**
         * Parameterized constructor for PlayerRecord
         * @param playerInitials
         * @param gameScore
         */
        PlayerRecord(String playerInitials, int gameScore) {
            this.playerInitials = playerInitials;
            this.gameScore = gameScore;
        }

        /**
         * Converts the record into a formatted list for file storage.
         * @return
         */
        @Override
        public String toString() {
            return playerInitials + " -> " + gameScore;
        }
    }
}