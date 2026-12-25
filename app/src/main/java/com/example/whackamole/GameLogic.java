
package com.example.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private Random random;
    private ArrayList<Mole> moles;

    private TextView scoreTextView;
    private TextView timerTextView;

    private boolean isGameRunning;
    private Context context;

    // Constructor
    public GameLogic(Context context,
                     ArrayList<ImageView> moleViews,
                     TextView scoreText,
                     TextView timerText) {

        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;
        isGameRunning = false;

        random = new Random();
        moleHandler = new Handler(Looper.getMainLooper());
        moles = new ArrayList<>();

        // Create a Mole object for each ImageView.
        for (int i = 0; i < moleViews.size(); i++) {

            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);

            // Handle mole clicks.
            mole.getImageView().setOnClickListener(view -> {

                if (isGameRunning && mole.isVisible()) {
                    currentScore++;
                    hideMole();
                    updateScoreText();
                }
            });
        }
    }

    // Initialize and start the game.
    public void startGame() {

        if (isGameRunning) {
            return;
        }

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;
        isGameRunning = true;

        for (Mole mole : moles) {
            mole.setVisible(false);
        }

        updateScoreText();
        timerTextView.setText("Timer: " + timeRemaining);

        startTimer();
        startMoleLoop();
    }

    // Start the countdown timer.
    public void startTimer() {

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                timeRemaining =
                        (int) ((millisUntilFinished + 999) / 1000);

                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {

                if (!isGameRunning) {
                    return;
                }

                timeRemaining = 0;
                timerTextView.setText("Timer: 0");

                stopGame();

                // Transfer the final score.
                Intent intent = new Intent(
                        context, PlayerActivity.class);

                intent.putExtra("score", currentScore);
                context.startActivity(intent);

                // Remove GameActivity from the back stack.
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };

        gameTimer.start();
    }

    // Repeatedly display a random mole.
    private void startMoleLoop() {

        moleRunnable = new Runnable() {

            @Override
            public void run() {

                if (!isGameRunning) {
                    return;
                }

                hideMole();

                int randomIndex = random.nextInt(moles.size());

                showMole(randomIndex);

                moleHandler.postDelayed(
                        this, MOLE_DISPLAY_TIME);
            }
        };

        moleHandler.post(moleRunnable);
    }

    // Stop the mole display loop.
    private void stopMoleLoop() {

        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    // Display the selected mole.
    private void showMole(int index) {

        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    // Hide the currently displayed mole.
    private void hideMole() {

        if (currentMoleIndex != -1) {

            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    // Update the displayed score.
    private void updateScoreText() {

        scoreTextView.setText("Score: " + currentScore);
    }

    // Stop the game and cancel scheduled tasks.
    public void stopGame() {

        isGameRunning = false;

        stopMoleLoop();

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        hideMole();
    }
}
