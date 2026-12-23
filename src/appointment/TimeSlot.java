//timeslot saat aralıgı
package appointment;

import java.time.LocalTime;
import java.time.Duration;
import java.util.Objects;

public class TimeSlot implements java.io.Serializable {
    private LocalTime startTime; //kapsülleme
    private LocalTime endTime;

public TimeSlot(LocalTime startTime, LocalTime endTime) {
    if (startTime == null || endTime == null
            || !startTime.isBefore(endTime)) {
        throw new IllegalArgumentException(
                "Başlangıç saati bitiş saatinden önce olmalıdır."
        );
    }

    validateDuration(startTime, endTime);
    this.startTime = startTime;
    this.endTime = endTime;
}
private static void validateDuration(LocalTime start, LocalTime end) {
    if (Duration.between(start, end).compareTo(Duration.ofHours(1)) > 0) {
        throw new IllegalArgumentException("Randevu süresi 60 dakikayı geçemez.");
    }
}

public LocalTime getStartTime() {
    return startTime;
}

public void setStartTime(LocalTime startTime) {
    if (startTime == null || !startTime.isBefore(endTime)) {
        throw new IllegalArgumentException(
                "Başlangıç saati bitiş saatinden önce olmalıdır."
        );
    }
    validateDuration(startTime, endTime);
    this.startTime = startTime;
}

public LocalTime getEndTime() {
    return endTime;
}

public void setEndTime(LocalTime endTime) {
    if (endTime == null || !startTime.isBefore(endTime)) {
        throw new IllegalArgumentException(
                "Bitiş saati başlangıç saatinden sonra olmalıdır."
        );
    }
    validateDuration(startTime, endTime);
    this.endTime = endTime;
}
public boolean overlaps(TimeSlot other) {  //cakısma kontrolu
    Objects.requireNonNull(other, "Karşılaştırılacak saat aralığı boş olamaz.");

    return startTime.isBefore(other.endTime)
            && endTime.isAfter(other.startTime);
}

@Override //ust sınıftan gelen verıyı yenıden tanımladık
public String toString() {
    return startTime + "-" + endTime;
}
}