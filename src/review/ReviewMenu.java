
package review;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReviewMenu {

    private ReviewManager reviewManager;
    private List<Rating> ratings;
    private RatingCalculator ratingCalculator;
    private Scanner scanner;

    public ReviewMenu(Scanner scanner) {
        this.scanner = scanner;
        this.reviewManager = new ReviewManager();
        this.ratings = new ArrayList<>();
        this.ratingCalculator = new RatingCalculator();
    }

    public void start() {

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
                        addReview();
                        break;

                    case 2:
                        reviewManager.listReviews();
                        break;

                    case 3:
                        double average =
                                ratingCalculator.calculateAverageRating(ratings);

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

    private void addReview() {

        System.out.println("\n----- YORUM EKLE -----");

        System.out.print("Yorum ID: ");
        int reviewId = Integer.parseInt(scanner.nextLine());

        System.out.print("Müşteri ID: ");
        int customerId = Integer.parseInt(scanner.nextLine());

        System.out.print("Hizmet ID: ");
        int serviceId = Integer.parseInt(scanner.nextLine());

        System.out.print("Yorumunuz: ");
        String comment = scanner.nextLine();

        System.out.print("Puanınız (1-5): ");
        int score = Integer.parseInt(scanner.nextLine());

        Review review = new Review(
                reviewId, customerId, serviceId, comment, score
        );

        Rating rating = new Rating(
                reviewId, customerId, serviceId, score
        );

        reviewManager.addReview(review);
        ratings.add(rating);

        System.out.println("Yorum ve puan başarıyla eklendi!");
    }
}
