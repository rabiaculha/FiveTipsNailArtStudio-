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
            System.out.println("1-register, 2-login, 0-exit");
            System.out.println("Please enter your choice:");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                Register register = new Register();
                Customer customer = register.register(scanner);
                customers.add(customer);
                System.out.println("Registration successful.");
            } else if (choice.equals("2")) {
                Login login = new Login(customers);
                Customer customer = login.login(scanner);

                if (customer != null) {
                    System.out.println("Welcome " + customer.getFirstName());
                    AppointmentMenu menu = new AppointmentMenu(manager, scanner);
                    menu.start(customer.getEmail());
                }
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
