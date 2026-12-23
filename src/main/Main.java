
package main;

import appointment.AppointmentManager;
import auth.CustomerMenu;
import employee.WorkSchedule;
import inventory.Inventory;
import inventory.InventoryManager;
import inventory.InventoryMenu;
import inventory.NailPolish;
import review.ReviewMenu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("    FIVE TIPS NAIL ART STUDIO");
        System.out.println("==============================");

        Scanner scanner = new Scanner(System.in);

        // Randevu sistemi
        AppointmentManager appointmentManager =
                new AppointmentManager();

        appointmentManager.registerWorkSchedule(
                "1",
                new WorkSchedule("Pazartesi", "09:00", "18:00")
        );

        // Stok yönetimi
        Inventory inventory = new Inventory();
        InventoryManager inventoryManager =
                new InventoryManager(inventory);

        // Örnek ürün
        inventoryManager.addProduct(
                new NailPolish(
                        1, "Kırmızı Oje", 150,
                        10, 3, "Kırmızı", "Golden Rose"
                )
        );

        //menülerin
        InventoryMenu inventoryMenu =
                new InventoryMenu(inventoryManager, scanner);

        ReviewMenu reviewMenu =
                new ReviewMenu(scanner);

        CustomerMenu customerMenu = new CustomerMenu(appointmentManager);
        StudioManagementMenu management = new StudioManagementMenu(scanner);

        while (true) {

            System.out.println("\n===== ANA MENÜ =====");
            System.out.println("1. Müşteri İşlemleri");
            System.out.println("2. Stok Yönetimi");
            System.out.println("3. Yorum ve Puanlama");
            System.out.println("4. Personel Yönetimi");
            System.out.println("5. Hizmet Yönetimi");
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
                    reviewMenu.start();
                    break;

                case "4":
                    management.employeeMenu();
                    break;

                case "5":
                    management.serviceMenu();
                    break;

                case "0":
                    System.out.println("Program kapatılıyor...");
                    return;

                default:
                    System.out.println("Geçersiz seçim!");
            }
        }
    }
}
