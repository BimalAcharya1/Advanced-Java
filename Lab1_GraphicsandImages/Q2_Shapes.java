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

public class Q2_Shapes extends JPanel {
    JFrame frame;

    public void showShapes() {
        frame = new JFrame("Graphics Shapes");
        frame.getContentPane().add(this);
        frame.setSize(520, 260);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Lines
        g.setColor(Color.DARK_GRAY);
        g.drawLine(30, 30, 200, 30);
        g.drawLine(30, 50, 200, 80);

        // Rectangle
        g.setColor(Color.BLUE);
        g.drawRect(30, 100, 140, 80);

        // Oval
        g.setColor(Color.MAGENTA);
        g.drawOval(200, 100, 150, 80);

        // Circle
        g.setColor(Color.RED);
        g.fillOval(380, 100, 90, 90);
    }

    public static void main(String[] args) {
        Q2_Shapes s = new Q2_Shapes();
        s.showShapes();
    }
}
