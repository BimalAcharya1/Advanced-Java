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

public class Q4_ChatFrame implements ActionListener {
    JFrame frame;
    JTextArea chatArea;
    JTextField inputField;
    JButton sendBtn, resetBtn;

    public void showChat() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(new JMenu("File"));
        menuBar.add(new JMenu("View"));
        menuBar.add(new JMenu("Settings"));
        menuBar.add(new JMenu("Help"));

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Chat"));
        inputField = new JTextField(18);
        sendBtn = new JButton("Send");
        resetBtn = new JButton("Reset");

        sendBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        bottomPanel.add(new JLabel("Enter Text"));
        bottomPanel.add(inputField);
        bottomPanel.add(sendBtn);
        bottomPanel.add(resetBtn);

        frame = new JFrame("Chat Frame");
        frame.setJMenuBar(menuBar);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().add(new JScrollPane(chatArea), BorderLayout.CENTER);
        frame.getContentPane().add(bottomPanel, BorderLayout.SOUTH);
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sendBtn) {
            chatArea.append(inputField.getText() + "\n");
            inputField.setText("");
        } else if (e.getSource() == resetBtn) {
            chatArea.setText("");
            inputField.setText("");
        }
    }

    public static void main(String[] args) {
        Q4_ChatFrame cf = new Q4_ChatFrame();
        cf.showChat();
    }
}
