package dao;

import java.sql.*;
import java.util.*;
import model.Timetable;

public class TimetableDAO {
    
    public void addTimetable(Timetable t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO timetables(name, start_date, end_date) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.getName());
        ps.setString(2, t.getStartDate());
        ps.setString(3, t.getEndDate());
        ps.executeUpdate();
        con.close();
    }

    public List<Timetable> getAllTimetables() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM timetables");
        List<Timetable> list = new ArrayList<>();
        while (rs.next()) {
            Timetable t = new Timetable();
            t.setId(rs.getInt("id"));
            t.setName(rs.getString("name"));
            t.setStartDate(rs.getString("start_date"));
            t.setEndDate(rs.getString("end_date"));
            list.add(t);
        }
        con.close();
        return list;
    }

    public void updateTimetable(Timetable t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE timetables SET name=?, start_date=?, end_date=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.getName());
        ps.setString(2, t.getStartDate());
        ps.setString(3, t.getEndDate());
        ps.setInt(4, t.getId());
        ps.executeUpdate();
        con.close();
    }

    public void deleteTimetable(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM timetables WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}

/*import java.sql.*;
import java.util.*;

public class TimetableDAO {
    public void addTimetable(Timetable t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "INSERT INTO timetables(name, start_date, end_date) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.name);
        ps.setString(2, t.startDate);
        ps.setString(3, t.endDate);
        ps.executeUpdate();
        con.close();
    }

    public List<Timetable> getAllTimetables() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM timetables");
        List<Timetable> list = new ArrayList<>();
        while (rs.next()) {
            Timetable t = new Timetable();
            t.id = rs.getInt("id");
            t.name = rs.getString("name");
            t.startDate = rs.getString("start_date");
            t.endDate = rs.getString("end_date");
            list.add(t);
        }
        con.close();
        return list;
    }

    public void updateTimetable(Timetable t) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE timetables SET name=?, start_date=?, end_date=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, t.name);
        ps.setString(2, t.startDate);
        ps.setString(3, t.endDate);
        ps.setInt(4, t.id);
        ps.executeUpdate();
        con.close();
    }

    public void deleteTimetable(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM timetables WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}
*/