package com.gym.operations;

import java.util.Scanner;

import com.gym.dao.UserDao;
import com.gym.model.User;
public class SearchMember {
       public void searchMember(Scanner sc, UserDao dao) {

	        System.out.println("\n--- Search Member ---");
	        System.out.println("1. Search by ID");
	        System.out.println("2. Search by Email");
	        System.out.print("Enter choice: ");

	        int choice = Integer.parseInt(sc.nextLine());

	        User u = null;

	        switch (choice) {

	            case 1:
	                System.out.print("Enter Member ID: ");
	                int id = Integer.parseInt(sc.nextLine());

	                u = dao.searchById(id);
	                break;

	            case 2:
	                System.out.print("Enter Member Email: ");
	                String email = sc.nextLine();

	                u = dao.searchByEmail(email);
	                break;

	            default:
	                System.out.println("Invalid choice!");
	                return;
	        }

	        if (u != null) {
	            System.out.println("\nMember Found:");
	            System.out.println(u);
	        } else {
	            System.out.println("Member not found!");
	        }
	    }
	}

