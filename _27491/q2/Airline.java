package _27491.q2;

public class Airline extends Airport{
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {

        super(id, createdDate, updatedDate, airportName, code, location);

        if (airlineName == null || airlineName.isEmpty()) {
            throw new IllegalArgumentException("Airline name cannot be empty.");
        }
        if (!isValidAirlineCode(airlineCode)) {
            throw new IllegalArgumentException("Airline code must be 2-4 letters.");
        }
        if (!isValidEmail(contactEmail)) {
            throw new IllegalArgumentException("Invalid email format.");
        }

        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    private boolean isValidAirlineCode(String code) {
        if (code == null || code.length() < 2 || code.length() > 4) return false;

        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            if (!(c >= 'A' && c <= 'Z') && !(c >= 'a' && c <= 'z')) return false;
        }
        return true;
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        if (email.startsWith("@") || email.endsWith("@")) return false;
        return true;
    }

    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
    public String getContactEmail() { return contactEmail; }

    @Override
    public String toString() {
        return super.toString() +
                ", Airline: " + airlineName +
                ", AirlineCode: " + airlineCode +
                ", ContactEmail: " + contactEmail;
    }
}
