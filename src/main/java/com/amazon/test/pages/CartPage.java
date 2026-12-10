package com.amazon.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By activeCart = By.id("sc-active-cart");
    private final By cartItems = By.cssSelector(".sc-list-item[data-asin]");
    private final By deleteFirstItemButton = By.cssSelector(
            ".sc-list-item input[value='Delete'], .sc-list-item input[data-action^='delete'], .sc-list-item button[data-a-selector='decrement']"
    );

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isCartPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeCart)).isDisplayed();
    }

    public int getCartItemsCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(activeCart));
        return driver.findElements(cartItems).size();
    }

    public void removeFirstItem() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteFirstItemButton)).click();
        wait.until(d -> isCartEmpty());
    }

    public boolean isCartEmpty() {
        String cartCount = driver.findElement(By.id("nav-cart-count")).getText().trim();
        String bodyText = driver.findElement(By.tagName("body")).getText();
        return "0".equals(cartCount)
                || bodyText.contains("was removed from Shopping Cart")
                || bodyText.contains("Your Amazon Cart is empty");
    }
}
