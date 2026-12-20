package auth;

import appointment.AppointmentManager;
import appointment.AppointmentMenu;
import customer.Customer;
import java.util.ArrayList;
import java.util.Scanner;

public class CustomerMenu {
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final AppointmentManager manager;

    public CustomerMenu(AppointmentManager manager) {
        this.manager = manager;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1-register, 2-login, 3-exit");
            System.out.println("Please enter your choice:");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                AuthAction action = new Register(customers);
                action.run(scanner);
                System.out.println("Registration successful.");
            } else if (choice.equals("2")) {
                AuthAction action = new Login(customers);
                Customer loggedInCustomer = action.run(scanner);

                if (loggedInCustomer != null) {
                    System.out.println("Welcome, " + loggedInCustomer.getFirstName());
                    System.out.println("Customer ID: " + loggedInCustomer.getId());
                    AppointmentMenu menu = new AppointmentMenu(manager, scanner);
                    menu.start(loggedInCustomer.getEmail());
                }
            } else if (choice.equals("3")) {
                System.out.println("Goodbye :)");
                return;
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }
}
