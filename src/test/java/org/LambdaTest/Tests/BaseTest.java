package org.LambdaTest.Tests;

import org.LambdaTest.Pages.BasePage;
import org.LambdaTest.Pages.HomePage;
import org.LambdaTest.Utilities.Constants;
import org.LambdaTest.Utilities.ScreenshotsUitility;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BaseTest {
    private WebDriver driver;
    protected BasePage basePage;
    protected HomePage homePage;

    @BeforeSuite
    public void cleanFiles() {
        ScreenshotsUitility.deleteFiles(Constants.SCREENSHOTS);
    }

    @Parameters(value = {"Browser", "Version", "Platform"})
    @BeforeClass
    public void setup(String browser, String version, String platform) {
        basePage = new BasePage();
        homePage = new HomePage();
        driver = basePage.setDriver(browser, version, platform);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Parameters(value = "URL")
    @BeforeMethod
    public void loadApplication(String URL) {
        driver.get(URL);
    }

    @AfterMethod
    public void takeScreenshotAtFailures(ITestResult testResult) {
        if (ITestResult.FAILURE == testResult.getStatus()) {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destination = new File("screenshots/" + testResult.getName() + ".png");
            try {
                FileHandler.copy(source, destination);
            } catch (IOException e) {
                Assert.fail("Error : " + e);
            }
        }
    }

    @AfterClass
    public void teardown() {
        driver.quit();
        basePage.removeDriver();
    }
}
