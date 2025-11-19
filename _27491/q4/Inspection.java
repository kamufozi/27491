package _27491.q4;

public class Inspection extends Delivery{
    private String inspectionName;
    private String status;
    private String remarks;

    public Inspection(int id, String createdDate, String updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, String orderDate, double totalAmount,
                      String deliveryDate, String deliveredBy,
                      String inspectionName, String status, String remarks) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount, deliveryDate, deliveredBy);

        if (inspectionName == null || inspectionName.isEmpty()) {
            throw new IllegalArgumentException("Inspection name cannot be empty.");
        }
        if (!isValidStatus(status)) {
            throw new IllegalArgumentException("Status must be 'Passed' or 'Failed'.");
        }
        if (remarks == null) remarks = "";

        this.inspectionName = inspectionName;
        this.status = status;
        this.remarks = remarks;
    }

    private boolean isValidStatus(String status) {
        return status != null && (status.equals("Passed") || status.equals("Failed"));
    }

    public String getInspectionName() { return inspectionName; }
    public String getStatus() { return status; }
    public String getRemarks() { return remarks; }

    @Override
    public String toString() {
        return super.toString() +
                ", Inspection: " + inspectionName +
                ", Status: " + status +
                ", Remarks: " + remarks;
    }
}
