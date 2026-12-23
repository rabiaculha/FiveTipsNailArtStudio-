package appointment;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentValidator {
    public void validateAppointment(LocalDate date, TimeSlot timeSlot) {
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Randevu tarihi boş olamaz veya geçmişte olamaz."
            );
        }

        if (timeSlot != null && date.equals(LocalDate.now())
                && !timeSlot.getStartTime().isAfter(java.time.LocalTime.now())) {
            throw new IllegalArgumentException("Geçmiş saatlere randevu alınamaz.");
        }

        if (timeSlot == null) {
            throw new IllegalArgumentException(
                    "Randevunun saat aralığı boş olamaz."
            );
        }
    }

    public void validateAppointment(LocalDate date,
                                    LocalTime startTime,
                                    LocalTime endTime) {
        TimeSlot timeSlot = new TimeSlot(startTime, endTime);
        validateAppointment(date, timeSlot);
    }
}
