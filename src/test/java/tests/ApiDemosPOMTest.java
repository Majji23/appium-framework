package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ViewsPage;

public class ApiDemosPOMTest extends BaseTest {

    @Test
    public void longPressUsingPOM() {

        HomePage homePage = new HomePage(driver, wait);
        ViewsPage viewsPage = new ViewsPage(driver, wait);

        homePage.openViews();
        viewsPage.openExpandableLists();
        viewsPage.openCustomAdapter();
        viewsPage.longPressPeopleNames();

        System.out.println("Long press executed successfully using POM");
    }
}
