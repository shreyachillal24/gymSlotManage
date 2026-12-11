package com.gym.operations;

import java.util.Scanner;

import com.gym.dao.UserDao;
import com.gym.model.User;

public class MemberSignUp {

    public void signUp(Scanner sc, UserDao dao) {

        User u = new User();

        System.out.println("\n--- Member Signup ---");

        System.out.print("Enter Name: ");
        u.setName(sc.nextLine());

        System.out.print("Enter Email: ");
        u.setEmail(sc.nextLine());

        System.out.print("Enter Password: ");
        u.setPassword(sc.nextLine());

        // Assign MEMBER role automatically
        u.setRole("MEMBER");

        boolean result = dao.signup(u);

        if (result) {
            System.out.println("Member registered successfully!");
        } else {
            System.out.println("Member registration failed!");
        }
    }
}