package _27491.q3;

public class TaxRecord extends Payment{
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, String createdDate, String updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String empTIN,
                     String declarationMonth, double totalIncome,
                     String assessmentDate, double assessedTax,
                     String paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, empTIN, declarationMonth, totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);
        if (receiptNo == null || receiptNo.isEmpty()) {
            throw new IllegalArgumentException("Receipt number cannot be empty.");
        }
        if (!isNonNegative(totalTax)) {
            throw new IllegalArgumentException("Total tax must be >= 0.");
        }
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public String getReceiptNo() { return receiptNo; }
    public double getTotalTax() { return totalTax; }

    public void computeTax() {
        double salary = getSalary();
        double rate = getRate();
        double credits = 50000.0;
        double calculatedTax = (salary * rate) - credits;
        if (calculatedTax < 0) calculatedTax = 0;

        System.out.println("27491:========== TAX COMPUTATION ==========");
        System.out.println("27491:Salary: " + String.format("%.2f", salary));
        System.out.println("27491:Tax Rate: " + String.format("%.2f", rate * 100) + "%");
        System.out.println("27491:Tax Credits: " + String.format("%.2f", credits));
        System.out.println("27491:Calculated Tax: " + String.format("%.2f", calculatedTax));
        System.out.println("27491:=====================================");
    }

    @Override
    public String toString() {
        return super.toString() + ", ReceiptNo: " + receiptNo + ", TotalTax: " + String.format("%.2f", totalTax);
    }
}
