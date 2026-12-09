import evchargingnetwork.ChargingNetwork;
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

    private ChargingNetwork network;
    private List<ChargingStation> displayedStations;

    @Given("the charging network contains the following charging stations:")
    public void theChargingNetworkContainsTheFollowingChargingStations(DataTable dataTable) {
        network = new ChargingNetwork();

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
        network = new ChargingNetwork();
    }

    @When("the operator views all charging stations")
    public void theOperatorViewsAllChargingStations() {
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
}