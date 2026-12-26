package com.training.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String URL =
            System.getenv().getOrDefault("SMS_DB_URL",
                    "jdbc:sqlite:student_management.db");

    private DBConnection() {
        // Utility class: prevent object creation.
    }

    public static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);
        initializeDatabase(connection);
        return connection;
    }

    private static void initializeDatabase(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "email TEXT NOT NULL UNIQUE, " +
                    "course TEXT NOT NULL, " +
                    "fees REAL NOT NULL DEFAULT 0.00, " +
                    "created_at TEXT DEFAULT CURRENT_TIMESTAMP)");

            statement.executeUpdate(
                    "INSERT OR IGNORE INTO students(name, email, course, fees) VALUES " +
                    "(\"Aarav Sharma\", \"aarav.demo@example.com\", \"Java\", 12000.00), " +
                    "(\"Priya Verma\", \"priya.demo@example.com\", \"Python\", 10000.00), " +
                    "(\"Rahul Singh\", \"rahul.demo@example.com\", \"Full Stack\", 15000.00)");
        }
    }
}
