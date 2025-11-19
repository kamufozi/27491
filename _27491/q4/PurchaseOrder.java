package _27491.q4;

public class PurchaseOrder extends Product{
    private String poNumber;
    private String orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, String createdDate, String updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, String orderDate, double totalAmount) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity);

        if (poNumber == null || poNumber.isEmpty()) {
            throw new IllegalArgumentException("PO number cannot be empty.");
        }
        if (orderDate == null || orderDate.isEmpty()) {
            throw new IllegalArgumentException("Order date cannot be empty.");
        }
        if (!isPositive(totalAmount)) {
            throw new IllegalArgumentException("Total amount must be > 0.");
        }

        this.poNumber = poNumber;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    private boolean isPositive(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value > 0.0;
    }

    public String getPoNumber() { return poNumber; }
    public String getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return super.toString() +
                ", PONumber: " + poNumber +
                ", OrderDate: " + orderDate +
                ", TotalAmount: " + String.format("%.2f", totalAmount);
    }
}
