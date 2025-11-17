package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class Splash extends JFrame {

    private final JLabel status = new JLabel("");

    public Splash(String title, JPanel page) {
        super(title);

        // Base frame setup
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 520));
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Root with gradient + layout
        Draw root = new Draw();
        setContentPane(root);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(titleLbl.getFont().deriveFont(Font.BOLD, 20f));
        titleLbl.setForeground(Color.BLACK);
        titleLbl.getAccessibleContext().setAccessibleName("Page Title");
        titleLbl.getAccessibleContext().setAccessibleDescription("Current page title: " + title);

        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 0, 16));
        header.add(titleLbl, BorderLayout.WEST);

        // help button
        JButton helpBtn = new JButton("Help");
        helpBtn.setFocusable(true);
        helpBtn.setMnemonic(KeyEvent.VK_H); // Alt+H
        helpBtn.setToolTipText("Open Help");
        helpBtn.getAccessibleContext().setAccessibleName("Help");
        helpBtn.getAccessibleContext().setAccessibleDescription("Open help and frequently asked questions.");
        helpBtn.addActionListener(e -> ui.Help.show(this));

        JPanel headerRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        headerRight.setOpaque(false);
        headerRight.add(helpBtn);
        header.add(headerRight, BorderLayout.EAST);

        // Content
        JPanel contentCard = Draw.asCard(page);
        contentCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(8, 16, 8, 16),
                contentCard.getBorder()
        ));

        // Footer 
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 16, 16, 16));
        status.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        status.getAccessibleContext().setAccessibleName("Status");
        footer.add(status, BorderLayout.WEST);

        // Assemble
        root.add(header, BorderLayout.NORTH);
        root.add(contentCard, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);


        setVisible(true);
    }

    public void setStatus(String text) {
        status.setText(text == null ? "" : text);
    }
}
