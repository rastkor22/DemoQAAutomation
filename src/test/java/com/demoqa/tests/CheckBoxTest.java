package com.demoqa.tests;


import com.demoqa.BaseTest;
import com.demoqa.pages.CheckBoxPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {

    @Test
    public void selectDesktopCheckBox() {

        CheckBoxPage checkBoxPage = new CheckBoxPage();

        checkBoxPage.open();

        checkBoxPage.expandAll();
        checkBoxPage.selectDesktop();

        Assert.assertTrue(
                checkBoxPage.getResultText().contains("desktop"),
                "Result should contain 'desktop'"
        );
    }
}
