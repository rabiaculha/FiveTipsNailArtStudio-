package auth;

import customer.Customer;
import java.util.ArrayList;
import java.util.Scanner;

public class Register extends BaseAuthAction {

    public Register(ArrayList<Customer> customers) {
        super(customers);
    }

    public Customer register(Scanner input) {
        System.out.println("FirstName: ");
        String firstName = input.nextLine();

        System.out.println("LastName: ");
        String lastName = input.nextLine();

        System.out.println("Email: ");
        String email = input.nextLine();

        System.out.println("Phone Number: ");
        String phone = input.nextLine();

        System.out.println("Password: ");
        String password = input.nextLine();

        while (password.length() < 8 || password.length() > 14) {
            System.out.print("Please enter a valid password: ");
            password = input.nextLine();
        }

        return new Customer(firstName, lastName, email, phone, password);
    }

    @Override
    public Customer run(Scanner input) {
        Customer registeredCustomer = register(input);
        customers.add(registeredCustomer);
        return registeredCustomer;
    }
}