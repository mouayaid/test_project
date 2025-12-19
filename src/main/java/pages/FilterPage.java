package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitHelper;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FilterPage {

    private WebDriver driver;
    private WaitHelper waitHelper;

    // Locators
    private By sortDropdown = By.className("product_sort_container");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By inventoryContainer = By.id("inventory_container");

    public FilterPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    public void selectSortOption(String sortOption) {
        WebElement dropdown = waitHelper.waitForElementClickable(sortDropdown);
        Select select = new Select(dropdown);

        // Get current first product name before sorting
        String beforeSort = driver.findElements(productNames).get(0).getText();

        select.selectByVisibleText(sortOption);

        // Wait for the sort to actually happen by checking if first product changes
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(driver -> {
            try {
                String afterSort = driver.findElements(productNames).get(0).getText();
                // Either the order changed, or it's already in correct order
                return !afterSort.equals(beforeSort) || sortOption.contains("A to Z");
            } catch (Exception e) {
                return false;
            }
        });
    }

    public List<String> getProductNames() {
        // Wait for products to be visible
        waitHelper.waitForElementVisible(productNames);

        List<WebElement> nameElements = driver.findElements(productNames);
        return nameElements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        // Wait for prices to be visible
        waitHelper.waitForElementVisible(productPrices);

        List<WebElement> priceElements = driver.findElements(productPrices);
        List<Double> prices = new ArrayList<>();

        for (WebElement priceElement : priceElements) {
            String priceText = priceElement.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }

        return prices;
    }

    public boolean isListSortedAlphabeticallyAtoZ(List<String> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).compareToIgnoreCase(list.get(i + 1)) > 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isListSortedAlphabeticallyZtoA(List<String> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).compareToIgnoreCase(list.get(i + 1)) < 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isListSortedAscending(List<Double> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    public boolean isListSortedDescending(List<Double> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) < list.get(i + 1)) {
                return false;
            }
        }
        return true;
    }
}