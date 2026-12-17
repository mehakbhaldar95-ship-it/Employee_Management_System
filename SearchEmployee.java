package ui;


import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SearchEmployee extends JFrame {

    JTextField searchField;
    JComboBox<String> searchType;

    Color navy = new Color(18, 39, 100);
    Color blue = new Color(40, 80, 180);
    Color purple = new Color(105, 75, 225);

    SearchEmployee() {

        setTitle("Employee Management System - Search Employee");
        setSize(1000, 620);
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
            btn.setBackground(item.equals("Search Employee") ? purple : navy);
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setFocusPainted(false);

            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(12));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel footerSide = new JLabel("Developed by Mehak");
        footerSide.setForeground(Color.WHITE);
        footerSide.setFont(new Font("Serif", Font.ITALIC, 18));
        footerSide.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(footerSide);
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

        JLabel subtitle = new JLabel("Search Employee");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.ITALIC, 15));

        header.add(title, BorderLayout.WEST);
        header.add(subtitle, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // SEARCH FORM
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(210, 215, 245), 2, true),
            new EmptyBorder(35, 30, 35, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 12, 15, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("FIND EMPLOYEE");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(navy);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(heading, gbc);

        JLabel typeLabel = new JLabel("Search By:");
        typeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        searchType = new JComboBox<>(new String[]{
            "Employee ID", "Employee Name"
        });
        searchType.setPreferredSize(new Dimension(300, 40));

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        form.add(typeLabel, gbc);

        gbc.gridx = 1;
        form.add(searchType, gbc);

        JLabel inputLabel = new JLabel("Enter Details:");
        inputLabel.setFont(new Font("Arial", Font.BOLD, 16));

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(300, 42));
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(inputLabel, gbc);

        gbc.gridx = 1;
        form.add(searchField, gbc);

        JButton search = new JButton("SEARCH EMPLOYEE");
        JButton reset = new JButton("RESET");

        styleButton(search, blue);
        styleButton(reset, purple);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(search);
        buttonPanel.add(reset);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        form.add(buttonPanel, gbc);

        search.addActionListener(e -> {
            if (searchField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Employee ID or Name!");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Search value: " + searchField.getText()
                    + "\nDatabase connection is required to find records.");
            }
        });

        reset.addActionListener(e -> {
            searchField.setText("");
            searchType.setSelectedIndex(0);
        });

        main.add(form, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Developed by Mehak ♥", JLabel.CENTER
        );
        footer.setFont(new Font("Serif", Font.ITALIC, 20));
        footer.setForeground(navy);

        main.add(footer, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    void styleButton(JButton button, Color color) {
        button.setPreferredSize(new Dimension(190, 45));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchEmployee());
    }
}

