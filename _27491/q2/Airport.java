package _27491.q2;

public class Airport extends Entity{
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location) {

        super(id, createdDate, updatedDate);

        if (airportName == null || airportName.isEmpty()) {
            throw new IllegalArgumentException("Airport name cannot be empty.");
        }
        if (!isValidAirportCode(code)) {
            throw new IllegalArgumentException("Airport code must be exactly 3 uppercase letters.");
        }
        if (location == null || location.isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    private boolean isValidAirportCode(String code) {
        if (code == null || code.length() != 3) return false;

        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c < 'A' || c > 'Z') return false;
        }
        return true;
    }

    public String getAirportName() { return airportName; }
    public String getCode() { return code; }
    public String getLocation() { return location; }

    @Override
    public String toString() {
        return super.toString() +
                ", Airport: " + airportName +
                ", Code: " + code +
                ", Location: " + location;
    }
}
