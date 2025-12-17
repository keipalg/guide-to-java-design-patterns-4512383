package com.example;

// Change final class to enum to implement singleton pattern
// Enums in Java are guaranteed to be thread-safe.
public enum PrintSpooler {

    // Remove private static PrintSpooler and just leave INSTANCE
    INSTANCE;

    private PrintSpooler() {}

    public static PrintSpooler getInstance() {
        // Remove the whole if statement
        return INSTANCE;
    }


    void print() {
        System.out.println("Printing...");
    }

}
