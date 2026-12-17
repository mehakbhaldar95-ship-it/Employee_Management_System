package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class DeleteEmployee extends JFrame {

    JTextField employeeId;

    Color navy = new Color(18, 39, 100);
    Color blue = new Color(35, 75, 175);
    Color purple = new Color(105, 75, 225);

    DeleteEmployee() {

        setTitle("Employee Management System - Delete Employee");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(navy);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 15, 20, 15));

        JLabel admin = new JLabel("ADMIN");
        admin.setForeground(Color.WHITE);
        admin.setFont(new Font("Arial", Font.BOLD, 25));
        admin.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(admin);

        sidebar.add(Box.createVerticalStrut(45));

        String[] menu = {
            "Dashboard", "Add Employee",
            "View Employees", "Update Employee",
            "Delete Employee", "Search Employee",
            "Salary Management"
        };

        for (String item : menu) {

            JButton button = new JButton(item);
            button.setMaximumSize(new Dimension(200, 45));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setBackground(
                item.equals("Delete Employee") ? purple : navy
            );
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.BOLD, 13));
            button.setFocusPainted(false);
            button.setBorder(new EmptyBorder(10, 5, 10, 5));

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(12));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel developer = new JLabel(
            "<html><center>Developed by<br><b>Mehak ♥</b></center></html>"
        );
        developer.setForeground(Color.WHITE);
        developer.setFont(new Font("Serif", Font.ITALIC, 21));
        developer.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(developer);

        add(sidebar, BorderLayout.WEST);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(15, 20));
        main.setBackground(new Color(245, 246, 255));
        main.setBorder(new EmptyBorder(20, 20, 20, 20));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel title = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));

        JLabel subtitle = new JLabel("Delete Employee Details");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.ITALIC, 16));

        header.add(title, BorderLayout.WEST);
        header.add(subtitle, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // DELETE FORM
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(210, 215, 245), 2, true),
            new EmptyBorder(35, 35, 35, 35)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("DELETE EMPLOYEE");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(navy);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(heading, gbc);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 17));
        idLabel.setForeground(navy);

        employeeId = new JTextField();
        employeeId.setFont(new Font("Arial", Font.PLAIN, 17));
        employeeId.setPreferredSize(new Dimension(320, 45));

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        form.add(idLabel, gbc);

        gbc.gridx = 1;
        form.add(employeeId, gbc);

        JLabel warning = new JLabel(
            "Warning: Please verify Employee ID before deleting."
        );
        warning.setForeground(new Color(190, 45, 45));
        warning.setFont(new Font("Arial", Font.BOLD, 14));

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        form.add(warning, gbc);

        // BUTTONS
        JButton delete = new JButton("DELETE EMPLOYEE");
        JButton reset = new JButton("RESET");

        styleButton(delete, new Color(190, 45, 65));
        styleButton(reset, purple);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttons.setBackground(Color.WHITE);
        buttons.add(delete);
        buttons.add(reset);

        gbc.gridy = 3;
        form.add(buttons, gbc);

        delete.addActionListener(e -> {

            if (employeeId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please enter Employee ID!");

            } else {

                int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete Employee ID: "
                    + employeeId.getText() + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (choice == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(this,
                        "Delete request submitted successfully!\n"
                        + "Database connection is required for actual deletion.");
                }
            }
        });

        reset.addActionListener(e -> employeeId.setText(""));

        main.add(form, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Developed by Mehak ♥", JLabel.CENTER
        );
        footer.setFont(new Font("Serif", Font.ITALIC, 20));
        footer.setForeground(navy);

        main.add(footer, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        setVisible(true);
    }

    void styleButton(JButton button, Color color) {
        button.setPreferredSize(new Dimension(190, 45));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteEmployee());
    }
}
