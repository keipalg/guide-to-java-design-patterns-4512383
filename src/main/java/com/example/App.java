package com.example;

public class App {

    public static void main(String[] args) {

        var message = "Hello World";
        var request = new LoggerRequest(message, LoggerRequest.LoggerType.CONSOLE);
        Logger logger = buildChain();
        logger.log(request);

    }

    private static Logger buildChain() {
        var fileLogger = new FileLogger(null);
        return new ConsoleLogger(fileLogger);
    }

}
