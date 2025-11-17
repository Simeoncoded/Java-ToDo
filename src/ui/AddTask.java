package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import models.Priority;
import models.Task;
import storage.AppData; 

public class AddTask {

    public static void main(String[] args) {

        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setOpaque(false);

        JLabel heading = new JLabel("Add New Task");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        page.add(heading, BorderLayout.NORTH);

        JTextField txtTitle = new JTextField(20);
        JTextField txtNotes = new JTextField(20);
        JComboBox<Priority> cmbPriority = new JComboBox<>(Priority.values());
        JTextField fldDue = new JTextField(10);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        form.add(new JLabel("Title:"));                    form.add(txtTitle);
        form.add(new JLabel("Notes:"));                    form.add(txtNotes);
        form.add(new JLabel("Priority:"));                 form.add(cmbPriority);
        form.add(new JLabel("Due Date (YYYY-MM-DD):"));    form.add(fldDue);
        page.add(form, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnBack = new JButton("← Back");
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        leftPanel.setOpaque(false);
        leftPanel.add(btnBack);
        footer.add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);
        JButton btnCancel = new JButton("Cancel");
        JButton btnSave   = new JButton("Save Task");
        rightPanel.add(btnCancel);
        rightPanel.add(btnSave);
        footer.add(rightPanel, BorderLayout.EAST);

        page.add(footer, BorderLayout.SOUTH);

        Splash frame = new Splash("Primo To-Do — Add Task", page);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        btnBack.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                frame.dispose();
                LandingPage.main(null);
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                frame.dispose();
                LandingPage.main(null);
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                String title = txtTitle.getText().trim();
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a title.");
                    return;
                }
                String notes = txtNotes.getText().trim();
                Priority priority = (Priority) cmbPriority.getSelectedItem();
                String due = fldDue.getText().trim();

                // Add to one shared manager, then save to file
                Task task = new Task(title, notes, priority, due);
                storage.AppData.manager().addTask(task);
                storage.AppData.save(); // persist immediately

                frame.dispose();
                TaskDetails.show(task);
            }
        });
    }
}
