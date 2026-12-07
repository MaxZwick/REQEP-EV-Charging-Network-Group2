package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.TestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E1: Manage Charging Stations.
 */
public class ChargingStationSteps {

    private final TestContext context;

    public ChargingStationSteps(TestContext context) {
        this.context = context;
    }

    @Given("the following Charging Stations exist:")
    public void theFollowingChargingStationsExist(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            context.chargingStationManager.createChargingStation(row.get("name"), row.get("location"));
        }
    }

    @When("the Owner creates the Charging Station {string} at the location {string}")
    public void theOwnerCreatesTheChargingStation(String name, String location) {
        context.chargingStationManager.createChargingStation(name, location);
    }

    @When("the Owner tries to create the Charging Station {string} at the location {string}")
    public void theOwnerTriesToCreateTheChargingStation(String name, String location) {
        try {
            context.chargingStationManager.createChargingStation(name, location);
        } catch (IllegalArgumentException e) {
            context.lastErrorMessage = e.getMessage();
        }
    }

    @Then("the EV Charging Network has {int} Charging Stations")
    public void theNetworkHasChargingStations(int expected) {
        assertThat(context.chargingStationManager.getChargingStations()).hasSize(expected);
    }

    @Then("the Charging Station {string} has the location {string}")
    public void theChargingStationHasTheLocation(String name, String location) {
        assertThat(context.chargingStationManager.getChargingStation(name).getLocation()).isEqualTo(location);
    }

    @Then("the action is rejected with the message {string}")
    public void theActionIsRejectedWithTheMessage(String message) {
        assertThat(context.lastErrorMessage).isEqualTo(message);
    }
}
