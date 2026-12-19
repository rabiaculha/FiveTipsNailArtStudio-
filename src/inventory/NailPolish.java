
package inventory;

public class NailPolish extends Product {

    private String color;
    private String brand;

    public NailPolish(int productId, String productName,
                      double unitPrice, int stockQuantity,
                      int criticalStockLevel,
                      String color, String brand) {

        super(productId, productName, unitPrice,
                stockQuantity, criticalStockLevel);

        this.color = color;
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public String getProductType() {
        return "Oje";
    }
}
