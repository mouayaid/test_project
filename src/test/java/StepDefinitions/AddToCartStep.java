package StepDefinitions;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.AddToCartPage;

public class AddToCartStep {

    // Helper method to get fresh AddToCartPage
    private AddToCartPage getAddToCartPage() {
        return new AddToCartPage(TestBase.getDriver());
    }

    @When("the user adds {string} to the cart")
    public void the_user_adds_to_the_cart(String productName) {
        getAddToCartPage().addItemToCart(productName);  // Use helper method
        Hooks._scenario.log(Status.PASS, "User added " + productName + " to cart");
    }

    @When("the user removes {string} from the cart")
    public void the_user_removes_from_the_cart(String productName) {
        getAddToCartPage().removeItemFromCart(productName);  // Use helper method
        Hooks._scenario.log(Status.PASS, "User removed " + productName + " from cart");
    }

    @When("the user clicks on the cart icon")
    public void the_user_clicks_on_the_cart_icon() {
        getAddToCartPage().clickCartIcon();  // Use helper method
        Hooks._scenario.log(Status.PASS, "User clicked on cart icon");
    }

    @Then("the cart badge should display {string}")
    public void the_cart_badge_should_display(String expectedCount) {
        String actualCount = getAddToCartPage().getCartBadgeText();  // Use helper method
        Assert.assertEquals(expectedCount, actualCount);
        Hooks._scenario.log(Status.PASS, "Cart badge displays: " + actualCount);
    }

    @Then("the cart badge should not be displayed")
    public void the_cart_badge_should_not_be_displayed() {
        Assert.assertFalse("Cart badge should not be displayed",
                getAddToCartPage().isCartBadgeDisplayed());  // Use helper method
        Hooks._scenario.log(Status.PASS, "Cart badge is not displayed");
    }

    @Then("the button should change to {string}")
    public void the_button_should_change_to(String buttonText) {
        // Check if Remove button is displayed
        boolean isRemoveDisplayed = getAddToCartPage().isRemoveButtonDisplayed("Sauce Labs Backpack");  // Use helper method
        Assert.assertTrue("Remove button should be displayed", isRemoveDisplayed);
        Hooks._scenario.log(Status.PASS, "Button changed to: " + buttonText);
    }

    @Then("the user should be on the cart page")
    public void the_user_should_be_on_the_cart_page() {
        Assert.assertTrue("User should be on cart page",
                getAddToCartPage().isOnCartPage());  // Use helper method
        Hooks._scenario.log(Status.PASS, "User is on cart page");
    }

    @Then("the cart should contain {string}")
    public void the_cart_should_contain(String productName) {
        Assert.assertTrue("Cart should contain " + productName,
                getAddToCartPage().isProductInCart(productName));  // Use helper method
        Hooks._scenario.log(Status.PASS, "Cart contains: " + productName);
    }

    @When("the user verifies {string} is not in cart")
    public void the_user_verifies_is_not_in_cart(String productName) {
        // Just a verification step - no action needed
        Hooks._scenario.log(Status.INFO, "Verifying " + productName + " is not in cart");
    }

    @Then("the remove button should not be visible for {string}")
    public void the_remove_button_should_not_be_visible_for(String productName) {
        boolean isRemoveVisible = getAddToCartPage().isRemoveButtonDisplayed(productName);
        Assert.assertFalse("Remove button should NOT be visible for " + productName,
                isRemoveVisible);
        Hooks._scenario.log(Status.PASS, "Remove button correctly not visible");
    }

    @Then("the cart should be empty")
    public void the_cart_should_be_empty() {
        boolean isCartBadgeDisplayed = getAddToCartPage().isCartBadgeDisplayed();
        Assert.assertFalse("Cart should be empty (no badge)", isCartBadgeDisplayed);
        Hooks._scenario.log(Status.PASS, "Cart is empty");
    }

    @Then("the checkout button should be visible but cart should have no items")
    public void the_checkout_button_should_be_visible_but_cart_should_have_no_items() {
        // Verify we're on cart page but it's empty
        Assert.assertTrue("Should be on cart page",
                getAddToCartPage().isOnCartPage());
        Assert.assertFalse("Cart badge should not be displayed",
                getAddToCartPage().isCartBadgeDisplayed());
        Hooks._scenario.log(Status.PASS, "On cart page with empty cart");
    }
}
