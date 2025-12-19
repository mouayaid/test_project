package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.WaitHelper;

public class AddToCartPage {

    private WebDriver driver;
    private WaitHelper waitHelper;

    // Locators
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    private String getProductId(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }

    public void addItemToCart(String productName) {
        String productId = getProductId(productName);
        By addButton = By.id("add-to-cart-" + productId);
        By removeButton = By.id("remove-" + productId);

        WebElement button = waitHelper.waitForElementClickable(addButton);
        button.click();

        waitHelper.waitForElementVisible(removeButton);
    }

    public void removeItemFromCart(String productName) {
        String productId = getProductId(productName);
        By removeButton = By.id("remove-" + productId);
        By addButton = By.id("add-to-cart-" + productId);

        WebElement button = waitHelper.waitForElementClickable(removeButton);
        button.click();

        // Wait for button to change back to "Add to cart"
        waitHelper.waitForElementVisible(addButton);
    }

    public String getCartBadgeText() {
        try {
            WebElement badge = waitHelper.waitForElementVisible(cartBadge);
            return badge.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isCartBadgeDisplayed() {
        try {
            waitHelper.waitForElementVisible(cartBadge);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRemoveButtonDisplayed(String productName) {
        String productId = getProductId(productName);
        By removeButton = By.id("remove-" + productId);
        try {
            waitHelper.waitForElementVisible(removeButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCartIcon() {
        WebElement cart = waitHelper.waitForElementClickable(cartIcon);
        cart.click();

        // Wait for cart page to load
        waitHelper.waitForUrlContains("/cart.html");
    }

    public boolean isProductInCart(String productName) {
        By productNameLocator = By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
        try {
            waitHelper.waitForElementVisible(productNameLocator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnCartPage() {
        return waitHelper.waitForUrlContains("/cart.html");
    }
    public boolean isAddButtonDisplayed(String productName) {
        String productId = getProductId(productName);
        By addButton = By.id("add-to-cart-" + productId);
        try {
            waitHelper.waitForElementVisible(addButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}