import java.util.Scanner;

public class PayrollService {
    PayrollDAO dao = new PayrollDAO();
    Scanner sc = new Scanner(System.in);

    public void generatePayroll() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Present Days: ");
        int present = sc.nextInt();

        System.out.print("Absent Days: ");
        int absent = sc.nextInt();

        System.out.print("Basic Salary: ");
        double basic = sc.nextDouble();

        double hra = basic * 0.20;
        double allowances = basic * 0.10;
        double deductions = absent * 500;

        double net = basic + hra + allowances - deductions;

        Payroll p = new Payroll(id, present, absent, basic, hra, allowances, deductions, net);
        dao.generatePayroll(p);
    }

    public void viewPayroll() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        dao.viewPayroll(id);
    }
}
