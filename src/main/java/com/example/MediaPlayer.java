package com.example;

public class MediaPlayer {
    private ButtonState buttonState;

    public MediaPlayer() {
        this.buttonState = new ButtonStatePaused();
    }

    public void pressButton() {
        buttonState.pressButton(this);
    }

    public void play() {
        System.out.println("Playing");
        System.out.println("Displaying pause icon");
    }

    public void pause() {
        System.out.println("Paused");
        System.out.println("Displaying play icon");
    }

    public void setButtonState(ButtonState buttonState) {
        this.buttonState = buttonState;
    }

}
