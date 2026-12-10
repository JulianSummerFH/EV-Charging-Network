package evchargingnetwork;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager {

    private final List<Customer> customers = new ArrayList<>();

    public void registerCustomer(Customer customer) {

        for (Customer existingCustomer : customers) {

            if (existingCustomer.getId().equals(customer.getId())) {
                throw new IllegalArgumentException(
                        "Customer ID already exists"
                );
            }

            if (existingCustomer.getEmail().equalsIgnoreCase(
                    customer.getEmail())) {

                throw new IllegalArgumentException(
                        "Customer email already exists"
                );
            }
        }

        customers.add(customer);
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    public Customer getCustomerById(String id) {

        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                return customer;
            }
        }

        throw new IllegalArgumentException(
                "Customer not found: " + id
        );
    }
    public Customer login(String email, String password) {

        for (Customer customer : customers) {

            if (customer.getEmail().equalsIgnoreCase(email)
                    && customer.matchesPassword(password)) {

                return customer;
            }
        }

        throw new IllegalArgumentException(
                "Invalid email or password"
        );
    }
    public double getAccountBalance(String customerId) {
        return getCustomerById(customerId)
                .getAccount()
                .getBalance();
    }
    public void preloadAccount(String customerId, double amount) {
        getCustomerById(customerId)
                .getAccount()
                .preload(amount);
    }
}