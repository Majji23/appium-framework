package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class HomePage {

    AndroidDriver driver;
    WebDriverWait wait;

    // Locator
private By Accesibility =AppiumBy.accessibilityId("Accessibility");
	
	private By Animation = AppiumBy.accessibilityId("Animation");
	
	private By App = AppiumBy.accessibilityId("App");
	
	private By Content = AppiumBy.accessibilityId("Content");
	
	private By Graphics = AppiumBy.accessibilityId("Graphics");
	
	private By Media = AppiumBy.accessibilityId("Media");
	
	private By NFC = AppiumBy.accessibilityId("NFC");
	
	private By OS = AppiumBy.accessibilityId("OS");
	
	private By Preference = AppiumBy.accessibilityId("Preference");
	
	private By Text = AppiumBy.accessibilityId("Text");
    private By viewsMenu = AppiumBy.accessibilityId("Views");

    public HomePage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Action
    public void openAccesibility() {
		wait.until(ExpectedConditions.elementToBeClickable(Accesibility)).click();
	}
	public void openAnimation() {
		wait.until(ExpectedConditions.elementToBeClickable(Animation)).click();
	}
	public void openApp() {
		wait.until(ExpectedConditions.elementToBeClickable(App)).click();
	}
	public void openContent() {
		wait.until(ExpectedConditions.elementToBeClickable(Content)).click();
	}
	public void openOS() {
		wait.until(ExpectedConditions.elementToBeClickable(OS)).click();
	}
	public void openGraphics() {
		wait.until(ExpectedConditions.elementToBeClickable(Graphics)).click();
	}
	public void openMedia() {
		wait.until(ExpectedConditions.elementToBeClickable(Media)).click();
	}
	public void openNFC() {
		wait.until(ExpectedConditions.elementToBeClickable(NFC)).click();
	}
	public void openPreference() {
		wait.until(ExpectedConditions.elementToBeClickable(Preference)).click();
	}
	public void openText() {
		wait.until(ExpectedConditions.elementToBeClickable(Text)).click();
	}
    public void openViews() {
        wait.until(ExpectedConditions.elementToBeClickable(viewsMenu)).click();
    }

    // ✅ VALIDATION METHOD (for App Lifecycle checks)
    public boolean isHomePageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(viewsMenu));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
