package db;

public class Update {
    String url = "jdbc:mysql://localhost:3306/ Collgeinfo";
    String user = "root";
    String password = "root";

    public int updat(int ID,String firstName,String lastName,String address,long contact,String email) {
        int update = 0;
        String query ="UPDATE users SET students";
        return update;
    }
}
