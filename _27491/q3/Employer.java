package _27491.q3;

public class Employer extends Taxpayer{
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address);

        if (employerName == null || employerName.isEmpty()) {
            throw new IllegalArgumentException("Employer name cannot be empty.");
        }
        if (!isValidTIN(employerTIN)) {
            throw new IllegalArgumentException("Employer TIN must be exactly 9 digits.");
        }
        if (!isValidPhone(contact)) {
            throw new IllegalArgumentException("Contact must be exactly 10 digits.");
        }

        this.employerName = employerName;
        this.employerTIN = employerTIN;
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

    public String getEmployerName() { return employerName; }
    public String getEmployerTIN() { return employerTIN; }
    public String getContact() { return contact; }

    @Override
    public String toString() {
        return super.toString() +
                ", Employer: " + employerName +
                ", EmployerTIN: " + employerTIN +
                ", Contact: " + contact;
    }
}
