package customer;

import java.io.Serializable;

public class Customer implements Serializable {
    private static final long serialVersionUID = -1017385639204097037L;
    private static int nextId = 1;

    private final int id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String password;

    public Customer(String firstName, String lastName, String email,
                    String phone, String password) {
        this.id = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public static void restoreNextId(Iterable<Customer> customers) {
        for (Customer customer : customers) nextId = Math.max(nextId, customer.id + 1);
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public boolean matchPassword(String enteredPassword) {
        return this.password != null && this.password.equals(enteredPassword);
    }
}
