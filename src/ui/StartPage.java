package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import storage.Preference; 

public class StartPage {

    public static void main(String[] args) {
    	 storage.AppData.ensureLoaded(); // load tasks from file
        
        JFrame frame = new JFrame("Primo To-Do");
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container con = frame.getContentPane();
        con.setLayout(new BorderLayout());

       
        JPanel column = new JPanel();
        column.setOpaque(false);
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));

        // Load app image
        ImageIcon firstImageIcon = new ImageIcon(StartPage.class.getResource("/todo.jpg"));
        Image scaledFImage = firstImageIcon.getImage().getScaledInstance(230, 250, Image.SCALE_SMOOTH);
        ImageIcon fImageIcon = new ImageIcon(scaledFImage);
        JLabel fImageLabel = new JLabel(fImageIcon);
        fImageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Welcome text
        JLabel firstLabel = new JLabel("Welcome to Primo To-Do App");
        firstLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        firstLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        column.add(fImageLabel);
        column.add(Box.createRigidArea(new Dimension(0, 10)));
        column.add(firstLabel);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(column);
        con.add(center, BorderLayout.CENTER);

        // Bottom buttons 
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton nextButton = new JButton("Continue");
        JButton exitButton = new JButton("Exit");

        // Continue
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // close welcome
                if (Preference.isPrivacyAccepted()) {
                    LandingPage.main(null);
                } else {
                    PrivacyPage.main(null);
                }
            }
        });

        // Exit 
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                System.exit(0);
            }
        });

        buttonPanel.add(nextButton);
        buttonPanel.add(exitButton);
        con.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
