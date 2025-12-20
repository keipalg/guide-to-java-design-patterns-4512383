package com.example;

public interface Authenticator {
    void login();

    Authenticator passwordAuthenticator = () -> System.out.println("Logging in with username and password");
    Authenticator singleSignOnAuthenticator = () -> System.out.println("Logging in with Single Sign-On");
}
