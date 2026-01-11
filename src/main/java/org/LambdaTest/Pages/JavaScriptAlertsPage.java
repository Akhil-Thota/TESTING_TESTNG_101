package org.LambdaTest.Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class JavaScriptAlertsPage extends BasePage {
    private final By javascriptAlertsClickMeBtn = By.xpath("//p[text()='JavaScript Alerts']/button");
    private final String expectedAlertText = "I am an alert box!";

    public JavaScriptAlertsPage() {
        PageFactory.initElements(driver.get(), this);
    }

    public void clickJavascriptClickMeBtn() {
        click(javascriptAlertsClickMeBtn);
    }

    public void validateAlertText() {
        Alert alert = driver.get().switchTo().alert();
        String actualAlertTxt = alert.getText();
        Assert.assertEquals(actualAlertTxt, expectedAlertText,
                "Actual and Expected results are not matching");
        alert.accept();
    }
}
