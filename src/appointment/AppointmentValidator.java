package appointment;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentValidator {
    public void validateAppointment(LocalDate date, TimeSlot timeSlot) {
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Appointment date cannot be empty or in the past."
            );
        }

        if (timeSlot == null) {
            throw new IllegalArgumentException(
                    "Appointment time slot cannot be empty."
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
