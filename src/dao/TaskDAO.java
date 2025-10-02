package dao;

import java.sql.*;
import java.util.*;
import model.Task;
import model.Priority;
import java.time.LocalDate;

public class TaskDAO {
    
    public void addTask(Task t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO tasks(name, priority, deadline, duration, is_completed) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.getName());
        ps.setString(2, t.getPriority().name());
        ps.setDate(3, t.getDeadline() != null ? java.sql.Date.valueOf(t.getDeadline()) : null);
        ps.setInt(4, t.getDuration());
        ps.setBoolean(5, t.isCompleted());
        ps.executeUpdate();
        con.close();
    }

    public List<Task> getAllTasks() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM tasks");
        List<Task> list = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            Priority priority = Priority.valueOf(rs.getString("priority"));
            java.sql.Date deadlineDate = rs.getDate("deadline");
            LocalDate deadline = deadlineDate != null ? deadlineDate.toLocalDate() : null;
            int duration = rs.getInt("duration");
            
            Task t = new Task(id, name, priority, deadline, duration);
            if (rs.getBoolean("is_completed")) {
                t.markComplete();
            }
            list.add(t);
        }
        con.close();
        return list;
    }

    public void updateTask(Task t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE tasks SET name=?, priority=?, deadline=?, duration=?, is_completed=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.getName());
        ps.setString(2, t.getPriority().name());
        ps.setDate(3, t.getDeadline() != null ? java.sql.Date.valueOf(t.getDeadline()) : null);
        ps.setInt(4, t.getDuration());
        ps.setBoolean(5, t.isCompleted());
        ps.setInt(6, t.getId());
        ps.executeUpdate();
        con.close();
    }

    public void deleteTask(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM tasks WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}

/*import java.sql.*;
import java.util.*;

public class TaskDAO {
    public void addTask(Task t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO tasks(name, description, deadline) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.name);
        ps.setString(2, t.description);
        ps.setString(3, t.deadline);
        ps.executeUpdate();
        con.close();
    }

    public List<Task> getAllTasks() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM tasks");
        List<Task> list = new ArrayList<>();
        while (rs.next()) {
            Task t = new Task();
            t.id = rs.getInt("id");
            t.name = rs.getString("name");
            t.description = rs.getString("description");
            t.deadline = rs.getString("deadline");
            list.add(t);
        }
        con.close();
        return list;
    }

    public void updateTask(Task t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE tasks SET name=?, description=?, deadline=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.name);
        ps.setString(2, t.description);
        ps.setString(3, t.deadline);
        ps.setInt(4, t.id);
        ps.executeUpdate();
        con.close();
    }

    public void deleteTask(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM tasks WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
*/