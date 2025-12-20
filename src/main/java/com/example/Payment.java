package com.example;

public interface Payment {
    void pay();

    Payment card = () -> {
        System.out.println("Payment made with card");
    };

    Payment bankTransfer = () -> {
        System.out.println("Payment made by bank transfer");
    };
}
