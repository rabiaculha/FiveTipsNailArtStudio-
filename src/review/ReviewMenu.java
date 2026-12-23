
package review;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReviewMenu {

    private final ReviewManager reviewManager;
    private final service.ServiceManager services;
    private final Scanner scanner;
    private final Runnable saveAction;

    public ReviewMenu(Scanner scanner) {
        this(scanner, new ReviewManager(), null, () -> {});
    }

    public ReviewMenu(Scanner scanner, ReviewManager reviewManager, service.ServiceManager services,
                      Runnable saveAction) {
        this.saveAction = saveAction;
        this.scanner = scanner;
        this.reviewManager = reviewManager;
        this.services = services;
    }

    public void start(int customerId) {

        if (customerId <= 0) {
            System.out.println("Geçersiz müşteri. Yorum yapamazsınız.");
            return;
        }

        while (true) {
            System.out.println("\n===== YORUM VE PUANLAMA =====");
            System.out.println("1. Yorum Ekle");
            System.out.println("2. Yorumları Listele");
            System.out.println("3. Ortalama Puanı Göster");
            System.out.println("0. Ana Menüye Dön");
            System.out.print("Seçiminiz: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addReview(customerId);
                        break;

                    case 2:
                        reviewManager.listReviews();
                        break;

                    case 3:
                        double average = reviewManager.getReviews().stream()
                                .mapToInt(Review::getRating).average().orElse(0.0);

                        System.out.println("Ortalama puan: "
                                + String.format("%.2f", average));
                        break;

                    case 0:
                        return;

                    default:
                        System.out.println("Geçersiz seçim!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lütfen sayısal bir değer girin.");
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }

    private void addReview(int customerId) {

        System.out.println("\n----- YORUM EKLE -----");

        System.out.print("Hizmet ID: ");
        int serviceId = Integer.parseInt(scanner.nextLine());

        if (services != null && services.findService(serviceId) == null) {
            System.out.println("Hizmet bulunamadı.");
            return;
        }

        System.out.print("Yorumunuz: ");
        String comment = scanner.nextLine();

        System.out.print("Puanınız (1-5): ");
        int score = Integer.parseInt(scanner.nextLine());

        Review review = new Review(
                reviewManager.nextId(), customerId, serviceId, comment, score
        );
        reviewManager.addReview(review);
        saveAction.run();

        System.out.println("Yorum ve puan başarıyla eklendi!");
    }
}
