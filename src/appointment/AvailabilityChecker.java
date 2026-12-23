package appointment;

import java.time.LocalDate;
import java.util.List;

public class AvailabilityChecker {
    public boolean checkAvailability(String employeeId,
                                     LocalDate date,
                                     TimeSlot requestedSlot,
                                     List<? extends Reservable> appointments) {
        if (employeeId == null || employeeId.isBlank()
                || date == null
                || requestedSlot == null
                || appointments == null) {
            throw new IllegalArgumentException(
                    "Uygunluk kontrolü için gerekli bilgiler boş olamaz."
            );
        }

        for (Reservable existingAppointment : appointments) {
            if (existingAppointment.getStatus() != AppointmentStatus.CANCELLED
                    && existingAppointment.getEmployeeId().equals(employeeId)
                    && existingAppointment.getDate().equals(date)
                    && existingAppointment.getTimeSlot().overlaps(requestedSlot)) {
                return false;
            }
        }

        return true;
    }
}
