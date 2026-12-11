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

public class Q1_ButtonColors implements ActionListener {
    JFrame frame;
    JPanel panel;
    JLabel titleLabel;
    JButton redBtn, greenBtn, blueBtn;

    public void showForm() {
        panel = new JPanel(new FlowLayout());

        titleLabel = new JLabel("Button in Action");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        redBtn = new JButton("Red color");
        greenBtn = new JButton("Green color");
        blueBtn = new JButton("Blue color");

        redBtn.addActionListener(this);
        greenBtn.addActionListener(this);
        blueBtn.addActionListener(this);

        panel.add(titleLabel);
        panel.add(redBtn);
        panel.add(greenBtn);
        panel.add(blueBtn);

        frame = new JFrame("Button in Action");
        frame.getContentPane().add(panel);
        frame.setSize(450, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == redBtn) {
            panel.setBackground(Color.RED);
        } else if (e.getSource() == greenBtn) {
            panel.setBackground(Color.GREEN);
        } else if (e.getSource() == blueBtn) {
            panel.setBackground(Color.BLUE);
        }
    }

    public static void main(String[] args) {
        Q1_ButtonColors bc = new Q1_ButtonColors();
        bc.showForm();
    }
}
