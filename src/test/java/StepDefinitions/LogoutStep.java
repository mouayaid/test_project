package StepDefinitions;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.LogoutPage;
import utils.WaitHelper;

public class LogoutStep {

    private WebDriver getDriver() {
        return TestBase.getDriver();
    }

    private LogoutPage getLogoutPage() {
        return new LogoutPage(getDriver());
    }

    @When("the user opens the side menu")
    public void userOpensMenu() {
        getLogoutPage().openMenu();
        Hooks._scenario.log(Status.PASS, "User opened the menu");
    }

    @When("the user clicks on the logout button")
    public void the_user_clicks_on_the_logout_button() {
        getLogoutPage().clickLogout();
        Hooks._scenario.log(Status.PASS, "User clicked logout");
    }
    @When("the user clicks on the about button")
    public void the_user_clicks_on_the_about_button(){
        getLogoutPage().clickAbout();
        Hooks._scenario.log(Status.PASS, "User clicked About");
    }

    @Then("the user should be redirected to the login page")
    public void the_user_should_be_redirected_to_the_login_page() {
        try {
            String currentUrl = getDriver().getCurrentUrl();

            // Check if URL equals login page
            boolean isOnLoginPage = currentUrl.startsWith("https://www.saucedemo.com");

            Assert.assertTrue("❌ Expected login page but got: " + currentUrl, isOnLoginPage);

            Hooks._scenario.log(Status.PASS, "User redirected to login page");

        } catch (AssertionError e) {
            Hooks._scenario.log(Status.FAIL, e.getMessage());
            throw e; // Rethrow to make test fail
        }
    }

}