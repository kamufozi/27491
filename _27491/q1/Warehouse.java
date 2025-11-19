package _27491.q1;

public class Warehouse extends Entity{
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(int id, String createdDate, String updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        if (warehouseName == null || warehouseName.isEmpty()) {
            throw new IllegalArgumentException("Warehouse name cannot be empty.");
        }
        if (location == null || location.isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }
        if (!isValidPhone(contactNumber)) {
            throw new IllegalArgumentException("Contact number must be exactly 10 digits.");
        }
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    private boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10) return false;
        for (int i = 0; i < phone.length(); i++) {
            if (phone.charAt(i) < '0' || phone.charAt(i) > '9') return false;
        }
        return true;
    }

    public String getWarehouseName() { return warehouseName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }

    @Override
    public String toString() {
        return super.toString() + ", Warehouse: " + warehouseName + ", Location: " + location + ", Phone: " + contactNumber;
    }

}
