package tests;

import org.openqa.selenium.ScreenOrientation;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ViewsPage;

public class OrientationChangeTest extends BaseTest {

    @Test
    public void validateOrientationChangeBehaviour() {

        HomePage homePage = new HomePage(driver, wait);
        ViewsPage viewsPage = new ViewsPage(driver, wait);

        // 1️ Validate initial orientation
        Assert.assertEquals(
                getCurrentOrientation(),
                ScreenOrientation.PORTRAIT,
                "App did not launch in portrait mode");

        // 2️ Navigate inside app
        homePage.openViews();
        Assert.assertTrue(
                viewsPage.isViewsPageDisplayed(),
                "Views page not displayed");

        // 3️ Rotate to landscape
        rotateToLandscapeIfNeeded();

        Assert.assertEquals(
                getCurrentOrientation(),
                ScreenOrientation.LANDSCAPE,
                "App did not rotate to landscape");

        // 4️ Validate app still usable
        Assert.assertTrue(
                viewsPage.isViewsPageDisplayed(),
                "Views page broken after landscape rotation");

        // 5️ Rotate back to portrait
        rotateToPortraitIfNeeded();

        Assert.assertEquals(
                getCurrentOrientation(),
                ScreenOrientation.PORTRAIT,
                "App did not rotate back to portrait");

        // 6️ Final usability check
        Assert.assertTrue(
                viewsPage.isViewsPageDisplayed(),
                "Views page broken after portrait rotation");
    }
}
