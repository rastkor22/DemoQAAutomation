package com.demoqa.tests;

import com.demoqa.BaseTest;
import com.demoqa.pages.TextBoxPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test
    public void submitTextBoxForm() {

        TextBoxPage textBoxPage = new TextBoxPage();

        textBoxPage.open();

        textBoxPage.fillForm(
                "Rastko Ristovic",
                "rastko@test.com",
                "Nis",
                "Serbia"
        );

        Assert.assertTrue(
                textBoxPage.getOutputName().contains("Rastko"),
                "Name should be displayed in output"
        );

        Assert.assertTrue(
                textBoxPage.getOutputEmail().contains("test.com"),
                "Email should be displayed in output"
        );
    }
}
