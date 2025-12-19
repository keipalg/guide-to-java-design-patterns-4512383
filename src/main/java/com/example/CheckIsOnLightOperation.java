package com.example;

public class CheckIsOnLightOperation implements LightOperation {

    private final Light light;

    public CheckIsOnLightOperation(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.isOn();
    }
}
