package appointment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppointmentHistory {
    private final List<Appointment> history = new ArrayList<>();

    public void record(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Appointment cannot be null."
            );
        }

        if (appointment.getStatus() != AppointmentStatus.CANCELLED
                && appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Only cancelled or completed appointments can be recorded."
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
                    "Customer ID cannot be empty."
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
