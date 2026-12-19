
package review;

import java.util.List;

public class RatingCalculator {

    public double calculateAverageRating(List<Rating> ratings) {

        if (ratings == null || ratings.isEmpty()) {
            return 0.0;
        }

        int totalScore = 0;

        for (Rating rating : ratings) {

            if (rating == null) {
                throw new IllegalArgumentException(
                        "Puan listesinde boş kayıt bulunamaz."
                );
            }

            totalScore += rating.getScore();
        }

        return (double) totalScore / ratings.size();
    }
}
