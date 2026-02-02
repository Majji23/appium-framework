package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.appium.java_client.appmanagement.ApplicationState;
import pages.HomePage;
import pages.ViewsPage;

public class AppLifeCycleTest extends BaseTest {

    @Test
    public void validateAppLifecycleBehaviour() {

        HomePage homePage = new HomePage(driver, wait);
        ViewsPage viewsPage = new ViewsPage(driver, wait);

        // 1️ Validate app launched successfully
        Assert.assertTrue(
                homePage.isHomePageDisplayed(),
                "App did not launch to Home screen");

        // 2️ Navigate inside the app
        homePage.openViews();
        Assert.assertTrue(
                viewsPage.isViewsPageDisplayed(),
                "Views page not displayed");

        // 3️ Send app to background
        sendAppToBackground(5);

        // 4️ Validate app resumed correctly
        Assert.assertEquals(
                getAppState(),
                ApplicationState.RUNNING_IN_FOREGROUND,
                "App is not running in foreground after resume");

        Assert.assertTrue(
                viewsPage.isViewsPageDisplayed(),
                "Views page not retained after app resume");

        // 5️ Terminate the app
        terminateApp();

        // 6️ Validate app is terminated
        Assert.assertEquals(
                getAppState(),
                ApplicationState.NOT_RUNNING,
                "App is still running after termination");

        // 7️ Relaunch the app
        relaunchApp();

        // 8️ Validate fresh launch
        Assert.assertTrue(
                homePage.isHomePageDisplayed(),
                "App did not relaunch to Home screen");
    }
}
