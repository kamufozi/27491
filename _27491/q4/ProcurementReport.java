package _27491.q4;

public class ProcurementReport extends Invoice{
    private String reportDate;
    private String summary;

    public ProcurementReport(int id, String createdDate, String updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, String orderDate, double totalAmount,
                             String deliveryDate, String deliveredBy,
                             String inspectionName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             String reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectionName, status, remarks, invoiceNo, invoiceAmount);
        if (reportDate == null || reportDate.isEmpty()) {
            throw new IllegalArgumentException("Report date cannot be empty.");
        }
        if (summary == null) summary = "";
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public String getReportDate() { return reportDate; }
    public String getSummary() { return summary; }

    public void calculateTotal() {
        double totalPurchaseValue = getTotalAmount() + getInvoiceAmount();

        System.out.println("27491:========== PROCUREMENT TOTAL CALCULATION ==========");
        System.out.println("27491:Purchase Order Amount: " + String.format("%.2f", getTotalAmount()));
        System.out.println("27491:Invoice Amount: " + String.format("%.2f", getInvoiceAmount()));
        System.out.println("27491:Total Purchase Value: " + String.format("%.2f", totalPurchaseValue));
        System.out.println("27491:Quantity Ordered: " + getQuantity());
        System.out.println("27491:Unit Price: " + String.format("%.2f", getUnitPrice()));
        System.out.println("27491:Inspection Status: " + getStatus());
        System.out.println("27491:===================================================");
    }

    @Override
    public String toString() {
        return super.toString() + ", ReportDate: " + reportDate + ", Summary: " + summary;
    }
}
