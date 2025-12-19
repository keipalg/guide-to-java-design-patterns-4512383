package com.example;

public class App {

    public static void main(String[] args) {
        var context = "hello world";
        var expression = new EndsWithAPeriod();
        context = expression.interpret(context);
        System.out.println(context);
    }

}
