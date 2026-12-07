package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.TestContext;
import at.fhtw.evcharging.model.Customer;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/**
 * Step definitions for E7: Register and E5: View Customers.
 */
public class CustomerSteps {

    private final TestContext context;

    public CustomerSteps(TestContext context) {
        this.context = context;
    }

    @When("a Customer registers with the name {string} and the email {string}")
    public void aCustomerRegisters(String name, String email) {
        context.customerManager.registerCustomer(name, email);
    }

    @When("a Customer tries to register with the name {string} and the email {string}")
    public void aCustomerTriesToRegister(String name, String email) {
        try {
            context.customerManager.registerCustomer(name, email);
        } catch (IllegalArgumentException e) {
            context.lastErrorMessage = e.getMessage();
        }
    }

    @When("the following Customers register:")
    public void theFollowingCustomersRegister(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            context.customerManager.registerCustomer(row.get("name"), row.get("email"));
        }
    }

    @Then("the Customer {string} with the email {string} is registered")
    public void theCustomerIsRegistered(String name, String email) {
        assertThat(findCustomer(name).getEmail()).isEqualTo(email);
    }

    @Then("the Customer {string} has a Customer Account with a Balance of {double} EUR")
    public void theCustomerHasACustomerAccountWithABalanceOf(String name, double balance) {
        assertThat(findCustomer(name).getCustomerAccount()).isNotNull();
        assertThat((double) findCustomer(name).getCustomerAccount().getBalance()).isCloseTo(balance, within(0.001));
    }

    @Then("{int} Customers are registered")
    public void customersAreRegistered(int expected) {
        assertThat(context.customerManager.getCustomers()).hasSize(expected);
    }

    @Then("the Customers have the following Customer IDs:")
    public void theCustomersHaveTheFollowingCustomerIds(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            assertThat(findCustomer(row.get("name")).getCustomerId()).isEqualTo(row.get("customerId"));
        }
        List<String> customerIds = context.customerManager.getCustomers().stream().map(Customer::getCustomerId).toList();
        assertThat(customerIds).doesNotHaveDuplicates();
    }

    private Customer findCustomer(String name) {
        return context.customerManager.getCustomers().stream()
                .filter(customer -> customer.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No Customer with the name '" + name + "' is registered."));
    }
}
