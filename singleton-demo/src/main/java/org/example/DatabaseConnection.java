package org.example;

public class DatabaseConnection {

        private static DatabaseConnection instance;

        // private constructor
        private DatabaseConnection() {
            System.out.println("Create DB connection");
        }

        public static DatabaseConnection getInstance() {
            if (instance == null) {
                instance = new DatabaseConnection();
            }
            return instance;
        }

        public void connect() {
            System.out.println("Connected to database");
        }
    }
