package _27491.q3;

public class TaxAssessment extends TaxDeclaration{
    private String assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, String createdDate, String updatedDate,
                         String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String empTIN,
                         String declarationMonth, double totalIncome,
                         String assessmentDate, double assessedTax) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, empTIN,
                declarationMonth, totalIncome);

        if (assessmentDate == null || assessmentDate.isEmpty()) {
            throw new IllegalArgumentException("Assessment date cannot be empty.");
        }
        if (!isNonNegative(assessedTax)) {
            throw new IllegalArgumentException("Assessed tax must be >= 0.");
        }

        this.assessmentDate = assessmentDate;
        this.assessedTax = assessedTax;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public String getAssessmentDate() { return assessmentDate; }
    public double getAssessedTax() { return assessedTax; }

    @Override
    public String toString() {
        return super.toString() +
                ", AssessmentDate: " + assessmentDate +
                ", AssessedTax: " + String.format("%.2f", assessedTax);
    }
}
