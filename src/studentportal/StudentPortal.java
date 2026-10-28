
        package studentportal;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentPortal extends JFrame {

    JTextField name, roll, course;
    JButton register;

    StudentPortal() {
        setTitle("Student Registration Portal");
        setSize(350, 280);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Student Name:"));
        name = new JTextField();
        add(name);

        add(new JLabel("Roll Number:"));
        roll = new JTextField();
        add(roll);

        add(new JLabel("Course:"));
        course = new JTextField();
        add(course);

        register = new JButton("Register");
        add(register);

        register.addActionListener(e -> saveStudent());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void saveStudent() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "YOUR_MYSQL_PASSWORD"
            );

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students(name, roll, course) VALUES (?, ?, ?)"
            );

            ps.setString(1, name.getText());
            ps.setString(2, roll.getText());
            ps.setString(3, course.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Student Registered Successfully!");

            ps.close();
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentPortal();
    }
}