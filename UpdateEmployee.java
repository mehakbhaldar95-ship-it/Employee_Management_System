package ui;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class UpdateEmployee extends JFrame {

    JTextField id, name, age, salary, email;
    JComboBox<String> department;

    Color navy = new Color(18, 39, 100);
    Color blue = new Color(35, 75, 175);
    Color purple = new Color(105, 75, 225);
    Color light = new Color(245, 246, 255);

    UpdateEmployee() {

        setTitle("Employee Management System - Update Employee");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel admin = new JLabel("     ADMIN");
        admin.setForeground(Color.WHITE);
        admin.setFont(new Font("Arial", Font.BOLD, 25));
        admin.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(admin);
        sidebar.add(Box.createVerticalStrut(35));

        String[] menu = {
            "Dashboard",
            "Add Employee",
            "View Employees",
            "Update Employee",
            "Delete Employee",
            "Search Employee",
            "Salary Management"
        };

        for (String item : menu) {

            JButton btn = new JButton(item);
            btn.setMaximumSize(new Dimension(205, 48));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setForeground(Color.WHITE);
            btn.setBackground(item.equals("Update Employee")
                    ? purple : navy);
            btn.setFocusPainted(false);
            btn.setBorder(new EmptyBorder(10, 10, 10, 10));

            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(12));

            if (!item.equals("Update Employee")) {
                btn.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                        this, item + " module selected."));
            }
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel developer = new JLabel(
                "<html><center>Developed by<br><b>Mehak</b> ♥</center></html>");

        developer.setForeground(Color.WHITE);
        developer.setFont(new Font("Serif", Font.ITALIC, 22));
        developer.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(developer);

        add(sidebar, BorderLayout.WEST);

        // MAIN AREA
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(light);
        main.setBorder(new EmptyBorder(20, 20, 15, 20));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subheading = new JLabel("Update Employee Details");
        subheading.setForeground(Color.WHITE);
        subheading.setFont(new Font("Arial", Font.ITALIC, 16));

        header.add(heading, BorderLayout.WEST);
        header.add(subheading, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // FORM PANEL
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(210, 215, 245), 2, true),
            new EmptyBorder(20, 25, 20, 25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel formTitle = new JLabel("✎  UPDATE EMPLOYEE");
        formTitle.setFont(new Font("Arial", Font.BOLD, 25));
        formTitle.setForeground(navy);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(formTitle, gbc);

        gbc.gridwidth = 1;

        id = new JTextField();
        name = new JTextField();
        age = new JTextField();
        salary = new JTextField();
        email = new JTextField();

        department = new JComboBox<>(new String[]{
            "Select Department",
            "Computer Science",
            "Human Resources",
            "Finance",
            "Marketing",
            "Sales",
            "IT Support"
        });

        addField(form, gbc, "Employee ID:", id, 1);
        addField(form, gbc, "Full Name:", name, 2);
        addField(form, gbc, "Age:", age, 3);
        addField(form, gbc, "Department:", department, 4);
        addField(form, gbc, "Salary:", salary, 5);
        addField(form, gbc, "Email:", email, 6);

        // BUTTONS
        JButton update = new JButton("UPDATE");
        JButton reset = new JButton("RESET");

        styleButton(update, blue);
        styleButton(reset, purple);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttons.setBackground(Color.WHITE);

        buttons.add(update);
        buttons.add(reset);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;

        form.add(buttons, gbc);

        update.addActionListener(e -> {

            if (id.getText().trim().isEmpty()
                || name.getText().trim().isEmpty()
                || age.getText().trim().isEmpty()
                || salary.getText().trim().isEmpty()
                || email.getText().trim().isEmpty()
                || department.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);

            } else {

                try {
                    int a = Integer.parseInt(age.getText().trim());
                    double s = Double.parseDouble(salary.getText().trim());

                    if (a <= 0 || s < 0) {
                        throw new NumberFormatException();
                    }

                    JOptionPane.showMessageDialog(this,
                        "Employee details submitted successfully!");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                        "Enter valid Age and Salary!");
                }
            }
        });

        reset.addActionListener(e -> {
            id.setText("");
            name.setText("");
            age.setText("");
            salary.setText("");
            email.setText("");
            department.setSelectedIndex(0);
        });

        main.add(form, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "Developed by Mehak  ♥",
            JLabel.CENTER
        );

        footer.setFont(new Font("Serif", Font.ITALIC, 20));
        footer.setForeground(navy);

        main.add(footer, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        setVisible(true);
    }

    void addField(JPanel panel, GridBagConstraints gbc,
                  String label, JComponent field, int row) {

        JLabel text = new JLabel(label);
        text.setFont(new Font("Arial", Font.BOLD, 15));
        text.setForeground(navy);

        field.setPreferredSize(new Dimension(300, 38));
        field.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        panel.add(text, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field, gbc);
    }

    void styleButton(JButton button, Color color) {
        button.setPreferredSize(new Dimension(160, 45));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateEmployee());
    }
}
