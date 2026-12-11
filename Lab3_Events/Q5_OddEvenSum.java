/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LabReportCollection.Lab3_Events;

/**
 *
 * @author Bimal Acharya
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q5_OddEvenSum extends KeyAdapter {
    JFrame frame;
    JTextField numField;
    JLabel oddLabel, evenLabel;

    public void showForm() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 8, 8));

        numField = new JTextField(12);
        numField.addKeyListener(this);

        JPanel top = new JPanel();
        top.add(new JLabel("Enter Number:"));
        top.add(numField);

        oddLabel = new JLabel("Sum of Odd: 0", SwingConstants.CENTER);
        evenLabel = new JLabel("Sum of Even: 0", SwingConstants.CENTER);

        panel.add(top);
        panel.add(oddLabel);
        panel.add(evenLabel);

        frame = new JFrame("Odd and Even Sum");
        frame.getContentPane().add(panel);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void keyPressed(KeyEvent e) {
        try {
            int n = Integer.parseInt(numField.getText());
            int oddSum = 0;
            for (int i = 1; i <= n; i += 2) {
                oddSum += i;
            }
            oddLabel.setText("Sum of Odd: " + oddSum);
        } catch (Exception ex) {
            oddLabel.setText("Sum of Odd: 0");
        }
    }

    public void keyReleased(KeyEvent e) {
        try {
            int n = Integer.parseInt(numField.getText());
            int evenSum = 0;
            for (int i = 2; i <= n; i += 2) {
                evenSum += i;
            }
            evenLabel.setText("Sum of Even: " + evenSum);
        } catch (Exception ex) {
            evenLabel.setText("Sum of Even: 0");
        }
    }

    public static void main(String[] args) {
        Q5_OddEvenSum oe = new Q5_OddEvenSum();
        oe.showForm();
    }
}
