package pages;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ViewsPage {

    AndroidDriver driver;
    WebDriverWait wait;

    // Locators
    private By expandableLists =
            AppiumBy.accessibilityId("Expandable Lists");

    private By customAdapter =
            AppiumBy.accessibilityId("1. Custom Adapter");

    private By peopleNames =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"People Names\")");

    public ViewsPage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // ---------- Actions ----------

    public void openExpandableLists() {
        wait.until(ExpectedConditions.elementToBeClickable(expandableLists))
                .click();
    }

    public void openCustomAdapter() {
        wait.until(ExpectedConditions.elementToBeClickable(customAdapter))
                .click();
    }

    public void longPressPeopleNames() {

        WebElement people =
                wait.until(ExpectedConditions.presenceOfElementLocated(peopleNames));

        Map<String, Object> params = new HashMap<String, Object>();
        params.put("elementId", ((RemoteWebElement) people).getId());
        params.put("duration", 2000);

        driver.executeScript("mobile: longClickGesture", params);
    }

    // ---------- VALIDATION (For App Lifecycle) ----------

    public boolean isViewsPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(expandableLists));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    //Toast message handling
    public boolean isToastMessageDisplayed(String expectedToastText) {
        try {
            String toastXpath =
                    "//android.widget.Toast[@text='" + expectedToastText + "']";

            wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath(toastXpath)));

            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public void scrollToWebView() {
        driver.findElement(
            AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().text(\"WebView\"))"
            )
        );
    }

    public void openWebView() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("WebView")))
            .click();
    }
    public void swipeDownInsideViewsList() {

        WebElement listView = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.className("android.widget.ListView")));

        Map<String, Object> params = new HashMap<String, Object>();
        params.put("elementId", ((RemoteWebElement) listView).getId());
        params.put("direction", "down");
        params.put("percent", 0.7);

        driver.executeScript("mobile: swipeGesture", params);
    }



}
