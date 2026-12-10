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
}
