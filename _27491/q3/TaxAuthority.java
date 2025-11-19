package _27491.q3;

public class TaxAuthority extends Entity{
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, String createdDate, String updatedDate,
                        String authorityName, String region, String email) {

        super(id, createdDate, updatedDate);

        if (authorityName == null || authorityName.isEmpty()) {
            throw new IllegalArgumentException("Authority name cannot be empty.");
        }
        if (region == null || region.isEmpty()) {
            throw new IllegalArgumentException("Region cannot be empty.");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format.");
        }

        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        if (email.startsWith("@") || email.endsWith("@")) return false;
        return true;
    }

    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return super.toString() +
                ", Authority: " + authorityName +
                ", Region: " + region +
                ", Email: " + email;
    }
}
