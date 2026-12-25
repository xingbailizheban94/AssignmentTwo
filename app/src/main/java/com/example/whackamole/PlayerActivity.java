
package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        // Initialize player information components.
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Receive the final score from the game.
        finalScore = getIntent().getIntExtra("score", 0);

        // Display the final score.
        tv_playerscore.setText("Score: " + finalScore);
    }

    public void onclickSubmit(View view) {

        // Retrieve the player's name.
        String playerName = et_playername.getText().toString().trim();

        // Validate the player's name.
        if (playerName.isEmpty()) {
            et_playername.setError("Please enter your name");
            return;
        }

        // Retrieve the selected avatar colour.
        int selectedAvatar = rg_avatar.getCheckedRadioButtonId();

        // Validate the avatar selection.
        if (selectedAvatar == -1) {
            Toast.makeText(this,
                    "Please select an avatar colour",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Determine the selected avatar image.
        int avatarResource;

        if (selectedAvatar == R.id.rb_grey) {
            avatarResource = R.drawable.img_grey_mole;
        } else if (selectedAvatar == R.id.rb_blue) {
            avatarResource = R.drawable.img_blue_mole;
        } else if (selectedAvatar == R.id.rb_orange) {
            avatarResource = R.drawable.img_orange_mole;
        } else if (selectedAvatar == R.id.rb_green) {
            avatarResource = R.drawable.img_green_mole;
        } else if (selectedAvatar == R.id.rb_purple) {
            avatarResource = R.drawable.img_purple_mole;
        } else {
            avatarResource = R.drawable.img_pink_mole;
        }

        // Player creation and leaderboard submission
        // will be implemented in a later stage.
    }
}
