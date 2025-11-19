package _27491.q2;

import java.util.Scanner;

public class Main {
    private static boolean isValidDate(String date) {
        if (date == null || date.length() != 10) return false;
        if (date.charAt(2) != '/' || date.charAt(5) != '/') return false;

        String dayStr = date.substring(0, 2);
        String monthStr = date.substring(3, 5);
        String yearStr = date.substring(6, 10);

        for (int i = 0; i < dayStr.length(); i++) {
            if (dayStr.charAt(i) < '0' || dayStr.charAt(i) > '9') return false;
        }
        for (int i = 0; i < monthStr.length(); i++) {
            if (monthStr.charAt(i) < '0' || monthStr.charAt(i) > '9') return false;
        }
        for (int i = 0; i < yearStr.length(); i++) {
            if (yearStr.charAt(i) < '0' || yearStr.charAt(i) > '9') return false;
        }

        int day = Integer.parseInt(dayStr);
        int month = Integer.parseInt(monthStr);
        int year = Integer.parseInt(yearStr);

        if (year < 1900 || year > 2100) return false;
        if (month < 1 || month > 12) return false;

        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (month == 2 && isLeapYear(year)) {
            return day >= 1 && day <= 29;
        }

        return day >= 1 && day <= daysInMonth[month - 1];
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentID = "27491";

        try {
            System.out.println(studentID + ":Starting Flight Booking System...");

            int id;
            while (true) {
                System.out.print(studentID + ":Enter ID (must be number > 0): ");
                String input = scanner.nextLine();
                try {
                    id = Integer.parseInt(input);
                    if (id > 0) break;
                    else System.out.println(studentID + ":ID must be greater than 0.");
                } catch (Exception e) {
                    System.out.println(studentID + ":Invalid input. Please enter a valid number.");
                }
            }

            String createdDate;
            while (true) {
                System.out.print(studentID + ":Enter Created Date (DD/MM/YYYY): ");
                createdDate = scanner.nextLine();
                if (!createdDate.isEmpty() && isValidDate(createdDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String updatedDate;
            while (true) {
                System.out.print(studentID + ":Enter Updated Date (DD/MM/YYYY): ");
                updatedDate = scanner.nextLine();
                if (!updatedDate.isEmpty() && isValidDate(updatedDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String airportName;
            while (true) {
                System.out.print(studentID + ":Enter Airport Name: ");
                airportName = scanner.nextLine();
                if (!airportName.isEmpty()) break;
                System.out.println(studentID + ":Airport name cannot be empty.");
            }

            String airportCode;
            while (true) {
                System.out.print(studentID + ":Enter Airport Code (3 uppercase letters): ");
                airportCode = scanner.nextLine();
                if (airportCode.length() == 3) {
                    boolean valid = true;
                    for (int i = 0; i < airportCode.length(); i++) {
                        char c = airportCode.charAt(i);
                        if (c < 'A' || c > 'Z') {
                            valid = false;
                            break;
                        }
                    }
                    if (valid) break;
                }
                System.out.println(studentID + ":Airport code must be exactly 3 uppercase letters.");
            }

            String airportLocation;
            while (true) {
                System.out.print(studentID + ":Enter Airport Location: ");
                airportLocation = scanner.nextLine();
                if (!airportLocation.isEmpty()) break;
                System.out.println(studentID + ":Airport location cannot be empty.");
            }

            String airlineName;
            while (true) {
                System.out.print(studentID + ":Enter Airline Name: ");
                airlineName = scanner.nextLine();
                if (!airlineName.isEmpty()) break;
                System.out.println(studentID + ":Airline name cannot be empty.");
            }

            String airlineCode;
            while (true) {
                System.out.print(studentID + ":Enter Airline Code (2-4 letters): ");
                airlineCode = scanner.nextLine();
                if (airlineCode.length() >= 2 && airlineCode.length() <= 4) {
                    boolean valid = true;
                    for (int i = 0; i < airlineCode.length(); i++) {
                        char c = airlineCode.charAt(i);
                        if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                            valid = false;
                            break;
                        }
                    }
                    if (valid) break;
                }
                System.out.println(studentID + ":Airline code must be 2-4 letters.");
            }

            String airlineEmail;
            while (true) {
                System.out.print(studentID + ":Enter Airline Contact Email: ");
                airlineEmail = scanner.nextLine();
                if (!airlineEmail.isEmpty() && airlineEmail.contains("@")) break;
                System.out.println(studentID + ":Invalid email. Must contain '@'.");
            }

            String flightNumber;
            while (true) {
                System.out.print(studentID + ":Enter Flight Number: ");
                flightNumber = scanner.nextLine();
                if (!flightNumber.isEmpty()) break;
                System.out.println(studentID + ":Flight number cannot be empty.");
            }

            String departure;
            while (true) {
                System.out.print(studentID + ":Enter Departure: ");
                departure = scanner.nextLine();
                if (!departure.isEmpty()) break;
                System.out.println(studentID + ":Departure cannot be empty.");
            }

            String destination;
            while (true) {
                System.out.print(studentID + ":Enter Destination: ");
                destination = scanner.nextLine();
                if (!destination.isEmpty()) break;
                System.out.println(studentID + ":Destination cannot be empty.");
            }

            double baseFare;
            while (true) {
                System.out.print(studentID + ":Enter Base Fare (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    baseFare = Double.parseDouble(input);
                    if (Double.isNaN(baseFare) || Double.isInfinite(baseFare)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (baseFare > 0.0) break;
                    else System.out.println(studentID + ":Base fare must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value for base fare.");
                }
            }

            String pilotName;
            while (true) {
                System.out.print(studentID + ":Enter Pilot Name: ");
                pilotName = scanner.nextLine();
                if (!pilotName.isEmpty()) break;
                System.out.println(studentID + ":Pilot name cannot be empty.");
            }

            String licenseNumber;
            while (true) {
                System.out.print(studentID + ":Enter License Number: ");
                licenseNumber = scanner.nextLine();
                if (!licenseNumber.isEmpty()) break;
                System.out.println(studentID + ":License number cannot be empty.");
            }

            int experienceYears;
            while (true) {
                System.out.print(studentID + ":Enter Experience Years (must be >= 2): ");
                String input = scanner.nextLine();
                try {
                    experienceYears = Integer.parseInt(input);
                    if (experienceYears >= 2) break;
                    else System.out.println(studentID + ":Experience years must be >= 2.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String crewName;
            while (true) {
                System.out.print(studentID + ":Enter Crew Name: ");
                crewName = scanner.nextLine();
                if (!crewName.isEmpty()) break;
                System.out.println(studentID + ":Crew name cannot be empty.");
            }

            String role;
            while (true) {
                System.out.print(studentID + ":Enter Role: ");
                role = scanner.nextLine();
                if (!role.isEmpty()) break;
                System.out.println(studentID + ":Role cannot be empty.");
            }

            String shift;
            while (true) {
                System.out.print(studentID + ":Enter Shift (Day/Night): ");
                shift = scanner.nextLine();
                if (shift != null && (shift.equals("Day") || shift.equals("Night"))) break;
                System.out.println(studentID + ":Shift must be 'Day' or 'Night'.");
            }

            String passengerName;
            while (true) {
                System.out.print(studentID + ":Enter Passenger Name: ");
                passengerName = scanner.nextLine();
                if (!passengerName.isEmpty()) break;
                System.out.println(studentID + ":Passenger name cannot be empty.");
            }

            int age;
            while (true) {
                System.out.print(studentID + ":Enter Age (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    age = Integer.parseInt(input);
                    if (age > 0) break;
                    else System.out.println(studentID + ":Age must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String gender;
            while (true) {
                System.out.print(studentID + ":Enter Gender (Male/Female/Other): ");
                gender = scanner.nextLine();
                if (gender != null && (gender.equals("Male") || gender.equals("Female") || gender.equals("Other"))) break;
                System.out.println(studentID + ":Gender must be 'Male', 'Female', or 'Other'.");
            }

            String contact;
            while (true) {
                System.out.print(studentID + ":Enter Contact: ");
                contact = scanner.nextLine();
                if (!contact.isEmpty()) break;
                System.out.println(studentID + ":Contact cannot be empty.");
            }

            String bookingDate;
            while (true) {
                System.out.print(studentID + ":Enter Booking Date (DD/MM/YYYY): ");
                bookingDate = scanner.nextLine();
                if (!bookingDate.isEmpty() && isValidDate(bookingDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String seatNumber;
            while (true) {
                System.out.print(studentID + ":Enter Seat Number: ");
                seatNumber = scanner.nextLine();
                if (!seatNumber.isEmpty()) break;
                System.out.println(studentID + ":Seat number cannot be empty.");
            }

            String travelClass;
            while (true) {
                System.out.print(studentID + ":Enter Travel Class (Economy/Business/First): ");
                travelClass = scanner.nextLine();
                if (travelClass != null && (travelClass.equals("Economy") || travelClass.equals("Business") || travelClass.equals("First"))) break;
                System.out.println(studentID + ":Travel class must be 'Economy', 'Business', or 'First'.");
            }

            String paymentDate;
            while (true) {
                System.out.print(studentID + ":Enter Payment Date (DD/MM/YYYY): ");
                paymentDate = scanner.nextLine();
                if (!paymentDate.isEmpty() && isValidDate(paymentDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String paymentMethod;
            while (true) {
                System.out.print(studentID + ":Enter Payment Method: ");
                paymentMethod = scanner.nextLine();
                if (!paymentMethod.isEmpty()) break;
                System.out.println(studentID + ":Payment method cannot be empty.");
            }

            double amountPaid;
            while (true) {
                System.out.print(studentID + ":Enter Amount Paid (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    amountPaid = Double.parseDouble(input);
                    if (Double.isNaN(amountPaid) || Double.isInfinite(amountPaid)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (amountPaid > 0.0) break;
                    else System.out.println(studentID + ":Amount paid must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value for amount paid.");
                }
            }

            String ticketNumber;
            while (true) {
                System.out.print(studentID + ":Enter Ticket Number: ");
                ticketNumber = scanner.nextLine();
                if (!ticketNumber.isEmpty()) break;
                System.out.println(studentID + ":Ticket number cannot be empty.");
            }

            String issueDate;
            while (true) {
                System.out.print(studentID + ":Enter Issue Date (DD/MM/YYYY): ");
                issueDate = scanner.nextLine();
                if (!issueDate.isEmpty() && isValidDate(issueDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            Ticket ticket = null;
            try {
                ticket = new Ticket(
                        id, createdDate, updatedDate,
                        airportName, airportCode, airportLocation,
                        airlineName, airlineCode, airlineEmail,
                        flightNumber, departure, destination, baseFare,
                        pilotName, licenseNumber, experienceYears,
                        crewName, role, shift,
                        passengerName, age, gender, contact,
                        bookingDate, seatNumber, travelClass,
                        paymentDate, paymentMethod, amountPaid,
                        ticketNumber, issueDate
                );
            } catch (IllegalArgumentException ex) {
                System.out.println(studentID + ":\nERROR while creating Ticket: " + ex.getMessage());
                System.out.println(studentID + ":Please re-run the program and enter valid data.");
                scanner.close();
                return;
            }

            System.out.println(studentID + ":\n\n===== ALL INSERTED DATA =====");
            System.out.println(studentID + ":" + ticket.toString());

            System.out.println(studentID + ":\n----- FARE CALCULATION -----");
            ticket.calculateFare();

        } catch (Exception ex) {
            System.out.println(studentID + ":\nUNEXPECTED ERROR: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}
