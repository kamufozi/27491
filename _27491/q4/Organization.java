package _27491.q4;

public class Organization extends Entity{
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, String createdDate, String updatedDate,
                        String orgName, String address, String contactEmail) {

        super(id, createdDate, updatedDate);

        if (orgName == null || orgName.isEmpty()) {
            throw new IllegalArgumentException("Organization name cannot be empty.");
        }
        if (address == null || address.isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        if (!isValidEmail(contactEmail)) {
            throw new IllegalArgumentException("Invalid email format.");
        }

        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        if (email.startsWith("@") || email.endsWith("@")) return false;
        return true;
    }

    public String getOrgName() { return orgName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }

    @Override
    public String toString() {
        return super.toString() +
                ", Organization: " + orgName +
                ", Address: " + address +
                ", Email: " + contactEmail;
    }
}
