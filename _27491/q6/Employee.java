package _27491.q6;

public class Employee extends Department{
    private String employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, String createdDate, String updatedDate,
                    String orgName, String orgCode, String rssbNumber, String contactEmail,
                    String deptName, String deptCode, String managerName,
                    String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {

        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName);

        if (!isValidEmployeeID(employeeID)) {
            throw new IllegalArgumentException("Employee ID must be >= 1000.");
        }
        if (fullName == null || fullName.isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be empty.");
        }
        if (position == null || position.isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty.");
        }
        if (!isValidSalary(baseSalary)) {
            throw new IllegalArgumentException("Base salary must be > 0.");
        }

        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    private boolean isValidEmployeeID(String employeeID) {
        if (employeeID == null || employeeID.isEmpty()) return false;
        try {
            int id = Integer.parseInt(employeeID);
            return id >= 1000;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidSalary(double salary) {
        if (Double.isNaN(salary) || Double.isInfinite(salary)) return false;
        return salary > 0.0;
    }

    public String getEmployeeID() { return employeeID; }
    public String getFullName() { return fullName; }
    public String getPosition() { return position; }
    public double getBaseSalary() { return baseSalary; }
    public boolean isRssbRegistered() { return rssbRegistered; }

    @Override
    public String toString() {
        return super.toString() +
                ", EmployeeID: " + employeeID +
                ", FullName: " + fullName +
                ", Position: " + position +
                ", BaseSalary: " + String.format("%.2f", baseSalary) +
                ", RSSBRegistered: " + rssbRegistered;
    }
}
