package auth;

import appointment.AppointmentManager;
import appointment.AppointmentMenu;
import customer.Customer;

import java.util.ArrayList;
import java.util.Scanner;

import review.ReviewMenu;

public class CustomerMenu {
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final AppointmentManager manager;
    private Runnable saveAction = () -> {};
    public void setSaveAction(Runnable action) { this.saveAction = action; }

    private final review.ReviewManager reviews = new review.ReviewManager();

    public ArrayList<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public review.ReviewManager getReviewManager() {
        return reviews;
    }

    public void restoreCustomers(java.util.List<Customer> saved) {
        customers.clear();
        customers.addAll(saved);
        Customer.restoreNextId(customers);
    }

    public CustomerMenu(AppointmentManager manager) {
        this.manager = manager;
    }

    public void start() {
        start(new Scanner(System.in));
    }

    public void start(Scanner scanner) {
        while (true) {
            System.out.println("1-Kayıt ol, 2-Giriş yap, 3-Çıkış");
            System.out.println("Lütfen seçiminizi girin:");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                AuthAction action = new Register(customers);
                if (action.run(scanner) != null) {
                    System.out.println("Kayıt başarılı.");
                    saveAction.run();
                }
            } else if (choice.equals("2")) {
                AuthAction action = new Login(customers);
                Customer loggedInCustomer = action.run(scanner);

                if (loggedInCustomer != null) {
                    System.out.println("Hoş geldiniz, " + loggedInCustomer.getFirstName());
                    System.out.println("Müşteri ID: " + loggedInCustomer.getId());
                    while (true) {
                        System.out.println("1. Randevu işlemleri");
                        System.out.println("2. Yorum ve puanlama");
                        System.out.println("0. Çıkış yap");
                        String selected = scanner.nextLine().trim();
                        if (selected.equals("1")) {
                            AppointmentMenu appointments = new AppointmentMenu(manager, scanner);
                            appointments.setSaveAction(saveAction);
                            appointments.start(Integer.toString(loggedInCustomer.getId()));
                        } else if (selected.equals("2")) {
                            new ReviewMenu(scanner, reviews, manager.getServiceManager(), saveAction)
                                    .start(loggedInCustomer.getId());
                        } else if (selected.equals("0")) {
                            break;
                        } else {
                            System.out.println("Geçersiz seçim.");
                        }
                    }
                }
            } else if (choice.equals("3")) {
                System.out.println("Görüşmek üzere :)");
                return;
            } else {
                System.out.println("Geçersiz seçim. Lütfen 1, 2 veya 3 girin.");
            }
        }
    }
}
