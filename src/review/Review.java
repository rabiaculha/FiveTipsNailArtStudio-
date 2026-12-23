
package review;

import java.time.LocalDateTime;

public class Review implements java.io.Serializable {

    private int reviewId;
    private int customerId;
    private int serviceId;
    private String comment;
    private int rating;
    private LocalDateTime reviewDate;

    public Review(int reviewId, int customerId, int serviceId,
                  String comment, int rating) {

        if (reviewId <= 0 || customerId <= 0 || serviceId <= 0) {
            throw new IllegalArgumentException(
                    "ID değerleri pozitif olmalıdır."
            );
        }

        if (comment == null || comment.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Yorum boş olamaz."
            );
        }

        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                    "Puan 1 ile 5 arasında olmalıdır."
            );
        }

        this.reviewId = reviewId;
        this.customerId = customerId;
        this.serviceId = serviceId;
        this.comment = comment;
        this.rating = rating;
        this.reviewDate = LocalDateTime.now();
    }

    public int getReviewId() {
        return reviewId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public String getComment() {
        return comment;
    }

    public int getRating() {
        return rating;
    }

    public LocalDateTime getReviewDate() {
        return reviewDate;
    }

    public String getReviewDetails() {
        return "Müşteri ID: " + customerId
                + " | Hizmet ID: " + serviceId
                + " | Yorum: " + comment
                + " | Puan: " + rating + "/5"
                + " | Tarih: " + reviewDate;
    }
}
