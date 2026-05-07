package com.hms.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "Mahibav@37"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}