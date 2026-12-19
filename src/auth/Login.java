package auth;

import customer.Customer;
import java.util.ArrayList;
import java.util.Scanner;

public class Login extends BaseAuthAction {

    public Login(ArrayList<Customer> customers) {
        super(customers);
    }

    public Customer login(Scanner input) {
        System.out.println("Enter email: ");
        String email = input.nextLine();

        System.out.println("Enter password: ");
        String password = input.nextLine();

        for (Customer user : customers) {
            if (email.equals(user.getEmail())) {
                while (!user.matchPassword(password)) {
                    System.out.println("Password incorrect. Please enter it again: ");
                    password = input.nextLine();
                }

                System.out.println("Email and password are correct");
                return user;
            }
        }

        System.out.println("Invalid email. Please enter a valid email address.");
        return null;
    }

    @Override
    public Customer run(Scanner input) {
        return login(input);
    }
}