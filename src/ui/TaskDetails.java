package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import models.Task;

public class TaskDetails {

    public static void show(Task task) {
        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setOpaque(false);

        JLabel heading = new JLabel("Task Details");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        page.add(heading, BorderLayout.NORTH);

        JPanel info = new JPanel(new GridLayout(0, 1, 6, 6));
        info.setOpaque(false);
        info.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        info.add(new JLabel("Title: "    + task.getTitle()));
        info.add(new JLabel("Notes: "    + (task.getNotes() == null ? "" : task.getNotes())));
        info.add(new JLabel("Priority: " + task.getPriority()));
        info.add(new JLabel("Due Date: " + (task.getDueDate() == null ? "" : task.getDueDate())));
        info.add(new JLabel("Done: "     + (task.isDone() ? "Yes" : "No")));
        page.add(info, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton btnDone = new JButton("Done");
        buttons.add(btnDone);
        page.add(buttons, BorderLayout.SOUTH);

        Splash frame = new Splash("Primo To-Do — Task Details", page);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        btnDone.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                frame.dispose();
                TaskLog.main(null);
            }
        });
    }
}
