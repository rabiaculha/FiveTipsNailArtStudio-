package auth;

import customer.Customer;
import java.util.ArrayList;
import java.util.Scanner;

public class Login extends BaseAuthAction {

    public Login(ArrayList<Customer> customers) {
        super(customers);
    }

    public Customer login(Scanner input) {
        System.out.println("E-posta adresinizi girin: ");
        String email = input.nextLine();

        System.out.println("Şifrenizi girin: ");
        String password = input.nextLine();

        for (Customer user : customers) {
            if (email.equalsIgnoreCase(user.getEmail()) && user.matchPassword(password)) {
                System.out.println("E-posta ve şifre doğru.");
                return user;
            }
        }

        System.out.println("E-posta veya şifre yanlış.");
        return null;
    }

    @Override
    public Customer run(Scanner input) {

        return login(input);
    }
}