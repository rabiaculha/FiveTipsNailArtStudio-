
package inventory;

public class NailFile extends Product {

    private int gritLevel;
    private String fileType;

    public NailFile(int productId, String productName,
                    double unitPrice, int stockQuantity,
                    int criticalStockLevel,
                    int gritLevel, String fileType) {

        super(productId, productName, unitPrice,
                stockQuantity, criticalStockLevel);

        if (gritLevel <= 0) {
            throw new IllegalArgumentException(
                    "Aşındırma derecesi pozitif olmalıdır.");
        }

        if (fileType == null || fileType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Törpü türü boş olamaz.");
        }

        this.gritLevel = gritLevel;
        this.fileType = fileType;
    }

    public int getGritLevel() {
        return gritLevel;
    }

    public String getFileType() {
        return fileType;
    }

    @Override
    public String getProductType() {
        return "Törpü";
    }
}
