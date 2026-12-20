//Randevu alınabilirlik arayüzü
package appointment;

import java.time.LocalDate;

public interface Reservable {
    String getEmployeeId();

    LocalDate getDate();

    TimeSlot getTimeSlot();

    AppointmentStatus getStatus();
}
