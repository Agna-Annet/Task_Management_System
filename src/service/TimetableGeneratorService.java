package service;

import model.Task;
import model.TimetableEntry;
import dao.TaskDAO;
import java.util.*;

public class TimetableGeneratorService {
    private TaskDAO taskDAO;
    
    public TimetableGeneratorService() {
        this.taskDAO = new TaskDAO();
    }
    
    public List<TimetableEntry> generateTimetable() {
        List<TimetableEntry> entries = new ArrayList<>();
        
        try {
            List<Task> tasks = taskDAO.getAllTasks();
            
            // Sort by priority and deadline
            tasks.sort((t1, t2) -> {
                int priorityCompare = t1.getPriority().getValue() - t2.getPriority().getValue();
                if (priorityCompare != 0) return priorityCompare;
                if (t1.getDeadline() != null && t2.getDeadline() != null) {
                    return t1.getDeadline().compareTo(t2.getDeadline());
                }
                return 0;
            });
            
            // Generate time slots
            String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
            int startHour = 9;
            //int taskIndex = 0;
            
            for (String day : days) {
                int currentHour = startHour;
                for (int i = 0; i < tasks.size() && currentHour < 17; i++) {
                    Task task = tasks.get(i);
                    
                    TimetableEntry entry = new TimetableEntry();
                    entry.setTaskId(task.getId());
                    entry.setDayOfWeek(day);
                    entry.setStartTime(currentHour + ":00");
                    entry.setEndTime((currentHour + 1) + ":00");
                    entries.add(entry);
                    
                    currentHour++;
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return entries;
    }
}
