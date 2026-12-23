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
                action.run(scanner);
                System.out.println("Kayıt başarılı.");
            } else if (choice.equals("2")) {
                AuthAction action = new Login(customers);
                Customer loggedInCustomer = action.run(scanner);

                if (loggedInCustomer != null) {
                    System.out.println("Hoş geldiniz, " + loggedInCustomer.getFirstName());
                    System.out.println("Müşteri ID: " + loggedInCustomer.getId());
                    AppointmentMenu menu = new AppointmentMenu(manager, scanner);
                    menu.start(loggedInCustomer.getEmail());

                    //misafir musterinin yorum yapmaması icin
                    ReviewMenu reviewMenu = new ReviewMenu(scanner);
                    reviewMenu.start(loggedInCustomer.getId());

                    // Yorum menüsünden çıkınca ana menüye dön.
                    return;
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
