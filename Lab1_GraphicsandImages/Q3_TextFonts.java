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

public class Q3_TextFonts extends JPanel {
    JFrame frame;

    public void showFonts() {
        frame = new JFrame("Different Font Styles");
        frame.getContentPane().add(this);
        frame.setSize(450, 230);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.drawString("1. SansSerif Plain Text", 30, 45);

        g.setColor(Color.BLUE);
        g.setFont(new Font("Serif", Font.BOLD, 22));
        g.drawString("2. Serif Bold Heading", 30, 85);

        g.setColor(Color.GREEN);
        g.setFont(new Font("Monospaced", Font.ITALIC, 18));
        g.drawString("3. Monospaced Italic Note", 30, 125);

        g.setColor(Color.RED);
        g.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 20));
        g.drawString("4. Dialog Bold & Italic Accent", 30, 165);
    }

    public static void main(String[] args) {
        Q3_TextFonts tf = new Q3_TextFonts();
        tf.showFonts();
    }
}
