
package inventory;

import java.time.LocalDateTime;

public class StockTransaction {

    private Product product;
    private int quantity;
    private String transactionType;
    private LocalDateTime transactionDate;

    public StockTransaction(Product product, int quantity,
                            String transactionType) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Ürün bilgisi boş olamaz."
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "İşlem miktarı pozitif olmalıdır."
            );
        }

        if (!transactionType.equals("GIRIS")
                && !transactionType.equals("CIKIS")) {
            throw new IllegalArgumentException(
                    "İşlem türü GIRIS veya CIKIS olmalıdır."
            );
        }

        this.product = product;
        this.quantity = quantity;
        this.transactionType = transactionType;
        this.transactionDate = LocalDateTime.now();
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public String getTransactionDetails() {
        return product.getProductName()
                + " | İşlem: " + transactionType
                + " | Miktar: " + quantity
                + " | Tarih: " + transactionDate;
    }
}
