package com.gym.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
	    public static Connection getConnect() {

	        String url = "jdbc:mysql://localhost:3306/gym_slot_management";
	        String user = "root";
	        String password = System.getenv("DB_PASSWORD");

	        Connection con = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            con = DriverManager.getConnection(url, user, password);

	            //System.out.println("Connection established");

	        } catch (ClassNotFoundException | SQLException e) {

	            e.printStackTrace();
	        }

	        return con;
	    }
	}

