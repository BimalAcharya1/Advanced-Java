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

public class Q1_KeyTyped implements KeyListener {
    JFrame frame;
    JLabel label;

    public void showForm() {
        label = new JLabel("Press any key on keyboard...", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));

        frame = new JFrame("Sample shapes...");
        frame.getContentPane().add(label);
        frame.addKeyListener(this);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void keyTyped(KeyEvent e) {
        label.setText("Key typed: " + e.getKeyChar());
    }

    public void keyPressed(KeyEvent e) { }

    public void keyReleased(KeyEvent e) { }

    public static void main(String[] args) {
        Q1_KeyTyped kt = new Q1_KeyTyped();
        kt.showForm();
    }
}
