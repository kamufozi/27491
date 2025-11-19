package _27491.q6;

public class Organization extends Entity{
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, String createdDate, String updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {

        super(id, createdDate, updatedDate);

        if (orgName == null || orgName.isEmpty()) {
            throw new IllegalArgumentException("Organization name cannot be empty.");
        }
        if (!isValidOrgCode(orgCode)) {
            throw new IllegalArgumentException("Organization code must be at least 3 characters.");
        }
        if (!isValidRSSBNumber(rssbNumber)) {
            throw new IllegalArgumentException("RSSB number must be exactly 8 digits.");
        }
        if (!isValidEmail(contactEmail)) {
            throw new IllegalArgumentException("Invalid email format.");
        }

        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    private boolean isValidOrgCode(String code) {
        return code != null && code.length() >= 3;
    }

    private boolean isValidRSSBNumber(String rssbNumber) {
        if (rssbNumber == null || rssbNumber.length() != 8) return false;
        for (int i = 0; i < rssbNumber.length(); i++) {
            if (rssbNumber.charAt(i) < '0' || rssbNumber.charAt(i) > '9') return false;
        }
        return true;
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        if (email.startsWith("@") || email.endsWith("@")) return false;
        return true;
    }

    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }

    @Override
    public String toString() {
        return super.toString() +
                ", Organization: " + orgName +
                ", OrgCode: " + orgCode +
                ", RSSB: " + rssbNumber +
                ", Email: " + contactEmail;
    }
}
