public class EmployeeService {

    public void calculateSalary(Employee emp) {
        double basic = emp.getBasicSalary();

        double hra = basic * 0.20;
        double da = basic * 0.10;
        double pf = basic * 0.05;
        double net = basic + hra + da - pf;

        emp.setHra(hra);
        emp.setDa(da);
        emp.setPf(pf);
        emp.setNetSalary(net);
    }
}
