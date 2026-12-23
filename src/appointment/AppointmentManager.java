package appointment;

import employee.WorkSchedule;
import employee.Employee;
import employee.EmployeeManager;
import service.Service;
import service.ServiceManager;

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

    private final EmployeeManager employees = new EmployeeManager();
    private final ServiceManager services = new ServiceManager();

    public ServiceManager getServiceManager() {
        return services;
    }

    public Appointment createAppointment(String customerId, String employeeId,
                                         int serviceId, LocalDate date, LocalTime start) {
        Service service = services.findService(serviceId);
        if (service == null) throw new IllegalArgumentException("Hizmet bulunamadı.");
        if (start == null) throw new IllegalArgumentException("Başlangıç saati boş olamaz.");
        LocalTime end = start.plusMinutes(service.calculateDuration());
        Appointment appointment = createAppointment(customerId, employeeId, date, start, end);
        appointment.setServiceName(service.getServiceName());
        return appointment;
    }

    public EmployeeManager getEmployeeManager() {
        return employees;
    }

    public Employee findEmployee(String id) {
        try {
            return employees.findEmployee(Integer.parseInt(id));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private int nextAppointmentNumber = 1;

    public void registerWorkSchedule(String employeeId, WorkSchedule schedule) {
        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Çalışan kimliği boş olamaz.");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("Çalışma takvimi boş olamaz.");
        }

        Employee employee = findEmployee(employeeId);
        if (employee == null) throw new IllegalArgumentException("Çalışan bulunamadı.");
        employee.setWorkSchedule(schedule);
    }

    public Appointment createAppointment(
            String customerId,
            String employeeId,
            LocalDate date,
            TimeSlot timeSlot) {

        validator.validateAppointment(date, timeSlot);
        if (findEmployee(employeeId) == null) {
            throw new IllegalArgumentException("Çalışan bulunamadı.");
        }
        employeeId = Integer.toString(findEmployee(employeeId).getEmployeeId());

        if (!isWithinWorkSchedule(employeeId, date, timeSlot)) {
            throw new IllegalStateException(
                    "Randevu çalışanın mesai saatleri dışında."
            );
        }

        boolean available = availabilityChecker.checkAvailability(
                employeeId, date, timeSlot, appointments
        );

        if (!available) {
            throw new IllegalStateException(
                    "Çalışan bu saatte müsait değil."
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

    public void restoreAppointments(List<Appointment> saved) {
        appointments.clear();
        history.clear();
        nextAppointmentNumber = 1;
        for (Appointment appointment : saved) {
            appointments.add(appointment);
            if (appointment.getStatus() == AppointmentStatus.CANCELLED
                    || appointment.getStatus() == AppointmentStatus.COMPLETED) history.record(appointment);
            int number = Integer.parseInt(appointment.getAppointmentId().substring(2));
            nextAppointmentNumber = Math.max(nextAppointmentNumber, number + 1);
        }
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
                    "İptal edilmiş veya tamamlanmış randevular güncellenemez."
            );
        }

        if (!isWithinWorkSchedule(
                appointment.getEmployeeId(), newDate, newTimeSlot)) {
            throw new IllegalStateException(
                    "Randevu çalışanın mesai saatleri dışında."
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
                    "Çalışan bu saatte müsait değil."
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

        Employee employee = findEmployee(employeeId);
        if (employee == null) return false;
        List<WorkSchedule> schedules = employee.getWorkSchedules();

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
                "Randevu bulunamadı: " + appointmentId
        );
    }
}