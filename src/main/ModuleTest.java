
package main;

import inventory.*;
import review.*;

import java.util.Arrays;
import java.util.List;

public class ModuleTest {

    public static void main(String[] args) {

        // 1. Ürün oluşturma

        NailPolish polish = new NailPolish(
                1, "Kırmızı Oje", 150, 3, 5,
                "Kırmızı", "Golden Rose"
        );

        GelProduct gel = new GelProduct(
                2, "Kalıcı Oje Jeli", 250, 10, 3,
                50, "Tırnak"
        );


        // 2. Stok yönetimi

        Inventory inventory = new Inventory();
        InventoryManager manager =
                new InventoryManager(inventory);

        manager.addProduct(polish);
        manager.addProduct(gel);

        System.out.println("---- ÜRÜN LİSTESİ ----");
        manager.listProducts();


        // 3. Stok uyarısı

        StockAlert alert = new StockAlert(polish);

        System.out.println("\n---- STOK UYARISI ----");
        System.out.println(alert.getAlertMessage());


        // 4. Stok girişi

        manager.updateStock(1, 10);

        System.out.println("\n---- STOK GİRİŞİ SONRASI ----");
        manager.listProducts();


        // 5. Stok çıkışı

        manager.updateStock(1, -2);

        System.out.println("\n---- STOK ÇIKIŞI SONRASI ----");
        manager.listProducts();


        // 6. Stok hareketleri

        System.out.println("\n---- STOK HAREKETLERİ ----");
        manager.listTransactions();


        // 7. Müşteri yorumu

        Review review = new Review(
                1, 101, 201,
                "Hizmetten çok memnun kaldım.", 5
        );

        ReviewManager reviewManager =
                new ReviewManager();

        reviewManager.addReview(review);

        System.out.println("\n---- MÜŞTERİ YORUMLARI ----");
        reviewManager.listReviews();


        // 8. Puan hesaplama

        List<Rating> ratings = Arrays.asList(
                new Rating(1, 101, 201, 5),
                new Rating(2, 102, 201, 4),
                new Rating(3, 103, 201, 3)
        );

        RatingCalculator calculator =
                new RatingCalculator();

        System.out.println("\n---- ORTALAMA PUAN ----");

        System.out.println(
                calculator.calculateAverageRating(ratings)
        );


        // 9. Ürün arama

        System.out.println("\n---- ÜRÜN ARAMA ----");

        Product foundProduct = inventory.findProduct(1);

        if (foundProduct != null) {
            System.out.println(
                    "Bulunan ürün: " + foundProduct.getProductName()
            );
        } else {
            System.out.println("Ürün bulunamadı.");
        }


        // 10. Test tamamlandı

        System.out.println("\n---- TÜM TESTLER TAMAMLANDI ----");
    }
}
