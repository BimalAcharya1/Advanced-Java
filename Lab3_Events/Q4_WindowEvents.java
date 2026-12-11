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
import java.awt.event.*;

public class Q4_WindowEvents implements WindowListener {
    JFrame frame;

    public void showWindow() {
        frame = new JFrame("WindowListener Demo");
        frame.addWindowListener(this);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void windowOpened(WindowEvent e) {
        JOptionPane.showMessageDialog(frame, "Window Opened");
    }

    public void windowIconified(WindowEvent e) {
        System.out.println("Window Minimized");
    }

    public void windowDeiconified(WindowEvent e) {
        JOptionPane.showMessageDialog(frame, "Window Restored");
    }

    public void windowClosing(WindowEvent e) {
        JOptionPane.showMessageDialog(frame, "Window Closing");
    }

    public void windowClosed(WindowEvent e) { }
    public void windowActivated(WindowEvent e) { }
    public void windowDeactivated(WindowEvent e) { }

    public static void main(String[] args) {
        Q4_WindowEvents we = new Q4_WindowEvents();
        we.showWindow();
    }
}
