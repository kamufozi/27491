package _27491.q2;

public class Flight extends Airline{
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, String createdDate, String updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {

        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail);

        if (flightNumber == null || flightNumber.isEmpty()) {
            throw new IllegalArgumentException("Flight number cannot be empty.");
        }
        if (departure == null || departure.isEmpty()) {
            throw new IllegalArgumentException("Departure cannot be empty.");
        }
        if (destination == null || destination.isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty.");
        }
        if (!isValidPositivePrice(baseFare)) {
            throw new IllegalArgumentException("Base fare must be > 0.");
        }

        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    private boolean isValidPositivePrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price)) return false;
        return price > 0.0;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }

    @Override
    public String toString() {
        return super.toString() +
                ", FlightNumber: " + flightNumber +
                ", Departure: " + departure +
                ", Destination: " + destination +
                ", BaseFare: " + String.format("%.2f", baseFare);
    }
}
