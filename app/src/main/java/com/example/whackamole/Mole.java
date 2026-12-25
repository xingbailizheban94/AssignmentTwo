
package com.example.whackamole;

import android.widget.ImageView;

public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    // Constructor
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    // Return the mole's index.
    public int getIndex() {
        return index;
    }

    // Return the associated ImageView.
    public ImageView getImageView() {
        return imageView;
    }

    // Return the current visibility state.
    public boolean isVisible() {
        return isVisible;
    }

    // Update the mole's visibility and image.
    public void setVisible(boolean visible) {
        this.isVisible = visible;

        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }
}
