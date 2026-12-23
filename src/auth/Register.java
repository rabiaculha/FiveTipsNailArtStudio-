package auth;

import customer.Customer;
import java.util.ArrayList;
import java.util.Scanner;

public class Register extends BaseAuthAction {

    public Register(ArrayList<Customer> customers) {
        super(customers);
    }

    public Customer register(Scanner input) {
        System.out.println("Ad: ");
        String firstName = input.nextLine();

        System.out.println("Soyad: ");
        String lastName = input.nextLine();

        System.out.println("E-posta: ");
        String email = input.nextLine();

        System.out.println("Telefon numarası: ");
        String phone = input.nextLine();

        System.out.println("Şifre: ");
        String password = input.nextLine();

        while (password.length() < 8 || password.length() > 14) {
            System.out.print("Lütfen 8–14 karakter arasında bir şifre girin: ");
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