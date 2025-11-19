package _27491.q4;

public class Supplier extends Department{
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, String createdDate, String updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode);

        if (supplierName == null || supplierName.isEmpty()) {
            throw new IllegalArgumentException("Supplier name cannot be empty.");
        }
        if (!isValidTIN(supplierTIN)) {
            throw new IllegalArgumentException("Supplier TIN must be exactly 9 digits.");
        }
        if (!isValidPhone(contact)) {
            throw new IllegalArgumentException("Contact must be exactly 10 digits.");
        }

        this.supplierName = supplierName;
        this.supplierTIN = supplierTIN;
        this.contact = contact;
    }

    private boolean isValidTIN(String tin) {
        if (tin == null || tin.length() != 9) return false;
        for (int i = 0; i < tin.length(); i++) {
            if (tin.charAt(i) < '0' || tin.charAt(i) > '9') return false;
        }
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
    public String getSupplierTIN() { return supplierTIN; }
    public String getContact() { return contact; }

    @Override
    public String toString() {
        return super.toString() +
                ", Supplier: " + supplierName +
                ", SupplierTIN: " + supplierTIN +
                ", Contact: " + contact;
    }
}
