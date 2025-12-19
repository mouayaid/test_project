package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitHelper {

    private WebDriver driver;
    private WebDriverWait wait;

    public WaitHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WaitHelper(WebDriver driver, int timeoutInSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    /**
     * Wait for element to be visible (with demo pause)
     */
    public WebElement waitForElementVisible(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ConfigHelper.pauseIfDemoMode();
        return element;
    }

    /**
     * Wait for element to be clickable (with demo pause)
     */
    public WebElement waitForElementClickable(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ConfigHelper.pauseIfDemoMode();
        return element;
    }

    /**
     * Wait for element to be present in DOM
     */
    public WebElement waitForElementPresent(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ConfigHelper.pauseIfDemoMode();
        return element;
    }

    /**
     * Wait for element to disappear
     */
    public boolean waitForElementInvisible(By locator) {
        boolean result = wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        ConfigHelper.pauseIfDemoMode();
        return result;
    }

    /**
     * Wait for URL to contain specific text
     */
    public boolean waitForUrlContains(String urlFragment) {
        boolean result = wait.until(ExpectedConditions.urlContains(urlFragment));
        ConfigHelper.pauseIfDemoMode();
        return result;
    }

    /**
     * Wait for URL to be exactly
     */
    public boolean waitForUrlToBe(String url) {
        boolean result = wait.until(ExpectedConditions.urlToBe(url));
        ConfigHelper.pauseIfDemoMode();
        return result;
    }

    /**
     * Wait for text to be present in element
     */
    public boolean waitForTextInElement(By locator, String text) {
        boolean result = wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        ConfigHelper.pauseIfDemoMode();
        return result;
    }

    /**
     * Wait for element to be selected
     */
    public boolean waitForElementSelected(By locator) {
        boolean result = wait.until(ExpectedConditions.elementToBeSelected(locator));
        ConfigHelper.pauseIfDemoMode();
        return result;
    }

    /**
     * Wait for alert to be present
     */
    public void waitForAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        ConfigHelper.pauseIfDemoMode();
    }

    /**
     * Custom wait with polling interval
     */
    public WebElement waitForElementWithPolling(By locator, int timeoutSeconds, int pollingMillis) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        customWait.pollingEvery(Duration.ofMillis(pollingMillis));
        WebElement element = customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ConfigHelper.pauseIfDemoMode();
        return element;
    }
}