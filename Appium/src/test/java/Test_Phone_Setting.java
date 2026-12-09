import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Test_Phone_Setting
{
    public AndroidDriver driver;

    @BeforeTest
    public void PhonesetUp() throws MalformedURLException
    {
        String appiumServerUrl = "http://127.0.0.1:4723";

        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:automationName", "Uiautomator2");
        dc.setCapability("appium:appPackage", "com.android.settings");
        dc.setCapability("appium:appActivity", ".Settings");

        driver = new AndroidDriver(new URL(appiumServerUrl),dc);
    }

    @Test
    public void App()
    {
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Network & internet\")")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.android.settings:id/switchWidget")));
        String AireplaneMode = element.getAttribute("checked");

        if (AireplaneMode.equals("false"))
        {
            element.click();
        }

        else
        {
            System.out.println(" Aireplane Mode is Already turned on");
        }

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().text(\"Airplane mode is on\")"))).isDisplayed());








    }

    @AfterTest
    public void tearDown()
    {
        driver.quit();
    }

}


