package _27491.q3;

public class Employee extends Employer{
    private String employeeName;
    private double salary;
    private String employerTIN;

    public Employee(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String empTIN) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact);

        if (employeeName == null || employeeName.isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }
        if (!isValidSalary(salary)) {
            throw new IllegalArgumentException("Salary must be > 0.");
        }
        if (!isValidTIN(empTIN)) {
            throw new IllegalArgumentException("Employee TIN must be exactly 9 digits.");
        }

        this.employeeName = employeeName;
        this.salary = salary;
        this.employerTIN = empTIN;
    }

    private boolean isValidSalary(double salary) {
        if (Double.isNaN(salary) || Double.isInfinite(salary)) return false;
        return salary > 0.0;
    }

    private boolean isValidTIN(String tin) {
        if (tin == null || tin.length() != 9) return false;
        for (int i = 0; i < tin.length(); i++) {
            if (tin.charAt(i) < '0' || tin.charAt(i) > '9') return false;
        }
        return true;
    }

    public String getEmployeeName() { return employeeName; }
    public double getSalary() { return salary; }
    public String getEmployerTIN() { return employerTIN; }

    @Override
    public String toString() {
        return super.toString() +
                ", Employee: " + employeeName +
                ", Salary: " + String.format("%.2f", salary) +
                ", EmpTIN: " + employerTIN;
    }
}
