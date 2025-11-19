package _27491.q1;

public class StockItem extends Product{
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, String createdDate, String updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit);
        if (!isNonNegativeInt(quantityAvailable)) {
            throw new IllegalArgumentException("Quantity available must be >= 0.");
        }
        if (!isNonNegativeInt(reorderLevel)) {
            throw new IllegalArgumentException("Reorder level must be >= 0.");
        }
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }

    private boolean isNonNegativeInt(int v) {
        return v >= 0;
    }

    public int getQuantityAvailable() { return quantityAvailable; }
    public int getReorderLevel() { return reorderLevel; }

    @Override
    public String toString() {
        return super.toString() + ", QuantityAvailable: " + quantityAvailable + ", ReorderLevel: " + reorderLevel;
    }
}
