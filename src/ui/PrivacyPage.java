package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import storage.Preference; 

public class PrivacyPage {

    public static void main(String[] args) {

        // Page content goes in splash screen
        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setOpaque(false);

        // Heading
        JLabel heading = new JLabel("Privacy Policy");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        page.add(heading, BorderLayout.NORTH);

        // privacy policy text
        String policy =
                "Primo To-Do – Privacy Policy (Effective immediately)\n\n" +
                "Primo To-Do is a desktop app built with Java/Swing. The app stores your tasks locally on your computer. " +
                "We do not send your data to any server and we do not use analytics, ads, or third-party SDKs.\n\n" +
                "Data we store:\n" +
                "• Your task list and basic app settings are saved to files on your machine.\n" +
                "• We may store a small preference to remember that you accepted this policy.\n\n" +
                "What we don’t collect:\n" +
                "• No account details, precise location, or device identifiers.\n" +
                "• No online tracking, IP collection, or usage analytics.\n\n" +
                "Third parties:\n" +
                "• We do not sell or share your data with third parties.\n\n" +
                "Opt-out & deletion:\n" +
                "• You can stop using the app at any time.\n" +
                "• To delete your data, remove the app’s data files from your computer and/or uninstall the app.\n\n" +
                "Children:\n" +
                "• Not directed to children under 13 and does not knowingly collect personal information from children.\n\n" +
                "Changes:\n" +
                "• We may update this policy and will include the latest version in the app. Continued use means you accept the updated policy.\n\n" +
                "Contact: primo@primo.com\n";

        JTextArea area = new JTextArea(policy);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(720, 420));
        scroll.setBorder(BorderFactory.createTitledBorder("Please review:"));
        page.add(scroll, BorderLayout.CENTER);

        // SOUTH
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton btnNext = new JButton("Next");
        south.add(btnNext);
        page.add(south, BorderLayout.SOUTH);

        // Show inside reusable Splash
        Splash frame = new Splash("Primo To-Do (Privacy)", page);

        // Next , accept/decline modal
        btnNext.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAcceptModal(frame, new Runnable() {
                    @Override public void run() {
                        showLoadingAndGo(frame, new Runnable() {
                            @Override public void run() {
                                frame.dispose();
                                LandingPage.main(null);
                            }
                        });
                    }
                });
            }
        });
    }

    // Accept/Decline modal
    private static void showAcceptModal(Frame owner, Runnable onAccept) {
        final JDialog dlg = new JDialog(owner, "Accept Privacy Policy", true);
        dlg.setLayout(new BorderLayout(10, 10));
        dlg.setMinimumSize(new Dimension(520, 260));
        dlg.setLocationRelativeTo(owner);

        JTextArea msg = new JTextArea(
            "To continue, you must accept the Privacy Policy.\n\n" +
            "• Your tasks are stored locally on your device.\n" +
            "• No data is sent to any server.\n" +
            "• A small preference may be saved to remember your acceptance."
        );
        msg.setEditable(false);
        msg.setLineWrap(true);
        msg.setWrapStyleWord(true);
        msg.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        msg.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        dlg.add(msg, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton btnDecline = new JButton("Decline");
        JButton btnAccept  = new JButton("Accept");

        btnDecline.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                // remember declined, then exit
                Preference.setPrivacyAccepted(false);
                dlg.dispose();
                JOptionPane.showMessageDialog(dlg,
                    "You must accept the privacy policy to use the app.",
                    "Goodbye", JOptionPane.WARNING_MESSAGE);
                System.exit(0);
            }
        });

        btnAccept.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                // remember accepted
                Preference.setPrivacyAccepted(true);
                dlg.dispose();
                if (onAccept != null) onAccept.run();
            }
        });

        buttons.add(btnDecline);
        buttons.add(btnAccept);
        dlg.add(buttons, BorderLayout.SOUTH);

        dlg.pack();
        dlg.setVisible(true);
    }

    // modal loading dialog 
    private static void showLoadingAndGo(Frame owner, Runnable onDone) {
        final JDialog loading = new JDialog(owner, "Loading…", true);
        loading.setLayout(new BorderLayout(10, 10));
        loading.setMinimumSize(new Dimension(420, 140));
        loading.setLocationRelativeTo(owner);

        JLabel lbl = new JLabel("Preparing Primo To-Do, please wait…");
        lbl.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(0);
        bar.setStringPainted(true);
        bar.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        loading.add(lbl, BorderLayout.NORTH);
        loading.add(bar, BorderLayout.CENTER);

        // Thread that simulates work and updates the bar
        Thread t = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    for (int i = 0; i <= 100; i += 2) {
                        bar.setValue(i);     
                        Thread.sleep(15);     // simulate loading
                    }
                } catch (InterruptedException ignored) { }
                loading.dispose();            // close modal
                if (onDone != null) onDone.run(); // continue
            }
        });

        t.start();
        loading.setVisible(true);
    }
}
