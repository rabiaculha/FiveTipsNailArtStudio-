
package inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Product> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Ürün boş olamaz.");
        }

        products.add(product);
    }

    public void removeProduct(int productId) {

        boolean removed = products.removeIf(
                product -> product.getProductId() == productId
        );

        if (!removed) {
            throw new IllegalArgumentException(
                    "Ürün bulunamadı.");
        }
    }

    public Product findProduct(int productId) {

        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }

        return null;
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void listProducts() {

        for (Product product : products) {
            System.out.println(
                    product.getProductName() +
                            " | Tür: " + product.getProductType() +
                            " | Stok: " + product.getStockQuantity()
            );
        }
    }
}
