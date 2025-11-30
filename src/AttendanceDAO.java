import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    public void markAttendance(Attendance att) {
        String sql = "INSERT INTO attendance(employee_id, date, status, check_in, check_out, total_hours) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, att.getEmployeeId());
            ps.setString(2, att.getDate());
            ps.setString(3, att.getStatus());
            ps.setString(4, att.getCheckIn());
            ps.setString(5, att.getCheckOut());
            ps.setInt(6, att.getTotalHours());

            ps.executeUpdate();
            System.out.println("Attendance marked successfully!");

        } catch (Exception e) {
            System.out.println("Attendance Error: " + e.getMessage());
        }
    }

    public List<Attendance> getAttendanceByEmployee(int empId) {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE employee_id=?";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Attendance a = new Attendance();
                a.setAttendanceId(rs.getInt("id"));
                a.setEmployeeId(rs.getInt("employee_id"));
                a.setDate(rs.getString("date"));
                a.setStatus(rs.getString("status"));
                a.setCheckIn(rs.getString("check_in"));
                a.setCheckOut(rs.getString("check_out"));
                a.setTotalHours(rs.getInt("total_hours"));
                list.add(a);
            }
        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }
        return list;
    }
}
