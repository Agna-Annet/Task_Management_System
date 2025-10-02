package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import service.TaskService;
import ui.TimetablePanel;
import model.Task;
import model.Priority;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TaskManagerPanel extends JPanel {
    private JTextField nameField;
    private JComboBox<Priority> priorityBox;
    private JTextField deadlineField;
    private JTextField durationField;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private TaskService taskService;

    public TaskManagerPanel() {
        taskService = new TaskService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Task Details"));
        
        formPanel.add(new JLabel("Task Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Priority:"));
        priorityBox = new JComboBox<>(Priority.values());
        formPanel.add(priorityBox);

        formPanel.add(new JLabel("Deadline (YYYY-MM-DD):"));
        deadlineField = new JTextField();
        formPanel.add(deadlineField);
        
        formPanel.add(new JLabel("Duration (minutes):"));
        durationField = new JTextField();
        formPanel.add(durationField);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton saveButton = new JButton("Save");
        JButton completeButton = new JButton("Mark Complete");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        formPanel.add(buttonPanel);

        // Table
        tableModel = new DefaultTableModel(
            new Object[]{"ID", "Name", "Priority", "Deadline", "Duration", "Completed"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        taskTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(taskTable);

        // Context menu for quick actions
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem deleteItem = new JMenuItem("Delete");
        deleteItem.addActionListener(evt -> deleteTask());
        popupMenu.add(deleteItem);
        taskTable.setComponentPopupMenu(popupMenu);

        // Auto-select row on right-click and show popup reliably
        taskTable.addMouseListener(new java.awt.event.MouseAdapter() {
            private void maybeShowPopup(java.awt.event.MouseEvent e) {
                int row = taskTable.rowAtPoint(e.getPoint());
                if (row >= 0 && row < taskTable.getRowCount()) {
                    taskTable.setRowSelectionInterval(row, row);
                }
                if (e.isPopupTrigger()) {
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
            @Override public void mousePressed(java.awt.event.MouseEvent e) { maybeShowPopup(e); }
            @Override public void mouseReleased(java.awt.event.MouseEvent e) { maybeShowPopup(e); }
        });

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteTask());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadTasks());
        editButton.addActionListener(e -> {
            int row = taskTable.getSelectedRow();
            if (row >= 0) {
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                String priorityCell = String.valueOf(tableModel.getValueAt(row, 2));
                try {
                    // Try enum name first (e.g., HIGH)
                    priorityBox.setSelectedItem(Priority.valueOf(priorityCell));
                } catch (IllegalArgumentException ex) {
                    // Fallback for display values (e.g., High)
                    priorityBox.setSelectedItem(Priority.valueOf(priorityCell.toUpperCase()));
                }
                deadlineField.setText(tableModel.getValueAt(row, 3).toString());
                durationField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        saveButton.addActionListener(e -> updateTask());
        completeButton.addActionListener(e -> markComplete());

        loadTasks();
    }

    private void addTask() {
        try {
            String name = nameField.getText();
            Priority priority = (Priority) priorityBox.getSelectedItem();
            String deadlineStr = deadlineField.getText();
            LocalDate deadline = null;
            if (!deadlineStr.isEmpty()) {
                try {
                    deadline = LocalDate.parse(deadlineStr);
                } catch (Exception pe) {
                    JOptionPane.showMessageDialog(this, "Invalid date. Use YYYY-MM-DD.");
                    return;
                }
            }
            int duration;
            try {
                duration = Integer.parseInt(durationField.getText());
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Duration must be a number (minutes).");
                return;
            }
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Task name is required.");
                return;
            }

            Task task = new Task(0, name, priority, deadline, duration);
            taskService.createTask(task);
            
            JOptionPane.showMessageDialog(this, "Task added successfully!");
            clearFields();
            loadTasks();
            TimetablePanel.requestRefreshAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding task: " + ex.getMessage());
        }
    }

    private void updateTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a task to save updates.");
            return;
        }
        try {
            int id = (int) tableModel.getValueAt(row, 0);
            String name = nameField.getText();
            Priority priority = (Priority) priorityBox.getSelectedItem();
            String deadlineStr = deadlineField.getText();
            LocalDate deadline = null;
            if (!deadlineStr.isEmpty()) {
                try {
                    deadline = LocalDate.parse(deadlineStr);
                } catch (Exception pe) {
                    JOptionPane.showMessageDialog(this, "Invalid date. Use YYYY-MM-DD.");
                    return;
                }
            }
            int duration;
            try {
                duration = Integer.parseInt(durationField.getText());
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Duration must be a number (minutes).");
                return;
            }
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Task name is required.");
                return;
            }

            Task task = new Task(id, name, priority, deadline, duration);
            task.setCompleted(Boolean.parseBoolean(String.valueOf(tableModel.getValueAt(row, 5))));
            taskService.updateTask(task);
            JOptionPane.showMessageDialog(this, "Task updated successfully!");
            loadTasks();
            TimetablePanel.requestRefreshAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating task: " + ex.getMessage());
        }
    }

    private void markComplete() {
        int row = taskTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a task to mark complete.");
            return;
        }
        try {
            int id = (int) tableModel.getValueAt(row, 0);
            taskService.markComplete(id);
            JOptionPane.showMessageDialog(this, "Task marked as complete!");
            loadTasks();
            TimetablePanel.requestRefreshAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error marking complete: " + ex.getMessage());
        }
    }

    private void deleteTask() {
        int row = taskTable.getSelectedRow();
        if (row >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "Delete selected task?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int id = (int) tableModel.getValueAt(row, 0);
                taskService.deleteTask(id);
                JOptionPane.showMessageDialog(this, "Task deleted successfully!");
                loadTasks();
                TimetablePanel.requestRefreshAll();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a task to delete!");
        }
    }

    private void clearFields() {
        nameField.setText("");
        priorityBox.setSelectedIndex(0);
        deadlineField.setText("");
        durationField.setText("");
    }

    private void loadTasks() {
        tableModel.setRowCount(0);
        List<Task> tasks = taskService.getTasks();
        for (Task task : tasks) {
            tableModel.addRow(new Object[]{
                task.getId(),
                task.getName(),
                task.getPriority(),
                task.getDeadline(),
                task.getDuration(),
                task.isCompleted()
            });
        }
    }
}

/*import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class TaskManagerPanel extends JPanel {
    private JTextField nameField;
    private JComboBox<String> priorityBox;
    private JTextField deadlineField;
    private JTable taskTable;
    private DefaultTableModel tableModel;

    public TaskManagerPanel() {
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2));
        formPanel.add(new JLabel("Task Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Priority:"));
        priorityBox = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        formPanel.add(priorityBox);

        formPanel.add(new JLabel("Deadline:"));
        deadlineField = new JTextField();
        formPanel.add(deadlineField);

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        tableModel = new DefaultTableModel(new Object[]{"Name", "Priority", "Deadline"}, 0);
        taskTable = new JTable(tableModel);

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(taskTable), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String priority = (String) priorityBox.getSelectedItem();
            String deadline = deadlineField.getText();
            tableModel.addRow(new Object[]{name, priority, deadline});
        });

        deleteButton.addActionListener(e -> {
            int row = taskTable.getSelectedRow();
            if (row >= 0) tableModel.removeRow(row);
        });

        clearButton.addActionListener(e -> {
            nameField.setText("");
            deadlineField.setText("");
            priorityBox.setSelectedIndex(0);
        });

        editButton.addActionListener(e -> {
            int row = taskTable.getSelectedRow();
            if (row >= 0) {
                tableModel.setValueAt(nameField.getText(), row, 0);
                tableModel.setValueAt(priorityBox.getSelectedItem(), row, 1);
                tableModel.setValueAt(deadlineField.getText(), row, 2);
            }
        });
    }
}
*/