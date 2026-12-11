package com.gym.database;

import java.sql.Connection;

public class ConnectionTest {

    public static void main(String[] args) {

        Connection con = Connect.getConnect();

        if (con != null) {
            System.out.println("JDBC Connection Successful!");
        } else {
            System.out.println("JDBC Connection Failed!");
        }
    }
}