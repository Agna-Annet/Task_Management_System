package dao;

import java.sql.*;
import java.util.*;
import model.PomodoroSession;
//import model.SessionType;

public class PomodoroSessionDAO {
    
    public void addSession(PomodoroSession p) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO pomodoro_sessions(task_id, start_time, end_time, duration_minutes, completed) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, p.getTaskId());
        ps.setString(2, p.getStartTime());
        ps.setString(3, p.getEndTime());
        ps.setInt(4, p.getDurationMinutes());
        ps.setBoolean(5, p.isCompleted());
        ps.executeUpdate();
        con.close();
    }

    public List<PomodoroSession> getAllSessions() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM pomodoro_sessions");
        List<PomodoroSession> list = new ArrayList<>();
        while (rs.next()) {
            PomodoroSession p = new PomodoroSession();
            p.setId(rs.getInt("id"));
            p.setTaskId(rs.getInt("task_id"));
            p.setStartTime(rs.getString("start_time"));
            p.setEndTime(rs.getString("end_time"));
            p.setDurationMinutes(rs.getInt("duration_minutes"));
            p.setCompleted(rs.getBoolean("completed"));
            list.add(p);
        }
        con.close();
        return list;
    }

    public void updateSession(PomodoroSession p) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE pomodoro_sessions SET task_id=?, start_time=?, end_time=?, duration_minutes=?, completed=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, p.getTaskId());
        ps.setString(2, p.getStartTime());
        ps.setString(3, p.getEndTime());
        ps.setInt(4, p.getDurationMinutes());
        ps.setBoolean(5, p.isCompleted());
        ps.setInt(6, p.getId());
        ps.executeUpdate();
        con.close();
    }

    public void deleteSession(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM pomodoro_sessions WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}

/*package dao;
import java.sql.*;
import java.util.*;
import model.PomodoroSession;

public class PomodoroSessionDAO {
    public void addSession(PomodoroSession p) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO pomodoro_sessions(task_id, start_time, end_time, duration_minutes, completed) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, p.taskId);
        ps.setString(2, p.startTime);
        ps.setString(3, p.endTime);
        ps.setInt(4, p.durationMinutes);
        ps.setBoolean(5, p.completed);
        ps.executeUpdate();
        con.close();
    }

    public List<PomodoroSession> getAllSessions() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM pomodoro_sessions");
        List<PomodoroSession> list = new ArrayList<>();
        while (rs.next()) {
            PomodoroSession p = new PomodoroSession();
            p.id = rs.getInt("id");
            p.taskId = rs.getInt("task_id");
            p.startTime = rs.getString("start_time");
            p.endTime = rs.getString("end_time");
            p.durationMinutes = rs.getInt("duration_minutes");
            p.completed = rs.getBoolean("completed");
            list.add(p);
        }
        con.close();
        return list;
    }

    public void updateSession(PomodoroSession p) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE pomodoro_sessions SET task_id=?, start_time=?, end_time=?, duration_minutes=?, completed=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, p.taskId);
        ps.setString(2, p.startTime);
        ps.setString(3, p.endTime);
        ps.setInt(4, p.durationMinutes);
        ps.setBoolean(5, p.completed);
        ps.setInt(6, p.id);
        ps.executeUpdate();
        con.close();
    }

    public void deleteSession(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM pomodoro_sessions WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
    */
