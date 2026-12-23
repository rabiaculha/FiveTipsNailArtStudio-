package appointment;

import java.time.LocalDate;

public class Appointment implements java.io.Serializable, Reservable {

    private final String appointmentId;
    private final String customerId;
    private final String employeeId;
    private LocalDate date;
    private TimeSlot timeSlot;
    private AppointmentStatus status;
    private String serviceName;

    public String getServiceName() {
        return serviceName;
    }

    void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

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
                    "Kimlikler boş olamaz."
            );
        }

        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Tarih boş olamaz veya geçmişte olamaz."
            );
        }

        if (timeSlot == null) {
            throw new IllegalArgumentException(
                    "Saat aralığı boş olamaz."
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
                    "Tarih boş olamaz veya geçmişte olamaz."
            );
        }

        this.date = date;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        if (timeSlot == null) {
            throw new IllegalArgumentException(
                    "Saat aralığı boş olamaz."
            );
        }

        this.timeSlot = timeSlot;
    }

    public void confirm() {
        if (status != AppointmentStatus.PENDING) {
            throw new IllegalStateException(
                    "Yalnızca bekleyen randevular onaylanabilir."
            );
        }

        status = AppointmentStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == AppointmentStatus.COMPLETED
                || status == AppointmentStatus.CANCELLED) {
            throw new IllegalStateException(
                    "Tamamlanmış veya zaten iptal edilmiş randevular iptal edilemez."
            );
        }

        status = AppointmentStatus.CANCELLED;
    }

    public void complete() {
        if (status != AppointmentStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Yalnızca onaylanmış randevular tamamlanabilir."
            );
        }

        status = AppointmentStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "Randevu " + appointmentId
                + " | Müşteri " + customerId
                + (serviceName == null ? "" : " | Hizmet " + serviceName)
                + " | Çalışan " + employeeId
                + " | Tarih " + date
                + " | Saat " + timeSlot
                + " | Durum " + status.getDisplayName();
    }
}