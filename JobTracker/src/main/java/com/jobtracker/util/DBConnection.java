
package com.jobtracker.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        String url = System.getenv("JOBTRACKER_DB_URL");
        String username = System.getenv("JOBTRACKER_DB_USERNAME");
        String password = System.getenv("JOBTRACKER_DB_PASSWORD");

        try {

            if (url == null || username == null || password == null
                    || url.isBlank() || username.isBlank() || password.isBlank()) {

                throw new SQLException(
                    "Database environment variables are not configured!"
                );
            }

            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected!");

            return con;

        } catch (ClassNotFoundException e) {

            System.out.println("PostgreSQL JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return null;
    }
}
