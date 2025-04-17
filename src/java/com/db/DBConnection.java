package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db"; // ya aapka database name
    private static final String USER = "root"; // MySQL username
    private static final String PASSWORD = "Umesh@26"; // <-- yahan apna password likho

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
