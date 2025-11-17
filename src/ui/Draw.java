package ui;

import java.awt.*;
import javax.swing.*;

public class Draw extends JPanel {

    public Draw() {
        setOpaque(true);
        setLayout(new BorderLayout(Theme.GAP, Theme.GAP)); 
        setPreferredSize(new Dimension(900, 600));        
        setFont(Theme.BASE_FONT);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Smooth edges/text
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,  RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Gradient background
        GradientPaint gp = new GradientPaint(
                0, 0, Theme.BG_TOP,
                0, getHeight(), Theme.BG_BOTTOM);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.dispose();
    }

 
    public static JPanel asCard(JComponent inner) {
        JPanel card = new JPanel(new BorderLayout(Theme.GAP, Theme.GAP));
        card.setOpaque(true);
        card.setBackground(Theme.CARD_BG);
        card.setBorder(BorderFactory.createEmptyBorder(
                Theme.PADDING.top, Theme.PADDING.left, Theme.PADDING.bottom, Theme.PADDING.right));
        card.add(inner, BorderLayout.CENTER);
        return card;
    }
}
