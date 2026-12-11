package com.gym.operations;

import java.util.Scanner;

import com.gym.dao.UserDao;
import com.gym.model.User;

public class AdminLogin {

    public User login(Scanner sc, UserDao dao) {

        System.out.println("\n--- Admin Login ---");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        User u = dao.login(email, password, "ADMIN");

        if (u != null) {
            System.out.println("Admin login successful!");
            System.out.println("Welcome, " + u.getName());
        } else {
            System.out.println("Invalid email or password!");
        }

        return u;
    }
}