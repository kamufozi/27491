package _27491.q1;

public class Product extends Supplier{
    private String productName;
    private double unitPrice;
    private int stockLimit;

    public Product(int id, String createdDate, String updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);
        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (!isValidPositivePrice(unitPrice)) {
            throw new IllegalArgumentException("Unit price must be > 0.");
        }
        if (!isNonNegativeInt(stockLimit)) {
            throw new IllegalArgumentException("Stock limit must be >= 0.");
        }
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockLimit = stockLimit;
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
    public int getStockLimit() { return stockLimit; }

    @Override
    public String toString() {
        return super.toString() + ", Product: " + productName + ", UnitPrice: " + String.format("%.2f", unitPrice) + ", StockLimit: " + stockLimit;
    }
}
