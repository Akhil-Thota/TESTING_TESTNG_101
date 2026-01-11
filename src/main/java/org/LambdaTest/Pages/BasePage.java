package org.LambdaTest.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

public class BasePage {
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final String username = "akhil.thota1927";
    private static final String accessKey = "N1yBrsijyf9Mr2W5ZWc29XDD8PpLfRGAFwP6usewbWN3bgGDkf";
    private final String hub = "@hub.lambdatest.com/wd/hub";

    public WebDriver setDriver(String browser, String version, String platform) {
        switch (browser) {
            case "chrome":
                ChromeOptions chromeOptions = getChromeOptions(version, platform);
                try {
                    driver.set(new RemoteWebDriver(new URL("https://" + username + ":" + accessKey + hub), chromeOptions));
                } catch (MalformedURLException e) {
                    Assert.fail("Error : " + e);
                }
                break;
            case "edge":
                EdgeOptions edgeOptions = getEdgeOptions(version, platform);
                try {
                    driver.set(new RemoteWebDriver(new URL("https://" + username + ":" + accessKey + hub), edgeOptions));
                } catch (MalformedURLException e) {
                    Assert.fail("Error : " + e);
                }
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = getFirefoxOptions(version, platform);
                try {
                    driver.set(new RemoteWebDriver(new URL("https://" + username + ":" + accessKey + hub), firefoxOptions));
                } catch (MalformedURLException e) {
                    Assert.fail("Error : " + e);
                }
                break;
            case "explorer":
                InternetExplorerOptions internetExplorerOptions = getExplorerOptions(version, platform);
                try {
                    driver.set(new RemoteWebDriver(new URL("https://" + username + ":" + accessKey + hub), internetExplorerOptions));
                } catch (MalformedURLException e) {
                    Assert.fail("Error : " + e);
                }
                break;

        }
        return driver.get();
    }

    private static InternetExplorerOptions getExplorerOptions(String version, String platform) {
        InternetExplorerOptions internetExplorerOptions = new InternetExplorerOptions();
        internetExplorerOptions.setPlatformName(platform);
        internetExplorerOptions.setBrowserVersion(version);
        HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("project", "LambdaTestTestNGExplorer");
        ltOptions.put("w3c", true);
        ltOptions.put("resolution", "1024x768");
        internetExplorerOptions.setCapability("LT:Options", ltOptions);
        return internetExplorerOptions;
    }

    private static FirefoxOptions getFirefoxOptions(String version, String platform) {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.setPlatformName(platform);
        firefoxOptions.setBrowserVersion(version);
        HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("project", "LambdaTestTestNGFirefox");
        ltOptions.put("w3c", true);
        ltOptions.put("resolution", "1024x768");
        firefoxOptions.setCapability("LT:Options", ltOptions);
        return firefoxOptions;
    }

    private static EdgeOptions getEdgeOptions(String version, String platform) {
        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.setPlatformName(platform);
        edgeOptions.setBrowserVersion(version);
        HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("project", "LambdaTestTestNGEdge");
        ltOptions.put("w3c", true);
        ltOptions.put("resolution", "1024x768");
        edgeOptions.setCapability("LT:Options", ltOptions);
        return edgeOptions;
    }

    private static ChromeOptions getChromeOptions(String version, String platform) {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setPlatformName(platform);
        chromeOptions.setBrowserVersion(version);
        HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("project", "LambdaTestTestNGChrome");
        ltOptions.put("selenium_version", "4.0.0");
        ltOptions.put("w3c", true);
        ltOptions.put("resolution", "1024x768");
        chromeOptions.setCapability("LT:Options", ltOptions);
        return chromeOptions;
    }

    protected WebElement findElement(By locator) {
        return driver.get().findElement(locator);
    }

    protected void click(By locator) {
        findElement(locator).click();
    }

    protected String getText(By locator) {
        return findElement(locator).getText();
    }

    protected String getUrl() {
        return driver.get().getCurrentUrl();
    }

    protected String getPageTitle() {
        return driver.get().getTitle();
    }

    public void removeDriver() {
        driver.remove();
    }
}
