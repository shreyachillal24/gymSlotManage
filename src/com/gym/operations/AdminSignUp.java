package com.gym.operations;

import java.util.Scanner;

import com.gym.dao.UserDao;
import com.gym.model.User;

public class AdminSignUp {

    public void signUp(Scanner sc, UserDao dao) {

        User u = new User();

        System.out.println("\n--- Admin Signup ---");

        System.out.print("Enter Name: ");
        u.setName(sc.nextLine());

        System.out.print("Enter Email: ");
        u.setEmail(sc.nextLine());

        System.out.print("Enter Password: ");
        u.setPassword(sc.nextLine());

        // Assign ADMIN role automatically
        u.setRole("ADMIN");

        boolean result = dao.signup(u);

        if (result) {
            System.out.println("Admin registered successfully!");
        } else {
            System.out.println("Admin registration failed!");
        }
    }
}