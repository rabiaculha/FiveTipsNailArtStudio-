
package review;

import java.util.ArrayList;
import java.util.List;

public class ReviewManager {

    private List<Review> reviews;

    public ReviewManager() {
        reviews = new ArrayList<>();
    }

    public int nextId() {
        return reviews.stream().mapToInt(Review::getReviewId).max().orElse(0) + 1;
    }

    public void restoreReviews(List<Review> saved) {
        reviews.clear();
        reviews.addAll(saved);
    }

    public void addReview(Review review) {

        if (review == null) {
            throw new IllegalArgumentException("Yorum boş olamaz.");
        }

        if (findReview(review.getReviewId()) != null) {
            throw new IllegalArgumentException(
                    "Bu yorum ID zaten kullanılıyor."
            );
        }

        reviews.add(review);
    }

    public Review findReview(int reviewId) {

        for (Review review : reviews) {
            if (review.getReviewId() == reviewId) {
                return review;
            }
        }

        return null;
    }

    public void removeReview(int reviewId) {

        boolean removed = reviews.removeIf(
                review -> review.getReviewId() == reviewId
        );

        if (!removed) {
            throw new IllegalArgumentException("Yorum bulunamadı.");
        }
    }

    public List<Review> getReviews() {
        return new ArrayList<>(reviews);
    }

    public void listReviews() {

        if (reviews.isEmpty()) {
            System.out.println("Henüz yorum bulunmuyor.");
            return;
        }

        for (Review review : reviews) {
            System.out.println(review.getReviewDetails());
        }
    }
}
