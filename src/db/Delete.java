package db;

import java.sql.Connection;
import java.sql.Statement;

public class Delete {

    public int delete(int ID) {
        int status = 0;
        String query ="Delete from students where ID = " + ID;
        try {
            Connection connection = GetConnection.connectToDatabase();
            Statement  statement = connection.createStatement();
            status = statement.executeUpdate(query);

        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return status;
    }
}

