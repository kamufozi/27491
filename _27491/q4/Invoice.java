package _27491.q4;

public class Invoice extends Inspection{
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, String createdDate, String updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, String orderDate, double totalAmount,
                   String deliveryDate, String deliveredBy,
                   String inspectionName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount, deliveryDate, deliveredBy,
                inspectionName, status, remarks);

        if (invoiceNo == null || invoiceNo.isEmpty()) {
            throw new IllegalArgumentException("Invoice number cannot be empty.");
        }
        if (!isPositive(invoiceAmount)) {
            throw new IllegalArgumentException("Invoice amount must be > 0.");
        }

        this.invoiceNo = invoiceNo;
        this.invoiceAmount = invoiceAmount;
    }

    private boolean isPositive(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value > 0.0;
    }

    public String getInvoiceNo() { return invoiceNo; }
    public double getInvoiceAmount() { return invoiceAmount; }

    @Override
    public String toString() {
        return super.toString() +
                ", InvoiceNo: " + invoiceNo +
                ", InvoiceAmount: " + String.format("%.2f", invoiceAmount);
    }
}
