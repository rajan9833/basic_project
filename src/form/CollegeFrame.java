package form;

import com.mysql.cj.x.protobuf.MysqlxCrud;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CollegeFrame extends JFrame {
    CollegeFrame() {
        setTitle("College Form");
        setLayout(new FlowLayout());
        JButton button = new JButton("Insert");
        JButton update = new JButton("Update");


        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                InsertForm form = new InsertForm();           //object h Insert ka
            }
        });

        update.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UpdateForm form = new UpdateForm();           //object h Update ka
            }
        });



        add(button);
        add(update);
        setVisible(true);

        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
