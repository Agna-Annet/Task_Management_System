package ui;

import javax.swing.*;
import java.awt.*;
import dao.TaskDAO;
import dao.PomodoroSessionDAO;
import model.Task;
import model.PomodoroSession;
import java.util.List;

public class TaskDashboardPanel extends JPanel {
    private JLabel completedLabel;
    private JLabel pendingLabel;
    private JLabel totalLabel;
    private JLabel pomodoroLabel;
    private JTextArea taskListArea;
    private JButton refreshButton;
    
    private TaskDAO taskDAO;
    private PomodoroSessionDAO pomodoroDAO;

    public TaskDashboardPanel() {
        taskDAO = new TaskDAO();
        pomodoroDAO = new PomodoroSessionDAO();
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Task Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);
        
        // Statistics Panel
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.CENTER);
        
        // Task List Panel
        JPanel taskPanel = createTaskListPanel();
        add(taskPanel, BorderLayout.SOUTH);
        
        // Load initial data
        refreshData();
    }
    
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 15, 15));
        panel.setBorder(BorderFactory.createTitledBorder("Statistics"));
        
        // Total Tasks Card
        totalLabel = new JLabel("Total: 0", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        totalLabel.setOpaque(true);
        totalLabel.setBackground(new Color(200, 220, 255));
        panel.add(totalLabel);
        
        // Completed Tasks Card
        completedLabel = new JLabel("Completed: 0", SwingConstants.CENTER);
        completedLabel.setFont(new Font("Arial", Font.BOLD, 18));
        completedLabel.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        completedLabel.setOpaque(true);
        completedLabel.setBackground(new Color(200, 255, 200));
        panel.add(completedLabel);
        
        // Pending Tasks Card
        pendingLabel = new JLabel("Pending: 0", SwingConstants.CENTER);
        pendingLabel.setFont(new Font("Arial", Font.BOLD, 18));
        pendingLabel.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 2));
        pendingLabel.setOpaque(true);
        pendingLabel.setBackground(new Color(255, 230, 200));
        panel.add(pendingLabel);
        
        // Pomodoro Sessions Card
        pomodoroLabel = new JLabel("Pomodoro: 0", SwingConstants.CENTER);
        pomodoroLabel.setFont(new Font("Arial", Font.BOLD, 18));
        pomodoroLabel.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
        pomodoroLabel.setOpaque(true);
        pomodoroLabel.setBackground(new Color(255, 200, 200));
        panel.add(pomodoroLabel);
        
        return panel;
    }
    
    private JPanel createTaskListPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Recent Tasks"));
        
        taskListArea = new JTextArea(5, 40);
        taskListArea.setEditable(false);
        taskListArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(taskListArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Refresh button
        refreshButton = new JButton("Refresh Dashboard");
        refreshButton.addActionListener(e -> refreshData());
        panel.add(refreshButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Refresh dashboard data from database
     */
    public void refreshData() {
        try {
            // Get all tasks
            List<Task> allTasks = taskDAO.getAllTasks();
            int total = allTasks.size();
            
            // Count completed and pending
            int completed = 0;
            int pending = 0;
            for (Task task : allTasks) {
                if (task.isCompleted()) {
                    completed++;
                } else {
                    pending++;
                }
            }
            
            // Get pomodoro sessions
            List<PomodoroSession> sessions = pomodoroDAO.getAllSessions();
            int pomodoroCount = sessions.size();
            
            // Update labels
            totalLabel.setText("Total: " + total);
            completedLabel.setText("Completed: " + completed);
            pendingLabel.setText("Pending: " + pending);
            pomodoroLabel.setText("Pomodoro: " + pomodoroCount);
            
            // Update task list
            StringBuilder taskText = new StringBuilder();
            taskText.append("ID | Name                    | Priority | Deadline\n");
            taskText.append("---+-------------------------+----------+-----------\n");
            
            int count = 0;
            for (Task task : allTasks) {
                if (count >= 5) break; // Show only first 5 tasks
                
                String name = task.getName();
                if (name.length() > 20) {
                    name = name.substring(0, 17) + "...";
                }
                
                taskText.append(String.format("%-3d| %-23s | %-8s | %s\n",
                    task.getId(),
                    name,
                    task.getPriority(),
                    task.getDeadline() != null ? task.getDeadline().toString() : "N/A"
                ));
                count++;
            }
            
            if (allTasks.isEmpty()) {
                taskText.append("No tasks available. Add tasks using Task Manager.");
            }
            
            taskListArea.setText(taskText.toString());
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Error loading dashboard data: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Manual update method for external calls
     */
    public void updateSummary(int completed, int pending, boolean timetableUpdated) {
        completedLabel.setText("Completed: " + completed);
        pendingLabel.setText("Pending: " + pending);
        totalLabel.setText("Total: " + (completed + pending));
    }
}

/*import javax.swing.*;
import java.awt.*;

public class TaskDashboardPanel extends JPanel {
    private JTextArea area;  // Make JTextArea a field

    public TaskDashboardPanel() {
        setLayout(new BorderLayout());

        JLabel summary = new JLabel("Task Dashboard: Summary Info", SwingConstants.CENTER);
        summary.setFont(new Font("Arial", Font.BOLD, 20));
        add(summary, BorderLayout.NORTH);

        area = new JTextArea("Tasks Completed: 5\nPending: 3\nTimetable Updated: Yes");
        area.setEditable(false);
        add(area, BorderLayout.CENTER);
    }

    // Public method to update the summary
    public void updateSummary(int completed, int pending, boolean timetableUpdated) {
        area.setText("Tasks Completed: " + completed +
                     "\nPending: " + pending +
                     "\nTimetable Updated: " + (timetableUpdated ? "Yes" : "No"));
    }
}
*/