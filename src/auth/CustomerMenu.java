package auth;

import customer.Customer;

import java.util.ArrayList;
import java.util.Scanner;

public class CustomerMenu {
    private ArrayList<Customer> customers = new ArrayList<>();

    public Customer start() {
        Scanner scanner = new Scanner(System.in);
        String choice = "";

        while (!choice.equals("3")) {
            System.out.println("1-register, 2-login, 3-exit");
            System.out.println("Please enter your choice: ");
            choice = scanner.nextLine();

            if (choice.equals("1")) {
                AuthAction action = new Register(customers);
                action.run(scanner);

            } else if (choice.equals("2")) {
                AuthAction action = new Login(customers);
                Customer loggedInCustomer = action.run(scanner);

                if (loggedInCustomer != null) {
                    return loggedInCustomer;
                }

            } else if (choice.equals("3")) {
                System.out.println("Goodbye :)");

            } else {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }

        return null;
    }
}