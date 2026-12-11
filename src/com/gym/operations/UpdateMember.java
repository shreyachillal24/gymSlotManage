package com.gym.operations;
import java.util.Scanner;
import com.gym.dao.UserDao;
import com.gym.model.User;
public class UpdateMember {
	public void updateMember(Scanner sc, UserDao dao) {

	        System.out.println("\n--- Update Member ---");

	        System.out.print("Enter Member ID: ");
	        int id = Integer.parseInt(sc.nextLine());

	        User u = dao.searchById(id);

	        if (u == null) {
	            System.out.println("Member not found!");
	            return;
	        }

	        System.out.println("Current Details:");
	        System.out.println(u);

	        System.out.print("Enter New Name: ");
	        u.setName(sc.nextLine());

	        System.out.print("Enter New Email: ");
	        u.setEmail(sc.nextLine());

	        System.out.print("Enter New Password: ");
	        u.setPassword(sc.nextLine());

	        boolean result = dao.updateMember(u);

	        if (result) {
	            System.out.println("Member updated successfully!");
	        } else {
	            System.out.println("Member update failed!");
	        }
	    }
	}

