package ui;

import javax.swing.*;
import java.awt.*;

public final class Help {

    private Help() {}

    // faq
    private static final String FAQ =
        "Primo To-Do — Help & FAQ\n\n" +
        "• What is this app?\n" +
        "  A simple offline task manager. Your data stays on your device.\n\n" +
        "• How do I add a task?\n" +
        "  From the Landing page, tap “Add New Task”. Fill the form and Save.\n\n" +
        "• How do I see all tasks?\n" +
        "  Tap “View All Tasks” to open the Task Log table.\n\n" +
        "• How do I edit or delete a task?\n" +
        "  In Task Log, select a row and choose Edit or Delete.\n\n" +
        "• Where is my data stored?\n" +
        "  In your home folder: ~/.primo_todo/tasks.txt\n\n" +
        "• Do you collect personal data?\n" +
        "  No. See the in-app Privacy Policy for details.\n\n" +
        "• Need more help?\n" +
        "  Contact: primo@primo.com\n";

    public static void show(Window owner) {
        final JDialog dlg = new JDialog(owner, "Help & FAQ", Dialog.ModalityType.APPLICATION_MODAL);
        dlg.setLayout(new BorderLayout(8, 8));
        dlg.setMinimumSize(new Dimension(560, 420));
        dlg.setLocationRelativeTo(owner);

        JTextArea area = new JTextArea(FAQ);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.getAccessibleContext().setAccessibleName("Help and Frequently Asked Questions");
        area.getAccessibleContext().setAccessibleDescription("Read-only help content for Primo To-Do.");

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        dlg.add(scroll, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton close = new JButton("Close");
        close.getAccessibleContext().setAccessibleName("Close Help");
        close.addActionListener(e -> dlg.dispose());
        south.add(close);
        dlg.add(south, BorderLayout.SOUTH);

        dlg.pack();
        dlg.setVisible(true);
    }
}
