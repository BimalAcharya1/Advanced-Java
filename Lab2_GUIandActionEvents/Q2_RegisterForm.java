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

public class Q2_RegisterForm implements ActionListener {
    JFrame frame, displayFrame;
    JPanel panel;
    JTextField nameField;
    JPasswordField passField;
    JComboBox<String> countryBox;
    JCheckBox maleCheck, femaleCheck;
    JList<String> levelList;
    JRadioButton standardRadio, premiumRadio;
    JButton submitBtn;

    public void showForm() {
        panel = new JPanel(new GridLayout(7, 2, 10, 10));

        nameField = new JTextField();
        passField = new JPasswordField();
        countryBox = new JComboBox<>(new String[]{"Nepal", "India", "USA", "UK"});

        maleCheck = new JCheckBox("Male");
        femaleCheck = new JCheckBox("Female");
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleCheck);
        genderPanel.add(femaleCheck);

        String[] levels = {"Schooling", "Intermediate", "Bachelors", "Masters"};
        levelList = new JList<>(levels);
        JScrollPane levelScroll = new JScrollPane(levelList);

        standardRadio = new JRadioButton("Standard", true);
        premiumRadio = new JRadioButton("Premium");
        ButtonGroup bg = new ButtonGroup();
        bg.add(standardRadio);
        bg.add(premiumRadio);
        JPanel pkgPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pkgPanel.add(standardRadio);
        pkgPanel.add(premiumRadio);

        submitBtn = new JButton("Submit");
        submitBtn.addActionListener(this);

        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("Password"));
        panel.add(passField);
        panel.add(new JLabel("Select Country"));
        panel.add(countryBox);
        panel.add(new JLabel("Gender"));
        panel.add(genderPanel);
        panel.add(new JLabel("Select Level"));
        panel.add(levelScroll);
        panel.add(new JLabel("Select package"));
        panel.add(pkgPanel);
        panel.add(new JLabel(""));
        panel.add(submitBtn);

        frame = new JFrame("Register Form...");
        frame.getContentPane().add(panel);
        frame.setSize(450, 420);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        String pass = new String(passField.getPassword());
        String country = (String) countryBox.getSelectedItem();

        String gender = "";
        if (maleCheck.isSelected()) gender += "Male ";
        if (femaleCheck.isSelected()) gender += "Female ";

        String level = String.join(", ", levelList.getSelectedValuesList());
        String pkg = standardRadio.isSelected() ? "Standard" : "Premium";

        String info = "Name: " + name + "\n"
                + "Password: " + pass + "\n"
                + "Country: " + country + "\n"
                + "Gender: " + gender + "\n"
                + "Level: " + level + "\n"
                + "Package: " + pkg;

        displayFrame = new JFrame("Submitted Data");
        JTextArea area = new JTextArea(info);
        area.setEditable(false);
        displayFrame.getContentPane().add(area);
        displayFrame.setSize(350, 250);
        displayFrame.setLocationRelativeTo(null);
        displayFrame.setVisible(true);
    }

    public static void main(String[] args) {
        Q2_RegisterForm rf = new Q2_RegisterForm();
        rf.showForm();
    }
}
