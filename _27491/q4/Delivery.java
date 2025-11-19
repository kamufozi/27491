package _27491.q4;

public class Delivery extends PurchaseOrder{
    private String deliveryDate;
    private String deliveredBy;

    public Delivery(int id, String createdDate, String updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, String orderDate, double totalAmount,
                    String deliveryDate, String deliveredBy) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount);

        if (deliveryDate == null || deliveryDate.isEmpty()) {
            throw new IllegalArgumentException("Delivery date cannot be empty.");
        }
        if (deliveredBy == null || deliveredBy.isEmpty()) {
            throw new IllegalArgumentException("Delivered by cannot be empty.");
        }

        this.deliveryDate = deliveryDate;
        this.deliveredBy = deliveredBy;
    }

    public String getDeliveryDate() { return deliveryDate; }
    public String getDeliveredBy() { return deliveredBy; }

    @Override
    public String toString() {
        return super.toString() +
                ", DeliveryDate: " + deliveryDate +
                ", DeliveredBy: " + deliveredBy;
    }
}
