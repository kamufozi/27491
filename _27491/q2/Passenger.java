package _27491.q2;

public class Passenger extends CabinCrew{
    private String passengerName;
    private int age;
    private String gender;
    private String contact;

    public Passenger(int id, String createdDate, String updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {

        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift);

        if (passengerName == null || passengerName.isEmpty()) {
            throw new IllegalArgumentException("Passenger name cannot be empty.");
        }
        if (!isValidAge(age)) {
            throw new IllegalArgumentException("Age must be > 0.");
        }
        if (!isValidGender(gender)) {
            throw new IllegalArgumentException("Gender must be valid.");
        }
        if (contact == null || contact.isEmpty()) {
            throw new IllegalArgumentException("Contact cannot be empty.");
        }

        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    private boolean isValidAge(int age) {
        return age > 0;
    }

    private boolean isValidGender(String gender) {
        return gender != null && (gender.equals("Male") || gender.equals("Female") || gender.equals("Other"));
    }

    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }

    @Override
    public String toString() {
        return super.toString() +
                ", Passenger: " + passengerName +
                ", Age: " + age +
                ", Gender: " + gender +
                ", Contact: " + contact;
    }
}
