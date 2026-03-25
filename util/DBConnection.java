package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mood_system?useSSL=false&serverTimezone=UTC",
                "root",
                "Nikhitha@123"
            );

        } catch (Exception e) {
            e.printStackTrace(); // VERY IMPORTANT (shows real error)
        }

        return connection;
    }
}