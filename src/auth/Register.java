package auth;


import customer.Customer;

import java.util.Scanner;

public class Register {
   public Customer register(Scanner input){

       System.out.println("FirstName: ");
       String firstName=input.nextLine();
       System.out.println("LastName: ");
       String lastName=input.nextLine();
       System.out.println("Email: ");
       String email=input.nextLine();
       System.out.println("Phone Number: ");
       String phone=input.nextLine();
       System.out.println("password: ");
       String password=input.nextLine();
       while( password.length()<8 || password.length()>14 ){

           System.out.print("please,enter a valid password");
           password=input.nextLine();
       }
       Customer newCustomer = new Customer(firstName,lastName,email,phone,password);
       return newCustomer ;

   }


}
