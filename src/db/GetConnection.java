package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {


    public static Connection connectToDatabase() {
         Connection con;
        try {
            String url = "jdbc:mysql://localhost:3306/collegeinfo";
            String user = "root";
            String password = "root";
            con = DriverManager.getConnection(url, user, password);

            return con;
        } catch (SQLException e) {
            e.printStackTrace();

            return null;
        }

    }
}
