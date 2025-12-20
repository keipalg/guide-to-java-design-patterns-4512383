package com.example;

public class ButtonStatePaused implements ButtonState {
    @Override
    public void pressButton(MediaPlayer mediaPlayer) {
        mediaPlayer.play();
        mediaPlayer.setButtonState(new ButtonStatePlaying());
    }
}
