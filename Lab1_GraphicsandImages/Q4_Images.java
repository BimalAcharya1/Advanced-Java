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

public class Q4_Images extends JPanel {
    JFrame frame;
    Image img1, img2, img3;

    public void showImages() {
        img1 = new ImageIcon("img1.jpg").getImage();
        img2 = new ImageIcon("img2.jpg").getImage();
        img3 = new ImageIcon("img3.jpg").getImage();

        frame = new JFrame("Three Images Frame");
        frame.getContentPane().add(this);
        frame.setSize(480, 220);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(img1, 20, 30, this);
        g.drawImage(img2, 160, 30, this);
        // Third image with specified size (140 x 100)
        g.drawImage(img3, 300, 30, 140, 100, this);
    }

    public static void main(String[] args) {
        Q4_Images im = new Q4_Images();
        im.showImages();
    }
}
