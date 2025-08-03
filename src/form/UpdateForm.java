package form;

import db.GetConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateForm extends JFrame {
//

    private JTable table;
    private JButton editButton;
    private DefaultTableModel model;

    public UpdateForm() {
        setTitle("Update Student Form");

        model = new DefaultTableModel();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        model.addColumn("STUDENT ID");
        model.addColumn("FIRST NAME");
        model.addColumn("LAST NAME");
        model.addColumn("ADDRESS");
        model.addColumn("CONTACT");
        model.addColumn("EMAIL");

        fetchAllData();


        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Get the clicked row and column
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());

                // Check if the clicked cell is within the bounds of the table
                if (row >= 0 && col >= 0) {
                    // Perform the action based on the clicked cell
                    int cellValue = Integer.parseInt(table.getValueAt(row, col).toString());
                    if(col == 0)
                        fetchAndUpdate(cellValue);
                    //JOptionPane.showMessageDialog(table, "Cell clicked! Value: " + cellValue);

                }
            }
        });




        setVisible(true);
        setSize(900, 400);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    }

    private void fetchAllData() {
        try {
            String query = "SELECT * FROM students";
            Connection connection = GetConnection.connectToDatabase();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("firstname"),
                    rs.getString("lastname"),
                    rs.getString("address"),
                    rs.getString("contact"),
                    rs.getString("email")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void fetchAndUpdate(int id) {
        int studentId  = 0;
        String firstName= "";
        String lastName="";
        String address="";
        long contact=0;
        String email="";
        try {
            String query = "SELECT * FROM students where id = "+id;
            Connection connection = GetConnection.connectToDatabase();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {

              studentId =  rs.getInt("id");
              firstName =   rs.getString("firstname");
              lastName =   rs.getString("lastname");
              address =   rs.getString("address");
              contact =   Long.parseLong(rs.getString("contact"));
              email =  rs.getString("email");
            }
            InsertForm insertForm = new InsertForm(studentId, firstName, lastName, address, contact, email);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
