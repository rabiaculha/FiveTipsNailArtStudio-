package appointment;

import employee.WorkSchedule;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

public class AppointmentManager {
    private final List<Appointment> appointments = new ArrayList<>();
    private final AppointmentValidator validator = new AppointmentValidator();
    private final AvailabilityChecker availabilityChecker = new AvailabilityChecker();
    private final AppointmentCalendar calendar = new AppointmentCalendar();
    private final AppointmentHistory history = new AppointmentHistory();

    private final Map<String, List<WorkSchedule>> workSchedules = new HashMap<>();

    private int nextAppointmentNumber = 1;

    public void registerWorkSchedule(String employeeId, WorkSchedule schedule) {
        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("Work schedule cannot be null.");
        }

        workSchedules
                .computeIfAbsent(employeeId, id -> new ArrayList<>())
                .add(schedule);
    }

    public Appointment createAppointment(
            String customerId,
            String employeeId,
            LocalDate date,
            TimeSlot timeSlot) {

        validator.validateAppointment(date, timeSlot);

        if (!isWithinWorkSchedule(employeeId, date, timeSlot)) {
            throw new IllegalStateException(
                    "The appointment is outside the employee's work schedule."
            );
        }

        boolean available = availabilityChecker.checkAvailability(
                employeeId, date, timeSlot, appointments
        );

        if (!available) {
            throw new IllegalStateException(
                    "The employee is not available at that time."
            );
        }

        String appointmentId = "A-" + nextAppointmentNumber;
        nextAppointmentNumber++;

        Appointment appointment = new Appointment(
                appointmentId, customerId, employeeId, date, timeSlot
        );

        appointments.add(appointment);
        return appointment;
    }

    public Appointment createAppointment(
            String customerId,
            String employeeId,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime) {

        validator.validateAppointment(date, startTime, endTime);

        TimeSlot timeSlot = new TimeSlot(startTime, endTime);

        return createAppointment(customerId, employeeId, date, timeSlot);
    }

    public List<Appointment> listAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    public void cancelAppointment(String appointmentId) {
        Appointment appointment = findAppointmentById(appointmentId);
        appointment.cancel();
        history.record(appointment);
    }

    public void confirmAppointment(String appointmentId) {
        Appointment appointment = findAppointmentById(appointmentId);
        appointment.confirm();
    }

    public void completeAppointment(String appointmentId) {
        Appointment appointment = findAppointmentById(appointmentId);
        appointment.complete();
        history.record(appointment);
    }

    public void updateAppointment(
            String appointmentId,
            LocalDate newDate,
            TimeSlot newTimeSlot) {

        validator.validateAppointment(newDate, newTimeSlot);

        Appointment appointment = findAppointmentById(appointmentId);

        if (appointment.getStatus() == AppointmentStatus.CANCELLED
                || appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Cancelled or completed appointments cannot be updated."
            );
        }

        if (!isWithinWorkSchedule(
                appointment.getEmployeeId(), newDate, newTimeSlot)) {
            throw new IllegalStateException(
                    "The appointment is outside the employee's work schedule."
            );
        }

        List<Appointment> otherAppointments = new ArrayList<>(appointments);
        otherAppointments.remove(appointment);

        boolean available = availabilityChecker.checkAvailability(
                appointment.getEmployeeId(),
                newDate,
                newTimeSlot,
                otherAppointments
        );

        if (!available) {
            throw new IllegalStateException(
                    "The employee is not available at that time."
            );
        }

        appointment.setDate(newDate);
        appointment.setTimeSlot(newTimeSlot);
    }

    public List<Appointment> getAppointmentsForDate(LocalDate date) {
        return calendar.getAppointmentsForDate(appointments, date);
    }

    public List<Appointment> getAppointmentsByEmployee(String employeeId) {
        return calendar.getAppointmentsForEmployee(appointments, employeeId);
    }

    public List<Appointment> getAppointmentHistory() {
        return history.getHistory();
    }

    public List<Appointment> getHistoryForCustomer(String customerId) {
        return history.getHistoryForCustomer(customerId);
    }

    private boolean isWithinWorkSchedule(
            String employeeId,
            LocalDate date,
            TimeSlot timeSlot) {

        List<WorkSchedule> schedules = workSchedules.get(employeeId);

        if (schedules == null) {
            return false;
        }

        String dayName = date.getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.forLanguageTag("tr"));

        LocalTime requestedStart = timeSlot.getStartTime();
        LocalTime requestedEnd = timeSlot.getEndTime();

        for (WorkSchedule schedule : schedules) {
            if (schedule.getWorkDay().equalsIgnoreCase(dayName)) {
                LocalTime workStart = LocalTime.parse(schedule.getStartTime());
                LocalTime workEnd = LocalTime.parse(schedule.getEndTime());

                if (!requestedStart.isBefore(workStart)
                        && !requestedEnd.isAfter(workEnd)) {
                    return true;
                }
            }
        }

        return false;
    }

    private Appointment findAppointmentById(String appointmentId) {
        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId().equals(appointmentId)) {
                return appointment;
            }
        }

        throw new NoSuchElementException(
                "Appointment not found: " + appointmentId
        );
    }
}