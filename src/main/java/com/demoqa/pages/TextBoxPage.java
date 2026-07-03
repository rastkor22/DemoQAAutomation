package com.demoqa.pages;

import com.demoqa.constants.Constants;
import org.openqa.selenium.By;

public class TextBoxPage extends BasePage {

    // Locators
    private final By fullName = By.id("userName");
    private final By email = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submitBtn = By.id("submit");

    private final By outputName = By.id("name");
    private final By outputEmail = By.id("email");

    // Actions
    public void open() {
        openUrl(Constants.TEXT_BOX_URL);
    }

    public void fillForm(String name, String mail, String current, String permanent) {
        type(fullName, name);
        type(email, mail);
        type(currentAddress, current);
        type(permanentAddress, permanent);
        click(submitBtn);
    }

    // Assertions helpers
    public String getOutputName() {
        return getText(outputName);
    }

    public String getOutputEmail() {
        return getText(outputEmail);
    }
}