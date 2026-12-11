package com.gym.database;

public class EnvTest {

    public static void main(String[] args) {

        String password = System.getenv("DB_PASSWORD");

        if (password == null) {
            System.out.println("Environment variable not found!");
        } else if (password.isEmpty()) {
            System.out.println("Environment variable is empty!");
        } else {
            System.out.println("Environment variable is loaded.");
            System.out.println("Password length: " + password.length());
        }
    }
}