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

public class Q3_MouseCircle extends JPanel implements MouseListener {
    JFrame frame;
    int x = -50, y = -50;

    public void showForm() {
        addMouseListener(this);

        frame = new JFrame("Click your mouse...");
        frame.getContentPane().add(this);
        frame.setSize(400, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillOval(x - 20, y - 20, 40, 40);
    }

    public void mousePressed(MouseEvent e) {
        x = e.getX();
        y = e.getY();
        repaint();
    }

    public void mouseClicked(MouseEvent e) { }
    public void mouseReleased(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) { }
    public void mouseExited(MouseEvent e) { }

    public static void main(String[] args) {
        Q3_MouseCircle mc = new Q3_MouseCircle();
        mc.showForm();
    }
}
