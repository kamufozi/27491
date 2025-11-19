package _27491.q5;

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
            System.out.println(studentID + ":Starting Attendance Management System...");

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

            String institutionName;
            while (true) {
                System.out.print(studentID + ":Enter Institution Name: ");
                institutionName = scanner.nextLine();
                if (!institutionName.isEmpty()) break;
                System.out.println(studentID + ":Institution name cannot be empty.");
            }

            String code;
            while (true) {
                System.out.print(studentID + ":Enter Code (>= 3 chars): ");
                code = scanner.nextLine();
                if (code != null && code.length() >= 3) break;
                System.out.println(studentID + ":Code must be at least 3 characters.");
            }

            String address;
            while (true) {
                System.out.print(studentID + ":Enter Address: ");
                address = scanner.nextLine();
                if (!address.isEmpty()) break;
                System.out.println(studentID + ":Address cannot be empty.");
            }

            String departmentName;
            while (true) {
                System.out.print(studentID + ":Enter Department Name: ");
                departmentName = scanner.nextLine();
                if (!departmentName.isEmpty()) break;
                System.out.println(studentID + ":Department name cannot be empty.");
            }

            String departmentHead;
            while (true) {
                System.out.print(studentID + ":Enter Department Head: ");
                departmentHead = scanner.nextLine();
                if (!departmentHead.isEmpty()) break;
                System.out.println(studentID + ":Department head cannot be empty.");
            }

            String courseName;
            while (true) {
                System.out.print(studentID + ":Enter Course Name: ");
                courseName = scanner.nextLine();
                if (!courseName.isEmpty()) break;
                System.out.println(studentID + ":Course name cannot be empty.");
            }

            String courseCode;
            while (true) {
                System.out.print(studentID + ":Enter Course Code: ");
                courseCode = scanner.nextLine();
                if (!courseCode.isEmpty()) break;
                System.out.println(studentID + ":Course code cannot be empty.");
            }

            int credits;
            while (true) {
                System.out.print(studentID + ":Enter Credits (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    credits = Integer.parseInt(input);
                    if (credits > 0) break;
                    else System.out.println(studentID + ":Credits must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String instructorName;
            while (true) {
                System.out.print(studentID + ":Enter Instructor Name: ");
                instructorName = scanner.nextLine();
                if (!instructorName.isEmpty()) break;
                System.out.println(studentID + ":Instructor name cannot be empty.");
            }

            String email;
            while (true) {
                System.out.print(studentID + ":Enter Email: ");
                email = scanner.nextLine();
                if (!email.isEmpty() && email.contains("@")) break;
                System.out.println(studentID + ":Invalid email. Must contain '@'.");
            }

            String phone;
            while (true) {
                System.out.print(studentID + ":Enter Phone (10 digits): ");
                phone = scanner.nextLine();
                if (phone.length() == 10) {
                    boolean digits = true;
                    for (int i = 0; i < phone.length(); i++) {
                        if (phone.charAt(i) < '0' || phone.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Phone must be exactly 10 digits.");
            }

            String studentName;
            while (true) {
                System.out.print(studentID + ":Enter Student Name: ");
                studentName = scanner.nextLine();
                if (!studentName.isEmpty()) break;
                System.out.println(studentID + ":Student name cannot be empty.");
            }

            String studentIDInput;
            while (true) {
                System.out.print(studentID + ":Enter Student ID: ");
                studentIDInput = scanner.nextLine();
                if (!studentIDInput.isEmpty()) break;
                System.out.println(studentID + ":Student ID cannot be empty.");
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

            String sessionDate;
            while (true) {
                System.out.print(studentID + ":Enter Session Date (DD/MM/YYYY): ");
                sessionDate = scanner.nextLine();
                if (!sessionDate.isEmpty() && isValidDate(sessionDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }


            String topic;
            while (true) {
                System.out.print(studentID + ":Enter Topic: ");
                topic = scanner.nextLine();
                if (!topic.isEmpty()) break;
                System.out.println(studentID + ":Topic cannot be empty.");
            }

            String sessionID;
            while (true) {
                System.out.print(studentID + ":Enter Session ID: ");
                sessionID = scanner.nextLine();
                if (!sessionID.isEmpty()) break;
                System.out.println(studentID + ":Session ID cannot be empty.");
            }

            String status;
            while (true) {
                System.out.print(studentID + ":Enter Status (Present/Absent): ");
                status = scanner.nextLine();
                if (status != null && (status.equals("Present") || status.equals("Absent"))) break;
                System.out.println(studentID + ":Status must be 'Present' or 'Absent'.");
            }

            String requestDate;
            while (true) {
                System.out.print(studentID + ":Enter Request Date (DD/MM/YYYY): ");
                requestDate = scanner.nextLine();
                if (!requestDate.isEmpty() && isValidDate(requestDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String reason;
            while (true) {
                System.out.print(studentID + ":Enter Reason: ");
                reason = scanner.nextLine();
                if (!reason.isEmpty()) break;
                System.out.println(studentID + ":Reason cannot be empty.");
            }

            boolean approved;
            while (true) {
                System.out.print(studentID + ":Enter Approved (true/false): ");
                String input = scanner.nextLine();
                if (input.equals("true") || input.equals("false")) {
                    approved = Boolean.parseBoolean(input);
                    break;
                }
                System.out.println(studentID + ":Approved must be 'true' or 'false'.");
            }

            String reportDate;
            while (true) {
                System.out.print(studentID + ":Enter Report Date (DD/MM/YYYY): ");
                reportDate = scanner.nextLine();
                if (!reportDate.isEmpty() && isValidDate(reportDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            int totalPresent;
            while (true) {
                System.out.print(studentID + ":Enter Total Present (>= 0): ");
                String input = scanner.nextLine();
                try {
                    totalPresent = Integer.parseInt(input);
                    if (totalPresent >= 0) break;
                    else System.out.println(studentID + ":Total present must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            int totalAbsent;
            while (true) {
                System.out.print(studentID + ":Enter Total Absent (>= 0): ");
                String input = scanner.nextLine();
                try {
                    totalAbsent = Integer.parseInt(input);
                    if (totalAbsent >= 0) break;
                    else System.out.println(studentID + ":Total absent must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            AttendanceSummary attendanceSummary = null;
            try {
                attendanceSummary = new AttendanceSummary(
                        id, createdDate, updatedDate,
                        institutionName, code, address,
                        departmentName, departmentHead,
                        courseName, courseCode, credits,
                        instructorName, email, phone,
                        studentName, studentIDInput, age,
                        sessionDate, topic,
                        sessionID, status,
                        requestDate, reason, approved,
                        reportDate, totalPresent, totalAbsent
                );
            } catch (IllegalArgumentException ex) {
                System.out.println(studentID + ":\nERROR while creating AttendanceSummary: " + ex.getMessage());
                System.out.println(studentID + ":Please re-run the program and enter valid data.");
                scanner.close();
                return;
            }

            System.out.println(studentID + ":\n\n===== ALL INSERTED DATA =====");
            System.out.println(studentID + ":" + attendanceSummary.toString());

            System.out.println(studentID + ":\n----- ATTENDANCE SUMMARY -----");
            attendanceSummary.generateSummary();

        } catch (Exception ex) {
            System.out.println(studentID + ":\nUNEXPECTED ERROR: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}
