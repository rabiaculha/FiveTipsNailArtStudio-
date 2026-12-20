//timeslot saat aralıgı
package appointment;

import java.time.LocalTime;
import java.util.Objects;

public class TimeSlot {
    private LocalTime startTime; //kapsülleme
    private LocalTime endTime;

public TimeSlot(LocalTime startTime, LocalTime endTime) {
    if (startTime == null || endTime == null
            || !startTime.isBefore(endTime)) {
        throw new IllegalArgumentException(
                "Start time must be before end time."
        );
    }

    this.startTime = startTime;
    this.endTime = endTime;
}
public LocalTime getStartTime() {
    return startTime;
}

public void setStartTime(LocalTime startTime) {
    if (startTime == null || !startTime.isBefore(endTime)) {
        throw new IllegalArgumentException(
                "Start time must be before end time."
        );
    }
    this.startTime = startTime;
}

public LocalTime getEndTime() {
    return endTime;
}

public void setEndTime(LocalTime endTime) {
    if (endTime == null || !startTime.isBefore(endTime)) {
        throw new IllegalArgumentException(
                "End time must be after start time."
        );
    }
    this.endTime = endTime;
}
public boolean overlaps(TimeSlot other) {  //cakısma kontrolu
    Objects.requireNonNull(other, "Other time slot cannot be null.");

    return startTime.isBefore(other.endTime)
            && endTime.isAfter(other.startTime);
}

@Override //ust sınıftan gelen verıyı yenıden tanımladık
public String toString() {
    return startTime + "-" + endTime;
}
}