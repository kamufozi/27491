package _27491.q1;

public class StockReport extends Inventory{
    private String reportDate;
    private String remarks;

    public StockReport(int id, String createdDate, String updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       String purchaseDate, int purchasedQuantity, String supplierNameUsed,
                       String saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       String reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, supplierNameUsed, saleDate, soldQuantity, customerName, totalItems, stockValue);
        if (reportDate == null || reportDate.isEmpty()) {
            throw new IllegalArgumentException("Report date cannot be empty.");
        }
        if (remarks == null) remarks = "";
        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public String getReportDate() { return reportDate; }
    public String getRemarks() { return remarks; }

    public void generateReport() {
        System.out.println("27491:========== STOCK REPORT SUMMARY ==========");
        System.out.println("27491:Total Items: " + getTotalItems());
        System.out.println("27491:Stock Value: " + String.format("%.2f", getStockValue()));
        System.out.println("27491:Quantity Available: " + getQuantityAvailable());
        System.out.println("27491:Sold Quantity: " + getSoldQuantity());
        System.out.println("27491:Purchased Quantity: " + getPurchasedQuantity());
        System.out.println("27491:Stock Value Per Item: " + String.format("%.2f", getStockValue() / getTotalItems()));
        System.out.println("27491:Report Date: " + reportDate);
        System.out.println("27491:Remarks: " + remarks);
        System.out.println("27491:==========================================");
    }

    @Override
    public String toString() {
        return super.toString() + ", ReportDate: " + reportDate + ", Remarks: " + remarks;
    }

}
