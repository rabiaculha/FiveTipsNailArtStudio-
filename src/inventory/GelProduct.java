
package inventory;

public class GelProduct extends Product {

    private int weight;
    private String usageArea;

    public GelProduct(int productId, String productName,
                      double unitPrice, int stockQuantity,
                      int criticalStockLevel,
                      int weight, String usageArea) {

        super(productId, productName, unitPrice,
                stockQuantity, criticalStockLevel);

        this.weight = weight;
        this.usageArea = usageArea;
    }

    public int getWeight() {
        return weight;
    }

    public String getUsageArea() {
        return usageArea;
    }

    @Override
    public String getProductType() {
        return "Jel";
    }
}
