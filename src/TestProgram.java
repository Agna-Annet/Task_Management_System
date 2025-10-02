/*import java.util.*;
import model.*;
import dao.*;

public class TestProgram {
    public static void main(String[] args) throws Exception {
        TaskDAO taskDAO = new TaskDAO();
        TimetableDAO timetableDAO = new TimetableDAO();
        TimetableEntryDAO entryDAO = new TimetableEntryDAO();
        PomodoroSessionDAO sessionDAO = new PomodoroSessionDAO();

        // --- Task Demo ---
        Task t = new Task();
        t.name = "Math Homework";
        t.description = "Solve problems 1-10";
        t.deadline = "2025-10-05";
        taskDAO.addTask(t);
        System.out.println("All tasks: " + taskDAO.getAllTasks());

        // --- Timetable Demo ---
        Timetable tt = new Timetable();
        tt.name = "Weekly Plan";
        tt.startDate = "2025-10-01";
        tt.endDate = "2025-10-07";
        timetableDAO.addTimetable(tt);
        System.out.println("All timetables: " + timetableDAO.getAllTimetables());

        // --- Timetable Entry Demo ---
        TimetableEntry te = new TimetableEntry();
        te.timetableId = 1; // assumes 1st timetable
        te.taskId = 1;      // assumes 1st task
        te.dayOfWeek = "Monday";
        te.startTime = "10:00";
        te.endTime = "11:00";
        entryDAO.addEntry(te);
        System.out.println("All entries: " + entryDAO.getAllEntries());

        // --- Pomodoro Session Demo ---
        PomodoroSession ps = new PomodoroSession();
        ps.taskId = 1;
        ps.startTime = "10:00";
        ps.endTime = "10:25";
        ps.durationMinutes = 25;
        ps.completed = true;
        sessionDAO.addSession(ps);
        System.out.println("All sessions: " + sessionDAO.getAllSessions());
    }
}

*/