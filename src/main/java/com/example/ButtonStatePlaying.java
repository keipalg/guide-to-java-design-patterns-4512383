package com.example;

public class ButtonStatePlaying implements ButtonState {
    @Override
    public void pressButton(MediaPlayer mediaPlayer) {
        mediaPlayer.pause();
        mediaPlayer.setButtonState(new ButtonStatePaused());
    }
}
