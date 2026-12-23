package storage;

import appointment.Appointment;
import appointment.AppointmentManager;
import auth.CustomerMenu;
import customer.Customer;
import employee.Employee;
import review.Review;
import service.Service;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Set;

public final class StudioStorage {
    private final Path file;

    private static final class State implements Serializable {
        private static final long serialVersionUID = 1L;
        ArrayList<Customer> customers;
        ArrayList<Employee> employees;
        ArrayList<Service> services;
        ArrayList<Appointment> appointments;
        ArrayList<Review> reviews;
    }

    private static final Set<String> ALLOWED = Set.of(
            "storage.StudioStorage$State", "customer.Customer",
            "employee.Employee", "employee.NailArtist", "employee.JuniorArtist",
            "employee.SeniorArtist", "employee.Specialty", "employee.WorkSchedule",
            "service.Service", "service.Manicure", "service.Pedicure",
            "service.GelPolish", "service.NailArt", "service.NailExtension",
            "appointment.Appointment", "appointment.AppointmentStatus", "appointment.TimeSlot",
            "review.Review", "java.util.ArrayList", "java.lang.String",
            "java.lang.Object", "java.lang.Enum", "java.time.Ser",
            "java.time.LocalDate", "java.time.LocalTime", "java.time.LocalDateTime"
    );

    public StudioStorage(Path file) {
        this.file = file.toAbsolutePath();
    }

    public boolean exists() {
        return Files.exists(file);
    }

    public void load(CustomerMenu customers, AppointmentManager appointments) throws IOException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            in.setObjectInputFilter(info -> {
                if (info.depth() > 40 || info.references() > 100000 || info.arrayLength() > 100000)
                    return ObjectInputFilter.Status.REJECTED;
                Class<?> type = info.serialClass();
                if (type == null) return ObjectInputFilter.Status.UNDECIDED;
                while (type.isArray()) type = type.getComponentType();
                return type.isPrimitive() || ALLOWED.contains(type.getName())
                        ? ObjectInputFilter.Status.ALLOWED : ObjectInputFilter.Status.REJECTED;
            });
            State state = (State) in.readObject();
            customers.restoreCustomers(state.customers);
            customers.getReviewManager().restoreReviews(state.reviews);
            appointments.getEmployeeManager().restoreEmployees(state.employees);
            appointments.getServiceManager().restoreServices(state.services);
            appointments.restoreAppointments(state.appointments);
        } catch (ClassNotFoundException | RuntimeException e) {
            throw new IOException("Kayıt dosyası okunamadı.", e);
        }
    }

    public synchronized void save(CustomerMenu customers, AppointmentManager appointments) throws IOException {
        State state = new State();
        state.customers = customers.getCustomers();
        state.employees = new ArrayList<>(appointments.getEmployeeManager().getEmployees());
        state.services = new ArrayList<>(appointments.getServiceManager().getServices());
        state.appointments = new ArrayList<>(appointments.listAppointments());
        state.reviews = new ArrayList<>(customers.getReviewManager().getReviews());
        Files.createDirectories(file.getParent());
        Path temp = Files.createTempFile(file.getParent(), ".nailart-", ".tmp");
        try {
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temp))) {
                out.writeObject(state);
            }
            try {
                Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
