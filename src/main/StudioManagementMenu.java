package main;

import employee.Employee;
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
    private final EmployeeManager employees = new EmployeeManager();
    private final ServiceManager services = new ServiceManager();

    public StudioManagementMenu(Scanner scanner) {
        this.scanner = scanner;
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

    public void employeeMenu() {
        while (true) {
            System.out.println("\n--- Personel Yönetimi ---");
            System.out.println("1. Personel ekle");
            System.out.println("2. Personelleri listele");
            System.out.println("3. Personel güncelle");
            System.out.println("4. Personel sil");
            System.out.println("0. Geri dön");
            String choice = readText("Seçiminiz: ").trim();
            switch (choice) {
                case "1": {
                    Integer id = readId("Personel ID: ");
                    if (id == null) break;
                    String name = readText("Ad soyad: ");
                    String phone = readText("Telefon: ");
                    String email = readText("E-posta: ");
                    employees.addEmployee(new Employee(id, name, phone, email));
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
                    if (id != null) employees.removeEmployee(id);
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
                case "5": services.addService(new NailExtension(5, 1200, 90)); break;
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
