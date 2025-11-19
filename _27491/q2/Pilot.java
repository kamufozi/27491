package _27491.q2;

public class Pilot extends Flight{
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, String createdDate, String updatedDate,
                 String airportName, String code, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {

        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare);

        if (pilotName == null || pilotName.isEmpty()) {
            throw new IllegalArgumentException("Pilot name cannot be empty.");
        }
        if (licenseNumber == null || licenseNumber.isEmpty()) {
            throw new IllegalArgumentException("License number cannot be empty.");
        }
        if (!isValidExperience(experienceYears)) {
            throw new IllegalArgumentException("Experience years must be >= 2.");
        }

        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }

    private boolean isValidExperience(int years) {
        return years >= 2;
    }

    public String getPilotName() { return pilotName; }
    public String getLicenseNumber() { return licenseNumber; }
    public int getExperienceYears() { return experienceYears; }

    @Override
    public String toString() {
        return super.toString() +
                ", Pilot: " + pilotName +
                ", License: " + licenseNumber +
                ", Experience: " + experienceYears + " years";
    }
}
