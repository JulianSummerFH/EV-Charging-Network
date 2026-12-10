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
import evchargingnetwork.Charger;
import evchargingnetwork.ChargerManager;
import evchargingnetwork.ChargerType;
import evchargingnetwork.ChargerStatus;

public class NetworkAdministrationSteps {

    private ChargingStationManager network;
    private List<ChargingStation> displayedStations;
    private boolean creationRejected;
    private boolean updateRejected;
    private ChargerManager chargerManager;
    private List<Charger> displayedChargers;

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
    @Given("the charging network contains the following chargers:")
    public void theChargingNetworkContainsTheFollowingChargers(
            DataTable dataTable) {

        chargerManager = new ChargerManager(network);

        for (Map<String, String> row : dataTable.asMaps()) {

            Charger charger = new Charger(
                    row.get("id"),
                    row.get("stationId"),
                    ChargerType.valueOf(row.get("type"))
            );

            charger.setStatus(
                    ChargerStatus.valueOf(row.get("status"))
            );

            chargerManager.addCharger(charger);
        }
    }

    @When("the Owner views the chargers at charging station {string}")
    public void theOwnerViewsTheChargersAtChargingStation(
            String stationId) {

        if (chargerManager == null) {
            chargerManager = new ChargerManager(network);
        }

        displayedChargers =
                chargerManager.getChargersByStation(stationId);
    }

    @When("the Owner adds charger {string} of type {string} to charging station {string}")
    public void theOwnerAddsCharger(
            String id, String type, String stationId) {

        if (chargerManager == null) {
            chargerManager = new ChargerManager(network);
        }

        Charger charger = new Charger(
                id,
                stationId,
                ChargerType.valueOf(type)
        );

        chargerManager.addCharger(charger);

        displayedChargers =
                chargerManager.getChargersByStation(stationId);
    }

    @Then("{int} chargers should be displayed")
    public void chargersShouldBeDisplayed(int expectedCount) {
        assertEquals(expectedCount, displayedChargers.size());
    }

    @Then("the following chargers should be displayed:")
    public void theFollowingChargersShouldBeDisplayed(
            DataTable dataTable) {

        List<Map<String, String>> expectedChargers =
                dataTable.asMaps();

        List<Map<String, String>> actualChargers =
                displayedChargers.stream()
                        .map(charger -> Map.of(
                                "id", charger.getId(),
                                "stationId", charger.getStationId(),
                                "type", charger.getType().name(),
                                "status", charger.getStatus().name()
                        ))
                        .toList();

        assertEquals(expectedChargers, actualChargers);
    }
    @When("the Owner sets the status of charger {string} to {string}")
    public void theOwnerSetsTheStatusOfCharger(
            String id, String status) {

        chargerManager.updateChargerStatus(
                id,
                ChargerStatus.valueOf(status)
        );
    }

    @Then("the charger {string} should have the status {string}")
    public void theChargerShouldHaveTheStatus(
            String id, String expectedStatus) {

        Charger charger = chargerManager.getChargerById(id);

        assertEquals(
                ChargerStatus.valueOf(expectedStatus),
                charger.getStatus()
        );
    }
}