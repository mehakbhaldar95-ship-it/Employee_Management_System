package ui;
import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JTextField username;
    JPasswordField password;

    Login() {
        setTitle("Employee Management System");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 255));

        JLabel title = new JLabel("ADMIN LOGIN");
        title.setBounds(130, 30, 200, 35);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(60, 110, 100, 25);
        panel.add(userLabel);

        username = new JTextField();
        username.setBounds(160, 110, 200, 30);
        panel.add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(60, 165, 100, 25);
        panel.add(passLabel);

        password = new JPasswordField();
        password.setBounds(160, 165, 200, 30);
        panel.add(password);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(160, 225, 120, 35);
        loginButton.setBackground(new Color(40, 90, 180));
        loginButton.setForeground(Color.WHITE);
        panel.add(loginButton);

        loginButton.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(this,
                    "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!");
            }
        });

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
