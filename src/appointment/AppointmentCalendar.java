package appointment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AppointmentCalendar {

    public List<Appointment> getAppointmentsForDate(
            List<Appointment> appointments, LocalDate date) {

        if (appointments == null || date == null) {
            throw new IllegalArgumentException(
                    "Appointments and date cannot be empty."
            );
        }

        List<Appointment> result = new ArrayList<>();

        for (Appointment appointment : appointments) {
            if (appointment.getDate().equals(date)
                    && appointment.getStatus() != AppointmentStatus.CANCELLED) {
                result.add(appointment);
            }
        }

        result.sort(
                Comparator.comparing(
                        (Appointment appointment) ->
                                appointment.getTimeSlot().getStartTime()
                )
        );

        return result;
    }

    public List<Appointment> getAppointmentsForEmployee(
            List<Appointment> appointments, String employeeId) {

        if (appointments == null || employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException(
                    "Appointments and employee ID cannot be empty."
            );
        }

        List<Appointment> result = new ArrayList<>();

        for (Appointment appointment : appointments) {
            if (appointment.getEmployeeId().equals(employeeId)
                    && appointment.getStatus() != AppointmentStatus.CANCELLED) {
                result.add(appointment);
            }
        }

        result.sort(
                Comparator.comparing(Appointment::getDate)
                        .thenComparing(
                                appointment ->
                                        appointment.getTimeSlot().getStartTime()
                        )
        );

        return result;
    }
}