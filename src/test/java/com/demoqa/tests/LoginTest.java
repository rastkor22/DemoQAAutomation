package com.demoqa.tests;

import com.demoqa.BaseTest;
import com.demoqa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void invalidLoginShouldShowError() {

        LoginPage loginPage = new LoginPage();

        loginPage.open();
        loginPage.login("testuser", "wrongpass");

        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Error message should be displayed for invalid login"
        );
    }
}
