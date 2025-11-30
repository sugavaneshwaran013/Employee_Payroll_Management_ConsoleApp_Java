import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AttendanceService {
    AttendanceDAO dao = new AttendanceDAO();
    Scanner sc = new Scanner(System.in);

    public void markAttendance() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            sc.nextLine();
            System.out.print("Enter Date (DD-MM-YYYY): ");
            String inputDate = sc.nextLine();

            SimpleDateFormat inFormat = new SimpleDateFormat("dd-MM-yyyy");
            SimpleDateFormat outFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date dateObj = inFormat.parse(inputDate);
            String sqlDate = outFormat.format(dateObj);

            System.out.print("Status (Present/Absent/Leave/Late): ");
            String status = sc.nextLine();

            System.out.print("Check-in Time (HH:MM): ");
            String in = sc.nextLine();

            System.out.print("Check-out Time (HH:MM): ");
            String out = sc.nextLine();

            System.out.print("Total Hours: ");
            int hours = sc.nextInt();

            Attendance a = new Attendance(id, sqlDate, status, in, out, hours);
            dao.markAttendance(a);

        } catch (Exception e) {
            System.out.println("Attendance Error: " + e.getMessage());
        }
    }

    public void viewAttendance() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        var list = dao.getAttendanceByEmployee(id);

        for (Attendance a : list) {
            System.out.println(a.getDate() + " - " + a.getStatus() + " - " + a.getTotalHours() + " hrs");
        }
    }
}
