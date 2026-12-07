package at.fhtw.evcharging.management;

import at.fhtw.evcharging.model.Customer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages all registered Customers of the EV Charging Network.
 */
public class CustomerManager {

    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private int nextCustomerNumber = 1;

    /**
     * US7.1: register a Customer with personal data. The Customer gets a unique
     * Customer ID (C001, C002, ...) and an own Customer Account.
     */
    public Customer registerCustomer(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name of a Customer must not be empty.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("The email '" + email + "' is not valid.");
        }
        String customerId = String.format("C%03d", nextCustomerNumber++);
        Customer customer = new Customer(customerId, name, email);
        customers.put(customerId, customer);
        return customer;
    }

    public Customer getCustomer(String customerId) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("There is no Customer with the ID '" + customerId + "'.");
        }
        return customer;
    }

    /** US5.1: list all registered Customers in the order they registered. */
    public List<Customer> getCustomers() {
        return new ArrayList<>(customers.values());
    }
}
