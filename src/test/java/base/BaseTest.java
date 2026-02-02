package base;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.appmanagement.ApplicationState;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class BaseTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    // ✅ Single source of truth
    protected static final String APP_PACKAGE = "io.appium.android.apis";

    @BeforeMethod
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");
        options.setAppPackage(APP_PACKAGE);
        options.setAppActivity(".ApiDemos");
        options.setAutoGrantPermissions(true);

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/"),
                options
        );

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /* ================= APP LIFECYCLE UTILITIES ================= */

    protected void sendAppToBackground(int seconds) {
        driver.runAppInBackground(Duration.ofSeconds(seconds));
    }

    protected void terminateApp() {
        driver.terminateApp(APP_PACKAGE);
    }

    protected void relaunchApp() {
        driver.activateApp(APP_PACKAGE);
    }

    protected ApplicationState getAppState() {
        return driver.queryAppState(APP_PACKAGE);
    }

    protected void relaunchIfNotRunning() {
        if (getAppState() == ApplicationState.NOT_RUNNING) {
            relaunchApp();
        }
    }

    /* ================= PERMISSION HANDLING ================= */

    protected void allowPermissionIfPresent() {
        By allowButton =
                AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(allowButton)).click();
        } catch (Exception ignored) {
        }
    }

    protected void allowPermissionWhileUsingAppIfPresent() {
        By whileUsingApp =
                AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(whileUsingApp)).click();
        } catch (Exception ignored) {
        }
    }

    /* ================= KEYBOARD HANDLING ================= */

    protected void hideKeyboardIfVisible() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
        }
    }

    protected boolean isKeyboardOpen() {
        try {
            return driver.isKeyboardShown();
        } catch (Exception e) {
            return false;
        }
    }

    protected void pressEnterKey() {
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }

    protected void pressBackKey() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    /* ================= ORIENTATION HANDLING ================= */

    protected ScreenOrientation getCurrentOrientation() {
        return driver.getOrientation();
    }

    protected void rotateToLandscapeIfNeeded() {
        try {
            if (driver.getOrientation() != ScreenOrientation.LANDSCAPE) {
                driver.rotate(ScreenOrientation.LANDSCAPE);
            }
        } catch (Exception ignored) {
        }
    }

    protected void rotateToPortraitIfNeeded() {
        try {
            if (driver.getOrientation() != ScreenOrientation.PORTRAIT) {
                driver.rotate(ScreenOrientation.PORTRAIT);
            }
        } catch (Exception ignored) {
        }
    }

    /* ======================================================= */

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
