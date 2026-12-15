package auth;

import customer.Customer;

import java.util.ArrayList;
import java.util.Scanner;



public class CustomerMenu {
    ArrayList<Customer> customers = new ArrayList<>();
    public void start() {

            Scanner scanner = new Scanner(System.in);
            System.out.println("1-register,2-login");
            System.out.println("please enter your choice: ");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                Register newRegister = new Register();

                Customer registeredCustomer = newRegister.register(scanner);
                customers.add(registeredCustomer);
            } else if (choice.equals("2")) {
                Login login = new Login();

                login.login(customers, scanner);

            } else {
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
    }


}