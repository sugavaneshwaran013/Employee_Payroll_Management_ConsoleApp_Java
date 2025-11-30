import java.util.List;
import java.util.Scanner;

public class MainMenu {

    EmployeeDAO dao = new EmployeeDAO();
    EmployeeService service = new EmployeeService();
    AttendanceService attendanceService = new AttendanceService();
    PayrollService payrollService = new PayrollService();
    Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {
            System.out.println("\n===== Employee Payroll System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");

            // NEW FEATURES
            System.out.println("6. Mark Attendance");
            System.out.println("7. View Attendance");
            System.out.println("8. Generate Payroll");
            System.out.println("9. View Payroll");

            System.out.println("10. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewAll(); break;
                case 3: search(); break;
                case 4: update(); break;
                case 5: delete(); break;

                // NEW
                case 6: markAttendance(); break;
                case 7: viewAttendance(); break;
                case 8: generatePayroll(); break;
                case 9: viewPayroll(); break;

                case 10:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ---------------- existing methods ----------------

    private void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, dept, salary);
        service.calculateSalary(emp);
        dao.insertEmployee(emp);

        System.out.println("Employee Added Successfully!");
    }

    private void viewAll() {
        List<Employee> list = dao.getAllEmployees();
        for (Employee emp : list) {
            System.out.println("\nID: " + emp.getId() +
                    "\nName: " + emp.getName() +
                    "\nDepartment: " + emp.getDepartment() +
                    "\nNet Salary: " + emp.getNetSalary());
            System.out.println("----------------------");
        }
    }

    private void search() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Employee emp = dao.getEmployeeById(id);

        if (emp == null) {
            System.out.println("Employee Not Found!");
        } else {
            System.out.println("Name: " + emp.getName());
            System.out.println("Department: " + emp.getDepartment());
            System.out.println("Basic Salary: " + emp.getBasicSalary());
            System.out.println("Net Salary: " + emp.getNetSalary());
        }
    }

    private void update() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee emp = dao.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Employee Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        emp.setName(sc.nextLine());

        System.out.print("Enter New Department: ");
        emp.setDepartment(sc.nextLine());

        System.out.print("Enter New Basic Salary: ");
        emp.setBasicSalary(sc.nextDouble());

        service.calculateSalary(emp);
        dao.updateEmployee(emp);

        System.out.println("Employee Updated!");
    }

    private void delete() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (dao.deleteEmployee(id))
            System.out.println("Employee Deleted!");
        else
            System.out.println("Employee Not Found!");
    }

    // ---------------- new methods ----------------

    private void markAttendance() {
        attendanceService.markAttendance();
    }

    private void viewAttendance() {
        attendanceService.viewAttendance();
    }

    private void generatePayroll() {
        payrollService.generatePayroll();
    }

    private void viewPayroll() {
        payrollService.viewPayroll();
    }
}
