/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LabReportCollection.Lab1_GraphicsandImages;

/**
 *
 * @author Bimal Acharya
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q1_ColorChooser implements ActionListener {
    JButton btn;
    Color color;
    JPanel panel;
    JFrame frame;

    public void showColor() {
        panel = new JPanel();
        panel.setBackground(color);

        btn = new JButton("Choose Color");
        btn.addActionListener(this);

        panel.add(btn);

        frame = new JFrame("JColorChooser Background");
        frame.getContentPane().add(panel);
        frame.setSize(450, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        color = JColorChooser.showDialog(frame, "Pick a Background Color", color);
        if (color == null) {
            color = Color.LIGHT_GRAY;
        }
        panel.setBackground(color);
    }

    public static void main(String[] args) {
        Q1_ColorChooser cr = new Q1_ColorChooser();
        cr.showColor();
    }
}
