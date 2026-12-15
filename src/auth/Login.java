package auth;

import customer.Customer;

import java.util.Scanner;
import java.util.ArrayList;

public class Login {
    public void login( ArrayList <Customer> customers,Scanner info){


        System.out.println("enter email: ");
        String email= info.nextLine();
        System.out.println("enter password: ");
        String password= info.nextLine();
        for(Customer user : customers){
            if(email.equals(user.getEmail())){
                while(!user.matchPassword(password)){
                    System.out.println("password incorrect,please enter valid password");
                    password= info.nextLine();
                }
                System.out.println("email and password are correct");
               return;
            }


        }
        System.out.println("Invalid email. Please enter a valid email address.");
    }
}

