package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Comparator;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import dao.TaskDAO;
import model.Task;

public class TimetablePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    // no timetable selector needed for auto-schedule
    private JButton refreshButton;
    private TaskDAO taskDAO;
    private static volatile TimetablePanel lastInstance;

    private static final String[] COLUMNS = {"Time", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
    private static final String[] TIMES = {
        "17:00-18:00", "18:00-19:00", "19:00-20:00",
        "20:00-21:00", "21:00-22:00", "22:00-23:00"
    };

    public TimetablePanel() {
        this.taskDAO = new TaskDAO();

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Weekly Timetable", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(title, BorderLayout.CENTER);

        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                loadAutoSchedule();
            }
        });
        topPanel.add(refreshButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        String[][] data = new String[TIMES.length][COLUMNS.length];
        for (int i = 0; i < TIMES.length; i++) {
            data[i][0] = TIMES[i];
            for (int j = 1; j < COLUMNS.length; j++) {
                data[i][j] = "";
            }
        }

        model = new DefaultTableModel(data, COLUMNS);
        table = new JTable(model);
        table.setRowHeight(30);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadAutoSchedule();
        lastInstance = this;
    }

    private void loadAutoSchedule() {
        try {
            // Reset grid (keep time column)
            for (int i = 0; i < TIMES.length; i++) {
                for (int j = 1; j < COLUMNS.length; j++) {
                    model.setValueAt("", i, j);
                }
            }

            // Reserve dinner slot (19:00-20:00) across all weekdays
            int dinnerRow = indexOfTime("19:00-20:00");
            if (dinnerRow >= 0) {
                for (int col = 1; col < COLUMNS.length; col++) {
                    model.setValueAt("Dinner", dinnerRow, col);
                }
            }

            // Determine today's column
            int todayCol = dayToColumn(todayName());
            if (todayCol < 1) {
                return; // weekend: do nothing
            }

            // Get tasks and filter incomplete
            List<Task> tasks = taskDAO.getAllTasks();
            tasks.removeIf(Task::isCompleted);

            // Sort by urgency: deadline tomorrow first, then nearest upcoming, then nulls last
            LocalDate today = LocalDate.now();
            tasks.sort(new Comparator<Task>() {
                @Override
                public int compare(Task a, Task b) {
                    LocalDate da = a.getDeadline();
                    LocalDate db = b.getDeadline();
                    boolean aTomorrow = da != null && ChronoUnit.DAYS.between(today, da) == 1;
                    boolean bTomorrow = db != null && ChronoUnit.DAYS.between(today, db) == 1;
                    if (aTomorrow && !bTomorrow) return -1;
                    if (!aTomorrow && bTomorrow) return 1;
                    if (da == null && db == null) return 0;
                    if (da == null) return 1;
                    if (db == null) return -1;
                    long adays = ChronoUnit.DAYS.between(today, da);
                    long bdays = ChronoUnit.DAYS.between(today, db);
                    return Long.compare(adays, bdays);
                }
            });

            // Precompute week start/end
            LocalDate weekStart = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            LocalDate weekEnd = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));

            // Track next free row per column (1..5)
            int[] nextRow = new int[6]; // index by column
            for (int c = 1; c <= 5; c++) nextRow[c] = 0;

            // Helper to advance row skipping dinner
            java.util.function.IntUnaryOperator advanceRow = (current) -> {
                int r = current;
                if (r == dinnerRow) r++;
                return r;
            };

            for (Task t : tasks) {
                int minutes = Math.max(1, t.getDuration());
                int slotsNeeded = Math.max(1, (int) Math.ceil(minutes / 60.0));

                // Determine latest allowed date: day before deadline, clamped to this week
                LocalDate latestDate = (t.getDeadline() != null) ? t.getDeadline().minusDays(1) : weekEnd;
                if (latestDate.isAfter(weekEnd)) latestDate = weekEnd;
                if (latestDate.isBefore(weekStart)) continue; // cannot schedule this week

                // Walk backward from latestDate to weekStart, filling slots on the actual weekday columns
                LocalDate date = latestDate;
                while (slotsNeeded > 0 && !date.isBefore(weekStart)) {
                    DayOfWeek dow = date.getDayOfWeek();
                    int col;
                    switch (dow) {
                        case MONDAY: col = 1; break;
                        case TUESDAY: col = 2; break;
                        case WEDNESDAY: col = 3; break;
                        case THURSDAY: col = 4; break;
                        case FRIDAY: col = 5; break;
                        default: col = -1; // weekend
                    }

                    if (col >= 1) {
                        while (slotsNeeded > 0 && nextRow[col] < TIMES.length) {
                            nextRow[col] = advanceRow.applyAsInt(nextRow[col]);
                            if (nextRow[col] >= TIMES.length) break;

                            if (model.getValueAt(nextRow[col], col) == null || String.valueOf(model.getValueAt(nextRow[col], col)).isEmpty()) {
                                model.setValueAt(t.getName(), nextRow[col], col);
                                nextRow[col]++;
                                slotsNeeded--;
                            } else {
                                nextRow[col]++;
                            }
                        }
                    }

                    date = date.minusDays(1);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error generating timetable: " + ex.getMessage());
        }
    }

    private int dayToColumn(String day) {
        if (day == null) return -1;
        switch (day.trim().toLowerCase()) {
            case "monday": return 1;
            case "tuesday": return 2;
            case "wednesday": return 3;
            case "thursday": return 4;
            case "friday": return 5;
            default: return -1;
        }
    }

    private String todayName() {
        DayOfWeek dow = LocalDate.now().getDayOfWeek();
        switch (dow) {
            case MONDAY: return "Monday";
            case TUESDAY: return "Tuesday";
            case WEDNESDAY: return "Wednesday";
            case THURSDAY: return "Thursday";
            case FRIDAY: return "Friday";
            default: return null; // weekend
        }
    }

    private int indexOfTime(String key) {
        for (int i = 0; i < TIMES.length; i++) {
            if (TIMES[i].equalsIgnoreCase(key)) return i;
        }
        return -1;
    }

    // no timeToRow: auto-scheduling fills by index

    public static void requestRefreshAll() {
        if (lastInstance != null) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    lastInstance.loadAutoSchedule();
                }
            });
        }
    }
}

/*import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TimetablePanel extends JPanel {

    public TimetablePanel() {
        setLayout(new BorderLayout());

        // Column headers: Time + Days
        String[] columns = {"Time", "Mon", "Tue", "Wed", "Thu", "Fri"};

        // Time slots (you can expand as needed)
        String[] times = {
                "9:00-10:00", "10:00-11:00", "11:00-12:00",
                "12:00-1:00", "1:00-2:00", "2:00-3:00", "3:00-4:00"
        };

        // Initialize empty data
        String[][] data = new String[times.length][columns.length];
        for (int i = 0; i < times.length; i++) {
            data[i][0] = times[i]; // first column = time slot
            for (int j = 1; j < columns.length; j++) {
                data[i][j] = ""; // empty cells for tasks
            }
        }

        // Create table model and JTable
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);

        // Make time column non-editable
        table.getColumnModel().getColumn(0).setCellEditor(null);

        // Optional: set row height
        table.setRowHeight(30);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    // For testing
    public static void main(String[] args) {
        JFrame frame = new JFrame("Timetable");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new TimetablePanel());
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
    */
