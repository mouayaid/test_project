package StepDefinitions;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.FilterPage;

import java.util.List;

public class FilterStep {

    // Helper method to get fresh FilterPage
    private FilterPage getFilterPage() {
        return new FilterPage(TestBase.getDriver());
    }

    @When("the user sorts products by {string}")
    public void the_user_sorts_products_by(String sortOption) {
        try {
            getFilterPage().selectSortOption(sortOption);
            Hooks._scenario.log(Status.PASS, "User sorted products by: " + sortOption);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Failed to sort products: " + e.getMessage());
            throw e;
        }
    }

    @Then("the products should be sorted alphabetically A to Z")
    public void the_products_should_be_sorted_alphabetically_a_to_z() {
        try {
            List<String> productNames = getFilterPage().getProductNames();
            System.out.println("Product names: " + productNames);

            boolean isSorted = getFilterPage().isListSortedAlphabeticallyAtoZ(productNames);
            Assert.assertTrue("Products are not sorted A to Z", isSorted);

            Hooks._scenario.log(Status.PASS, "Products are sorted A to Z: " + productNames);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Sorting verification failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("the products should be sorted alphabetically Z to A")
    public void the_products_should_be_sorted_alphabetically_z_to_a() {
        try {
            List<String> productNames = getFilterPage().getProductNames();
            System.out.println("Product names: " + productNames);

            boolean isSorted = getFilterPage().isListSortedAlphabeticallyZtoA(productNames);
            Assert.assertTrue("Products are not sorted Z to A", isSorted);

            Hooks._scenario.log(Status.PASS, "Products are sorted Z to A: " + productNames);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Sorting verification failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("the products should be sorted by price ascending")
    public void the_products_should_be_sorted_by_price_ascending() {
        try {
            List<Double> prices = getFilterPage().getProductPrices();
            System.out.println("Product prices: " + prices);

            boolean isSorted = getFilterPage().isListSortedAscending(prices);
            Assert.assertTrue("Products are not sorted by price (low to high)", isSorted);

            Hooks._scenario.log(Status.PASS, "Products are sorted by price ascending: " + prices);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Price sorting verification failed: " + e.getMessage());
            throw e;
        }
    }

    @Then("the products should be sorted by price descending")
    public void the_products_should_be_sorted_by_price_descending() {
        try {
            List<Double> prices = getFilterPage().getProductPrices();
            System.out.println("Product prices: " + prices);

            boolean isSorted = getFilterPage().isListSortedDescending(prices);
            Assert.assertTrue("Products are not sorted by price (high to low)", isSorted);

            Hooks._scenario.log(Status.PASS, "Products are sorted by price descending: " + prices);
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Price sorting verification failed: " + e.getMessage());
            throw e;
        }
    }
}