package _27491.q3;

public class Taxpayer extends TaxCategory{
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {

        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code);

        if (!isValidTIN(tin)) {
            throw new IllegalArgumentException("TIN must be exactly 9 digits.");
        }
        if (taxpayerName == null || taxpayerName.isEmpty()) {
            throw new IllegalArgumentException("Taxpayer name cannot be empty.");
        }
        if (address == null || address.isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }

        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    private boolean isValidTIN(String tin) {
        if (tin == null || tin.length() != 9) return false;
        for (int i = 0; i < tin.length(); i++) {
            if (tin.charAt(i) < '0' || tin.charAt(i) > '9') return false;
        }
        return true;
    }

    public String getTin() { return tin; }
    public String getTaxpayerName() { return taxpayerName; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return super.toString() +
                ", TIN: " + tin +
                ", Taxpayer: " + taxpayerName +
                ", Address: " + address;
    }
}
