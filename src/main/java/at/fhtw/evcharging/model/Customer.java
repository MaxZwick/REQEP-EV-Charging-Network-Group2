package at.fhtw.evcharging.model;

/**
 * A registered Customer of the EV Charging Network with an own Customer Account.
 */
public class Customer {

    private final String customerId;
    private final String name;
    private final String email;
    private final CustomerAccount customerAccount = new CustomerAccount();

    public Customer(String customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount getCustomerAccount() {
        return customerAccount;
    }

    @Override
    public String toString() {
        return customerId + " " + name + " <" + email + ">";
    }
}
