package at.fhtw.evcharging.model;

/**
 * The prepaid Customer Account of a Customer. A new Customer Account has a Balance of 0.00 EUR.
 * Top-Up and Charging Costs follow in MVP Part 2.
 */
public class CustomerAccount {

    private float balance;

    public float getBalance() {
        return balance;
    }
}
