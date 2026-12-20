package auth;


import customer.Customer;

import java.util.ArrayList;

public abstract class  BaseAuthAction implements AuthAction {
   protected ArrayList<Customer> customers;
    public BaseAuthAction(ArrayList<Customer> customers){
         this.customers=customers;

    }
}
