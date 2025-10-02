package model;

public class PomodoroSession {
    private int id;
    private int taskId;
    private String startTime;
    private String endTime;
    private int durationMinutes;
    private boolean completed;
    private SessionType sessionType;

    public PomodoroSession() {
        this.sessionType = SessionType.WORK;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getTaskId() { return taskId; }
    public void setTaskId(int taskId) { this.taskId = taskId; }
    
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    
    public SessionType getSessionType() { return sessionType; }
    public void setSessionType(SessionType sessionType) { this.sessionType = sessionType; }

    @Override
    public String toString() {
        return id + " | Task:" + taskId + " | " + durationMinutes + " mins | Done? " + completed;
    }
}


/*package model;
public class PomodoroSession {
    int id;
    int taskId;
    String startTime;
    String endTime;
    int durationMinutes;
    boolean completed;

    public String toString() {
        return id + " | Task:" + taskId + " | " + durationMinutes + " mins | Done? " + completed;
    }
}
*/