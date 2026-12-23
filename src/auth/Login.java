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
            if (email.equals(user.getEmail())) {
                while (!user.matchPassword(password)) {
                    System.out.println("Şifre yanlış. Lütfen tekrar girin: ");
                    password = input.nextLine();
                }

                System.out.println("E-posta ve şifre doğru.");
                return user;
            }
        }

        System.out.println("Geçersiz e-posta. Lütfen geçerli bir e-posta adresi girin.");
        return null;
    }

    @Override
    public Customer run(Scanner input) {
        return login(input);
    }
}