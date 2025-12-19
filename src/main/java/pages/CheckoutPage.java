package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitHelper;

public class CheckoutPage {

    private WebDriver driver;
    private WaitHelper waitHelper;

    // Locators
    private By checkoutButton = By.id("checkout");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By confirmationMessage = By.className("complete-header");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    public void clickCheckout() {
        WebElement checkout = waitHelper.waitForElementClickable(checkoutButton);
        checkout.click();

        // Wait for checkout form to load
        waitHelper.waitForElementVisible(firstNameField);
    }

    public void enterFirstName(String firstName) {
        WebElement firstNameInput = waitHelper.waitForElementClickable(firstNameField);
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WebElement lastNameInput = waitHelper.waitForElementClickable(lastNameField);
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        WebElement postalCodeInput = waitHelper.waitForElementClickable(postalCodeField);
        postalCodeInput.clear();
        postalCodeInput.sendKeys(postalCode);
    }

    public void clickContinue() {
        WebElement continueBtn = waitHelper.waitForElementClickable(continueButton);
        continueBtn.click();
    }

    public void clickFinish() {
        WebElement finishBtn = waitHelper.waitForElementClickable(finishButton);
        finishBtn.click();

        // Wait for confirmation
        waitHelper.waitForElementVisible(confirmationMessage);
    }

    public String getConfirmationMessage() {
        WebElement confirmation = waitHelper.waitForElementVisible(confirmationMessage);
        return confirmation.getText();
    }

    public String getErrorMessage() {
        WebElement error = waitHelper.waitForElementVisible(errorMessage);
        return error.getText();
    }

    public boolean isErrorDisplayed() {
        try {
            waitHelper.waitForElementVisible(errorMessage);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}