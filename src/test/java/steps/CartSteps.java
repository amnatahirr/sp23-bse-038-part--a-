package steps;

import io.cucumber.java.en.*;
import shop.Cart;
import static org.junit.jupiter.api.Assertions.*;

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
}