package service;

import model.PomodoroSession;
//import model.SessionType;
import dao.PomodoroSessionDAO;
import java.util.List;

public class PomodoroService {
    private int sessionDuration;
    private int completedSessions;
    private PomodoroSessionDAO pomodoroDAO;

    public PomodoroService() {
        this.sessionDuration = 25;
        this.completedSessions = 0;
        this.pomodoroDAO = new PomodoroSessionDAO();
    }

    public PomodoroService(int sessionDuration) {
        this.sessionDuration = sessionDuration;
        this.completedSessions = 0;
        this.pomodoroDAO = new PomodoroSessionDAO();
    }

    public void startSession() {
        System.out.println("Pomodoro session started for " + sessionDuration + " minutes.");
    }

    public void completeSession() {
        completedSessions++;
        System.out.println("Session completed. Total: " + completedSessions);
    }

    public int getCompletedSessions() {
        return completedSessions;
    }
    
    public void saveSession(PomodoroSession session) {
        try {
            pomodoroDAO.addSession(session);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<PomodoroSession> getAllSessions() {
        try {
            return pomodoroDAO.getAllSessions();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

/*package service;

public class PomodoroService {
    private int sessionDuration; // in minutes
    private int completedSessions;

    public PomodoroService(int sessionDuration) {
        this.sessionDuration = sessionDuration;
        this.completedSessions = 0;
    }

    public void startSession() {
        System.out.println("Pomodoro session started for " + sessionDuration + " minutes.");
    }

    public void completeSession() {
        completedSessions++;
        System.out.println("Session completed. Total: " + completedSessions);
    }

    public int getCompletedSessions() {
        return completedSessions;
    }
}
*/