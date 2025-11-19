package _27491.q3;

public class Payment extends TaxAssessment{
    private String paymentDate;
    private double paymentAmount;

    public Payment(int id, String createdDate, String updatedDate,
                   String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String empTIN,
                   String declarationMonth, double totalIncome,
                   String assessmentDate, double assessedTax,
                   String paymentDate, double paymentAmount) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, empTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax);

        if (paymentDate == null || paymentDate.isEmpty()) {
            throw new IllegalArgumentException("Payment date cannot be empty.");
        }
        if (!isPositive(paymentAmount)) {
            throw new IllegalArgumentException("Payment amount must be > 0.");
        }

        this.paymentDate = paymentDate;
        this.paymentAmount = paymentAmount;
    }

    private boolean isPositive(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value > 0.0;
    }

    public String getPaymentDate() { return paymentDate; }
    public double getPaymentAmount() { return paymentAmount; }

    @Override
    public String toString() {
        return super.toString() +
                ", PaymentDate: " + paymentDate +
                ", PaymentAmount: " + String.format("%.2f", paymentAmount);
    }
}
