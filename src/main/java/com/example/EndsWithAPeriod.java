package com.example;

public class EndsWithAPeriod implements Expression {

    private final StartsWithACapitalLetter startsWithACapitalLetter
            = new StartsWithACapitalLetter();

    @Override
    public String interpret(String context) {
        if (!context.endsWith(".")) {
            context = context + ".";
        }
        return startsWithACapitalLetter.interpret(context);
    }
}
