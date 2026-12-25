
package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;

    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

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

        // Initialize the UI components.
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Receive the final score from GameActivity.
        finalScore = getIntent().getIntExtra("score", 0);

        tv_playerscore.setText("Score: " + finalScore);

        // Obtain the shared Leaderboard instance.
        leaderboardInstance = Leaderboard.getInstance();
    }

    // Handle the Submit button click.
    public void onclickSubmit(View view) {

        String playerName =
                et_playername.getText().toString().trim();

        // Validate the player's name.
        if (playerName.isEmpty()) {

            Toast.makeText(
                    this,
                    "Please enter your name",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int selectedAvatarId =
                rg_avatar.getCheckedRadioButtonId();

        // Validate the avatar selection.
        if (selectedAvatarId == -1) {

            Toast.makeText(
                    this,
                    "Please select an avatar",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int avatarResource;

        // Determine the selected avatar resource.
        if (selectedAvatarId == R.id.rb_grey) {
            avatarResource = R.drawable.img_grey_mole;

        } else if (selectedAvatarId == R.id.rb_blue) {
            avatarResource = R.drawable.img_blue_mole;

        } else if (selectedAvatarId == R.id.rb_orange) {
            avatarResource = R.drawable.img_orange_mole;

        } else if (selectedAvatarId == R.id.rb_green) {
            avatarResource = R.drawable.img_green_mole;

        } else if (selectedAvatarId == R.id.rb_purple) {
            avatarResource = R.drawable.img_purple_mole;

        } else {
            avatarResource = R.drawable.img_pink_mole;
        }

        // Convert the selected resource into a Drawable.
        Drawable playerAvatar =
                ContextCompat.getDrawable(this, avatarResource);

        // Create a new Player object.
        Player player = new Player(
                playerName,
                playerAvatar,
                finalScore
        );

        // Prevent repeated submissions.
        view.setEnabled(false);

        // Add the player to the leaderboard.
        leaderboardInstance.updateLeaderboard(player);

        // Navigate to LeaderboardActivity.
        Intent intent = new Intent(
                this, LeaderboardActivity.class);

        startActivity(intent);

        // Remove PlayerActivity from the back stack.
        finish();
    }
}
