package _27491.q6;

public class Deduction extends SalaryStructure{
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, String createdDate, String updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, String startDate, String endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction) {

        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance);

        if (!isNonNegative(rssbContribution)) {
            throw new IllegalArgumentException("RSSB contribution must be >= 0.");
        }
        if (!isNonNegative(payeTax)) {
            throw new IllegalArgumentException("PAYE tax must be >= 0.");
        }
        if (!isNonNegative(loanDeduction)) {
            throw new IllegalArgumentException("Loan deduction must be >= 0.");
        }

        this.rssbContribution = rssbContribution;
        this.payeTax = payeTax;
        this.loanDeduction = loanDeduction;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public double getRssbContribution() { return rssbContribution; }
    public double getPayeTax() { return payeTax; }
    public double getLoanDeduction() { return loanDeduction; }

    @Override
    public String toString() {
        return super.toString() +
                ", RSSBContribution: " + String.format("%.2f", rssbContribution) +
                ", PAYETax: " + String.format("%.2f", payeTax) +
                ", LoanDeduction: " + String.format("%.2f", loanDeduction);
    }
}
