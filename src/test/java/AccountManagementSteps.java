import evchargingnetwork.Customer;
import evchargingnetwork.CustomerManager;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;
import evchargingnetwork.PrepaidLoadItem;
import java.util.List;

public class AccountManagementSteps {

    private CustomerManager customerManager;
    private boolean registrationRejected;
    private Customer loggedInCustomer;
    private boolean loginRejected;
    private double displayedBalance;
    private boolean balanceRequestRejected;
    private boolean preloadRejected;

    @Given("the following customers are registered:")
    public void theFollowingCustomersAreRegistered(
            DataTable dataTable) {

        customerManager = new CustomerManager();

        for (Map<String, String> row :
                dataTable.asMaps()) {

            Customer customer = new Customer(
                    row.get("id"),
                    row.get("name"),
                    row.get("email"),
                    row.get("password")
            );

            customerManager.registerCustomer(customer);
        }
    }

    @When("a Customer registers with id {string}, name {string}, email {string} and password {string}")
    public void aCustomerRegisters(
            String id, String name,
            String email, String password) {

        registrationRejected = false;

        try {
            customerManager.registerCustomer(
                    new Customer(id, name, email, password)
            );
        } catch (IllegalArgumentException e) {
            registrationRejected = true;
        }
    }

    @Then("{int} customers should be registered")
    public void customersShouldBeRegistered(
            int expectedCount) {

        assertEquals(
                expectedCount,
                customerManager.getAllCustomers().size()
        );
    }

    @Then("the customer {string} should have the name {string} and email {string}")
    public void theCustomerShouldHaveTheNameAndEmail(
            String id, String name, String email) {

        Customer customer =
                customerManager.getCustomerById(id);

        assertEquals(name, customer.getName());
        assertEquals(email, customer.getEmail());
    }

    @Then("the customer {string} should have an account balance of {double}")
    public void theCustomerShouldHaveAnAccountBalance(
            String id, double expectedBalance) {

        Customer customer =
                customerManager.getCustomerById(id);

        assertEquals(
                expectedBalance,
                customer.getAccount().getBalance(),
                0.001
        );
    }

    @Then("the customer registration should be rejected")
    public void theCustomerRegistrationShouldBeRejected() {

        assertTrue(registrationRejected);
    }
    @When("a Customer logs in with email {string} and password {string}")
    public void aCustomerLogsIn(
            String email, String password) {

        loginRejected = false;
        loggedInCustomer = null;

        try {
            loggedInCustomer =
                    customerManager.login(email, password);
        } catch (IllegalArgumentException e) {
            loginRejected = true;
        }
    }

    @Then("the customer login should be successful")
    public void theCustomerLoginShouldBeSuccessful() {

        assertNotNull(loggedInCustomer);
    }

    @Then("the logged in customer should have the id {string}")
    public void theLoggedInCustomerShouldHaveTheId(
            String expectedId) {

        assertEquals(
                expectedId,
                loggedInCustomer.getId()
        );
    }

    @Then("the customer login should be rejected")
    public void theCustomerLoginShouldBeRejected() {

        assertTrue(loginRejected);

    }
    @When("the Customer views the account balance of {string}")
    public void theCustomerViewsTheAccountBalance(
            String customerId) {

        balanceRequestRejected = false;

        try {
            displayedBalance =
                    customerManager.getAccountBalance(customerId);

        } catch (IllegalArgumentException e) {
            balanceRequestRejected = true;
        }
    }

    @Then("the displayed account balance should be {double}")
    public void theDisplayedAccountBalanceShouldBe(
            double expectedBalance) {

        assertTrue(!balanceRequestRejected);

        assertEquals(
                expectedBalance,
                displayedBalance,
                0.001
        );
    }

    @Then("the account balance request should be rejected")
    public void theAccountBalanceRequestShouldBeRejected() {

        assertTrue(balanceRequestRejected);
    }
    @When("the Customer preloads account {string} with {double} EUR")
    public void theCustomerPreloadsAccount(
            String customerId, double amount) {

        preloadRejected = false;

        try {
            customerManager.preloadAccount(customerId, amount);

        } catch (IllegalArgumentException e) {
            preloadRejected = true;
        }
    }

    @Then("the customer {string} should have {int} prepaid load items")
    public void theCustomerShouldHavePrepaidLoadItems(
            String customerId, int expectedCount) {

        Customer customer =
                customerManager.getCustomerById(customerId);

        assertEquals(
                expectedCount,
                customer.getAccount().getPrepaidLoadItems().size()
        );
    }

    @Then("the preload should be rejected")
    public void thePreloadShouldBeRejected() {

        assertTrue(preloadRejected);
    }
    @Then("the prepaid load items of customer {string} should be:")
    public void thePrepaidLoadItemsShouldBe(
            String customerId, DataTable dataTable) {

        List<Map<String, String>> expected =
                dataTable.asMaps();

        List<PrepaidLoadItem> actual =
                customerManager.getCustomerById(customerId)
                        .getAccount()
                        .getPrepaidLoadItems();

        assertEquals(expected.size(), actual.size());

        for (int i = 0; i < expected.size(); i++) {

            assertEquals(
                    Double.parseDouble(expected.get(i).get("amount")),
                    actual.get(i).getAmount(),
                    0.001
            );

            assertEquals(
                    Double.parseDouble(expected.get(i).get("balanceAfter")),
                    actual.get(i).getBalanceAfter(),
                    0.001
            );
        }
    }
}