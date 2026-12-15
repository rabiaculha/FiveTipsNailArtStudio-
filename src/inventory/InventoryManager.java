
package inventory;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager {

    private Inventory inventory;
    private List<StockTransaction> transactions;

    public InventoryManager(Inventory inventory) {

        if (inventory == null) {
            throw new IllegalArgumentException(
                    "Stok sistemi boş olamaz."
            );
        }

        this.inventory = inventory;
        this.transactions = new ArrayList<>();
    }

    public void addProduct(Product product) {
        inventory.addProduct(product);
    }

    public void removeProduct(int productId) {
        inventory.removeProduct(productId);
    }

    public void updateStock(int productId, int amount) {

        Product product = inventory.findProduct(productId);

        if (product == null) {
            throw new IllegalArgumentException(
                    "Ürün bulunamadı."
            );
        }

        if (amount == 0 || amount == Integer.MIN_VALUE) {
            throw new IllegalArgumentException(
                    "Geçerli bir stok miktarı girilmelidir."
            );
        }

        if (amount > 0) {

            product.increaseStock(amount);

            transactions.add(
                    new StockTransaction(product, amount, "GIRIS")
            );

        } else {

            int quantity = -amount;

            product.decreaseStock(quantity);

            transactions.add(
                    new StockTransaction(product, quantity, "CIKIS")
            );
        }
    }

    public void checkStockLevel() {

        for (Product product : inventory.getProducts()) {

            StockAlert alert = new StockAlert(product);

            if (alert.isAlertRequired()) {
                System.out.println(alert.getAlertMessage());
            }
        }
    }

    public void listProducts() {
        inventory.listProducts();
    }

    public List<StockTransaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public void listTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("Henüz stok hareketi bulunmuyor.");
            return;
        }

        for (StockTransaction transaction : transactions) {
            System.out.println(
                    transaction.getTransactionDetails()
            );
        }
    }
}
