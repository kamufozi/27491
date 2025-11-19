package _27491.q3;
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
            System.out.println(studentID + ":Starting Tax Administration System...");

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

            String authorityName;
            while (true) {
                System.out.print(studentID + ":Enter Authority Name: ");
                authorityName = scanner.nextLine();
                if (!authorityName.isEmpty()) break;
                System.out.println(studentID + ":Authority name cannot be empty.");
            }

            String region;
            while (true) {
                System.out.print(studentID + ":Enter Region: ");
                region = scanner.nextLine();
                if (!region.isEmpty()) break;
                System.out.println(studentID + ":Region cannot be empty.");
            }

            String email;
            while (true) {
                System.out.print(studentID + ":Enter Email: ");
                email = scanner.nextLine();
                if (!email.isEmpty() && email.contains("@")) break;
                System.out.println(studentID + ":Invalid email. Must contain '@'.");
            }

            String categoryName;
            while (true) {
                System.out.print(studentID + ":Enter Category Name: ");
                categoryName = scanner.nextLine();
                if (!categoryName.isEmpty()) break;
                System.out.println(studentID + ":Category name cannot be empty.");
            }

            double rate;
            while (true) {
                System.out.print(studentID + ":Enter Tax Rate (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    rate = Double.parseDouble(input);
                    if (Double.isNaN(rate) || Double.isInfinite(rate)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (rate > 0.0) break;
                    else System.out.println(studentID + ":Tax rate must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String code;
            while (true) {
                System.out.print(studentID + ":Enter Code (>= 3 chars): ");
                code = scanner.nextLine();
                if (code != null && code.length() >= 3) break;
                System.out.println(studentID + ":Code must be at least 3 characters.");
            }

            String tin;
            while (true) {
                System.out.print(studentID + ":Enter TIN (9 digits): ");
                tin = scanner.nextLine();
                if (tin.length() == 9) {
                    boolean digits = true;
                    for (int i = 0; i < tin.length(); i++) {
                        if (tin.charAt(i) < '0' || tin.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":TIN must be exactly 9 digits.");
            }

            String taxpayerName;
            while (true) {
                System.out.print(studentID + ":Enter Taxpayer Name: ");
                taxpayerName = scanner.nextLine();
                if (!taxpayerName.isEmpty()) break;
                System.out.println(studentID + ":Taxpayer name cannot be empty.");
            }

            String address;
            while (true) {
                System.out.print(studentID + ":Enter Address: ");
                address = scanner.nextLine();
                if (!address.isEmpty()) break;
                System.out.println(studentID + ":Address cannot be empty.");
            }

            String employerName;
            while (true) {
                System.out.print(studentID + ":Enter Employer Name: ");
                employerName = scanner.nextLine();
                if (!employerName.isEmpty()) break;
                System.out.println(studentID + ":Employer name cannot be empty.");
            }

            String employerTIN;
            while (true) {
                System.out.print(studentID + ":Enter Employer TIN (9 digits): ");
                employerTIN = scanner.nextLine();
                if (employerTIN.length() == 9) {
                    boolean digits = true;
                    for (int i = 0; i < employerTIN.length(); i++) {
                        if (employerTIN.charAt(i) < '0' || employerTIN.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Employer TIN must be exactly 9 digits.");
            }

            String contact;
            while (true) {
                System.out.print(studentID + ":Enter Contact (10 digits): ");
                contact = scanner.nextLine();
                if (contact.length() == 10) {
                    boolean digits = true;
                    for (int i = 0; i < contact.length(); i++) {
                        if (contact.charAt(i) < '0' || contact.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Contact must be exactly 10 digits.");
            }

            String employeeName;
            while (true) {
                System.out.print(studentID + ":Enter Employee Name: ");
                employeeName = scanner.nextLine();
                if (!employeeName.isEmpty()) break;
                System.out.println(studentID + ":Employee name cannot be empty.");
            }

            double salary;
            while (true) {
                System.out.print(studentID + ":Enter Salary (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    salary = Double.parseDouble(input);
                    if (Double.isNaN(salary) || Double.isInfinite(salary)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (salary > 0.0) break;
                    else System.out.println(studentID + ":Salary must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String empTIN;
            while (true) {
                System.out.print(studentID + ":Enter Employee TIN (9 digits): ");
                empTIN = scanner.nextLine();
                if (empTIN.length() == 9) {
                    boolean digits = true;
                    for (int i = 0; i < empTIN.length(); i++) {
                        if (empTIN.charAt(i) < '0' || empTIN.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Employee TIN must be exactly 9 digits.");
            }

            String declarationMonth;
            while (true) {
                System.out.print(studentID + ":Enter Declaration Month: ");
                declarationMonth = scanner.nextLine();
                if (!declarationMonth.isEmpty()) break;
                System.out.println(studentID + ":Declaration month cannot be empty.");
            }

            double totalIncome;
            while (true) {
                System.out.print(studentID + ":Enter Total Income (>= 0): ");
                String input = scanner.nextLine();
                try {
                    totalIncome = Double.parseDouble(input);
                    if (Double.isNaN(totalIncome) || Double.isInfinite(totalIncome)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (totalIncome >= 0.0) break;
                    else System.out.println(studentID + ":Total income must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String assessmentDate;
            while (true) {
                System.out.print(studentID + ":Enter Assessment Date (DD/MM/YYYY): ");
                assessmentDate = scanner.nextLine();
                if (!assessmentDate.isEmpty() && isValidDate(assessmentDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            double assessedTax;
            while (true) {
                System.out.print(studentID + ":Enter Assessed Tax (>= 0): ");
                String input = scanner.nextLine();
                try {
                    assessedTax = Double.parseDouble(input);
                    if (Double.isNaN(assessedTax) || Double.isInfinite(assessedTax)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (assessedTax >= 0.0) break;
                    else System.out.println(studentID + ":Assessed tax must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String paymentDate;
            while (true) {
                System.out.print(studentID + ":Enter Payment Date (DD/MM/YYYY): ");
                paymentDate = scanner.nextLine();
                if (!paymentDate.isEmpty() && isValidDate(paymentDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            double paymentAmount;
            while (true) {
                System.out.print(studentID + ":Enter Payment Amount (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    paymentAmount = Double.parseDouble(input);
                    if (Double.isNaN(paymentAmount) || Double.isInfinite(paymentAmount)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (paymentAmount > 0.0) break;
                    else System.out.println(studentID + ":Payment amount must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String receiptNo;
            while (true) {
                System.out.print(studentID + ":Enter Receipt Number: ");
                receiptNo = scanner.nextLine();
                if (!receiptNo.isEmpty()) break;
                System.out.println(studentID + ":Receipt number cannot be empty.");
            }

            double totalTax;
            while (true) {
                System.out.print(studentID + ":Enter Total Tax (>= 0): ");
                String input = scanner.nextLine();
                try {
                    totalTax = Double.parseDouble(input);
                    if (Double.isNaN(totalTax) || Double.isInfinite(totalTax)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (totalTax >= 0.0) break;
                    else System.out.println(studentID + ":Total tax must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            TaxRecord taxRecord = null;
            try {
                taxRecord = new TaxRecord(
                        id, createdDate, updatedDate,
                        authorityName, region, email,
                        categoryName, rate, code,
                        tin, taxpayerName, address,
                        employerName, employerTIN, contact,
                        employeeName, salary, empTIN,
                        declarationMonth, totalIncome,
                        assessmentDate, assessedTax,
                        paymentDate, paymentAmount,
                        receiptNo, totalTax
                );
            } catch (IllegalArgumentException ex) {
                System.out.println(studentID + ":\nERROR while creating TaxRecord: " + ex.getMessage());
                System.out.println(studentID + ":Please re-run the program and enter valid data.");
                scanner.close();
                return;
            }

            System.out.println(studentID + ":\n\n===== TAX ADMINISTRATION DATA =====");
            System.out.println(studentID + ":" + taxRecord.toString());

            System.out.println(studentID + ":\n----- TAX COMPUTATION -----");
            taxRecord.computeTax();

        } catch (Exception ex) {
            System.out.println(studentID + ":\nUNEXPECTED ERROR: " + ex.getMessage());
        } finally {
            scanner.close();
        }

    }
}
