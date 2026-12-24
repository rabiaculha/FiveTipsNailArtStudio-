package main;

import appointment.AppointmentManager;
import auth.CustomerMenu;
import employee.WorkSchedule;
import employee.Employee;
import service.Manicure;
import service.Pedicure;
import service.GelPolish;
import service.NailArt;
import service.NailExtension;
import inventory.Inventory;
import inventory.InventoryManager;
import inventory.InventoryMenu;
import inventory.NailPolish;
import inventory.GelProduct;
import inventory.NailFile;
import payment.PricingPaymentMenu;

import java.util.Scanner;
import java.nio.file.Path;
import java.io.IOException;
import storage.StudioStorage;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("    FIVE TIPS NAIL ART STUDIO");
        System.out.println("==============================");

        Scanner scanner = new Scanner(System.in);

        // Randevu sistemi
        AppointmentManager appointmentManager =
                new AppointmentManager();

        // Örnek çalışanlar
        appointmentManager.getEmployeeManager().addEmployee(
                new Employee(1, "Ayşe Kaya", "", "")
        );
        appointmentManager.getEmployeeManager().addEmployee(
                new Employee(2, "Zeynep Yılmaz", "", "")
        );
        appointmentManager.getEmployeeManager().addEmployee(
                new Employee(3, "Elif Demir", "", "")
        );

        for (int employeeId = 1; employeeId <= 3; employeeId++) {
            for (String workDay : new String[]{
                    "Pazartesi", "Salı", "Çarşamba",
                    "Perşembe", "Cuma", "Cumartesi"
            }) {
                appointmentManager.registerWorkSchedule(
                        Integer.toString(employeeId),
                        new WorkSchedule(workDay, "09:00", "18:00")
                );
            }
        }

        // Randevuda seçilebilen hizmetler
        appointmentManager.getServiceManager().addService(new Manicure(1, 500, 45));
        appointmentManager.getServiceManager().addService(new Pedicure(2, 600, 50));
        appointmentManager.getServiceManager().addService(new GelPolish(3, 700, 60));
        appointmentManager.getServiceManager().addService(new NailArt(4, 300, 30));
        appointmentManager.getServiceManager().addService(new NailExtension(5, 1200, 60));

        // Stok yönetimi
        Inventory inventory = new Inventory();

        InventoryManager inventoryManager =
                new InventoryManager(inventory);

        // Örnek ürünler
        inventoryManager.addProduct(
                new NailPolish(
                        1, "Kırmızı Oje", 150,
                        10, 3, "Kırmızı", "Golden Rose"
                )
        );

        inventoryManager.addProduct(
                new GelProduct(
                        2, "Şeffaf Protez Tırnak Jeli",
                        250, 8, 2, 30, "Protez Tırnak"
                )
        );

        inventoryManager.addProduct(
                new NailFile(
                        3, "Profesyonel Tırnak Törpüsü",
                        50, 15, 5, 180, "Sünger Törpü"
                )
        );

        // Menülerin oluşturulması
        InventoryMenu inventoryMenu =
                new InventoryMenu(inventoryManager, scanner);

        CustomerMenu customerMenu =
                new CustomerMenu(appointmentManager);

        StudioManagementMenu management =
                new StudioManagementMenu(scanner, appointmentManager);

        PricingPaymentMenu pricingPaymentMenu =
                new PricingPaymentMenu(appointmentManager.getServiceManager());

        // Veri kayıt sistemi
        StudioStorage storage =
                new StudioStorage(Path.of("data", "nailart-studio.bin"));

        if (storage.exists()) {
            try {
                storage.load(customerMenu, appointmentManager);
            } catch (IOException e) {
                System.err.println("Kayıtlar yüklenemedi. Dosya korunuyor: " + e.getMessage());
                return;
            }
        }

        Runnable save = () -> {
            try {
                storage.save(customerMenu, appointmentManager);
            } catch (IOException e) {
                System.err.println("Kayıtlar kaydedilemedi: " + e.getMessage());
            }
        };

        customerMenu.setSaveAction(save);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {

                storage.save(customerMenu, appointmentManager);
            } catch (IOException e) {
                System.err.println("Kayıtlar kaydedilemedi: " + e.getMessage());
            }
        }));

        // Ana menü
        while (true) {

            System.out.println("\n===== ANA MENÜ =====");
            System.out.println("1. Müşteri İşlemleri");
            System.out.println("2. Stok Yönetimi");
            System.out.println("3. Randevu Yönetimi");
            System.out.println("4. Fiyatlandırma ve Ödeme");
            System.out.println("5. Çalışan Yönetimi");
            System.out.println("6. Hizmet Yönetimi");
            System.out.println("0. Programdan Çıkış");
            System.out.print("Seçiminiz: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    customerMenu.start(scanner);
                    break;

                case "2":
                    inventoryMenu.start();
                    break;

                case "3":
                    management.appointmentMenu();
                    break;

                case "4":
                    pricingPaymentMenu.start(scanner);
                    break;

                case "5":
                    management.employeeMenu();
                    break;

                case "6":
                    management.serviceMenu();
                    break;

                case "0":
                    System.out.println("Program kapatılıyor...");
                    return;

                default:
                    System.out.println("Geçersiz seçim!");
            }

            save.run();
        }
    }
}