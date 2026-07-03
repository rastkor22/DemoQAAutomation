package com.demoqa.pages;


import com.demoqa.utils.DriverFactory;
import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtils wait;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WaitUtils(driver);
    }

    // Click action
    protected void click(By locator) {
        wait.click(locator);
    }

    // Type action
    protected void type(By locator, String text) {
        wait.type(locator, text);
    }

    // Get text
    protected String getText(By locator) {
        return wait.getText(locator);
    }

    // Check visibility
    protected boolean isDisplayed(By locator) {
        return wait.isDisplayed(locator);
    }

    // Open URL
    protected void openUrl(String url) {
        driver.get(url);
    }

    // Get title
    protected String getTitle() {
        return driver.getTitle();
    }
}
