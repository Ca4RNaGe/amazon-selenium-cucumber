package com.amazon.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class SearchResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchResults = By.cssSelector("[data-component-type='s-search-result']");
    private final By firstProductLink = By.cssSelector("[data-component-type='s-search-result'] a:has(h2), [data-component-type='s-search-result'] h2 a");
    private final By firstProductTitle = By.cssSelector("[data-component-type='s-search-result'] h2 span");
    private final By sortDropdown = By.id("s-result-sort-select");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public int getResultsCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
        List<WebElement> results = driver.findElements(searchResults);
        return results.size();
    }

    public void sortByPriceLowToHigh() {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        Select select = new Select(dropdown);
        select.selectByValue("price-asc-rank");
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
    }

    public String getFirstProductTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
        return driver.findElements(firstProductTitle).get(0).getText().trim();
    }

    public boolean isNoResultsDisplayed() {
        return wait.until(d -> d.findElement(By.tagName("body")).getText().contains("No results for"));
    }

    public void clickFirstProduct() {
        int tabsBefore = driver.getWindowHandles().size();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
        WebElement first = driver.findElements(firstProductLink).get(0);
        first.click();

        // Amazon often opens product details in a new tab
        Set<String> allTabs = driver.getWindowHandles();
        if (allTabs.size() > tabsBefore) {
            for (String tab : allTabs) {
                driver.switchTo().window(tab);
            }
        }
    }
}
