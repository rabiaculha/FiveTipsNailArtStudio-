package appointment;

import java.time.LocalDate;

public class Appointment implements Reservable {

    private final String appointmentId;
    private final String customerId;
    private final String employeeId;
    private LocalDate date;
    private TimeSlot timeSlot;
    private AppointmentStatus status;

    public Appointment(
            String appointmentId,
            String customerId,
            String employeeId,
            LocalDate date,
            TimeSlot timeSlot) {

        if (appointmentId == null || appointmentId.isBlank()
                || customerId == null || customerId.isBlank()
                || employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException(
                    "IDs cannot be empty."
            );
        }

        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Date cannot be empty or in the past."
            );
        }

        if (timeSlot == null) {
            throw new IllegalArgumentException(
                    "Time slot cannot be empty."
            );
        }

        this.appointmentId = appointmentId;
        this.customerId = customerId;
        this.employeeId = employeeId;
        this.date = date;
        this.timeSlot = timeSlot;
        this.status = AppointmentStatus.PENDING;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getCustomerId() {
        return customerId;
    }

    @Override
    public String getEmployeeId() {
        return employeeId;
    }

    @Override
    public LocalDate getDate() {
        return date;
    }

    @Override
    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    @Override
    public AppointmentStatus getStatus() {
        return status;
    }

    public void setDate(LocalDate date) {
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Date cannot be empty or in the past."
            );
        }

        this.date = date;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        if (timeSlot == null) {
            throw new IllegalArgumentException(
                    "Time slot cannot be empty."
            );
        }

        this.timeSlot = timeSlot;
    }

    public void confirm() {
        if (status != AppointmentStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending appointments can be confirmed."
            );
        }

        status = AppointmentStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == AppointmentStatus.COMPLETED
                || status == AppointmentStatus.CANCELLED) {
            throw new IllegalStateException(
                    "Completed or already-cancelled appointments cannot be cancelled."
            );
        }

        status = AppointmentStatus.CANCELLED;
    }

    public void complete() {
        if (status != AppointmentStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Only confirmed appointments can be completed."
            );
        }

        status = AppointmentStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "Appointment " + appointmentId
                + " | Customer " + customerId
                + " | Employee " + employeeId
                + " | Date " + date
                + " | Time " + timeSlot
                + " | Status " + status;
    }
}