package _27491.q1;

public class Supplier extends Category{
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, String createdDate, String updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        if (supplierName == null || supplierName.isEmpty()) {
            throw new IllegalArgumentException("Supplier name cannot be empty.");
        }
        if (!isValidEmail(supplierEmail)) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (!isValidPhone(supplierPhone)) {
            throw new IllegalArgumentException("Supplier phone must be 10 digits.");
        }
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        if (email.startsWith("@") || email.endsWith("@")) return false;
        return true;
    }

    private boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10) return false;
        for (int i = 0; i < phone.length(); i++) {
            if (phone.charAt(i) < '0' || phone.charAt(i) > '9') return false;
        }
        return true;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getSupplierPhone() { return supplierPhone; }

    @Override
    public String toString() {
        return super.toString() + ", Supplier: " + supplierName + ", Email: " + supplierEmail + ", Phone: " + supplierPhone;
    }
}
