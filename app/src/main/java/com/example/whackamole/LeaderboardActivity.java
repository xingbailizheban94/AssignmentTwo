
package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leaderboard);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // Initialize the avatar ImageViews.
        ImageView[] avatarViews = {
                findViewById(R.id.iv_leaderboard_avatar1),
                findViewById(R.id.iv_leaderboard_avatar2),
                findViewById(R.id.iv_leaderboard_avatar3),
                findViewById(R.id.iv_leaderboard_avatar4),
                findViewById(R.id.iv_leaderboard_avatar5)
        };

        // Initialize the player name TextViews.
        TextView[] nameViews = {
                findViewById(R.id.tv_leaderboard_name1),
                findViewById(R.id.tv_leaderboard_name2),
                findViewById(R.id.tv_leaderboard_name3),
                findViewById(R.id.tv_leaderboard_name4),
                findViewById(R.id.tv_leaderboard_name5)
        };

        // Initialize the player score TextViews.
        TextView[] scoreViews = {
                findViewById(R.id.tv_leaderboard_score1),
                findViewById(R.id.tv_leaderboard_score2),
                findViewById(R.id.tv_leaderboard_score3),
                findViewById(R.id.tv_leaderboard_score4),
                findViewById(R.id.tv_leaderboard_score5)
        };

        // Obtain the shared Leaderboard instance.
        Leaderboard leaderboardInstance =
                Leaderboard.getInstance();

        // Retrieve the ranked players.
        ArrayList<Player> players =
                leaderboardInstance.getLeaderboard();

        // Display up to five players.
        for (int i = 0; i < avatarViews.length; i++) {

            if (i < players.size()) {

                Player player = players.get(i);

                avatarViews[i].setImageDrawable(
                        player.getPlayerAvatar());

                nameViews[i].setText(
                        player.getPlayerName());

                scoreViews[i].setText(
                        String.valueOf(player.getPlayerScore()));

            } else {

                // Clear unused leaderboard positions.
                avatarViews[i].setImageDrawable(null);
                nameViews[i].setText("-");
                scoreViews[i].setText("-");
            }
        }
    }
}
