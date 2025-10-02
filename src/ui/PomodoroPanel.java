package ui;

import javax.swing.*;
import java.awt.*;
// no direct event types referenced here
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import dao.PomodoroSessionDAO;
import dao.TaskDAO;
import model.PomodoroSession;
import model.Task;

public class PomodoroPanel extends JPanel {
    private Timer timer;
    private int totalSeconds;
    private int remainingSeconds;
    private String mode = "Pomodoro";
    private JComboBox<TaskItem> taskComboBox;
    private PomodoroSessionDAO pomodoroDAO;
    private TaskDAO taskDAO;
    private LocalDateTime sessionStart;

    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public PomodoroPanel() {
        setPreferredSize(new Dimension(400, 400));

        pomodoroDAO = new PomodoroSessionDAO();
        taskDAO = new TaskDAO();

        timer = new Timer(1000, _tick -> {
            if (remainingSeconds > 0) {
                remainingSeconds--;
                repaint();
            } else {
                timer.stop();
                onSessionFinished();
            }
        });

        setSession(25 * 60, "Pomodoro");

        JButton startBtn = new JButton("Start");
        startBtn.addActionListener(evt -> startSession());

        JButton stopBtn = new JButton("Stop");
        stopBtn.addActionListener(evt -> timer.stop());

        JButton resetBtn = new JButton("Reset");
        resetBtn.addActionListener(evt -> {
            timer.stop();
            remainingSeconds = totalSeconds;
            repaint();
        });

        JButton pomoBtn = new JButton("Pomodoro (25m)");
        pomoBtn.addActionListener(evt -> setSession(25 * 60, "Pomodoro"));

        JButton shortBtn = new JButton("Short Break (5m)");
        shortBtn.addActionListener(evt -> setSession(5 * 60, "Short Break"));

        JButton longBtn = new JButton("Long Break (15m)");
        longBtn.addActionListener(evt -> setSession(15 * 60, "Long Break"));

        JPanel controlPanel = new JPanel();
        controlPanel.add(startBtn);
        controlPanel.add(stopBtn);
        controlPanel.add(resetBtn);

        JPanel sessionPanel = new JPanel();
        sessionPanel.add(pomoBtn);
        sessionPanel.add(shortBtn);
        sessionPanel.add(longBtn);

        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel taskPanel = new JPanel();
        taskPanel.add(new JLabel("Task:"));
        taskComboBox = new JComboBox<>();
        taskPanel.add(taskComboBox);
        JButton reloadTasks = new JButton("Reload Tasks");
        reloadTasks.addActionListener(evt -> loadTasks());
        taskPanel.add(reloadTasks);
        topPanel.add(taskPanel, BorderLayout.WEST);
        topPanel.add(sessionPanel, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.SOUTH);

        loadTasks();
    }

    private void setSession(int seconds, String mode) {
        if (timer != null) {
            timer.stop();
        }
        this.totalSeconds = seconds;
        this.remainingSeconds = seconds;
        this.mode = mode;
        repaint();
    }

    private void startSession() {
        if (taskComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select a task before starting.");
            return;
        }
        sessionStart = LocalDateTime.now();
        timer.start();
    }

    private void onSessionFinished() {
        JOptionPane.showMessageDialog(PomodoroPanel.this, mode + " finished!");
        try {
            TaskItem selected = (TaskItem) taskComboBox.getSelectedItem();
            if (selected == null) return;

            PomodoroSession session = new PomodoroSession();
            session.setTaskId(selected.id);
            session.setStartTime(sessionStart != null ? sessionStart.format(TS) : LocalDateTime.now().minusSeconds(totalSeconds).format(TS));
            session.setEndTime(LocalDateTime.now().format(TS));
            session.setDurationMinutes(totalSeconds / 60);
            session.setCompleted(true);

            pomodoroDAO.addSession(session);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving session: " + ex.getMessage());
        }
    }

    private void loadTasks() {
        try {
            taskComboBox.removeAllItems();
            List<Task> tasks = taskDAO.getAllTasks();
            for (Task t : tasks) {
                if (!t.isCompleted()) {
                    taskComboBox.addItem(new TaskItem(t.getId(), t.getName()));
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading tasks: " + ex.getMessage());
        }
    }

    private static class TaskItem {
        final int id;
        final String name;
        TaskItem(int id, String name) { this.id = id; this.name = name; }
        @Override public String toString() { return name + " (" + id + ")"; }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;
        String time = String.format("%02d:%02d", minutes, seconds);

        g.setColor(Color.LIGHT_GRAY);
        g.fillOval(50, 50, 300, 300);

        g.setColor(new Color(220, 100, 100));
        int angle = (int) ((1.0 - (double) remainingSeconds / totalSeconds) * 360);
        g.fillArc(50, 50, 300, 300, 90, -angle);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = g.getFontMetrics();
        int x = 200 - fm.stringWidth(time) / 2;
        int y = 200 + fm.getAscent() / 2;
        g.drawString(time, x, y);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString(mode, 180, 380);
    }
}

/*import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PomodoroPanel extends JPanel {
    private Timer timer;
    private int totalSeconds;        // session length
    private int remainingSeconds;    // countdown
    private String mode = "Pomodoro"; // keeps track of current mode

    public PomodoroPanel() {
        setPreferredSize(new Dimension(400, 400));

        // Initialize timer first
        timer = new Timer(1000, e -> {
            if (remainingSeconds > 0) {
                remainingSeconds--;
                repaint();
            } else {
                timer.stop();
                JOptionPane.showMessageDialog(PomodoroPanel.this, mode + " finished!");
            }
        });

        // Safe to set session now
        setSession(25 * 60, "Pomodoro");

        // Buttons
        JButton startBtn = new JButton("Start");
        startBtn.addActionListener(e -> timer.start());

        JButton stopBtn = new JButton("Stop");
        stopBtn.addActionListener(e -> timer.stop());

        JButton resetBtn = new JButton("Reset");
        resetBtn.addActionListener(e -> {
            timer.stop();
            remainingSeconds = totalSeconds;
            repaint();
        });

        JButton pomoBtn = new JButton("Pomodoro (25m)");
        pomoBtn.addActionListener(e -> setSession(25 * 60, "Pomodoro"));

        JButton shortBtn = new JButton("Short Break (5m)");
        shortBtn.addActionListener(e -> setSession(5 * 60, "Short Break"));

        JButton longBtn = new JButton("Long Break (15m)");
        longBtn.addActionListener(e -> setSession(15 * 60, "Long Break"));

        // Layout
        JPanel controlPanel = new JPanel();
        controlPanel.add(startBtn);
        controlPanel.add(stopBtn);
        controlPanel.add(resetBtn);

        JPanel sessionPanel = new JPanel();
        sessionPanel.add(pomoBtn);
        sessionPanel.add(shortBtn);
        sessionPanel.add(longBtn);

        setLayout(new BorderLayout());
        add(controlPanel, BorderLayout.SOUTH);
        add(sessionPanel, BorderLayout.NORTH);
    }

    private void setSession(int seconds, String mode) {
        // Stop timer only if it exists
        if (timer != null) {
            timer.stop();
        }
        this.totalSeconds = seconds;
        this.remainingSeconds = seconds;
        this.mode = mode;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;
        String time = String.format("%02d:%02d", minutes, seconds);

        // Circle background
        g.setColor(Color.LIGHT_GRAY);
        g.fillOval(50, 50, 300, 300);

        // Progress arc
        g.setColor(Color.RED);
        int angle = (int) ((1.0 - (double) remainingSeconds / totalSeconds) * 360);
        g.fillArc(50, 50, 300, 300, 90, -angle);

        // Time text
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = g.getFontMetrics();
        int x = 200 - fm.stringWidth(time) / 2;
        int y = 200 + fm.getAscent() / 2;
        g.drawString(time, x, y);

        // Mode label
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString(mode, 180, 380);
    }
}
*/