
package com.banking.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/banking_db";

    private static final String USER = "root";

    private static final String PASSWORD = "*******";

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        System.out.println("MySQL Driver Loaded Successfully!");

        Connection con =
            DriverManager.getConnection(URL, USER, PASSWORD);

        return con;
    }
}
