/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LabReportCollection.Lab2_GUIandActionEvents;

/**
 *
 * @author Bimal Acharya
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name, address, contact, faculty, level, email;

    Student(String name, String address, String contact, String faculty, String level, String email) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.faculty = faculty;
        this.level = level;
        this.email = email;
    }

    public String toString() {
        return name + " | " + address + " | " + contact + " | " + faculty + " | " + level + " | " + email;
    }
}

public class Q3_StudentRegistration implements ActionListener {
    JFrame frame;
    JTextField nameField, addressField, contactField, emailField;
    JComboBox<String> facultyBox, levelBox;
    JButton submitBtn;
    JTextArea displayArea;
    ArrayList<Student> list = new ArrayList<>();

    public void showForm() {
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 8, 8));

        nameField = new JTextField();
        addressField = new JTextField();
        contactField = new JTextField();
        facultyBox = new JComboBox<>(new String[]{"Science & IT", "Management", "Humanities"});
        levelBox = new JComboBox<>(new String[]{"Intermediate", "Bachelor", "Master"});
        emailField = new JTextField();
        submitBtn = new JButton("Submit");
        submitBtn.addActionListener(this);

        formPanel.add(new JLabel("Name"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Address"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("Contact"));
        formPanel.add(contactField);
        formPanel.add(new JLabel("Faculty"));
        formPanel.add(facultyBox);
        formPanel.add(new JLabel("Level"));
        formPanel.add(levelBox);
        formPanel.add(new JLabel("Email"));
        formPanel.add(emailField);
        formPanel.add(new JLabel(""));
        formPanel.add(submitBtn);

        displayArea = new JTextArea(6, 35);
        displayArea.setEditable(false);

        // Three sample student objects stored in ArrayList
        list.add(new Student("Aarav", "Kathmandu", "9841000001", "Science & IT", "Bachelor", "aarav@mail.com"));
        list.add(new Student("Sita", "Pokhara", "9841000002", "Management", "Bachelor", "sita@mail.com"));
        list.add(new Student("Rohan", "Butwal", "9841000003", "Humanities", "Master", "rohan@mail.com"));
        displayStudents();

        frame = new JFrame("Form1 - Student Registration Form");
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().add(new JLabel("Student Registration Form", SwingConstants.CENTER), BorderLayout.NORTH);
        frame.getContentPane().add(formPanel, BorderLayout.CENTER);
        frame.getContentPane().add(new JScrollPane(displayArea), BorderLayout.SOUTH);
        frame.setSize(480, 480);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void displayStudents() {
        displayArea.setText("");
        for (Student s : list) {
            displayArea.append(s.toString() + "\n");
        }
    }

    public void actionPerformed(ActionEvent e) {
        Student s = new Student(
                nameField.getText(),
                addressField.getText(),
                contactField.getText(),
                (String) facultyBox.getSelectedItem(),
                (String) levelBox.getSelectedItem(),
                emailField.getText()
        );
        list.add(s);
        displayStudents();
    }

    public static void main(String[] args) {
        Q3_StudentRegistration sr = new Q3_StudentRegistration();
        sr.showForm();
    }
}
