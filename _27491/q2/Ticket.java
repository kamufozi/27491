package _27491.q2;

public class Ticket extends Payment{
    private String ticketNumber;
    private String issueDate;

    public Ticket(int id, String createdDate, String updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  String bookingDate, String seatNumber, String travelClass,
                  String paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, String issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        if (ticketNumber == null || ticketNumber.isEmpty()) {
            throw new IllegalArgumentException("Ticket number cannot be empty.");
        }
        if (issueDate == null || issueDate.isEmpty()) {
            throw new IllegalArgumentException("Issue date cannot be empty.");
        }
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public String getTicketNumber() { return ticketNumber; }
    public String getIssueDate() { return issueDate; }

    public void calculateFare() {
        double baseFare = getBaseFare();
        double taxes = baseFare * 0.15;
        double discounts = baseFare * 0.05;
        double finalFare = baseFare + taxes - discounts;

        System.out.println("27491:========== TICKET FARE CALCULATION ==========");
        System.out.println("27491:Base Fare: " + String.format("%.2f", baseFare));
        System.out.println("27491:Taxes (15%): " + String.format("%.2f", taxes));
        System.out.println("27491:Discounts (5%): " + String.format("%.2f", discounts));
        System.out.println("27491:Final Fare: " + String.format("%.2f", finalFare));
        System.out.println("27491:=============================================");
    }

    @Override
    public String toString() {
        return super.toString() + ", TicketNumber: " + ticketNumber + ", IssueDate: " + issueDate;
    }
}
