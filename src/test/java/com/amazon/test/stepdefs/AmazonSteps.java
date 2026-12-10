package com.amazon.test.stepdefs;

import com.amazon.test.pages.CartPage;
import com.amazon.test.pages.HomePage;
import com.amazon.test.pages.ProductPage;
import com.amazon.test.pages.SearchResultsPage;
import com.amazon.test.utils.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AmazonSteps {
    private HomePage homePage;
    private SearchResultsPage resultsPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private String selectedProductTitle;

    @Given("I am on the Amazon India home page")
    public void openAmazonHomePage() {
        homePage = new HomePage(DriverManager.getDriver());
        homePage.open();
        Assert.assertTrue(homePage.getPageTitle().contains("Amazon"), "Amazon home page did not open");
    }

    @When("I search for {string}")
    public void searchForProduct(String productName) {
        homePage.searchProduct(productName);
        resultsPage = new SearchResultsPage(DriverManager.getDriver());
    }

    @Then("search results should be displayed")
    public void verifySearchResultsDisplayed() {
        Assert.assertTrue(resultsPage.getResultsCount() > 0, "No search results found");
    }

    @When("I sort the results by price low to high")
    public void sortByPriceLowToHigh() {
        resultsPage.sortByPriceLowToHigh();
    }

    @When("I click on the first product")
    public void clickFirstProduct() {
        selectedProductTitle = resultsPage.getFirstProductTitle();
        resultsPage.clickFirstProduct();
        productPage = new ProductPage(DriverManager.getDriver());
    }

    @Then("the product details page should open")
    public void verifyProductPageOpens() {
        String title = productPage.getProductTitle();
        Assert.assertFalse(title.isEmpty(), "Product title is empty");
    }

    @Then("the product title should match the selected search result")
    public void verifyProductTitleMatchesSearchResult() {
        String pdpTitle = productPage.getProductTitle().toLowerCase();
        String expectedPrefix = selectedProductTitle.substring(0, Math.min(20, selectedProductTitle.length())).toLowerCase();
        Assert.assertTrue(pdpTitle.contains(expectedPrefix),
                "Expected PDP title '" + pdpTitle + "' to contain '" + expectedPrefix + "'");
    }

    @Then("a no results message should be displayed")
    public void verifyNoResultsDisplayed() {
        Assert.assertTrue(resultsPage.isNoResultsDisplayed(), "Expected 'No results for' message to be displayed");
    }

    @When("I add the product to the cart")
    public void addProductToCart() {
        productPage.addToCart();
    }

    @When("I open the shopping cart")
    public void openShoppingCart() {
        productPage.goToCart();
        cartPage = new CartPage(DriverManager.getDriver());
    }

    @Then("the cart should have at least 1 item")
    public void verifyCartHasItem() {
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed");
        Assert.assertTrue(cartPage.getCartItemsCount() >= 1, "Cart is empty");
    }

    @When("I remove the item from the cart")
    public void removeItemFromCart() {
        cartPage.removeFirstItem();
    }

    @Then("the cart should be empty")
    public void verifyCartIsEmpty() {
        Assert.assertTrue(cartPage.isCartEmpty(), "Expected cart to be empty after deleting item");
    }
}
