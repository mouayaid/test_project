package StepDefinitions;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CheckoutPage;

public class CheckoutStep {

    private CheckoutPage getCheckoutPage() {
        return new CheckoutPage(TestBase.getDriver());
    }

    @When("the user clicks on checkout button")
    public void the_user_clicks_on_checkout_button() {
        try {
            getCheckoutPage().clickCheckout();
            Hooks._scenario.log(Status.PASS, "User clicked checkout button");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to click checkout: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters first name {string}")
    public void the_user_enters_first_name(String firstName) {
        try {
            getCheckoutPage().enterFirstName(firstName);
            Hooks._scenario.log(Status.PASS, "User entered first name: " + firstName);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to enter first name: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters last name {string}")
    public void the_user_enters_last_name(String lastName) {
        try {
            getCheckoutPage().enterLastName(lastName);
            Hooks._scenario.log(Status.PASS, "User entered last name: " + lastName);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to enter last name: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters postal code {string}")
    public void the_user_enters_postal_code(String postalCode) {
        try {
            getCheckoutPage().enterPostalCode(postalCode);
            Hooks._scenario.log(Status.PASS, "User entered postal code: " + postalCode);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to enter postal code: " + e.getMessage());
            throw e;
        }
    }

    @When("the user clicks continue")
    public void the_user_clicks_continue() {
        try {
            getCheckoutPage().clickContinue();
            Hooks._scenario.log(Status.PASS, "User clicked continue");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to click continue: " + e.getMessage());
            throw e;
        }
    }

    @When("the user clicks continue without entering information")
    public void the_user_clicks_continue_without_entering_information() {
        try {
            getCheckoutPage().clickContinue();
            Hooks._scenario.log(Status.PASS, "User clicked continue without info");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to click continue: " + e.getMessage());
            throw e;
        }
    }

    @When("the user clicks finish")
    public void the_user_clicks_finish() {
        try {
            getCheckoutPage().clickFinish();
            Hooks._scenario.log(Status.PASS, "User clicked finish");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to click finish: " + e.getMessage());
            throw e;
        }
    }

    @Then("the user should see order confirmation message")
    public void the_user_should_see_order_confirmation_message() {
        try {
            String confirmationMessage = getCheckoutPage().getConfirmationMessage();
            Assert.assertTrue("Confirmation message should contain 'Thank you'",
                    confirmationMessage.contains("Thank you") ||
                            confirmationMessage.contains("complete"));
            Hooks._scenario.log(Status.PASS, "Order confirmed: " + confirmationMessage);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Confirmation not displayed: " + e.getMessage());
            throw e;
        }
    }

    @Then("an error message should be displayed for first name")
    public void an_error_message_should_be_displayed_for_first_name() {
        try {
            Assert.assertTrue("Error message should be displayed",
                    getCheckoutPage().isErrorDisplayed());
            String errorMsg = getCheckoutPage().getErrorMessage();
            Assert.assertTrue("Error should mention first name",
                    errorMsg.toLowerCase().contains("first name"));
            Hooks._scenario.log(Status.PASS, "Error displayed: " + errorMsg);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Error validation failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("an error message should be displayed for last name")
    public void an_error_message_should_be_displayed_for_last_name() {
        try {
            Assert.assertTrue("Error message should be displayed",
                    getCheckoutPage().isErrorDisplayed());
            String errorMsg = getCheckoutPage().getErrorMessage();
            Assert.assertTrue("Error should mention last name",
                    errorMsg.toLowerCase().contains("last name"));
            Hooks._scenario.log(Status.PASS, "Error displayed: " + errorMsg);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Error validation failed: " + e.getMessage());
            throw e;
        }
    }
}