package ui;
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    Dashboard() {

        setTitle("Employee Management System");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(240, 245, 255));

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(18, 39, 100));

        JLabel title = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        header.add(title);

        main.add(header, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel(new GridLayout(3, 2, 25, 25));
        center.setBackground(new Color(240, 245, 255));
        center.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JLabel welcome = new JLabel("Welcome, Admin!", JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 26));
        welcome.setForeground(new Color(18, 39, 100));

        JButton add = createButton("ADD EMPLOYEE");
        JButton view = createButton("VIEW EMPLOYEE");
        JButton update = createButton("UPDATE EMPLOYEE");
        JButton delete = createButton("DELETE EMPLOYEE");
        JButton search = createButton("SEARCH EMPLOYEE");
        JButton salary = createButton("SALARY MANAGEMENT");

        center.add(add);
        center.add(view);
        center.add(update);
        center.add(delete);
        center.add(search);
        center.add(salary);

        // BUTTON ACTIONS
        add.addActionListener(e -> new AddEmployee().setVisible(true));

        view.addActionListener(e -> new ViewEmployee().setVisible(true));

        update.addActionListener(e -> new UpdateEmployee().setVisible(true));

        delete.addActionListener(e -> new DeleteEmployee().setVisible(true));

        search.addActionListener(e -> new SearchEmployee());

        salary.addActionListener(e -> new SalaryManagement());

        // CONTENT
        JPanel content = new JPanel(new BorderLayout(10, 20));
        content.setBackground(new Color(240, 245, 255));

        content.setBorder(BorderFactory.createEmptyBorder(25, 30, 10, 30));
        content.add(welcome, BorderLayout.NORTH);
        content.add(center, BorderLayout.CENTER);

        main.add(content, BorderLayout.CENTER);

        JLabel footer = new JLabel("Developed by Mehak ♥", JLabel.CENTER);
        footer.setFont(new Font("Serif", Font.ITALIC, 20));
        footer.setForeground(new Color(18, 39, 100));

        main.add(footer, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(new Color(40, 80, 180));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dashboard());
    }
}
