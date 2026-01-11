package org.LambdaTest.Tests;

import org.LambdaTest.Pages.JavaScriptAlertsPage;
import org.testng.annotations.Test;

public class JavascriptAlertsTest extends BaseTest {
    JavaScriptAlertsPage javaScriptAlertsPage;

    @Test(timeOut = 20000, description = "JavascriptAlerts test")
    public void testJavascriptAlerts() {
        javaScriptAlertsPage = homePage.clickJavaScriptAlertsElement();
        javaScriptAlertsPage.clickJavascriptClickMeBtn();
        javaScriptAlertsPage.validateAlertText();
    }
}
