import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class SchoolManagement extends JFrame {

    JTextField idField, nameField, ageField;
    JTable table;
    DefaultTableModel model;

    ArrayList<Student> studentList = new ArrayList<>();

    public SchoolManagement() {

        setTitle("School Management System");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Labels
        JLabel idLabel = new JLabel("ID:");
        JLabel nameLabel = new JLabel("Name:");
        JLabel ageLabel = new JLabel("Age:");

        idLabel.setBounds(20, 20, 50, 25);
        nameLabel.setBounds(20, 60, 50, 25);
        ageLabel.setBounds(20, 100, 50, 25);

        add(idLabel);
        add(nameLabel);
        add(ageLabel);

        // Text Fields
        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();

        idField.setBounds(80, 20, 150, 25);
        nameField.setBounds(80, 60, 150, 25);
        ageField.setBounds(80, 100, 150, 25);

        add(idField);
        add(nameField);
        add(ageField);

        // Button
        JButton addBtn = new JButton("Add Student");
        addBtn.setBounds(80, 140, 150, 30);
        add(addBtn);

        // Table
        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(260, 20, 400, 300);
        add(pane);

        // Button Action
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());

                Student s = new Student(id, name, age);
                studentList.add(s);

                model.addRow(new Object[]{id, name, age});

                idField.setText("");
                nameField.setText("");
                ageField.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new SchoolManagement();
    }
}