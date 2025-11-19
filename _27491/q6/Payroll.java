package _27491.q6;

public class Payroll extends Allowance{
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, String createdDate, String updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {

        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);

        if (!isNonNegative(grossSalary)) {
            throw new IllegalArgumentException("Gross salary must be >= 0.");
        }
        if (!isNonNegative(totalDeductions)) {
            throw new IllegalArgumentException("Total deductions must be >= 0.");
        }
        if (!isNonNegative(netSalary)) {
            throw new IllegalArgumentException("Net salary must be >= 0.");
        }

        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public double getGrossSalary() { return grossSalary; }
    public double getTotalDeductions() { return totalDeductions; }
    public double getNetSalary() { return netSalary; }

    @Override
    public String toString() {
        return super.toString() +
                ", GrossSalary: " + String.format("%.2f", grossSalary) +
                ", TotalDeductions: " + String.format("%.2f", totalDeductions) +
                ", NetSalary: " + String.format("%.2f", netSalary);
    }
}
