package _27491.q1;

public class Inventory extends Sale{
    private int totalItems;
    private double stockValue;

    public Inventory(int id, String createdDate, String updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     String purchaseDate, int purchasedQuantity, String supplierNameUsed,
                     String saleDate, int soldQuantity, String customerName,
                     int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, supplierNameUsed, saleDate, soldQuantity, customerName);
        if (!isNonNegativeInt(totalItems)) {
            throw new IllegalArgumentException("Total items must be >= 0.");
        }
        if (!isNonNegativeDouble(stockValue)) {
            throw new IllegalArgumentException("Stock value must be >= 0.");
        }
        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    private boolean isNonNegativeInt(int v) { return v >= 0; }
    private boolean isNonNegativeDouble(double v) {
        if (Double.isNaN(v) || Double.isInfinite(v)) return false;
        return v >= 0.0;
    }

    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }

    @Override
    public String toString() {
        return super.toString() + ", TotalItems: " + totalItems + ", StockValue: " + String.format("%.2f", stockValue);
    }
}
