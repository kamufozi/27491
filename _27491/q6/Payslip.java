package _27491.q6;

public class Payslip extends Payroll{
    private String payslipNumber;
    private String issueDate;

    public Payslip(int id, String createdDate, String updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, String issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);
        if (payslipNumber == null || payslipNumber.isEmpty()) {
            throw new IllegalArgumentException("Payslip number cannot be empty.");
        }
        if (issueDate == null || issueDate.isEmpty()) {
            throw new IllegalArgumentException("Issue date cannot be empty.");
        }
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String getPayslipNumber() { return payslipNumber; }
    public String getIssueDate() { return issueDate; }

    public void generatePayslip() {
        double calculatedRSSB = getBasicPay() * 0.05;
        double calculatedPAYE = calculatePAYE(getGrossSalary());
        double calculatedNetSalary = getGrossSalary() - getTotalDeductions();

        System.out.println("27491:========== PAYSLIP DETAILS ==========");
        System.out.println("27491:Payslip Number: " + payslipNumber);
        System.out.println("27491:Employee: " + getFullName());
        System.out.println("27491:Employee ID: " + getEmployeeID());
        System.out.println("27491:Position: " + getPosition());
        System.out.println("27491:Pay Period: " + getMonth() + "/" + getYear());
        System.out.println("27491:Basic Pay: " + String.format("%.2f", getBasicPay()));
        System.out.println("27491:Gross Salary: " + String.format("%.2f", getGrossSalary()));
        System.out.println("27491:RSSB Contribution (5%): " + String.format("%.2f", calculatedRSSB));
        System.out.println("27491:PAYE Tax: " + String.format("%.2f", calculatedPAYE));
        System.out.println("27491:Total Deductions: " + String.format("%.2f", getTotalDeductions()));
        System.out.println("27491:Net Salary: " + String.format("%.2f", calculatedNetSalary));
        System.out.println("27491:Issue Date: " + issueDate);
        System.out.println("27491:=====================================");
    }

    private double calculatePAYE(double grossSalary) {
        if (grossSalary <= 30000) return 0.0;
        else if (grossSalary <= 100000) return grossSalary * 0.20;
        else return grossSalary * 0.30;
    }

    @Override
    public String toString() {
        return super.toString() + ", PayslipNumber: " + payslipNumber + ", IssueDate: " + issueDate;
    }
}
