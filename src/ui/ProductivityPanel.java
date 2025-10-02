package ui;

import javax.swing.*;
import java.awt.*;
import service.TaskService;
import model.Task;
import java.util.List;

public class ProductivityPanel extends JPanel {
    private TaskService taskService;
    
    public ProductivityPanel() {
        taskService = new TaskService();
        setLayout(new BorderLayout());
        
        JLabel title = new JLabel("Productivity Analytics", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);
        
        JTextArea statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JButton refreshButton = new JButton("Refresh Stats");
        refreshButton.addActionListener(e -> updateStats(statsArea));
        
        add(new JScrollPane(statsArea), BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);
        
        updateStats(statsArea);
    }
    
    private void updateStats(JTextArea statsArea) {
        List<Task> tasks = taskService.getTasks();
        int total = tasks.size();
        int completed = 0;
        int highPriority = 0;
        
        for (Task task : tasks) {
            if (task.isCompleted()) completed++;
            if (task.getPriority() == model.Priority.HIGH) highPriority++;
        }
        
        statsArea.setText("Total Tasks: " + total + "\n" +
                         "Completed: " + completed + "\n" +
                         "Pending: " + (total - completed) + "\n" +
                         "High Priority Tasks: " + highPriority + "\n" +
                         "Completion Rate: " + (total > 0 ? (completed * 100 / total) : 0) + "%");
    }
}