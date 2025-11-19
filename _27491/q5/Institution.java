package _27491.q5;

public class Institution extends Entity{
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, String createdDate, String updatedDate,
                       String institutionName, String code, String address) {

        super(id, createdDate, updatedDate);

        if (institutionName == null || institutionName.isEmpty()) {
            throw new IllegalArgumentException("Institution name cannot be empty.");
        }
        if (!isValidCode(code)) {
            throw new IllegalArgumentException("Code must be at least 3 characters.");
        }
        if (address == null || address.isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }

        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }

    private boolean isValidCode(String code) {
        return code != null && code.length() >= 3;
    }

    public String getInstitutionName() { return institutionName; }
    public String getCode() { return code; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return super.toString() +
                ", Institution: " + institutionName +
                ", Code: " + code +
                ", Address: " + address;
    }
}
