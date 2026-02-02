package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class KeyboardHandlingTest extends BaseTest {

    @Test
    public void validateKeyboardDoesNotBlockActions() {

        HomePage homePage = new HomePage(driver, wait);

        // Example scenario: keyboard opens due to some input
        // (API Demos has limited input, so this is a pattern demo)

        if (isKeyboardOpen()) {
            hideKeyboardIfVisible();
        }

        // App should still be usable
        Assert.assertTrue(
                homePage.isHomePageDisplayed(),
                "Home page not accessible after hiding keyboard");
    }
}
