package ui;


import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SalaryManagement extends JFrame {

    JTextField empId, empName, basicSalary, bonus, deduction;
    JLabel netSalary;

    Color navy = new Color(18, 39, 100);
    Color blue = new Color(40, 80, 180);
    Color purple = new Color(105, 75, 225);

    SalaryManagement() {

        setTitle("Employee Management System - Salary Management");
        setSize(1050, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(navy);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 15, 20, 15));

        JLabel admin = new JLabel("ADMIN");
        admin.setForeground(Color.WHITE);
        admin.setFont(new Font("Arial", Font.BOLD, 25));
        admin.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(admin);
        sidebar.add(Box.createVerticalStrut(40));

        String[] menus = {
            "Dashboard", "Add Employee", "View Employees",
            "Update Employee", "Delete Employee",
            "Search Employee", "Salary Management"
        };

        for (String item : menus) {

            JButton btn = new JButton(item);
            btn.setMaximumSize(new Dimension(195, 45));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setForeground(Color.WHITE);
            btn.setBackground(item.equals("Salary Management")
                    ? purple : navy);
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setFocusPainted(false);

            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(12));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel developer = new JLabel("Developed by Mehak ♥");
        developer.setForeground(Color.WHITE);
        developer.setFont(new Font("Serif", Font.ITALIC, 18));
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
        header.setBorder(new EmptyBorder(22, 20, 22, 20));

        JLabel title = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel subtitle = new JLabel("Salary Management");
        subtitle.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(subtitle, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // FORM
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(210, 215, 245), 2, true),
            new EmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("EMPLOYEE SALARY DETAILS");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(navy);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(heading, gbc);

        gbc.gridwidth = 1;

        empId = new JTextField();
        empName = new JTextField();
        basicSalary = new JTextField();
        bonus = new JTextField();
        deduction = new JTextField();

        addField(form, gbc, "Employee ID:", empId, 1);
        addField(form, gbc, "Employee Name:", empName, 2);
        addField(form, gbc, "Basic Salary:", basicSalary, 3);
        addField(form, gbc, "Bonus:", bonus, 4);
        addField(form, gbc, "Deduction:", deduction, 5);

        JLabel resultLabel = new JLabel("Net Salary:");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 17));
        resultLabel.setForeground(navy);

        netSalary = new JLabel("₹ 0.00");
        netSalary.setFont(new Font("Arial", Font.BOLD, 22));
        netSalary.setForeground(new Color(20, 140, 80));

        gbc.gridx = 0;
        gbc.gridy = 6;
        form.add(resultLabel, gbc);

        gbc.gridx = 1;
        form.add(netSalary, gbc);

        // BUTTONS
        JButton calculate = new JButton("CALCULATE SALARY");
        JButton reset = new JButton("RESET");

        styleButton(calculate, blue);
        styleButton(reset, purple);

        JPanel buttons = new JPanel();
        buttons.setBackground(Color.WHITE);
        buttons.add(calculate);
        buttons.add(reset);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        form.add(buttons, gbc);

        calculate.addActionListener(e -> {

            try {
                if (empId.getText().trim().isEmpty()
                    || empName.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException();
                }

                double basic = Double.parseDouble(basicSalary.getText());
                double b = Double.parseDouble(bonus.getText());
                double d = Double.parseDouble(deduction.getText());

                if (basic < 0 || b < 0 || d < 0) {
                    throw new NumberFormatException();
                }

                double total = basic + b - d;

                if (total < 0) {
                    JOptionPane.showMessageDialog(this,
                        "Deduction cannot exceed total earnings!");
                    return;
                }

                netSalary.setText(String.format("₹ %.2f", total));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Please enter valid salary amounts!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Employee ID and Name!");
            }
        });

        reset.addActionListener(e -> {
            empId.setText("");
            empName.setText("");
            basicSalary.setText("");
            bonus.setText("");
            deduction.setText("");
            netSalary.setText("₹ 0.00");
        });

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

    void addField(JPanel panel, GridBagConstraints gbc,
                  String label, JTextField field, int row) {

        JLabel text = new JLabel(label);
        text.setFont(new Font("Arial", Font.BOLD, 16));
        text.setForeground(navy);

        field.setPreferredSize(new Dimension(300, 38));
        field.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(text, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    void styleButton(JButton button, Color color) {
        button.setPreferredSize(new Dimension(200, 45));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SalaryManagement());
    }
}

