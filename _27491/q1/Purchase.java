package _27491.q1;

public class Purchase extends StockItem{
    private String purchaseDate;
    private int purchasedQuantity;
    private String supplierNameUsed;

    public Purchase(int id, String createdDate, String updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    String purchaseDate, int purchasedQuantity, String supplierNameUsed) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        if (purchaseDate == null || purchaseDate.isEmpty()) {
            throw new IllegalArgumentException("Purchase date cannot be empty.");
        }
        if (!isPositiveInt(purchasedQuantity)) {
            throw new IllegalArgumentException("Purchased quantity must be > 0.");
        }
        if (supplierNameUsed == null || supplierNameUsed.isEmpty()) {
            throw new IllegalArgumentException("Supplier name on purchase record cannot be empty.");
        }
        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.supplierNameUsed = supplierNameUsed;
    }

    private boolean isPositiveInt(int value) {
        return value > 0;
    }

    public String getPurchaseDate() { return purchaseDate; }
    public int getPurchasedQuantity() { return purchasedQuantity; }
    public String getSupplierNameUsed() { return supplierNameUsed; }

    @Override
    public String toString() {
        return super.toString() + ", PurchaseDate: " + purchaseDate + ", PurchasedQty: " + purchasedQuantity + ", PurchaseSupplier: " + supplierNameUsed;
    }
}
