package appointment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppointmentHistory {
    private final List<Appointment> history = new ArrayList<>();

    public void clear() {
        history.clear();
    }

    public void record(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Randevu boş olamaz."
            );
        }

        if (appointment.getStatus() != AppointmentStatus.CANCELLED
                && appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Yalnızca iptal edilmiş veya tamamlanmış randevular geçmişe kaydedilebilir."
            );
        }

        history.add(appointment);
    }

    public List<Appointment> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public List<Appointment> getHistoryForCustomer(String customerId) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException(
                    "Müşteri kimliği boş olamaz."
            );
        }

        List<Appointment> customerHistory = new ArrayList<>();

        for (Appointment appointment : history) {
            if (appointment.getCustomerId().equals(customerId)) {
                customerHistory.add(appointment);
            }
        }

        return Collections.unmodifiableList(customerHistory);
    }
}
