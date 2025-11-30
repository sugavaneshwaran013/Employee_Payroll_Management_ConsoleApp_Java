import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public boolean insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getBasicSalary());
            ps.setDouble(5, emp.getHra());
            ps.setDouble(6, emp.getDa());
            ps.setDouble(7, emp.getPf());
            ps.setDouble(8, emp.getNetSalary());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Insert Error: " + e);
            return false;
        }
    }

    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDepartment(rs.getString("department"));
                emp.setBasicSalary(rs.getDouble("basic_salary"));
                emp.setHra(rs.getDouble("hra"));
                emp.setDa(rs.getDouble("da"));
                emp.setPf(rs.getDouble("pf"));
                emp.setNetSalary(rs.getDouble("net_salary"));
                list.add(emp);
            }

        } catch (Exception e) {
            System.out.println("Fetch Error: " + e);
        }
        return list;
    }

    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";
        Employee emp = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDepartment(rs.getString("department"));
                emp.setBasicSalary(rs.getDouble("basic_salary"));
                emp.setHra(rs.getDouble("hra"));
                emp.setDa(rs.getDouble("da"));
                emp.setPf(rs.getDouble("pf"));
                emp.setNetSalary(rs.getDouble("net_salary"));
            }

        } catch (Exception e) {
            System.out.println("Search Error: " + e);
        }

        return emp;
    }

    public boolean updateEmployee(Employee emp) {
        String sql = "UPDATE employees SET name=?, department=?, basic_salary=?, hra=?, da=?, pf=?, net_salary=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getBasicSalary());
            ps.setDouble(4, emp.getHra());
            ps.setDouble(5, emp.getDa());
            ps.setDouble(6, emp.getPf());
            ps.setDouble(7, emp.getNetSalary());
            ps.setInt(8, emp.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update Error: " + e);
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete Error: " + e);
            return false;
        }
    }
}
