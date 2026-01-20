
package com.revplay.util;
import java.sql.*;


public class DBConnection {

    public static Connection getConnection() {
         String url = "jdbc:mysql://localhost:3306/revplay_db";
         String username = "root";
         String password = "0609";

        Connection connection = null;

        try {

            // Step 2: Create Connection
            connection = DriverManager.getConnection(url,username,password);

        }
        catch (SQLException e) {
            System.out.println("Database connection failed");
        }

        return connection;
    }
}
