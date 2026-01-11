package org.LambdaTest.Tests;

import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test(timeOut = 20000, description = "HomePage Test")
    public void testHomePage() {
        homePage.waitForDOMElementsTobeLoaded();
        homePage.validatePageTitle();
    }
}
