package tests;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
public class ApiDemoClick {
	AndroidDriver driver;

    @BeforeTest
    public void setup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");

        // Launch already-installed ApiDemos app
        options.setAppPackage("io.appium.android.apis");
        options.setAppActivity(".ApiDemos");

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/"),
                options
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void performClickActionsOnApiDemos() {

        // Click Accessibility
        driver.findElement(AppiumBy.accessibilityId("Accessibility")).click();
        driver.navigate().back();

        // Click Animation
        driver.findElement(AppiumBy.accessibilityId("Animation")).click();
        driver.navigate().back();

        System.out.println("Click actions executed successfully on ApiDemos");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

