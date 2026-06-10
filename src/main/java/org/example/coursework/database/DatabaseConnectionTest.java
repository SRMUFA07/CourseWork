package org.example.coursework.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class DatabaseConnectionTest {
    public static void main(String[] args) {
        try {
            Connection connection = DatabaseConnection.getInstance().getConnection();
            DatabaseMetaData metaData = connection.getMetaData();

            System.out.println("Database connection is successful.");
            System.out.println("Product: " + metaData.getDatabaseProductName());
            System.out.println("Version: " + metaData.getDatabaseProductVersion());
            System.out.println("URL: " + metaData.getURL());
            System.out.println("User: " + metaData.getUserName());
        } catch (SQLException exception) {
            System.err.println("Database connection failed.");
            System.err.println(exception.getMessage());
        }
    }
}
