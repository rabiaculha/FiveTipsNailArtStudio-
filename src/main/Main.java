
package main;

import java.util.Scanner;
import employee.EmployeeManager;
import employee.Employee;
import service.ServiceManager;
import service.Manicure;
import service.Pedicure;
import service.GelPolish;
import service.NailArt;
import service.NailExtension;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EmployeeManager employeeManager = new EmployeeManager();
        ServiceManager serviceManager = new ServiceManager();

        int choice;

        do {
            System.out.println("\n====== NAIL ART STUDIO ======");
            System.out.println("1- Personel Yonetimi");
            System.out.println("2- Hizmet Yonetimi");
            System.out.println("3- Cikis");
            System.out.print("Seciminiz: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    int employeeChoice;

                    do {
                        System.out.println("\n--- PERSONEL YONETIMI ---");
                        System.out.println("1- Personel Ekle");
                        System.out.println("2- Personelleri Listele");
                        System.out.println("3- Personel Guncelle");
                        System.out.println("4- Personel Sil");
                        System.out.println("5- Ana Menuye Don");
                        System.out.print("Seciminiz: ");

                        employeeChoice = scanner.nextInt();

                        switch (employeeChoice) {

                            case 1:
                                System.out.print("Personel ID: ");
                                int id = scanner.nextInt();
                                scanner.nextLine();

                                System.out.print("Ad Soyad: ");
                                String name = scanner.nextLine();

                                System.out.print("Telefon: ");
                                String phone = scanner.nextLine();

                                System.out.print("E-posta: ");
                                String email = scanner.nextLine();

                                Employee employee =
                                        new Employee(id, name, phone, email);

                                employeeManager.addEmployee(employee);
                                break;

                            case 2:
                                employeeManager.listEmployees();
                                break;

                            case 3:
                                System.out.print("Guncellenecek personelin ID'si: ");
                                int updateId = scanner.nextInt();
                                scanner.nextLine();

                                System.out.print("Yeni ad soyad: ");
                                String newName = scanner.nextLine();

                                System.out.print("Yeni telefon: ");
                                String newPhone = scanner.nextLine();

                                System.out.print("Yeni e-posta: ");
                                String newEmail = scanner.nextLine();

                                employeeManager.updateEmployee(
                                        updateId, newName, newPhone, newEmail
                                );
                                break;

                            case 4:
                                System.out.print("Silinecek personelin ID'si: ");
                                int deleteId = scanner.nextInt();

                                employeeManager.removeEmployee(deleteId);
                                break;

                            case 5:
                                System.out.println("Ana menuye donuluyor...");
                                break;

                            default:
                                System.out.println("Gecersiz secim!");
                        }

                    } while (employeeChoice != 5);

                    break;

                case 2:
                    int serviceChoice;

                    do {
                        System.out.println("\n--- HIZMET YONETIMI ---");
                        System.out.println("1- Manikur Ekle");
                        System.out.println("2- Pedikur Ekle");
                        System.out.println("3- Kalici Oje Ekle");
                        System.out.println("4- Nail Art Ekle");
                        System.out.println("5- Protez Tirnak Ekle");
                        System.out.println("6- Hizmetleri Listele");
                        System.out.println("7- Hizmet Sil");
                        System.out.println("8- Ana Menuye Don");
                        System.out.print("Seciminiz: ");

                        serviceChoice = scanner.nextInt();

                        switch (serviceChoice) {

                            case 1:
                                serviceManager.addService(
                                        new Manicure(1, 500, 45));
                                break;

                            case 2:
                                serviceManager.addService(
                                        new Pedicure(2, 600, 50));
                                break;

                            case 3:
                                serviceManager.addService(
                                        new GelPolish(3, 700, 60));
                                break;

                            case 4:
                                serviceManager.addService(
                                        new NailArt(4, 300, 30));
                                break;

                            case 5:
                                serviceManager.addService(
                                        new NailExtension(5, 1200, 90));
                                break;

                            case 6:
                                serviceManager.listServices();
                                break;

                            case 7:
                                System.out.print("Silinecek hizmet ID: ");
                                int deleteServiceId = scanner.nextInt();

                                serviceManager.removeService(deleteServiceId);
                                break;

                            case 8:
                                System.out.println("Ana menuye donuluyor...");
                                break;

                            default:
                                System.out.println("Gecersiz secim!");
                        }

                    } while (serviceChoice != 8);

                    break;

                case 3:
                    System.out.println("Programdan cikiliyor...");
                    break;

                default:
                    System.out.println("Gecersiz secim!");
            }

        } while (choice != 3);

        scanner.close();
    }
}
