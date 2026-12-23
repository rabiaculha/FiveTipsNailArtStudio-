package appointment;

import employee.Employee;
import service.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DateTimeException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class AppointmentMenu {

    private final AppointmentManager manager;
    private final Scanner scanner;
    private Runnable saveAction = () -> {};
    public void setSaveAction(Runnable action) { this.saveAction = action; }

    public AppointmentMenu(AppointmentManager manager, Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void start(String customerId) {

        while (true) {
            System.out.println("\n--- Randevu Menüsü ---");
            System.out.println("1. Randevu oluştur");
            System.out.println("2. Randevularımı görüntüle");
            System.out.println("3. Randevuyu iptal et");
            System.out.println("4. Randevu geçmişimi görüntüle");
            System.out.println("0. Geri dön");
            System.out.print("Seçiminizi girin: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        createAppointment(customerId);
                        break;
                    case "2":
                        viewAppointments(customerId);
                        break;
                    case "3":
                        cancelAppointment(customerId);
                        break;
                    case "4":
                        viewHistory(customerId);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Geçersiz seçim.");
                }
            } catch (DateTimeException e) {
                System.out.println("Hata: Tarihi YYYY-MM-DD, saati HH:mm biçiminde girin.");
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }

    private void createAppointment(String customerId) {
        if (manager.getServiceManager().getServices().isEmpty()) {
            System.out.println("Randevu için kayıtlı hizmet bulunmuyor.");
            return;
        }
        System.out.println("Hizmetler");
        for (Service service : manager.getServiceManager().getServices()) {
            System.out.println(service.getServiceId() + " - " + service.getServiceName()
                    + " (" + service.calculateDuration() + " dk, " + service.getPrice() + " TL)");
        }
        System.out.print("Hizmet ID: ");
        int serviceId;
        try {
            serviceId = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Geçerli bir hizmet ID girin.");
            return;
        }
        if (manager.getServiceManager().findService(serviceId) == null) {
            System.out.println("Hizmet bulunamadı.");
            return;
        }
        if (manager.getEmployeeManager().getEmployees().isEmpty()) {
            System.out.println("Randevu için kayıtlı çalışan bulunmuyor.");
            return;
        }
        System.out.println("Çalışanlar");
        for (Employee employee : manager.getEmployeeManager().getEmployees()) {
            System.out.println(employee.getEmployeeId() + " - " + employee.getName());
        }
        System.out.print("Çalışan ID: ");
        String employeeId = scanner.nextLine().trim();

        System.out.print("Tarih (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());

        System.out.print("Başlangıç saati (HH:mm): ");
        LocalTime start = LocalTime.parse(scanner.nextLine().trim());

        Appointment appointment = manager.createAppointment(
                customerId, employeeId, serviceId, date, start
        );

        System.out.println("Randevu oluşturuldu: " + appointment);
        saveAction.run();
    }

    private void viewAppointments(String customerId) {
        boolean found = false;

        for (Appointment appointment : manager.listAppointments()) {
            if (appointment.getCustomerId().equals(customerId)) {
                System.out.println(appointment);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Randevu bulunamadı.");
        }
    }

    private void cancelAppointment(String customerId) {
        System.out.print("Randevu ID: ");
        String appointmentId = scanner.nextLine().trim();

        for (Appointment appointment : manager.listAppointments()) {
            if (appointment.getAppointmentId().equals(appointmentId)
                    && appointment.getCustomerId().equals(customerId)) {

                manager.cancelAppointment(appointmentId);
                System.out.println("Randevu iptal edildi.");
                saveAction.run();
                return;
            }
        }

        System.out.println("Randevu bulunamadı.");
    }

    private void viewHistory(String customerId) {
        boolean found = false;

        for (Appointment appointment :
                manager.getHistoryForCustomer(customerId)) {
            System.out.println(appointment);
            found = true;
        }

        if (!found) {
            System.out.println("Geçmiş kaydı bulunamadı.");
        }
    }
}