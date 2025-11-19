package _27491.q3;

public class TaxCategory extends TaxAuthority{
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, String createdDate, String updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {

        super(id, createdDate, updatedDate, authorityName, region, email);

        if (categoryName == null || categoryName.isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty.");
        }
        if (!isValidRate(rate)) {
            throw new IllegalArgumentException("Rate must be > 0.");
        }
        if (!isValidCode(code)) {
            throw new IllegalArgumentException("Code must be at least 3 characters.");
        }

        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    private boolean isValidRate(double rate) {
        if (Double.isNaN(rate) || Double.isInfinite(rate)) return false;
        return rate > 0.0;
    }

    private boolean isValidCode(String code) {
        return code != null && code.length() >= 3;
    }

    public String getCategoryName() { return categoryName; }
    public double getRate() { return rate; }
    public String getCode() { return code; }

    @Override
    public String toString() {
        return super.toString() +
                ", Category: " + categoryName +
                ", Rate: " + String.format("%.2f", rate) +
                ", Code: " + code;
    }
}
