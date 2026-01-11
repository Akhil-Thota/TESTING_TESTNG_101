package org.LambdaTest.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckBoxDemoPage extends BasePage {
    private final By singleCheckBoxElement = By.xpath("(//input[@type='checkbox'])[2]");

    public CheckBoxDemoPage() {
        PageFactory.initElements(driver.get(), this);
    }

    public void selectSingleCheckBox() {
        click(singleCheckBoxElement);
        Assert.assertTrue(findElement(singleCheckBoxElement).isSelected(),
                "Actual and Expected results are not matching for checkbox isSelected");
        click(singleCheckBoxElement);
        Assert.assertFalse(findElement(singleCheckBoxElement).isSelected(),
                "Actual and Expected results are not matching for checkbox isSelected");
    }
}
