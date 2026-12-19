
package review;

public class Rating {

    private int ratingId;
    private int customerId;
    private int serviceId;
    private int score;

    public Rating(int ratingId, int customerId,
                  int serviceId, int score) {

        if (ratingId <= 0 || customerId <= 0 || serviceId <= 0) {
            throw new IllegalArgumentException(
                    "ID değerleri pozitif olmalıdır."
            );
        }

        if (score < 1 || score > 5) {
            throw new IllegalArgumentException(
                    "Puan 1 ile 5 arasında olmalıdır."
            );
        }

        this.ratingId = ratingId;
        this.customerId = customerId;
        this.serviceId = serviceId;
        this.score = score;
    }

    public int getRatingId() {
        return ratingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public int getScore() {
        return score;
    }

    public String getRatingDetails() {
        return "Puan ID: " + ratingId
                + " | Müşteri ID: " + customerId
                + " | Hizmet ID: " + serviceId
                + " | Puan: " + score + "/5";
    }
}
