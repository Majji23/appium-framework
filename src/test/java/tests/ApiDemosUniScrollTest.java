package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ViewsPage;

public class ApiDemosUniScrollTest extends BaseTest {

    @Test
    public void scrollToWebView() {

        HomePage homePage = new HomePage(driver, wait);
        ViewsPage viewsPage = new ViewsPage(driver, wait);

        // Click Views
        homePage.openViews();

        // Scroll to WebView
        viewsPage.scrollToWebView();

        // Click WebView
        viewsPage.openWebView();

        System.out.println("Scrolled to and clicked WebView successfully");
    }
}
