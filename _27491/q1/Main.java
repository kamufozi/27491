package _27491.q1;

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
            System.out.println(studentID + ":Starting Stock Management System...");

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

            String warehouseName;
            while (true) {
                System.out.print(studentID + ":Enter Warehouse Name: ");
                warehouseName = scanner.nextLine();
                if (!warehouseName.isEmpty()) break;
                System.out.println(studentID + ":Warehouse name cannot be empty.");
            }

            String warehouseLocation;
            while (true) {
                System.out.print(studentID + ":Enter Warehouse Location: ");
                warehouseLocation = scanner.nextLine();
                if (!warehouseLocation.isEmpty()) break;
                System.out.println(studentID + ":Location cannot be empty.");
            }

            String warehousePhone;
            while (true) {
                System.out.print(studentID + ":Enter Warehouse Contact Number (10 digits): ");
                warehousePhone = scanner.nextLine();
                if (warehousePhone.length() == 10) {
                    boolean digits = true;
                    for (int i = 0; i < warehousePhone.length(); i++) {
                        if (warehousePhone.charAt(i) < '0' || warehousePhone.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Phone must be exactly 10 digits.");
            }

            String categoryName;
            while (true) {
                System.out.print(studentID + ":Enter Category Name: ");
                categoryName = scanner.nextLine();
                if (!categoryName.isEmpty()) break;
                System.out.println(studentID + ":Category name cannot be empty.");
            }

            String categoryCode;
            while (true) {
                System.out.print(studentID + ":Enter Category Code (alphanumeric, >=3 chars): ");
                categoryCode = scanner.nextLine();
                if (categoryCode.length() >= 3) {
                    boolean ok = true;
                    for (int i = 0; i < categoryCode.length(); i++) {
                        char c = categoryCode.charAt(i);
                        if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9'))) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) break;
                }
                System.out.println(studentID + ":Category code must be alphanumeric and at least 3 characters.");
            }

            String supplierName;
            while (true) {
                System.out.print(studentID + ":Enter Supplier Name: ");
                supplierName = scanner.nextLine();
                if (!supplierName.isEmpty()) break;
                System.out.println(studentID + ":Supplier name cannot be empty.");
            }

            String supplierEmail;
            while (true) {
                System.out.print(studentID + ":Enter Supplier Email: ");
                supplierEmail = scanner.nextLine();
                if (!supplierEmail.isEmpty() && supplierEmail.contains("@")) break;
                System.out.println(studentID + ":Invalid email. Must contain '@'.");
            }

            String supplierPhone;
            while (true) {
                System.out.print(studentID + ":Enter Supplier Phone (10 digits): ");
                supplierPhone = scanner.nextLine();
                if (supplierPhone.length() == 10) {
                    boolean digits = true;
                    for (int i = 0; i < supplierPhone.length(); i++) {
                        if (supplierPhone.charAt(i) < '0' || supplierPhone.charAt(i) > '9') {
                            digits = false;
                            break;
                        }
                    }
                    if (digits) break;
                }
                System.out.println(studentID + ":Supplier phone must be exactly 10 digits.");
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
                    System.out.println(studentID + ":Invalid input. Please enter a numeric value for unit price.");
                }
            }

            int stockLimit;
            while (true) {
                System.out.print(studentID + ":Enter Stock Limit (>= 0): ");
                String input = scanner.nextLine();
                try {
                    stockLimit = Integer.parseInt(input);
                    if (stockLimit >= 0) break;
                    else System.out.println(studentID + ":Stock limit must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            int quantityAvailable;
            while (true) {
                System.out.print(studentID + ":Enter Quantity Available (>= 0): ");
                String input = scanner.nextLine();
                try {
                    quantityAvailable = Integer.parseInt(input);
                    if (quantityAvailable >= 0) break;
                    else System.out.println(studentID + ":Quantity available must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            int reorderLevel;
            while (true) {
                System.out.print(studentID + ":Enter Reorder Level (>= 0): ");
                String input = scanner.nextLine();
                try {
                    reorderLevel = Integer.parseInt(input);
                    if (reorderLevel >= 0) break;
                    else System.out.println(studentID + ":Reorder level must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String purchaseDate;
            while (true) {
                System.out.print(studentID + ":Enter Purchase Date (DD/MM/YYYY): ");
                purchaseDate = scanner.nextLine();
                if (!purchaseDate.isEmpty() && isValidDate(purchaseDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            int purchasedQuantity;
            while (true) {
                System.out.print(studentID + ":Enter Purchased Quantity (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    purchasedQuantity = Integer.parseInt(input);
                    if (purchasedQuantity > 0) break;
                    else System.out.println(studentID + ":Purchased quantity must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String purchaseSupplierName;
            while (true) {
                System.out.print(studentID + ":Enter Purchase Supplier Name: ");
                purchaseSupplierName = scanner.nextLine();
                if (!purchaseSupplierName.isEmpty()) break;
                System.out.println(studentID + ":Purchase supplier name cannot be empty.");
            }

            String saleDate;
            while (true) {
                System.out.print(studentID + ":Enter Sale Date (DD/MM/YYYY): ");
                saleDate = scanner.nextLine();
                if (!saleDate.isEmpty() && isValidDate(saleDate)) break;
                System.out.println(studentID + ":Invalid date format. Use DD/MM/YYYY and ensure valid date.");
            }

            int soldQuantity;
            while (true) {
                System.out.print(studentID + ":Enter Sold Quantity (must be > 0): ");
                String input = scanner.nextLine();
                try {
                    soldQuantity = Integer.parseInt(input);
                    if (soldQuantity > 0) break;
                    else System.out.println(studentID + ":Sold quantity must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            String customerName;
            while (true) {
                System.out.print(studentID + ":Enter Customer Name: ");
                customerName = scanner.nextLine();
                if (!customerName.isEmpty()) break;
                System.out.println(studentID + ":Customer name cannot be empty.");
            }

            int totalItems;
            while (true) {
                System.out.print(studentID + ":Enter Total Items (>= 0): ");
                String input = scanner.nextLine();
                try {
                    totalItems = Integer.parseInt(input);
                    if (totalItems >= 0) break;
                    else System.out.println(studentID + ":Total items must be >= 0.");
                } catch (NumberFormatException e) {
                    System.out.println(studentID + ":Invalid input. Please enter an integer value.");
                }
            }

            double stockValue;
            while (true) {
                System.out.print(studentID + ":Enter Stock Value (>= 0): ");
                String input = scanner.nextLine();
                try {
                    stockValue = Double.parseDouble(input);
                    if (Double.isNaN(stockValue) || Double.isInfinite(stockValue)) {
                        System.out.println(studentID + ":Invalid number. Try again.");
                        continue;
                    }
                    if (stockValue >= 0.0) break;
                    else System.out.println(studentID + ":Stock value must be >= 0.");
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

            System.out.print(studentID + ":Enter Remarks (optional): ");
            String remarks = scanner.nextLine();
            if (remarks == null) remarks = "";

            StockReport report = null;
            try {
                report = new StockReport(
                        id, createdDate, updatedDate,
                        warehouseName, warehouseLocation, warehousePhone,
                        categoryName, categoryCode,
                        supplierName, supplierEmail, supplierPhone,
                        productName, unitPrice, stockLimit,
                        quantityAvailable, reorderLevel,
                        purchaseDate, purchasedQuantity, purchaseSupplierName,
                        saleDate, soldQuantity, customerName,
                        totalItems, stockValue,
                        reportDate, remarks
                );
            } catch (IllegalArgumentException ex) {
                System.out.println(studentID + ":\nERROR while creating StockReport: " + ex.getMessage());
                System.out.println(studentID + ":Please re-run the program and enter valid data.");
                scanner.close();
                return;
            }

            System.out.println(studentID + ":\n\n===== ALL INSERTED DATA =====");
            System.out.println(studentID + ":" + report.toString());

            System.out.println(studentID + ":\n----- STOCK REPORT -----");
            report.generateReport();

        } catch (Exception ex) {
            System.out.println(studentID + ":\nUNEXPECTED ERROR: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

}
