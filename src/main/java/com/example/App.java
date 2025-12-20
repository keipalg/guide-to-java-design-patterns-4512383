package com.example;

public class App {

    public static void main(String[] args) {

        var checkoutPage = new CheckoutPage();

        checkoutPage.pay(Payment.card);
        checkoutPage.pay(Payment.bankTransfer);

    }

}
