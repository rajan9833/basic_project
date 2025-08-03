package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Read {


    public int add(int id) {
        int status = 0;

        String query = "select * from students where id = " + id;
        try {

             Connection connection = GetConnection.connectToDatabase();
                Statement statement = connection.createStatement();
            status = statement.executeUpdate(query);
        } catch (Exception e) {
            System.out.println("Data not inserted : " + e.getMessage());
        }
        return status;
    }
}
