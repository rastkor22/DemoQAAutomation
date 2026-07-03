package com.demoqa.pages;


import com.demoqa.constants.Constants;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    // Locators
    private final By username = By.id("userName");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login");
    private final By errorMsg = By.id("name"); // DemoQA error container

    // Actions
    public void open() {
        openUrl(Constants.LOGIN_URL);
    }

    public void login(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginBtn);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMsg);
    }

    public String getErrorMessage() {
        return getText(errorMsg);
    }
}
