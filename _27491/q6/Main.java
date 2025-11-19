package _27491.q6;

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
            System.out.println(studentID + ":Starting Payroll Management System...");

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

            String orgName;
            while (true) {
                System.out.print(studentID + ":Enter Organization Name: ");
                orgName = scanner.nextLine();
                if (!orgName.isEmpty()) break;
                System.out.println(studentID + ":Organization name cannot be empty.");
            }

            String orgCode;
            while (true) {
                System.out.print(studentID + ":Enter Organization Code (>= 3 chars): ");
                orgCode = scanner.nextLine();
                if (orgCode != null && orgCode.length() >= 3) break;
                System.out.println(studentID + ":Organization code must be at least 3 characters.");
            }

            String rssbNumber;
            while (true) {
                System.out.print(studentID + ":Enter RSSB Number (8 digits): ");
                rssbNumber = scanner.nextLine();
                if (rssbNumber.length() == 8) {
                    boolean digits = true;
                    for (int i = 0; i < rssbNumber.length(); i++) {
                        if (rssbNumber.charAt(i) < '0' || rssbNumber.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":RSSB number must be exactly 8 digits.");
            }

            String contactEmail;
            while (true) {
                System.out.print(studentID + ":Enter Contact Email: ");
                contactEmail = scanner.nextLine();
                if (!contactEmail.isEmpty() && contactEmail.contains("@")) break;
                System.out.println(studentID + ":Invalid email. Must contain '@'.");
            }

            String deptName;
            while (true) {
                System.out.print(studentID + ":Enter Department Name: ");
                deptName = scanner.nextLine();
                if (!deptName.isEmpty()) break;
                System.out.println(studentID + ":Department name cannot be empty.");
            }

            String deptCode;
            while (true) {
                System.out.print(studentID + ":Enter Department Code (>= 3 chars): ");
                deptCode = scanner.nextLine();
                if (deptCode != null && deptCode.length() >= 3) break;
                System.out.println(studentID + ":Department code must be at least 3 characters.");
            }

            String managerName;
            while (true) {
                System.out.print(studentID + ":Enter Manager Name: ");
                managerName = scanner.nextLine();
                if (!managerName.isEmpty()) break;
                System.out.println(studentID + ":Manager name cannot be empty.");
            }

            String employeeID;
            while (true) {
                System.out.print(studentID + ":Enter Employee ID (>= 1000): ");
                employeeID = scanner.nextLine();
                if (employeeID != null && !employeeID.isEmpty()) {
                    try {
                        int empId = Integer.parseInt(employeeID);
                        if (empId >= 1000) break;
                        else System.out.println(studentID + ":Employee ID must be >= 1000.");
                    } catch (NumberFormatException e) {
                        System.out.println(studentID + ":Employee ID must be a valid number.");
                    }
                } else {
                    System.out.println(studentID + ":Employee ID cannot be empty.");
                }
            }

            String fullName;
            while (true) {
                System.out.print(studentID + ":Enter Full Name: ");
                fullName = scanner.nextLine();
                if (!fullName.isEmpty()) break;
                System.out.println(studentID + ":Full name cannot be empty.");
            }

            String position;
            while (true) {
                System.out.print(studentID + ":Enter Position: ");
                position = scanner.nextLine();
                if (!position.isEmpty()) break;
                System.out.println(studentID + ":Position cannot be empty.");
            }

            double baseSalary;
            while (true) {
                System.out.print(studentID + ":Enter Base Salary (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    baseSalary = Double.parseDouble(input);
                    if (Double.isNaN(baseSalary) || Double.isInfinite(baseSalary)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (baseSalary > 0.0) break;
                    else System.out.println(studentID + ":Base salary must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            boolean rssbRegistered;
            while (true) {
                System.out.print(studentID + ":Enter RSSB Registered (true/false): ");
                String input = scanner.nextLine();
                if (input.equals("true") || input.equals("false")) {
                    rssbRegistered = Boolean.parseBoolean(input);
                    break;
                }
                System.out.println(studentID + ":RSSB registered must be 'true' or 'false'.");
            }

            int month;
            while (true) {
                System.out.print(studentID + ":Enter Month (1-12): ");
                String input = scanner.nextLine();
                try {
                    month = Integer.parseInt(input);
                    if (month >= 1 && month <= 12) break;
                    else System.out.println(studentID + ":Month must be between 1-12.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            int year;
            while (true) {
                System.out.print(studentID + ":Enter Year (>= 2000): ");
                String input = scanner.nextLine();
                try {
                    year = Integer.parseInt(input);
                    if (year >= 2000) break;
                    else System.out.println(studentID + ":Year must be >= 2000.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String startDate;
            while (true) {
                System.out.print(studentID + ":Enter Start Date (DD/MM/YYYY): ");
                startDate = scanner.nextLine();
                if (!startDate.isEmpty() && isValidDate(startDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String endDate;
            while (true) {
                System.out.print(studentID + ":Enter End Date (DD/MM/YYYY): ");
                endDate = scanner.nextLine();
                if (!endDate.isEmpty() && isValidDate(endDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            double basicPay;
            while (true) {
                System.out.print(studentID + ":Enter Basic Pay (>= 0): ");
                String input = scanner.nextLine();
                try {
                    basicPay = Double.parseDouble(input);
                    if (Double.isNaN(basicPay) || Double.isInfinite(basicPay)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (basicPay >= 0.0) break;
                    else System.out.println(studentID + ":Basic pay must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double transportAllowance;
            while (true) {
                System.out.print(studentID + ":Enter Transport Allowance (>= 0): ");
                String input = scanner.nextLine();
                try {
                    transportAllowance = Double.parseDouble(input);
                    if (Double.isNaN(transportAllowance) || Double.isInfinite(transportAllowance)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (transportAllowance >= 0.0) break;
                    else System.out.println(studentID + ":Transport allowance must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double housingAllowance;
            while (true) {
                System.out.print(studentID + ":Enter Housing Allowance (>= 0): ");
                String input = scanner.nextLine();
                try {
                    housingAllowance = Double.parseDouble(input);
                    if (Double.isNaN(housingAllowance) || Double.isInfinite(housingAllowance)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (housingAllowance >= 0.0) break;
                    else System.out.println(studentID + ":Housing allowance must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double rssbContribution;
            while (true) {
                System.out.print(studentID + ":Enter RSSB Contribution (>= 0): ");
                String input = scanner.nextLine();
                try {
                    rssbContribution = Double.parseDouble(input);
                    if (Double.isNaN(rssbContribution) || Double.isInfinite(rssbContribution)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (rssbContribution >= 0.0) break;
                    else System.out.println(studentID + ":RSSB contribution must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double payeTax;
            while (true) {
                System.out.print(studentID + ":Enter PAYE Tax (>= 0): ");
                String input = scanner.nextLine();
                try {
                    payeTax = Double.parseDouble(input);
                    if (Double.isNaN(payeTax) || Double.isInfinite(payeTax)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (payeTax >= 0.0) break;
                    else System.out.println(studentID + ":PAYE tax must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double loanDeduction;
            while (true) {
                System.out.print(studentID + ":Enter Loan Deduction (>= 0): ");
                String input = scanner.nextLine();
                try {
                    loanDeduction = Double.parseDouble(input);
                    if (Double.isNaN(loanDeduction) || Double.isInfinite(loanDeduction)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (loanDeduction >= 0.0) break;
                    else System.out.println(studentID + ":Loan deduction must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double overtimeHours;
            while (true) {
                System.out.print(studentID + ":Enter Overtime Hours (>= 0): ");
                String input = scanner.nextLine();
                try {
                    overtimeHours = Double.parseDouble(input);
                    if (Double.isNaN(overtimeHours) || Double.isInfinite(overtimeHours)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (overtimeHours >= 0.0) break;
                    else System.out.println(studentID + ":Overtime hours must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double overtimeRate;
            while (true) {
                System.out.print(studentID + ":Enter Overtime Rate (>= 0): ");
                String input = scanner.nextLine();
                try {
                    overtimeRate = Double.parseDouble(input);
                    if (Double.isNaN(overtimeRate) || Double.isInfinite(overtimeRate)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (overtimeRate >= 0.0) break;
                    else System.out.println(studentID + ":Overtime rate must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double bonus;
            while (true) {
                System.out.print(studentID + ":Enter Bonus (>= 0): ");
                String input = scanner.nextLine();
                try {
                    bonus = Double.parseDouble(input);
                    if (Double.isNaN(bonus) || Double.isInfinite(bonus)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (bonus >= 0.0) break;
                    else System.out.println(studentID + ":Bonus must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double grossSalary;
            while (true) {
                System.out.print(studentID + ":Enter Gross Salary (>= 0): ");
                String input = scanner.nextLine();
                try {
                    grossSalary = Double.parseDouble(input);
                    if (Double.isNaN(grossSalary) || Double.isInfinite(grossSalary)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (grossSalary >= 0.0) break;
                    else System.out.println(studentID + ":Gross salary must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double totalDeductions;
            while (true) {
                System.out.print(studentID + ":Enter Total Deductions (>= 0): ");
                String input = scanner.nextLine();
                try {
                    totalDeductions = Double.parseDouble(input);
                    if (Double.isNaN(totalDeductions) || Double.isInfinite(totalDeductions)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (totalDeductions >= 0.0) break;
                    else System.out.println(studentID + ":Total deductions must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            double netSalary;
            while (true) {
                System.out.print(studentID + ":Enter Net Salary (>= 0): ");
                String input = scanner.nextLine();
                try {
                    netSalary = Double.parseDouble(input);
                    if (Double.isNaN(netSalary) || Double.isInfinite(netSalary)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (netSalary >= 0.0) break;
                    else System.out.println(studentID + ":Net salary must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String payslipNumber;
            while (true) {
                System.out.print(studentID + ":Enter Payslip Number: ");
                payslipNumber = scanner.nextLine();
                if (!payslipNumber.isEmpty()) break;
                System.out.println(studentID + ":Payslip number cannot be empty.");
            }

            String issueDate;
            while (true) {
                System.out.print(studentID + ":Enter Issue Date (DD/MM/YYYY): ");
                issueDate = scanner.nextLine();
                if (!issueDate.isEmpty() && isValidDate(issueDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            Payslip payslip = null;
            try {
                payslip = new Payslip(
                        id, createdDate, updatedDate,
                        orgName, orgCode, rssbNumber, contactEmail,
                        deptName, deptCode, managerName,
                        employeeID, fullName, position, baseSalary, rssbRegistered,
                        month, year, startDate, endDate,
                        basicPay, transportAllowance, housingAllowance,
                        rssbContribution, payeTax, loanDeduction,
                        overtimeHours, overtimeRate, bonus,
                        grossSalary, totalDeductions, netSalary,
                        payslipNumber, issueDate
                );
            } catch (IllegalArgumentException ex) {
                System.out.println(studentID + ":\nERROR while creating Payslip: " + ex.getMessage());
                System.out.println(studentID + ":Please re-run the program and enter valid data.");
                scanner.close();
                return;
            }

            System.out.println(studentID + ":\n\n===== ALL INSERTED DATA =====");
            System.out.println(studentID + ":" + payslip.toString());

            System.out.println(studentID + ":\n----- PAYSLIP GENERATION -----");
            payslip.generatePayslip();

        } catch (Exception ex) {
            System.out.println(studentID + ":\nUNEXPECTED ERROR: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}
