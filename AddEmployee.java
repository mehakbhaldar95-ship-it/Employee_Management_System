package ui;


import javax.swing.*;
import java.awt.*;

public class AddEmployee extends JFrame {

    JTextField id, name, age, department, salary, email;

    AddEmployee() {

        setTitle("Add Employee");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 255));

        JLabel title = new JLabel("ADD NEW EMPLOYEE");
        title.setBounds(120, 25, 300, 35);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title);

        String[] labels = {
            "Employee ID:",
            "Full Name:",
            "Age:",
            "Department:",
            "Salary:",
            "Email:"
        };

        JTextField[] fields = new JTextField[6];

        int y = 100;

        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i]);
            label.setBounds(50, y, 120, 30);
            panel.add(label);

            fields[i] = new JTextField();
            fields[i].setBounds(180, y, 230, 30);
            panel.add(fields[i]);

            y += 55;
        }

        id = fields[0];
        name = fields[1];
        age = fields[2];
        department = fields[3];
        salary = fields[4];
        email = fields[5];

        JButton save = new JButton("SAVE EMPLOYEE");
        save.setBounds(150, 440, 190, 40);
        save.setBackground(new Color(40, 90, 180));
        save.setForeground(Color.WHITE);
        panel.add(save);

        save.addActionListener(e -> {

            if (id.getText().isEmpty() ||
                name.getText().isEmpty() ||
                age.getText().isEmpty() ||
                department.getText().isEmpty() ||
                salary.getText().isEmpty() ||
                email.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");

            } else {

                JOptionPane.showMessageDialog(this,
                    "Employee details entered successfully!");

            }
        });

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}

