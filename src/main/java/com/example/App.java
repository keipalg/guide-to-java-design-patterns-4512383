package com.example;

public class App {

    public static void main(String[] args) {
        var light = new Light();
//        light.isOn();
//        light.turnOnLight();
//        light.isOn();
//        light.turnOffLight();
//        light.isOn();

        LightOperationExecutor executor = new LightOperationExecutor();
        executor.doAction(new CheckIsOnLightOperation(light));
        executor.doAction(new TurnOnLightOperation(light));
        executor.doAction(new CheckIsOnLightOperation(light));
        executor.doAction(new TurnOffLightOperation(light));
        executor.doAction(new CheckIsOnLightOperation(light));
    }

}
