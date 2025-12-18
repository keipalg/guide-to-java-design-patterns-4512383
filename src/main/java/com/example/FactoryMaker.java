package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class FactoryMaker {
    private static final Map<String, Supplier<UserInterfaceFactory>> userInterfaceType = new HashMap<>();

    static {
        userInterfaceType.put("RED", RedUserInterfaceFactory::new);
        userInterfaceType.put("BLUE", BlueUserInterfaceFactory::new);
    }

    public static UserInterfaceFactory createFactory(String type) {
        if (userInterfaceType.get(type) != null) {
            return userInterfaceType.get(type).get();
        }
        throw new IllegalArgumentException("User Interface type not supported");
    }
}
