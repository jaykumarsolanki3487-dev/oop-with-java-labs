
import javax.swing.*;
import java.awt.*;

public class LoginApplet extends JFrame {

    LoginApplet() {
        setTitle("Login Form");
        setSize(350, 180);
        setLayout(new FlowLayout());

        add(new JLabel("Name:"));
        add(new JTextField(20));

        add(new JLabel("Password:"));
        JPasswordField password = new JPasswordField(20);
        add(password);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginApplet();
    }
}
