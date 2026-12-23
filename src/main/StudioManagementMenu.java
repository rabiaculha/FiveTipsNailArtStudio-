package main;

import employee.Employee;
import employee.WorkSchedule;
import appointment.AppointmentManager;
import appointment.AppointmentStatus;
import employee.EmployeeManager;
import service.GelPolish;
import service.Manicure;
import service.NailArt;
import service.NailExtension;
import service.Pedicure;
import service.ServiceManager;

import java.util.Scanner;

public class StudioManagementMenu {
    private final Scanner scanner;
    private final EmployeeManager employees;
    private final AppointmentManager appointments;
    private final ServiceManager services;

    public StudioManagementMenu(Scanner scanner, AppointmentManager appointments) {
        this.scanner = scanner;
        this.appointments = appointments;
        this.employees = appointments.getEmployeeManager();
        this.services = appointments.getServiceManager();
    }

    private Integer readId(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Geçerli bir ID girin.");
            return null;
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public void appointmentMenu() {
        while (true) {
            System.out.println("\n--- Randevu Yönetimi ---");
            System.out.println("1. Randevuları listele");
            System.out.println("2. Randevu onayla");
            System.out.println("3. Randevu tamamla");
            System.out.println("4. Randevu iptal et");
            System.out.println("0. Geri dön");
            String choice = readText("Seçiminiz: ").trim();
            if (choice.equals("0")) return;
            if (choice.equals("1")) {
                if (appointments.listAppointments().isEmpty()) System.out.println("Randevu bulunmuyor.");
                else appointments.listAppointments().forEach(System.out::println);
                continue;
            }
            if (!choice.equals("2") && !choice.equals("3") && !choice.equals("4")) {
                System.out.println("Geçersiz seçim.");
                continue;
            }
            String id = readText("Randevu ID: ").trim();
            try {
                if (choice.equals("2")) appointments.confirmAppointment(id);
                else if (choice.equals("3")) appointments.completeAppointment(id);
                else appointments.cancelAppointment(id);
                System.out.println("Randevu güncellendi.");
            } catch (IllegalStateException | java.util.NoSuchElementException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }

    public void employeeMenu() {
        while (true) {
            System.out.println("\n--- Personel Yönetimi ---");
            System.out.println("1. Personel ekle");
            System.out.println("2. Personelleri listele");
            System.out.println("3. Personel güncelle");
            System.out.println("4. Personel sil");
            System.out.println("5. Çalışma takvimini görüntüle veya düzenle");
            System.out.println("0. Geri dön");
            String choice = readText("Seçiminiz: ").trim();
            switch (choice) {
                case "1": {
                    Integer id = readId("Personel ID: ");
                    if (id == null) break;
                    String name = readText("Ad soyad: ");
                    String phone = readText("Telefon: ");
                    String email = readText("E-posta: ");
                    if (id <= 0 || employees.findEmployee(id) != null) {
                        System.out.println("Personel ID pozitif ve benzersiz olmalıdır.");
                        break;
                    }
                    Employee employee = new Employee(id, name, phone, email);
                    employees.addEmployee(employee);
                    for (String day : WorkSchedule.DAYS.subList(0, 6)) {
                        employee.setWorkSchedule(new WorkSchedule(day, "09:00", "18:00"));
                    }
                    System.out.println("Pazartesi–Cumartesi 09:00–18:00 takvimi eklendi.");
                    break;
                }
                case "2":
                    employees.listEmployees();
                    break;
                case "3": {
                    Integer id = readId("Güncellenecek personelin ID'si: ");
                    if (id == null) break;
                    String name = readText("Yeni ad soyad: ");
                    String phone = readText("Yeni telefon: ");
                    String email = readText("Yeni e-posta: ");
                    employees.updateEmployee(id, name, phone, email);
                    break;
                }
                case "4": {
                    Integer id = readId("Silinecek personelin ID'si: ");
                    if (id != null) {
                        boolean hasActive = appointments.getAppointmentsByEmployee(id.toString()).stream()
                                .anyMatch(a -> a.getStatus() == AppointmentStatus.PENDING
                                        || a.getStatus() == AppointmentStatus.CONFIRMED);
                        if (hasActive) System.out.println("Aktif randevusu olan personel silinemez.");
                        else employees.removeEmployee(id);
                    }
                    break;
                }
                case "5": {
                    Integer id = readId("Personel ID: ");
                    if (id == null) break;
                    Employee employee = employees.findEmployee(id);
                    if (employee == null) {
                        System.out.println("Personel bulunamadı.");
                        break;
                    }
                    for (WorkSchedule schedule : employee.getWorkSchedules()) schedule.displaySchedule();
                    String day = readText("Düzenlenecek gün (görüntülemek için boş bırakın): ").trim();
                    if (day.isEmpty()) break;
                    String start = readText("Başlangıç saati (HH:mm) veya izin: ").trim();
                    if (start.equalsIgnoreCase("izin")) {
                        try {
                            employee.removeWorkSchedule(day);
                            System.out.println("Gün izin günü olarak ayarlandı.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Hata: " + e.getMessage());
                        }
                        break;
                    }
                    String end = readText("Bitiş saati (HH:mm): ").trim();
                    try {
                        employee.setWorkSchedule(new WorkSchedule(day, start, end));
                        System.out.println("Çalışma takvimi güncellendi.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Hata: " + e.getMessage());
                    }
                    break;
                }
                case "0":
                    return;
                default:
                    System.out.println("Geçersiz seçim.");
            }
        }
    }

    public void serviceMenu() {
        while (true) {
            System.out.println("\n--- Hizmet Yönetimi ---");
            System.out.println("1. Manikür ekle");
            System.out.println("2. Pedikür ekle");
            System.out.println("3. Kalıcı oje ekle");
            System.out.println("4. Nail art ekle");
            System.out.println("5. Protez tırnak ekle");
            System.out.println("6. Hizmetleri listele");
            System.out.println("7. Hizmet sil");
            System.out.println("0. Geri dön");
            switch (readText("Seçiminiz: ").trim()) {
                case "1": services.addService(new Manicure(1, 500, 45)); break;
                case "2": services.addService(new Pedicure(2, 600, 50)); break;
                case "3": services.addService(new GelPolish(3, 700, 60)); break;
                case "4": services.addService(new NailArt(4, 300, 30)); break;
                case "5": services.addService(new NailExtension(5, 1200, 60)); break;
                case "6": services.listServices(); break;
                case "7": {
                    Integer id = readId("Silinecek hizmet ID: ");
                    if (id != null) services.removeService(id);
                    break;
                }
                case "0": return;
                default: System.out.println("Geçersiz seçim.");
            }
        }
    }
}
