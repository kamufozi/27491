package _27491.q6;

public class PayrollPeriod extends Employee{
    private int month;
    private int year;
    private String startDate;
    private String endDate;

    public PayrollPeriod(int id, String createdDate, String updatedDate,
                         String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String deptName, String deptCode, String managerName,
                         String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                         int month, int year, String startDate, String endDate) {

        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered);

        if (!isValidMonth(month)) {
            throw new IllegalArgumentException("Month must be between 1-12.");
        }
        if (!isValidYear(year)) {
            throw new IllegalArgumentException("Year must be >= 2000.");
        }
        if (startDate == null || startDate.isEmpty()) {
            throw new IllegalArgumentException("Start date cannot be empty.");
        }
        if (endDate == null || endDate.isEmpty()) {
            throw new IllegalArgumentException("End date cannot be empty.");
        }

        this.month = month;
        this.year = year;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    private boolean isValidMonth(int month) {
        return month >= 1 && month <= 12;
    }

    private boolean isValidYear(int year) {
        return year >= 2000;
    }

    public int getMonth() { return month; }
    public int getYear() { return year; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }

    @Override
    public String toString() {
        return super.toString() +
                ", Month: " + month +
                ", Year: " + year +
                ", StartDate: " + startDate +
                ", EndDate: " + endDate;
    }
}
