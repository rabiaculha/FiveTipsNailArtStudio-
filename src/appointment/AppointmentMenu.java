package appointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DateTimeException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class AppointmentMenu {

    private final AppointmentManager manager;
    private final Scanner scanner;

    public AppointmentMenu(AppointmentManager manager, Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void start(String customerId) {

        while (true) {
            System.out.println("\n--- Appointment Menu ---");
            System.out.println("1. Create appointment");
            System.out.println("2. View my appointments");
            System.out.println("3. Cancel appointment");
            System.out.println("4. View my history");
            System.out.println("0. Back");
            System.out.print("Enter your choice: ");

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
                        System.out.println("Invalid choice.");
                }
            } catch (DateTimeException | IllegalArgumentException
                     | IllegalStateException | NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void createAppointment(String customerId) {
        System.out.print("Employee ID: ");
        String employeeId = scanner.nextLine().trim();

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());

        System.out.print("Start time (HH:mm): ");
        LocalTime start = LocalTime.parse(scanner.nextLine().trim());

        System.out.print("End time (HH:mm): ");
        LocalTime end = LocalTime.parse(scanner.nextLine().trim());

        Appointment appointment = manager.createAppointment(
                customerId, employeeId, date, start, end
        );

        System.out.println("Appointment created: " + appointment);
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
            System.out.println("No appointments found.");
        }
    }

    private void cancelAppointment(String customerId) {
        System.out.print("Appointment ID: ");
        String appointmentId = scanner.nextLine().trim();

        for (Appointment appointment : manager.listAppointments()) {
            if (appointment.getAppointmentId().equals(appointmentId)
                    && appointment.getCustomerId().equals(customerId)) {

                manager.cancelAppointment(appointmentId);
                System.out.println("Appointment cancelled.");
                return;
            }
        }

        System.out.println("Appointment not found.");
    }

    private void viewHistory(String customerId) {
        boolean found = false;

        for (Appointment appointment :
                manager.getHistoryForCustomer(customerId)) {
            System.out.println(appointment);
            found = true;
        }

        if (!found) {
            System.out.println("No history found.");
        }
    }
}