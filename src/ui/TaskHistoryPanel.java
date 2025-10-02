package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import service.TaskService;
import model.Task;
import java.util.List;

public class TaskHistoryPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private TaskService taskService;

    public TaskHistoryPanel() {
        taskService = new TaskService();
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Task Name", "Priority", "Deadline", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        
        JButton refreshButton = new JButton("Refresh History");
        refreshButton.addActionListener(e -> loadHistory());
        
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);
        
        loadHistory();
    }

    public void loadHistory() {
        tableModel.setRowCount(0);
        List<Task> tasks = taskService.getTasks();
        
        for (Task task : tasks) {
            if (task.isCompleted()) {
                tableModel.addRow(new Object[]{
                    task.getId(),
                    task.getName(),
                    task.getPriority(),
                    task.getDeadline(),
                    "Completed"
                });
            }
        }
    }
}


/*import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TaskHistoryPanel extends JPanel {
    private JTable table;  // Make table a field

    public TaskHistoryPanel() {
        setLayout(new BorderLayout());

        // Column headers
        String[] columns = {"Date", "Task", "Status"};

        // Sample placeholder data
        Object[][] data = {
            {"2025-09-27", "Finish UI Design", "Completed"},
            {"2025-09-28", "Write Pomodoro Panel", "Completed"},
        };

        // Initialize JTable
        table = new JTable(new DefaultTableModel(data, columns));
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    
     //* Update the table with new data (e.g., from a database)
     * @param newData 2D Object array containing rows of {Date, Task, Status}
     //
    public void updateTable(Object[][] newData) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);  // Clear existing rows
        for (Object[] row : newData) {
            model.addRow(row);  // Add new rows
        }
    }
}
*/