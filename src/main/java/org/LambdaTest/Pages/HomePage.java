package org.LambdaTest.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.Objects;

public class HomePage extends BasePage {
    private final By checkBoxDemoElement = By.linkText("Checkbox Demo");
    private final By JavascriptAlertsElement = By.linkText("Javascript Alerts");

    public void waitForDOMElementsTobeLoaded() {
        Wait<WebDriver> wait = new WebDriverWait(driver.get(), Duration.ofSeconds(5));
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return Objects.equals(((JavascriptExecutor) driver).executeScript("return document.readyState"), "complete");
            }
        });
    }

    public void validatePageTitle() {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(getPageTitle(), "LambdaTest", "Actual and Expected results are not matching");
    }

    public CheckBoxDemoPage clickCheckBoxDemoElement() {
        click(checkBoxDemoElement);
        return new CheckBoxDemoPage();
    }

    public JavaScriptAlertsPage clickJavaScriptAlertsElement() {
        click(JavascriptAlertsElement);
        return new JavaScriptAlertsPage();
    }
}
