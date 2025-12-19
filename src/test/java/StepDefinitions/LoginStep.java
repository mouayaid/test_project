package StepDefinitions;

import base.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import pages.loginPage;
import com.aventstack.extentreports.Status;


public class LoginStep {

    // Helper method to get fresh driver and loginPage
    private loginPage getLoginPage() {
        return new loginPage(TestBase.getDriver());
    }

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        try {
            getLoginPage().openLoginPage();
            Hooks._scenario.log(Status.PASS, "the user is on the login page");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "the user is on the login page");
            Hooks._scenario.log(Status.FAIL, e.getMessage());
            throw e; // Re-throw to fail the scenario
        }
    }

    @When("the user enters a username as {string}")
    public void userEntersUsername(String username) {
        try {
            getLoginPage().enterUsername(username);
            Hooks._scenario.log(Status.PASS, "the user enters a username: " + username);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "the user enters a username");
            Hooks._scenario.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @When("the user enters a password as {string}")
    public void userEntersPassword(String password) {
        try {
            getLoginPage().enterPassword(password);
            Hooks._scenario.log(Status.PASS, "the user enters a password");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "the user enters a password");
            Hooks._scenario.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @When("clicks on the login button")
    public void userClicksLoginButton() {
        try {
            getLoginPage().submitLogin();
            Hooks._scenario.log(Status.PASS, "clicks on the login button");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "clicks on the login button");
            Hooks._scenario.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @Then("the user should be redirected to the inventory page")
    public void userIsRedirected() {
        try {
            boolean isSuccessful = getLoginPage().isLoginSuccessful();

            Assertions.assertTrue(isSuccessful, "Login not successful");
            Hooks._scenario.log(Status.PASS, "User redirected to inventory page");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "User not redirected to inventory page");
            Hooks._scenario.log(Status.FAIL, e.getMessage());
            throw e;
        }
    }

    @Then("the user should see a login failure message")
    public void userSeesLoginFailureMessage() {
        try {
            String failureMessage = getLoginPage().getErrorMessage();
            String expectedError = "Epic sadface: Username and password do not match any user in this service";
            Assertions.assertTrue(failureMessage.contains(expectedError),
                    "Expected failure message not found");
            Hooks._scenario.log(Status.PASS, "The user should see a login failure message: " + failureMessage);
        } catch (Throwable t) {
            Hooks._scenario.log(Status.FAIL, "The user should see a login failure message");
            Hooks._scenario.log(Status.FAIL, t.getMessage());
            throw t;
        }
    }
}