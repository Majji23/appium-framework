package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ViewsPage;

public class ApiDemosSwipeInsideElementTest extends BaseTest {

    @Test
    public void swipeInsideViewsList() {

        HomePage homePage = new HomePage(driver, wait);
        ViewsPage viewsPage = new ViewsPage(driver, wait);

        // Open Views screen
        homePage.openViews();

        // Swipe inside Views list
        viewsPage.swipeDownInsideViewsList();

        System.out.println("Swipe inside Views list executed successfully");
    }
}
