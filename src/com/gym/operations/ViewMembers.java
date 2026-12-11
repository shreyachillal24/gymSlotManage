package com.gym.operations;
import java.util.List;
import com.gym.dao.UserDao;
import com.gym.model.User;

public class ViewMembers {

	    public void viewMembers(UserDao dao) {

	        System.out.println("\n--- All Members ---");

	        List<User> list = dao.viewAllMembers();

	        if (list.isEmpty()) {
	            System.out.println("No members found!");
	        } else {
	            for (User u : list) {
	                System.out.println(u);
	                System.out.println("----------------------");
	            }
	        }
	    }
	}

