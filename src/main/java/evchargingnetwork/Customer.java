package evchargingnetwork;

public class Customer {

    private final String id;
    private final String name;
    private final String email;
    private final String password;
    private final CustomerAccount account;

    public Customer(String id, String name,
                    String email, String password) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.account = new CustomerAccount("ACC-" + id);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount getAccount() {
        return account;
    }

    public boolean matchesPassword(String password) {
        return this.password.equals(password);
    }
}