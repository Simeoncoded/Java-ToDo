package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import models.Priority;
import models.Task;
import models.TaskManager;

public class TaskLog {

    private static TaskManager manager;
    private static JTable table;
    private static DefaultTableModel model;

    public static void main(String[] args) {
        manager = storage.AppData.manager();

        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setOpaque(false);

        JLabel title = new JLabel("Task Log");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        page.add(title, BorderLayout.NORTH);

        
        model = new DefaultTableModel(new Object[]{"Title", "Notes", "Priority", "Due Date", "Done"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
            @Override public Class<?> getColumnClass(int columnIndex) {
                return (columnIndex == 4) ? Boolean.class : String.class;
            }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        table.setPreferredScrollableViewportSize(new Dimension(780, 360));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

 
        if (table.getColumnModel().getColumnCount() >= 5) {
            table.getColumnModel().getColumn(0).setPreferredWidth(160); // Title
            table.getColumnModel().getColumn(1).setPreferredWidth(260); // Notes
            table.getColumnModel().getColumn(2).setPreferredWidth(90);  // Priority
            table.getColumnModel().getColumn(3).setPreferredWidth(120); // Due
            table.getColumnModel().getColumn(4).setPreferredWidth(60);  // Done
        }

        refreshTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("All Tasks"));
        page.add(scroll, BorderLayout.CENTER);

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
        JButton btnEdit = new JButton("Edit Selected Task");
        JButton btnDelete = new JButton("Delete Selected Task");
        rightPanel.add(btnEdit);
        rightPanel.add(btnDelete);
        footer.add(rightPanel, BorderLayout.EAST);

        page.add(footer, BorderLayout.SOUTH);

        Splash frame = new Splash("Primo To-Do — Task Log", page);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);

        btnEdit.addActionListener(e -> editSelected());
        btnDelete.addActionListener(e -> deleteSelected());
        btnBack.addActionListener(e -> { frame.dispose(); LandingPage.main(null); });

        frame.setVisible(true);
    }

    private static void refreshTable() {
        model.setRowCount(0);
        ArrayList<Task> tasks = manager.getTasks();
        for (Task t : tasks) {
            model.addRow(new Object[]{
                    t.getTitle(),
                    emptyIfNull(t.getNotes()),       
                    t.getPriority().name(),
                    emptyIfNull(t.getDueDate()),
                    t.isDone()
            });
        }
    }

    private static void editSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(table, "Please select a task to edit.");
            return;
        }

        Task t = manager.getTasks().get(row);

        JTextField fldTitle = new JTextField(t.getTitle(), 20);

        JTextArea fldNotes = new JTextArea(t.getNotes(), 4, 20);
        fldNotes.setLineWrap(true);
        fldNotes.setWrapStyleWord(true);
        JScrollPane noteScroll = new JScrollPane(fldNotes);
        noteScroll.setPreferredSize(new Dimension(240, 80));

        JComboBox<Priority> cmbPriority = new JComboBox<>(Priority.values());
        cmbPriority.setSelectedItem(t.getPriority());
        JTextField fldDue = new JTextField(emptyIfNull(t.getDueDate()), 10);
        JCheckBox chkDone = new JCheckBox("Done", t.isDone());

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Title:"));                      form.add(fldTitle);
        form.add(new JLabel("Notes:"));                      form.add(noteScroll);
        form.add(new JLabel("Priority:"));                   form.add(cmbPriority);
        form.add(new JLabel("Due Date (YYYY-MM-DD):"));      form.add(fldDue);
        form.add(new JLabel(""));                            form.add(chkDone);

        int result = JOptionPane.showConfirmDialog(
                table, form, "Edit Task",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            t.setTitle(fldTitle.getText());
            t.setNotes(fldNotes.getText()); 
            t.setPriority((Priority) cmbPriority.getSelectedItem());
            t.setDueDate(fldDue.getText().trim());
            t.setDone(chkDone.isSelected());

            refreshTable();
            storage.AppData.save(); // persist edit
        }
    }

    private static void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(table, "Please select a task to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(table,
                "Delete the selected task?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            manager.getTasks().remove(row);
            refreshTable();
            storage.AppData.save(); // persist delete
        }
    }

    private static String emptyIfNull(String s) {
        return s == null ? "" : s;
    }
}
