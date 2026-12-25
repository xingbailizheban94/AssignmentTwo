
package com.example.whackamole;

import java.util.ArrayList;

public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    // Private constructor prevents external instantiation.
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    // Return the single leaderboard instance.
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    // Add a player and update the leaderboard.
    public void updateLeaderboard(Player newPlayer) {

        leaderboard.add(newPlayer);

        // Sort players by score in descending order.
        leaderboard.sort((player1, player2) ->
                Integer.compare(
                        player2.getPlayerScore(),
                        player1.getPlayerScore()
                ));

        // Keep only the five highest scores.
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    // Return the leaderboard records.
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
