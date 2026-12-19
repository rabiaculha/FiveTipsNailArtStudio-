package main;

import auth.CustomerMenu;
import customer.Customer;

public class Main {

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("        NAIL ART STUDIO");
        System.out.println("==============================");
        System.out.println("Proje baslatiliyor...");

        CustomerMenu customerMenu = new CustomerMenu();
        Customer loggedInCustomer = customerMenu.start();

        if (loggedInCustomer != null) {
            System.out.println("Welcome, " + loggedInCustomer.getFirstName());
            System.out.println("Customer ID: " + loggedInCustomer.getId());
        }
    }
}