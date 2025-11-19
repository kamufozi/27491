package _27491.q4;

public class Product extends Supplier{
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, String createdDate, String updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact);

        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (!isValidPositivePrice(unitPrice)) {
            throw new IllegalArgumentException("Unit price must be > 0.");
        }
        if (!isNonNegativeInt(quantity)) {
            throw new IllegalArgumentException("Quantity must be >= 0.");
        }

        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    private boolean isValidPositivePrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price)) return false;
        return price > 0.0;
    }

    private boolean isNonNegativeInt(int v) {
        return v >= 0;
    }

    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return super.toString() +
                ", Product: " + productName +
                ", UnitPrice: " + String.format("%.2f", unitPrice) +
                ", Quantity: " + quantity;
    }
}
