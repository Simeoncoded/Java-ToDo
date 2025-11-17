package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LandingPage {

    public static void main(String[] args) {

        // Page that goes into Splash
        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setOpaque(false);

        // Title
        JLabel title = new JLabel("Welcome to Primo To-Do", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        page.add(title, BorderLayout.NORTH);

        // two big buttons
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 40));
        buttonRow.setOpaque(false);

        JButton btnAdd  = bigButton("Add New Task", new Color(220, 53, 69));   // Red button
        JButton btnView = bigButton("View All Tasks", new Color(40, 167, 69)); // Green button

        buttonRow.add(btnAdd);
        buttonRow.add(btnView);
        page.add(buttonRow, BorderLayout.CENTER);

        // exit button 
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        JButton btnExit = new JButton("Exit");
        btnExit.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnExit.setBackground(new Color(108, 117, 125));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);
        btnExit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnExit.setPreferredSize(new Dimension(80, 35));

        footer.add(btnExit, BorderLayout.EAST);
        page.add(footer, BorderLayout.SOUTH);

        // show page in splash screen
        Splash frame = new Splash("Primo To-Do", page);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        //button actions
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                AddTask.main(null);
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                TaskLog.main(null);
            }
        });

        btnExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to exit the app?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    frame.dispose();
                    System.exit(0);
                }
            }
        });
    }

    // Helper for large, styled buttons
    private static JButton bigButton(String text, Color bgColor) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 20));
        b.setForeground(Color.WHITE);
        b.setBackground(bgColor);
        b.setFocusPainted(false);
        b.setPreferredSize(new Dimension(300, 90));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 60), 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }
}
