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

public class Q2_KeyAdapter extends KeyAdapter {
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

    public void keyPressed(KeyEvent e) {
        label.setText("Key pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
    }

    public void keyReleased(KeyEvent e) {
        label.setText("Key released: " + KeyEvent.getKeyText(e.getKeyCode()));
    }

    public static void main(String[] args) {
        Q2_KeyAdapter ka = new Q2_KeyAdapter();
        ka.showForm();
    }
}
