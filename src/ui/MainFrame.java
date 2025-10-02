package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel navigationPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    public MainFrame() {
        setTitle("Task Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Navigation Panel
        navigationPanel = new JPanel();
        navigationPanel.setLayout(new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        navigationPanel.setPreferredSize(new Dimension(200, 600));
        navigationPanel.setBackground(new Color(240, 240, 240));
        
        JLabel titleLabel = new JLabel("Navigation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        navigationPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        navigationPanel.add(titleLabel);
        navigationPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        String[] menuItems = {"Task Manager", "Task Dashboard", "Pomodoro Timer", 
                              "Timetable", "Task History", "Productivity"};
        
        for (String item : menuItems) {
            JButton button = new JButton(item);
            button.setMaximumSize(new Dimension(180, 40));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.addActionListener(e -> showPanel(item));
            navigationPanel.add(button);
            navigationPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        // Content Panel with CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.add(new TaskManagerPanel(), "Task Manager");
        contentPanel.add(new TaskDashboardPanel(), "Task Dashboard");
        contentPanel.add(new PomodoroPanel(), "Pomodoro Timer");
        contentPanel.add(new TimetablePanel(), "Timetable");
        contentPanel.add(new TaskHistoryPanel(), "Task History");
        contentPanel.add(new ProductivityPanel(), "Productivity");

        add(navigationPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private void showPanel(String panelName) {
        cardLayout.show(contentPanel, panelName);
    }
}

/*import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel navigationPanel;
    private JPanel contentPanel;

    public MainFrame() {
        setTitle("Main Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        navigationPanel = new JPanel();
        navigationPanel.setLayout(new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        JButton taskManagerButton = new JButton("Task Manager");

        navigationPanel.add(taskManagerButton);

        contentPanel = new JPanel(new BorderLayout());

        add(navigationPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        taskManagerButton.addActionListener(e -> {
            contentPanel.removeAll();
            contentPanel.add(new TaskManagerPanel(), BorderLayout.CENTER);
            contentPanel.revalidate();
            contentPanel.repaint();
        });
    }
}
*/