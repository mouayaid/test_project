package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitHelper;

public class LogoutPage {

    private WebDriver driver;
    private WaitHelper waitHelper;

    // Locators
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");
    private By menuContainer = By.className("bm-menu");
    private By aboutLink = By.id("about_sidebar_link");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    public void openMenu() {
        WebElement menu = waitHelper.waitForElementClickable(menuButton);
        menu.click();

        // Wait for menu to be fully visible
        waitHelper.waitForElementVisible(menuContainer);
    }


    public void clickLogout() {
        WebElement logout = waitHelper.waitForElementClickable(logoutLink);
        logout.click();

        // Wait for redirect to login page
        waitHelper.waitForUrlContains("saucedemo.com");
    }
    public void clickAbout() {
        WebElement about = waitHelper.waitForElementClickable(aboutLink);
        about.click();
    }
}