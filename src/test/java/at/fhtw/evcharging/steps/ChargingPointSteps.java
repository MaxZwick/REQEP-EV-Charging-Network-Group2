package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.TestContext;
import at.fhtw.evcharging.model.ChargingMode;
import at.fhtw.evcharging.model.OperatingStatus;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for E2: Manage Charging Points.
 */
public class ChargingPointSteps {

    private final TestContext context;

    public ChargingPointSteps(TestContext context) {
        this.context = context;
    }

    @Given("the following Charging Points exist:")
    public void theFollowingChargingPointsExist(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            context.chargingStationManager.addChargingPoint(row.get("chargingStation"),
                    row.get("chargingPointId"), ChargingMode.valueOf(row.get("chargingMode")));
        }
    }

    @When("the Owner adds the Charging Point {string} with the Charging Mode {string} to the Charging Station {string}")
    public void theOwnerAddsTheChargingPoint(String chargingPointId, String chargingMode, String chargingStation) {
        context.chargingStationManager.addChargingPoint(chargingStation, chargingPointId, ChargingMode.valueOf(chargingMode));
    }

    @When("the Owner tries to add the Charging Point {string} with the Charging Mode {string} to the Charging Station {string}")
    public void theOwnerTriesToAddTheChargingPoint(String chargingPointId, String chargingMode, String chargingStation) {
        try {
            context.chargingStationManager.addChargingPoint(chargingStation, chargingPointId, ChargingMode.valueOf(chargingMode));
        } catch (IllegalArgumentException | IllegalStateException e) {
            context.lastErrorMessage = e.getMessage();
        }
    }

    @Then("the Charging Station {string} has {int} Charging Points")
    public void theChargingStationHasChargingPoints(String chargingStation, int expected) {
        assertThat(context.chargingStationManager.getChargingStation(chargingStation).getChargingPoints()).hasSize(expected);
    }

    @Then("the Charging Point {string} has the Charging Mode {string}")
    public void theChargingPointHasTheChargingMode(String chargingPointId, String chargingMode) {
        assertThat(context.chargingStationManager.getChargingPoint(chargingPointId).getChargingMode())
                .isEqualTo(ChargingMode.valueOf(chargingMode));
    }

    @Then("the Charging Point {string} has the Operating Status {string}")
    public void theChargingPointHasTheOperatingStatus(String chargingPointId, String operatingStatus) {
        assertThat(context.chargingStationManager.getChargingPoint(chargingPointId).getOperatingStatus().name())
                .isEqualTo(operatingStatus);
    }

    @When("the Owner lists the Charging Points of the Charging Station {string}")
    public void theOwnerListsTheChargingPointsOf(String chargingStation) {
        context.listedChargingPoints = context.chargingStationManager.getChargingStation(chargingStation).getChargingPoints();
    }

    @Then("the list contains {int} Charging Points")
    public void theListContainsChargingPoints(int expected) {
        assertThat(context.listedChargingPoints).hasSize(expected);
    }

    @Then("the list shows the following Charging Points:")
    public void theListShowsTheFollowingChargingPoints(DataTable dataTable) {
        List<String> expected = dataTable.asMaps().stream()
                .map(row -> row.get("chargingPointId") + " | " + row.get("chargingMode") + " | " + row.get("operatingStatus"))
                .toList();
        List<String> actual = context.listedChargingPoints.stream()
                .map(point -> point.getChargingPointId() + " | " + point.getChargingMode() + " | " + point.getOperatingStatus())
                .toList();
        assertThat(actual).containsExactlyElementsOf(expected);
    }

    @When("the Owner sets the Operating Status of the Charging Point {string} to {string}")
    public void theOwnerSetsTheOperatingStatus(String chargingPointId, String operatingStatus) {
        context.chargingStationManager.setOperatingStatus(chargingPointId, OperatingStatus.valueOf(operatingStatus));
    }

    @Then("the Charging Station {string} has {int} available Charging Points")
    public void theChargingStationHasAvailableChargingPoints(String chargingStation, int expected) {
        assertThat(context.chargingStationManager.getChargingStation(chargingStation).getAvailableChargingPoints())
                .hasSize(expected);
    }
}
