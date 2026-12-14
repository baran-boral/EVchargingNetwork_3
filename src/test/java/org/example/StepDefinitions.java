package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class StepDefinitions {

    @Given("an example scenario")
    void anExampleScenario() {
    }

    @When("all step definitions are implemented")
    void allStepDefinitionsAreImplemented() {
    }

    @Then("the scenario passes")
    void theScenarioPasses() {
    }

    // ---------- TEMP placeholder for Baran's part - delete before commit ----------
    private final StationManager stationManager = new StationManager();

    @Given("the following Stations exist")
    void theFollowingStationsExist(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            stationManager.createStation(row.get("name"), row.get("address"));
        }
    }
    // ---------- END TEMP ----------

    // shared field (also used by other team members' steps) - declare only once
    private String errorMessage;

    // ---------- E2 Charging Point: US05 + US06 (Raschid) ----------
    private final ChargingPointManager chargingPointManager = new ChargingPointManager();
    private List<ChargingPoint> shownChargingPoints;

    // US05 Create Charging Point per Station

    @When("the Owner creates the Charging Point {string} with the Charging Mode {string} at the Station {string}")
    void theOwnerCreatesTheChargingPointWithTheChargingModeAtTheStation(String chargingPointId, String chargingMode, String stationName) {
        Station station = stationManager.getStationByName(stationName);
        try {
            chargingPointManager.createChargingPoint(station, chargingPointId, ChargingMode.valueOf(chargingMode));
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @Given("the Station {string} has the Charging Point {string} with the Charging Mode {string}")
    void theStationHasTheChargingPointWithTheChargingMode(String stationName, String chargingPointId, String chargingMode) {
        Station station = stationManager.getStationByName(stationName);
        chargingPointManager.createChargingPoint(station, chargingPointId, ChargingMode.valueOf(chargingMode));
    }

    @When("the Owner creates the following Charging Points")
    void theOwnerCreatesTheFollowingChargingPoints(DataTable dataTable) {
        createChargingPoints(dataTable);
    }

    @Given("the following Charging Points exist")
    void theFollowingChargingPointsExist(DataTable dataTable) {
        createChargingPoints(dataTable);
    }

    private void createChargingPoints(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            Station station = stationManager.getStationByName(row.get("station"));
            chargingPointManager.createChargingPoint(station, row.get("chargingPointId"),
                    ChargingMode.valueOf(row.get("chargingMode")));
        }
    }

    @Then("the Station {string} has {int} Charging Point(s)")
    void theStationHasChargingPoints(String stationName, int numberOfChargingPoints) {
        Station station = stationManager.getStationByName(stationName);
        assertThat(chargingPointManager.getChargingPoints(station)).hasSize(numberOfChargingPoints);
    }

    @Then("the Charging Point {string} at the Station {string} has the Charging Mode {string} and the status {string}")
    void theChargingPointAtTheStationHasTheChargingModeAndTheStatus(String chargingPointId, String stationName, String chargingMode, String status) {
        Station station = stationManager.getStationByName(stationName);
        ChargingPoint chargingPoint = chargingPointManager.getChargingPointById(station, chargingPointId);
        assertThat(chargingPoint).isNotNull();
        assertThat(chargingPoint.getChargingMode()).isEqualTo(ChargingMode.valueOf(chargingMode));
        assertThat(chargingPoint.getStatus()).isEqualTo(ChargingPointStatus.fromLabel(status));
    }

    @Then("the Stations have the following number of Charging Points")
    void theStationsHaveTheFollowingNumberOfChargingPoints(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            Station station = stationManager.getStationByName(row.get("station"));
            int expected = Integer.parseInt(row.get("numberOfChargingPoints"));
            assertThat(chargingPointManager.getChargingPoints(station)).hasSize(expected);
        }
    }

    @Then("the error message {string} is shown")
    void theErrorMessageIsShown(String expectedMessage) {
        assertThat(errorMessage).isEqualTo(expectedMessage);
    }

    // US06 View Charging Points per Station

    @When("the Owner views the Charging Points of the Station {string}")
    void theOwnerViewsTheChargingPointsOfTheStation(String stationName) {
        Station station = stationManager.getStationByName(stationName);
        shownChargingPoints = chargingPointManager.getChargingPoints(station);
    }

    @Then("the following Charging Points are shown")
    void theFollowingChargingPointsAreShown(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        assertThat(shownChargingPoints).hasSize(rows.size());
        for (int i = 0; i < rows.size(); i++) {
            Map<String, String> row = rows.get(i);
            ChargingPoint chargingPoint = shownChargingPoints.get(i);
            assertThat(chargingPoint.getChargingPointId()).isEqualTo(row.get("chargingPointId"));
            assertThat(chargingPoint.getChargingMode()).isEqualTo(ChargingMode.valueOf(row.get("chargingMode")));
            assertThat(chargingPoint.getStatus()).isEqualTo(ChargingPointStatus.fromLabel(row.get("status")));
        }
    }

    @Then("no Charging Points are shown")
    void noChargingPointsAreShown() {
        assertThat(shownChargingPoints).isEmpty();
    }
}
