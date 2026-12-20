package auth;

import customer.Customer;
import java.util.ArrayList;
import java.util.Scanner;

public class Login implements AuthAction {
    private final ArrayList<Customer> customers;

    public Login(ArrayList<Customer> customers) {
        this.customers = customers;
    }

    public Customer login(Scanner input) {
        System.out.println("Enter email:");
        String email = input.nextLine();

        System.out.println("Enter password:");
        String password = input.nextLine();

        for (Customer user : customers) {
            if (email.equals(user.getEmail())) {
                while (!user.matchPassword(password)) {
                    System.out.println("Incorrect password. Try again:");
                    password = input.nextLine();
                }
                System.out.println("Email and password are correct.");
                return user;
            }
        }

        System.out.println("Invalid email.");
        return null;
    }

    @Override
    public void run(Scanner input) {
        login(input);
    }
}
