import evchargingnetwork.ChargingStationManager;
import evchargingnetwork.ChargingStation;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class NetworkAdministrationSteps {

    private ChargingStationManager network;
    private List<ChargingStation> displayedStations;
    private boolean creationRejected;
    private boolean updateRejected;

    @Given("the charging network contains the following charging stations:")
    public void theChargingNetworkContainsTheFollowingChargingStations(DataTable dataTable) {
        network = new ChargingStationManager();

        for (Map<String, String> row : dataTable.asMaps()) {
            ChargingStation station = new ChargingStation(
                    row.get("id"),
                    row.get("name")
            );

            network.addChargingStation(station);
        }
    }

    @Given("the charging network contains no charging stations")
    public void theChargingNetworkContainsNoChargingStations() {
        network = new ChargingStationManager();
    }

    @When("the Owner views all charging stations")
    public void theOwnerViewsAllChargingStations() {
        displayedStations = network.getAllChargingStations();
    }

    @Then("{int} charging stations should be displayed")
    public void chargingStationsShouldBeDisplayed(int expectedCount) {
        assertEquals(expectedCount, displayedStations.size());
    }

    @Then("no charging stations should be displayed")
    public void noChargingStationsShouldBeDisplayed() {
        assertTrue(displayedStations.isEmpty());
    }
    @When("the Owner creates a charging station with id {string} and name {string}")
    public void theOwnerCreatesAChargingStation(String id, String name) {
        creationRejected = false;

        try {
            network.addChargingStation(new ChargingStation(id, name));
        } catch (IllegalArgumentException e) {
            creationRejected = true;
        }

        displayedStations = network.getAllChargingStations();
    }

    @Then("the charging station {string} should have the name {string}")
    public void theChargingStationShouldHaveTheName(String id, String name) {
        ChargingStation station = network.getAllChargingStations()
                .stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow();

        assertEquals(name, station.getName());
    }

    @Then("the charging station creation should be rejected")
    public void theChargingStationCreationShouldBeRejected() {
        assertTrue(creationRejected);
    }
    @Then("the following charging stations should be displayed:")
    public void theFollowingChargingStationsShouldBeDisplayed(
            DataTable dataTable) {

        List<Map<String, String>> expectedStations =
                dataTable.asMaps();

        List<Map<String, String>> actualStations =
                displayedStations.stream()
                        .map(station -> Map.of(
                                "id", station.getId(),
                                "name", station.getName()
                        ))
                        .toList();

        assertEquals(expectedStations, actualStations);
    }
    @When("the Owner updates the charging station {string} with name {string}")
    public void theOwnerUpdatesTheChargingStation(String id, String name) {
        updateRejected = false;

        try {
            network.updateChargingStation(id, name);
        } catch (IllegalArgumentException e) {
            updateRejected = true;
        }

        displayedStations = network.getAllChargingStations();
    }

    @Then("the charging station update should be rejected")
    public void theChargingStationUpdateShouldBeRejected() {
        assertTrue(updateRejected);
    }
}