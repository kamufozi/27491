package _27491.q3;

public class TaxDeclaration extends Employee{
    private String declarationMonth;
    private double totalIncome;

    public TaxDeclaration(int id, String createdDate, String updatedDate,
                          String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String empTIN,
                          String declarationMonth, double totalIncome) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, empTIN);

        if (declarationMonth == null || declarationMonth.isEmpty()) {
            throw new IllegalArgumentException("Declaration month cannot be empty.");
        }
        if (!isNonNegative(totalIncome)) {
            throw new IllegalArgumentException("Total income must be >= 0.");
        }

        this.declarationMonth = declarationMonth;
        this.totalIncome = totalIncome;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public String getDeclarationMonth() { return declarationMonth; }
    public double getTotalIncome() { return totalIncome; }

    @Override
    public String toString() {
        return super.toString() +
                ", DeclarationMonth: " + declarationMonth +
                ", TotalIncome: " + String.format("%.2f", totalIncome);
    }
}
