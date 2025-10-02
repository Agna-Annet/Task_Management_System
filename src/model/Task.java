package model;

import java.time.LocalDate;

public class Task {
    private int id;
    private String name;
    private Priority priority;
    private LocalDate deadline;
    private boolean isCompleted;
    private int duration;

    public Task() {}

    public Task(int id, String name, Priority priority, LocalDate deadline, int duration) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.deadline = deadline;
        this.isCompleted = false;
        this.duration = duration;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { this.isCompleted = completed; }
    
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public void markComplete() { this.isCompleted = true; }
}
