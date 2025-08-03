package form;

import db.Delete;
import db.Insert;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InsertForm extends JFrame {

    JLabel idLabel, firstNameLabel, lastNameLabel, addressLabel, contactLabel, emailLabel,statusL;
    JTextField idTextField, firstNameTextField, lastNameTextField, contactTextField, emailTextField;
    JTextArea addressTextField;

    InsertForm() {
        setTitle("INSERT FORM");
        setLayout(new FlowLayout());
        idLabel = new JLabel("Student ID : ");
        idTextField = new JTextField(30);
        firstNameLabel = new JLabel("Frist Name : ");
        firstNameTextField = new JTextField(30);
        lastNameLabel = new JLabel("Last Name : ");
        lastNameTextField = new JTextField(30);
        addressLabel = new JLabel("Address : ");
        addressTextField = new JTextArea(5, 30);
        contactLabel = new JLabel("Contact : ");
        contactTextField = new JTextField(30);
        emailLabel = new JLabel("Email : ");
        emailTextField = new JTextField(30);
        JButton submit = new JButton("Submit : ");
         statusL = new JLabel("Status : ");
        

        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(idTextField.getText());
                String name = firstNameTextField.getText();
                String lastName = lastNameTextField.getText();
                String address = addressTextField.getText();
                long contact = Long.parseLong(contactTextField.getText());
                String email = emailTextField.getText();
                Insert insert = new Insert();
                int status = insert.add(id, name, lastName, address, contact, email);
                if (status == 1) {
                    statusL.setText("Status: Success");
                    statusL.setForeground(Color.GREEN);
                } else {
                    statusL.setText("Status: Failure");
                    statusL.setForeground(Color.RED);
                }
            }
        });

        add(idLabel);
        add(idTextField);
        add(firstNameLabel);
        add(firstNameTextField);
        add(lastNameLabel);
        add(lastNameTextField);
        add(addressLabel);
        add(addressTextField);
        add(contactLabel);
        add(contactTextField);
        add(emailLabel);
        add(emailTextField);
        add(submit);
        add(statusL);

        setVisible(true);
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

    }

    public InsertForm(int id, String firstName, String lastName, String address, long contact, String email) {

        setTitle("Update FORM");
        setLayout(new FlowLayout());
        idLabel = new JLabel("Student ID : ");
        idTextField = new JTextField(30);
        firstNameLabel = new JLabel("Frist Name : ");
        firstNameTextField = new JTextField(30);
        lastNameLabel = new JLabel("Last Name : ");
        lastNameTextField = new JTextField(30);
        addressLabel = new JLabel("Address : ");
        addressTextField = new JTextArea(5, 30);
        contactLabel = new JLabel("Contact : ");
        contactTextField = new JTextField(30);
        emailLabel = new JLabel("Email : ");
        emailTextField = new JTextField(30);
        JButton update = new JButton("Update : ");
        JButton delete = new JButton("Delete : ");

        idTextField.setText(String.valueOf(id));
        firstNameTextField.setText(firstName);
        lastNameTextField.setText(lastName);
        addressTextField.setText(address);
        contactTextField.setText(String.valueOf(contact));
        emailTextField.setText(email);

        add(idLabel);
        add(idTextField);
        add(firstNameLabel);
        add(firstNameTextField);
        add(lastNameLabel);
        add(lastNameTextField);
        add(addressLabel);
        add(addressTextField);
        add(contactLabel);
        add(contactTextField);
        add(emailLabel);
        add(emailTextField);
        add(update);
        add(delete);

        setVisible(true);
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        update.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(idTextField.getText());
                String name = firstNameTextField.getText();
                String lastName = lastNameTextField.getText();
                String address = addressTextField.getText();
                long contact = Long.parseLong(contactTextField.getText());
                String email = emailTextField.getText();
                Insert insert = new Insert();
                int status = insert.update(id, name, lastName, address, contact, email);
                if (status == 1) {
                    JOptionPane.showMessageDialog(null, "Data Updated Successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Data Update UnSuccessfull");
                }
            }
        });
        delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(idTextField.getText());
                String name = firstNameTextField.getText();
                String lastName = lastNameTextField.getText();
                String address = addressTextField.getText();
                long contact = Long.parseLong(contactTextField.getText());
                String email = emailTextField.getText();
                Delete delete = new Delete();
                int status = delete.delete(id);
                if (status == 1) {
                    JOptionPane.showMessageDialog(null, "Data Deleted Successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Data Delete UnSuccessfull");
                }
            }
        });
    }
}
