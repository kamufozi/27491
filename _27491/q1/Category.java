package _27491.q1;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, String createdDate, String updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        if (categoryName == null || categoryName.isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty.");
        }
        if (!isValidCategoryCode(categoryCode)) {
            throw new IllegalArgumentException("Category code must be alphanumeric and at least 3 characters.");
        }
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    private boolean isValidCategoryCode(String code) {
        if (code == null || code.length() < 3) return false;
        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            if (!(c >= 'A' && c <= 'Z') && !(c >= 'a' && c <= 'z') && !(c >= '0' && c <= '9')) return false;
        }
        return true;
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }

    @Override
    public String toString() {
        return super.toString() + ", Category: " + categoryName + ", Code: " + categoryCode;
    }
}
