package dao;

import java.sql.*;
import java.util.*;
import model.TimetableEntry;

public class TimetableEntryDAO {
    
    public void addEntry(TimetableEntry e) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO timetable_entries(timetable_id, task_id, day_of_week, start_time, end_time) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, e.getTimetableId());
        ps.setInt(2, e.getTaskId());
        ps.setString(3, e.getDayOfWeek());
        ps.setString(4, e.getStartTime());
        ps.setString(5, e.getEndTime());
        ps.executeUpdate();
        con.close();
    }

    public List<TimetableEntry> getAllEntries() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM timetable_entries");
        List<TimetableEntry> list = new ArrayList<>();
        while (rs.next()) {
            TimetableEntry e = new TimetableEntry();
            e.setId(rs.getInt("id"));
            e.setTimetableId(rs.getInt("timetable_id"));
            e.setTaskId(rs.getInt("task_id"));
            e.setDayOfWeek(rs.getString("day_of_week"));
            e.setStartTime(rs.getString("start_time"));
            e.setEndTime(rs.getString("end_time"));
            list.add(e);
        }
        con.close();
        return list;
    }

    public void updateEntry(TimetableEntry e) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE timetable_entries SET timetable_id=?, task_id=?, day_of_week=?, start_time=?, end_time=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, e.getTimetableId());
        ps.setInt(2, e.getTaskId());
        ps.setString(3, e.getDayOfWeek());
        ps.setString(4, e.getStartTime());
        ps.setString(5, e.getEndTime());
        ps.setInt(6, e.getId());
        ps.executeUpdate();
        con.close();
    }

    public void deleteEntry(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM timetable_entries WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}


/*import java.sql.*;
import java.util.*;

public class TimetableEntryDAO {
    public void addEntry(TimetableEntry e) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO timetable_entries(timetable_id, task_id, day_of_week, start_time, end_time) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, e.timetableId);
        ps.setInt(2, e.taskId);
        ps.setString(3, e.dayOfWeek);
        ps.setString(4, e.startTime);
        ps.setString(5, e.endTime);
        ps.executeUpdate();
        con.close();
    }

    public List<TimetableEntry> getAllEntries() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM timetable_entries");
        List<TimetableEntry> list = new ArrayList<>();
        while (rs.next()) {
            TimetableEntry e = new TimetableEntry();
            e.id = rs.getInt("id");
            e.timetableId = rs.getInt("timetable_id");
            e.taskId = rs.getInt("task_id");
            e.dayOfWeek = rs.getString("day_of_week");
            e.startTime = rs.getString("start_time");
            e.endTime = rs.getString("end_time");
            list.add(e);
        }
        con.close();
        return list;
    }

    public void updateEntry(TimetableEntry e) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE timetable_entries SET timetable_id=?, task_id=?, day_of_week=?, start_time=?, end_time=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, e.timetableId);
        ps.setInt(2, e.taskId);
        ps.setString(3, e.dayOfWeek);
        ps.setString(4, e.startTime);
        ps.setString(5, e.endTime);
        ps.setInt(6, e.id);
        ps.executeUpdate();
        con.close();
    }

    public void deleteEntry(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM timetable_entries WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
*/