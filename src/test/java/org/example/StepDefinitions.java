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

    // ---------- E1 Station: US01 + US02 (Baran) ----------
    private final StationManager stationManager = new StationManager();

    @Given("the following Stations exist")
    void theFollowingStationsExist(DataTable dataTable) {
        createStations(dataTable);
    }

    @Given("the EV Charging Network has no Stations")
    void theEvChargingNetworkHasNoStations() {
        assertThat(stationManager.readStations()).isEmpty();
    }

    @Given("the Station {string} with the address {string} exists")
    void theStationWithTheAddressExists(String name, String address) {
        stationManager.createStation(name, address);
    }

    // US01 Create Station

    @When("the Owner creates the Station {string} with the address {string}")
    void theOwnerCreatesTheStationWithTheAddress(String name, String address) {
        try {
            stationManager.createStation(name, address);
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @When("the Owner creates the following Stations")
    void theOwnerCreatesTheFollowingStations(DataTable dataTable) {
        createStations(dataTable);
    }

    private void createStations(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            stationManager.createStation(row.get("name"), row.get("address"));
        }
    }

    @Then("the EV Charging Network has {int} Station(s)")
    void theEvChargingNetworkHasStations(int numberOfStations) {
        assertThat(stationManager.readStations()).hasSize(numberOfStations);
    }

    @Then("the Station {string} has the address {string}")
    void theStationHasTheAddress(String name, String address) {
        Station station = stationManager.getStationByName(name);
        assertThat(station).isNotNull();
        assertThat(station.getAddress()).isEqualTo(address);
    }

    // US02 View Stations
    private List<Station> shownStations;

    @When("the Owner views the Stations")
    void theOwnerViewsTheStations() {
        shownStations = stationManager.readStations();
    }

    @Then("the following Stations are shown")
    void theFollowingStationsAreShown(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        assertThat(shownStations).hasSize(rows.size());
        for (int i = 0; i < rows.size(); i++) {
            assertThat(shownStations.get(i).getName()).isEqualTo(rows.get(i).get("name"));
            assertThat(shownStations.get(i).getAddress()).isEqualTo(rows.get(i).get("address"));
        }
    }

    @Then("no Stations are shown")
    void noStationsAreShown() {
        assertThat(shownStations).isEmpty();
    }

    // shared field (also used by other team members' steps) - declare only once
    // stores the error message of the last failed action, so a Then step can check it
    private String errorMessage;

    // ---------- E2 Charging Point: US05 + US06 (Raschid) ----------
    private final ChargingPointManager chargingPointManager = new ChargingPointManager();
    // result of "the Owner views the Charging Points" (US06), checked in the Then steps
    private List<ChargingPoint> shownChargingPoints;

    // US05 Create Charging Point per Station

    // one Charging Point is created; an error (e.g. duplicate ID) is saved instead of failing the test,
    // so the scenario can check the error message afterwards
    @When("the Owner creates the Charging Point {string} with the Charging Mode {string} at the Station {string}")
    void theOwnerCreatesTheChargingPointWithTheChargingModeAtTheStation(String chargingPointId, String chargingMode, String stationName) {
        Station station = stationManager.getStationByName(stationName);
        try {
            chargingPointManager.createChargingPoint(station, chargingPointId, ChargingMode.valueOf(chargingMode));
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    // precondition: the Charging Point already exists (no error handling needed here)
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

    // used by both table steps: every table row creates one Charging Point at the Station named in that row
    private void createChargingPoints(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            Station station = stationManager.getStationByName(row.get("station"));
            chargingPointManager.createChargingPoint(station, row.get("chargingPointId"),
                    ChargingMode.valueOf(row.get("chargingMode")));
        }
    }

    // (s) makes the step work for "1 Charging Point" and "3 Charging Points"
    @Then("the Station {string} has {int} Charging Point(s)")
    void theStationHasChargingPoints(String stationName, int numberOfChargingPoints) {
        Station station = stationManager.getStationByName(stationName);
        assertThat(chargingPointManager.readChargingPoints(station)).hasSize(numberOfChargingPoints);
    }

    // checks Charging Mode and status of one Charging Point; a new Charging Point must be "Available"
    @Then("the Charging Point {string} at the Station {string} has the Charging Mode {string} and the status {string}")
    void theChargingPointAtTheStationHasTheChargingModeAndTheStatus(String chargingPointId, String stationName, String chargingMode, String status) {
        Station station = stationManager.getStationByName(stationName);
        ChargingPoint chargingPoint = chargingPointManager.getChargingPointById(station, chargingPointId);
        assertThat(chargingPoint).isNotNull();
        assertThat(chargingPoint.getChargingMode()).isEqualTo(ChargingMode.valueOf(chargingMode));
        assertThat(chargingPoint.getStatus()).isEqualTo(ChargingPointStatus.fromLabel(status));
    }

    // checks the number of Charging Points for every Station in the table (2 to 5 per Station)
    @Then("the Stations have the following number of Charging Points")
    void theStationsHaveTheFollowingNumberOfChargingPoints(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            Station station = stationManager.getStationByName(row.get("station"));
            int expected = Integer.parseInt(row.get("numberOfChargingPoints"));
            assertThat(chargingPointManager.readChargingPoints(station)).hasSize(expected);
        }
    }

    // compares the saved error message with the expected one
    @Then("the error message {string} is shown")
    void theErrorMessageIsShown(String expectedMessage) {
        assertThat(errorMessage).isEqualTo(expectedMessage);
    }

    // US06 View Charging Points per Station

    // the result is saved in shownChargingPoints and checked in the Then steps
    @When("the Owner views the Charging Points of the Station {string}")
    void theOwnerViewsTheChargingPointsOfTheStation(String stationName) {
        Station station = stationManager.getStationByName(stationName);
        shownChargingPoints = chargingPointManager.readChargingPoints(station);
    }

    // compares the shown Charging Points with the table row by row (same number and same order)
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

    // ---------- E2 Charging Point: US07 (Pascal) ----------

    @Given("the Charging Point {string} at the Station {string} is {string}")
    void theChargingPointAtTheStationIs(String chargingPointId, String stationName, String status) {
        Station station = stationManager.getStationByName(stationName);
        chargingPointManager.setChargingPointStatus(station, chargingPointId, ChargingPointStatus.fromLabel(status));
    }

    // US07 Set Charging Point Status

    @When("the Owner sets the Charging Point Status of the Charging Point {string} at the Station {string} to {string}")
    void theOwnerSetsTheChargingPointStatusOfTheChargingPointAtTheStationTo(String chargingPointId, String stationName, String status) {
        Station station = stationManager.getStationByName(stationName);
        try {
            chargingPointManager.setChargingPointStatus(station, chargingPointId, toChargingPointStatus(status));
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @When("the Owner sets the following Charging Point Status")
    void theOwnerSetsTheFollowingChargingPointStatus(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            Station station = stationManager.getStationByName(row.get("station"));
            chargingPointManager.setChargingPointStatus(station, row.get("chargingPointId"),
                    ChargingPointStatus.fromLabel(row.get("status")));
        }
    }

    private ChargingPointStatus toChargingPointStatus(String status) {
        if (status == null || status.isBlank()) {
            return null;
        }
        return ChargingPointStatus.fromLabel(status);
    }

    @Then("the Charging Points have the following Charging Point Status")
    void theChargingPointsHaveTheFollowingChargingPointStatus(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            Station station = stationManager.getStationByName(row.get("station"));
            ChargingPoint chargingPoint = chargingPointManager.getChargingPointById(station, row.get("chargingPointId"));
            assertThat(chargingPoint).isNotNull();
            assertThat(chargingPoint.getStatus()).isEqualTo(ChargingPointStatus.fromLabel(row.get("status")));
        }
    }

    // ---------- E4 Customer Account: US14 + US15 (Tunahan) ----------
    private final CustomerManager customerManager = new CustomerManager();

    @Given("the EV Charging Network has no Customer Accounts")
    void theEvChargingNetworkHasNoCustomerAccounts() {
        assertThat(customerManager.getCustomerAccounts()).isEmpty();
    }

    @Given("the following Customer Accounts exist")
    void theFollowingCustomerAccountsExist(DataTable dataTable) {
        createCustomerAccounts(dataTable);
    }

    // US14 Create Customer Account

    @When("the Customer creates the Customer Account {string} with the name {string} and the email {string}")
    void theCustomerCreatesTheCustomerAccountWithTheNameAndTheEmail(String customerId, String name, String email) {
        try {
            customerManager.createCustomerAccount(customerId, name, email);
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @When("the Customers create the following Customer Accounts")
    void theCustomersCreateTheFollowingCustomerAccounts(DataTable dataTable) {
        createCustomerAccounts(dataTable);
    }

    private void createCustomerAccounts(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            customerManager.createCustomerAccount(row.get("customerId"), row.get("name"), row.get("email"));
        }
    }

    @Then("the EV Charging Network has {int} Customer Account(s)")
    void theEvChargingNetworkHasCustomerAccounts(int numberOfCustomerAccounts) {
        assertThat(customerManager.getCustomerAccounts()).hasSize(numberOfCustomerAccounts);
    }

    @Then("the Customer Account {string} has the name {string}, the email {string} and the Prepaid Balance {double} EUR")
    void theCustomerAccountHasTheNameTheEmailAndThePrepaidBalance(String customerId, String name, String email, double prepaidBalance) {
        CustomerAccount customerAccount = customerManager.getCustomerAccountById(customerId);
        assertThat(customerAccount).isNotNull();
        assertThat(customerAccount.getName()).isEqualTo(name);
        assertThat(customerAccount.getEmail()).isEqualTo(email);
        assertThat(customerAccount.getPrepaidBalance()).isEqualTo(prepaidBalance);
    }

    // US15 View Customer Account
    private CustomerAccount shownCustomerAccount;

    @When("the Customer views the Customer Account {string}")
    void theCustomerViewsTheCustomerAccount(String customerId) {
        try {
            shownCustomerAccount = customerManager.readCustomerAccount(customerId);
        } catch (IllegalArgumentException e) {
            errorMessage = e.getMessage();
        }
    }

    @Then("the following Customer Account is shown")
    void theFollowingCustomerAccountIsShown(DataTable dataTable) {
        Map<String, String> row = dataTable.asMaps().get(0);
        assertThat(shownCustomerAccount).isNotNull();
        assertThat(shownCustomerAccount.getCustomerId()).isEqualTo(row.get("customerId"));
        assertThat(shownCustomerAccount.getName()).isEqualTo(row.get("name"));
        assertThat(shownCustomerAccount.getEmail()).isEqualTo(row.get("email"));
        assertThat(shownCustomerAccount.getPrepaidBalance()).isEqualTo(Double.parseDouble(row.get("prepaidBalance")));
    }

    @Then("the Customer Account is shown as {string}")
    void theCustomerAccountIsShownAs(String expectedText) {
        assertThat(shownCustomerAccount).isNotNull();
        assertThat(shownCustomerAccount.toString()).isEqualTo(expectedText);
    }

    @Then("no Customer Account is shown")
    void noCustomerAccountIsShown() {
        assertThat(shownCustomerAccount).isNull();
    }
}
