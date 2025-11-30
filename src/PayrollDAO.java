import java.sql.*;

public class PayrollDAO {

    public void generatePayroll(Payroll p) {
        String sql = "INSERT INTO payroll(employee_id, present_days, absent_days, basic, hra, allowances, deductions, net_salary) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getEmployeeId());
            ps.setInt(2, p.getPresentDays());
            ps.setInt(3, p.getAbsentDays());
            ps.setDouble(4, p.getBasicSalary());
            ps.setDouble(5, p.getHra());
            ps.setDouble(6, p.getAllowances());
            ps.setDouble(7, p.getDeductions());
            ps.setDouble(8, p.getNetSalary());

            ps.executeUpdate();
            System.out.println("Payroll Generated Successfully!");

        } catch (Exception e) {
            System.out.println("Payroll Error: " + e.getMessage());
        }
    }

    public void viewPayroll(int empId) {
        String sql = "SELECT * FROM payroll WHERE employee_id=? ORDER BY payroll_id DESC LIMIT 1";

        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n---- Payroll Details ----");
                System.out.println("Basic: " + rs.getDouble("basic"));
                System.out.println("HRA: " + rs.getDouble("hra"));
                System.out.println("Allowances: " + rs.getDouble("allowances"));
                System.out.println("Deductions: " + rs.getDouble("deductions"));
                System.out.println("Net Salary: " + rs.getDouble("net_salary"));
            } else {
                System.out.println("No Payroll Found!");
            }

        } catch (Exception e) {
            System.out.println("Fetch Payroll Error: " + e.getMessage());
        }
    }
}
