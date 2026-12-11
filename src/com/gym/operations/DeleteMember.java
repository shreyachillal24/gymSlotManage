package com.gym.operations;
import java.util.Scanner;
import com.gym.dao.UserDao;
public class DeleteMember {
public void deleteMember(Scanner sc, UserDao dao) {

	        System.out.println("\n--- Delete Member ---");

	        System.out.print("Enter Member Email: ");
	        String email = sc.nextLine();

	        System.out.print("Are you sure you want to delete this member? (yes/no): ");
	        String confirm = sc.nextLine();

	        if (confirm.equalsIgnoreCase("yes")) {

	            boolean result = dao.deleteMember(email);

	            if (result) {
	                System.out.println("Member deleted successfully!");
	            } else {
	                System.out.println("Member not found or deletion failed!");
	            }

	        } else {
	            System.out.println("Deletion cancelled!");
	        }
	    }
	}

