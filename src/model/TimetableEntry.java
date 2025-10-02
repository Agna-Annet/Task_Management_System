package model;

public class TimetableEntry {
    private int id;
    private int timetableId;
    private int taskId;
    private String dayOfWeek;
    private String startTime;
    private String endTime;

    public TimetableEntry() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getTimetableId() { return timetableId; }
    public void setTimetableId(int timetableId) { this.timetableId = timetableId; }
    
    public int getTaskId() { return taskId; }
    public void setTaskId(int taskId) { this.taskId = taskId; }
    
    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    @Override
    public String toString() {
        return id + " | Timetable:" + timetableId + " Task:" + taskId + " " + startTime + "-" + endTime;
    }
}


/*package model;
public class TimetableEntry {
    int id;
    int timetableId;
    int taskId;
    String dayOfWeek;
    String startTime;
    String endTime;

    public String toString() {
        return id + " | Timetable:" + timetableId + " Task:" + taskId + " " + startTime + "-" + endTime;
    }
}
*/