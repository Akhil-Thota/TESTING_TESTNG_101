package org.LambdaTest.Tests;

import org.LambdaTest.Pages.CheckBoxDemoPage;
import org.testng.annotations.Test;

public class CheckBoxDemoTest extends BaseTest {
    CheckBoxDemoPage checkBoxDemoPage;

    @Test(timeOut = 20000, description = "CheckBoxDemo test")
    public void testCheckBoxDemo() {
        checkBoxDemoPage = homePage.clickCheckBoxDemoElement();
        checkBoxDemoPage.selectSingleCheckBox();
    }
}
