package customer;

public class Customer implements java.io.Serializable {
    private static int nextId = 1;

    private final int id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String passwordHash;

    public Customer(String firstName, String lastName, String email,
                    String phone, String password) {
        this.id = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.passwordHash = PasswordHasher.hash(password);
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

    public boolean matchPassword(String enteredPassword) {
        return PasswordHasher.verify(enteredPassword, passwordHash);
    }
}