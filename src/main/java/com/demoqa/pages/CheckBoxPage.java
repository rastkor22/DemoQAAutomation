package com.demoqa.pages;

import com.demoqa.constants.Constants;
import org.openqa.selenium.By;

public class CheckBoxPage extends BasePage {

    // Locators
    private final By expandAllBtn =
            By.cssSelector(".rc-tree-switcher_close");
    private final By desktopCheck =
            By.cssSelector("span[aria-label='Select Desktop']");

    private final By resultText = By.id("result");

    public void open() {
        openUrl(Constants.CHECK_BOX_URL);
    }

    public void expandAll() {
        click(expandAllBtn);
    }

    public void selectDesktop() {
        click(desktopCheck);
    }

    public String getResultText() {
        return getText(resultText);
    }
}
