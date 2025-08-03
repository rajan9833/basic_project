package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Insert {
    String url = "jdbc:mysql://localhost:3306/collegeinfo";
    String user = "root";
    String password = "root";

    public int add(int id, String firstName, String lastName, String address, long contact, String email) {
        int status = 0;

        String query = "INSERT INTO Students(ID, FirstName, LastName, Address, Contact, Email) VALUES(" +id +", '" + firstName + "', '" + lastName + "','" + address + "','" + contact + "','" + email + "')";
        try {
             Class.forName("com.mysql.cj.jdbc.Driver");
             Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            status = statement.executeUpdate(query);
        } catch (Exception e) {
            System.out.println("Data not inserted : " + e.getMessage());
        }
        return status;
    }
    public int update(int id, String firstName, String lastName, String address, long contact, String email) {
        int status = 0;

        String query = "update Students SET FirstName = '"+ firstName + "', LastName =  '" + lastName + "', Address = '" + address + "', Contact = '" + contact + "', Email = '" + email + "' WHERE ID = " + id;
        try {
             Class.forName("com.mysql.cj.jdbc.Driver");
             Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            status = statement.executeUpdate(query);
        } catch (Exception e) {
            System.out.println("Data not inserted : " + e.getMessage());
        }
        return status;
    }
}
