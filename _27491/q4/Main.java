package _27491.q4;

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
            System.out.println(studentID + ":Starting Procurement Management System...");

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

            String address;
            while (true) {
                System.out.print(studentID + ":Enter Address: ");
                address = scanner.nextLine();
                if (!address.isEmpty()) break;
                System.out.println(studentID + ":Address cannot be empty.");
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
                System.out.print(studentID + ":Enter Department Code (alphanumeric, >=3 chars): ");
                deptCode = scanner.nextLine();
                if (deptCode.length() >= 3) {
                    boolean ok = true;
                    for (int i = 0; i < deptCode.length(); i++) {
                        char c = deptCode.charAt(i);
                        if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9'))) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) break;
                }
                System.out.println(studentID + ":Department code must be alphanumeric and at least 3 characters.");
            }

            String supplierName;
            while (true) {
                System.out.print(studentID + ":Enter Supplier Name: ");
                supplierName = scanner.nextLine();
                if (!supplierName.isEmpty()) break;
                System.out.println(studentID + ":Supplier name cannot be empty.");
            }

            String supplierTIN;
            while (true) {
                System.out.print(studentID + ":Enter Supplier TIN (9 digits): ");
                supplierTIN = scanner.nextLine();
                if (supplierTIN.length() == 9) {
                    boolean digits = true;
                    for (int i = 0; i < supplierTIN.length(); i++) {
                        if (supplierTIN.charAt(i) < '0' || supplierTIN.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Supplier TIN must be exactly 9 digits.");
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

            String productName;
            while (true) {
                System.out.print(studentID + ":Enter Product Name: ");
                productName = scanner.nextLine();
                if (!productName.isEmpty()) break;
                System.out.println(studentID + ":Product name cannot be empty.");
            }

            double unitPrice;
            while (true) {
                System.out.print(studentID + ":Enter Unit Price (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    unitPrice = Double.parseDouble(input);
                    if (Double.isNaN(unitPrice) || Double.isInfinite(unitPrice)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (unitPrice > 0.0) break;
                    else System.out.println(studentID + ":Unit price must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            int quantity;
            while (true) {
                System.out.print(studentID + ":Enter Quantity (>= 0): ");
                String input = scanner.nextLine();
                try {
                    quantity = Integer.parseInt(input);
                    if (quantity >= 0) break;
                    else System.out.println(studentID + ":Quantity must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String poNumber;
            while (true) {
                System.out.print(studentID + ":Enter PO Number: ");
                poNumber = scanner.nextLine();
                if (!poNumber.isEmpty()) break;
                System.out.println(studentID + ":PO number cannot be empty.");
            }

            String orderDate;
            while (true) {
                System.out.print(studentID + ":Enter Order Date (DD/MM/YYYY): ");
                orderDate = scanner.nextLine();
                if (!orderDate.isEmpty() && isValidDate(orderDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            double totalAmount;
            while (true) {
                System.out.print(studentID + ":Enter Total Amount (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    totalAmount = Double.parseDouble(input);
                    if (Double.isNaN(totalAmount) || Double.isInfinite(totalAmount)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (totalAmount > 0.0) break;
                    else System.out.println(studentID + ":Total amount must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String deliveryDate;
            while (true) {
                System.out.print(studentID + ":Enter Delivery Date (DD/MM/YYYY): ");
                deliveryDate = scanner.nextLine();
                if (!deliveryDate.isEmpty() && isValidDate(deliveryDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            String deliveredBy;
            while (true) {
                System.out.print(studentID + ":Enter Delivered By: ");
                deliveredBy = scanner.nextLine();
                if (!deliveredBy.isEmpty()) break;
                System.out.println(studentID + ":Delivered by cannot be empty.");
            }

            String inspectionName;
            while (true) {
                System.out.print(studentID + ":Enter Inspection Name: ");
                inspectionName = scanner.nextLine();
                if (!inspectionName.isEmpty()) break;
                System.out.println(studentID + ":Inspection name cannot be empty.");
            }

            String status;
            while (true) {
                System.out.print(studentID + ":Enter Status (Passed/Failed): ");
                status = scanner.nextLine();
                if (status != null && (status.equals("Passed") || status.equals("Failed"))) break;
                System.out.println(studentID + ":Status must be 'Passed' or 'Failed'.");
            }

            System.out.print(studentID + ":Enter Remarks (optional): ");
            String remarks = scanner.nextLine();
            if (remarks == null) remarks = "";

            String invoiceNo;
            while (true) {
                System.out.print(studentID + ":Enter Invoice Number: ");
                invoiceNo = scanner.nextLine();
                if (!invoiceNo.isEmpty()) break;
                System.out.println(studentID + ":Invoice number cannot be empty.");
            }

            double invoiceAmount;
            while (true) {
                System.out.print(studentID + ":Enter Invoice Amount (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    invoiceAmount = Double.parseDouble(input);
                    if (Double.isNaN(invoiceAmount) || Double.isInfinite(invoiceAmount)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (invoiceAmount > 0.0) break;
                    else System.out.println(studentID + ":Invoice amount must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value.");
                }
            }

            String reportDate;
            while (true) {
                System.out.print(studentID + ":Enter Report Date (DD/MM/YYYY): ");
                reportDate = scanner.nextLine();
                if (!reportDate.isEmpty() && isValidDate(reportDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            System.out.print(studentID + ":Enter Summary (optional): ");
            String summary = scanner.nextLine();
            if (summary == null) summary = "";

            ProcurementReport procurementReport = null;
            try {
                procurementReport = new ProcurementReport(
                        id, createdDate, updatedDate,
                        orgName, address, contactEmail,
                        deptName, deptCode,
                        supplierName, supplierTIN, contact,
                        productName, unitPrice, quantity,
                        poNumber, orderDate, totalAmount,
                        deliveryDate, deliveredBy,
                        inspectionName, status, remarks,
                        invoiceNo, invoiceAmount,
                        reportDate, summary
                );
            } catch (IllegalArgumentException ex) {
                System.out.println(studentID + ":\nERROR while creating ProcurementReport: " + ex.getMessage());
                System.out.println(studentID + ":Please re-run the program and enter valid data.");
                scanner.close();
                return;
            }

            System.out.println(studentID + ":\n\n===== ALL INSERTED DATA =====");
            System.out.println(studentID + ":" + procurementReport.toString());

            System.out.println(studentID + ":\n----- TOTAL CALCULATION -----");
            procurementReport.calculateTotal();

        } catch (Exception ex) {
            System.out.println(studentID + ":\nUNEXPECTED ERROR: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }
}
