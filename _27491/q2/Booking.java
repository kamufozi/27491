package _27491.q2;

public class Booking extends Passenger{
    private String bookingDate;
    private String seatNumber;
    private String travelClass;

    public Booking(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   String bookingDate, String seatNumber, String travelClass) {

        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact);

        if (bookingDate == null || bookingDate.isEmpty()) {
            throw new IllegalArgumentException("Booking date cannot be empty.");
        }
        if (seatNumber == null || seatNumber.isEmpty()) {
            throw new IllegalArgumentException("Seat number cannot be empty.");
        }
        if (!isValidTravelClass(travelClass)) {
            throw new IllegalArgumentException("Travel class must be 'Economy', 'Business', or 'First'.");
        }

        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }

    private boolean isValidTravelClass(String travelClass) {
        return travelClass != null &&
                (travelClass.equals("Economy") || travelClass.equals("Business") || travelClass.equals("First"));
    }

    public String getBookingDate() { return bookingDate; }
    public String getSeatNumber() { return seatNumber; }
    public String getTravelClass() { return travelClass; }

    @Override
    public String toString() {
        return super.toString() +
                ", BookingDate: " + bookingDate +
                ", Seat: " + seatNumber +
                ", Class: " + travelClass;
    }
}
