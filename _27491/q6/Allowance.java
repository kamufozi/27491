package _27491.q6;

public class Allowance extends Deduction{
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, String createdDate, String updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, String startDate, String endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction,
                     double overtimeHours, double overtimeRate, double bonus) {

        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction);

        if (!isNonNegative(overtimeHours)) {
            throw new IllegalArgumentException("Overtime hours must be >= 0.");
        }
        if (!isNonNegative(overtimeRate)) {
            throw new IllegalArgumentException("Overtime rate must be >= 0.");
        }
        if (!isNonNegative(bonus)) {
            throw new IllegalArgumentException("Bonus must be >= 0.");
        }

        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.bonus = bonus;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public double getOvertimeHours() { return overtimeHours; }
    public double getOvertimeRate() { return overtimeRate; }
    public double getBonus() { return bonus; }

    @Override
    public String toString() {
        return super.toString() +
                ", OvertimeHours: " + String.format("%.2f", overtimeHours) +
                ", OvertimeRate: " + String.format("%.2f", overtimeRate) +
                ", Bonus: " + String.format("%.2f", bonus);
    }
}
