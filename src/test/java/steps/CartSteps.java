package steps;

import io.cucumber.java.en.*;
import shop.Cart;
import static org.junit.jupiter.api.Assertions.*;
import io.cucumber.datatable.DataTable;
import java.util.*;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class CartSteps {

    private Cart cart;
    private Exception caughtException;

    @Given("an empty cart")
    public void an_empty_cart() {
        cart = new Cart();
    }

    @When("the customer adds {int} {string} to the cart")
    public void the_customer_adds(int qty, String item) {
        cart.addItem(item, qty);
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes(String item) {
        cart.removeItem(item);
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(int qty, String item) {
        assertEquals(qty, cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String item) {
        assertEquals(0, cart.getQuantity(item));
    }

    @Then("the cart total should be ${double}")
    public void the_cart_total_should_be(double amount) {
        assertEquals(amount, cart.getTotal(), 0.01);
    }

    @Then("the subtotal should be ${double}")
    public void the_subtotal_should_be(double amount) {
        assertEquals(amount, cart.getSubtotal(), 0.01);
    }

    @Then("the shipping cost should be ${double}")
    public void the_shipping_cost_should_be(double amount) {
        assertEquals(amount, cart.getShippingCost(), 0.01);
    }
    @When("the customer tries to add {int} {string} to the cart")
    public void the_customer_tries_to_add(int qty, String item) {
        try {
            cart.addItem(item, qty);
        } catch (Exception e) {
            caughtException = e;
        }
    }

    @Then("an error {string} should occur")
    public void an_error_should_occur(String message) {
        assertNotNull(caughtException);
        assertEquals(message, caughtException.getMessage());
    }
    private double testSubtotal;
    private double testDiscountedSubtotal;

    @Given("a subtotal of ${double}")
    public void a_subtotal_of(double subtotal) {
        testSubtotal = subtotal;
    }

    @When("the customer applies discount code {string}")
    public void the_customer_applies_discount_code(String code) {
        try {
            testDiscountedSubtotal = cart.calculateDiscountedSubtotal(testSubtotal, code);
            caughtException = null;
        } catch (Exception e) {
            caughtException = e;
        }
    }

    @Then("the discounted subtotal should be {string}")
    public void the_discounted_subtotal_should_be(String expected) {
        if (expected.equals("ERROR")) {
            assertNotNull(caughtException);
            assertEquals("Invalid code", caughtException.getMessage());
        } else {
            assertEquals(Double.parseDouble(expected), testDiscountedSubtotal, 0.01);
        }
    }

    @Then("the resulting shipping cost should be {string}")
    public void the_resulting_shipping_cost_should_be(String expected) {
        if (expected.equals("N/A")) {
            return;
        }
        double cost = cart.calculateShippingCost(testDiscountedSubtotal);
        assertEquals(Double.parseDouble(expected), cost, 0.01);
    }

    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            cart.addItem(item, quantity);
        }
    }
    @ParameterType("\\$\\d+\\.\\d{2}")
    public Double money(String moneyString) {
        return Double.parseDouble(moneyString.replace("$", ""));
    }

    @Then("the subtotal should equal {money}")
    public void the_subtotal_should_equal(Double amount) {
        assertEquals(amount, cart.getSubtotal(), 0.01);
    }

    @Then("the total should equal {money}")
    public void the_total_should_equal(Double amount) {
        assertEquals(amount, cart.getTotal(), 0.01);
    }


    @Before
    public void setUp() {
        cart = new Cart();
        caughtException = null;
        System.out.println("[Hook] @Before: Fresh cart created.");
    }

    @After
    public void tearDown() {
        cart = null;
        System.out.println("[Hook] @After: Cart cleaned up.");
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName());
            System.out.println("[Hook] @AfterStep: Failure logged for '" + scenario.getName() + "'");
        }
    }
}