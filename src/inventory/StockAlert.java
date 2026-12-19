
package inventory;

public class StockAlert {

    private Product product;

    public StockAlert(Product product) {
        if (product == null) {
            throw new IllegalArgumentException(
                    "Ürün bilgisi boş olamaz."
            );
        }

        this.product = product;
    }

    public boolean isAlertRequired() {
        return product.isCriticalStock();
    }

    public String getAlertMessage() {

        if (isAlertRequired()) {
            return "UYARI: " + product.getProductName()
                    + " ürününün stoğu kritik seviyede! "
                    + "Mevcut stok: " + product.getStockQuantity();
        }

        return product.getProductName()
                + " ürününün stok seviyesi yeterli.";
    }
}
