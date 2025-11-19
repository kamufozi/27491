package _27491.q1;

public class Sale extends Purchase{
    private String saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, String createdDate, String updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                String purchaseDate, int purchasedQuantity, String supplierNameUsed,
                String saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, supplierNameUsed);
        if (saleDate == null || saleDate.isEmpty()) {
            throw new IllegalArgumentException("Sale date cannot be empty.");
        }
        if (!isPositiveInt(soldQuantity)) {
            throw new IllegalArgumentException("Sold quantity must be > 0.");
        }
        if (customerName == null || customerName.isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    private boolean isPositiveInt(int v) { return v > 0; }

    public String getSaleDate() { return saleDate; }
    public int getSoldQuantity() { return soldQuantity; }
    public String getCustomerName() { return customerName; }

    @Override
    public String toString() {
        return super.toString() + ", SaleDate: " + saleDate + ", SoldQty: " + soldQuantity + ", Customer: " + customerName;
    }
}
