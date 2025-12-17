package com.example;

// Add final modifier to the class, which means this class can't be extended
// Currently, it's not thread-safe.
public final class PrintSpooler {

    // Java creates a public no-argument constructor by default if no constructors are defined.
    // Here we define a private empty constructor to prevent instantiation from outside.
    private PrintSpooler() {}

    // static because only want 1 instance.
    private static PrintSpooler INSTANCE;

    // static methods belong to the class, not to any specific instance.
    // because we are not able to create new instances from outside the class,
    public static PrintSpooler getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new PrintSpooler();
        }
        return INSTANCE;
    }

    void print() {
        System.out.println("Printing...");
    }

}
