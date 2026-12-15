package inventory;

public abstract class Product {

    private int productId;
    private String productName;
    private double unitPrice;
    private int stockQuantity;
    private int criticalStockLevel;

    public Product(int productId, String productName,
                   double unitPrice, int stockQuantity,
                   int criticalStockLevel) {

        if (productId <= 0) {
            throw new IllegalArgumentException("Ürün ID pozitif olmalıdır.");
        }

        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Ürün adı boş olamaz.");
        }

        if (unitPrice < 0 || stockQuantity < 0 || criticalStockLevel < 0) {
            throw new IllegalArgumentException("Değerler negatif olamaz.");
        }

        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.criticalStockLevel = criticalStockLevel;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getCriticalStockLevel() {
        return criticalStockLevel;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz.");
        }
        this.unitPrice = unitPrice;
    }

    public void increaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Eklenecek miktar pozitif olmalıdır.");
        }
        stockQuantity += amount;
    }

    public void decreaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Düşülecek miktar pozitif olmalıdır.");
        }

        if (amount > stockQuantity) {
            throw new IllegalArgumentException("Yeterli stok bulunmuyor.");
        }

        stockQuantity -= amount;
    }

    public boolean isCriticalStock() {
        return stockQuantity <= criticalStockLevel;
    }

    public abstract String getProductType();
}
