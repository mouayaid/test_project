package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitHelper;

public class loginPage {

    private WebDriver driver;
    private WaitHelper waitHelper;

    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");
    private By inventoryContainer = By.id("inventory_container");

    public loginPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
        // Wait for page to load
        waitHelper.waitForElementVisible(loginButton);
    }

    public void enterUsername(String username) {
        WebElement usernameElement = waitHelper.waitForElementClickable(usernameField);
        usernameElement.clear();
        usernameElement.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordElement = waitHelper.waitForElementClickable(passwordField);
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    public void submitLogin() {
        WebElement loginBtn = waitHelper.waitForElementClickable(loginButton);
        loginBtn.click();
    }

    public boolean isLoginSuccessful() {
        try {
            // Wait for inventory page to load
            waitHelper.waitForUrlContains("/inventory.html");
            waitHelper.waitForElementVisible(inventoryContainer);
            return true;
        } catch (Exception e) {
            System.out.println("Login verification failed: " + e.getMessage());
            return false;
        }
    }

    public String getErrorMessage() {
        WebElement errorElement = waitHelper.waitForElementVisible(errorMessage);
        return errorElement.getText();
    }
}