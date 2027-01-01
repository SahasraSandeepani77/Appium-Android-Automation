
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Take_Screenshorts
{
    public AndroidDriver driver;

    @BeforeTest
    public void setUp() throws MalformedURLException
    {
        String appiumServerUrl = "http://127.0.0.1:4723";

        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:automationName", "Uiautomator2");
        dc.setCapability("appium:app",
                System.getProperty("user.dir") + "/app/ApiDemos.apk");

        driver = new AndroidDriver(new URL(appiumServerUrl), dc);
    }

    @Test
    public void Ntest() throws IOException
    {
        // Navigate to Accessibility
        driver.findElement(
                AppiumBy.accessibilityId("Accessibility")).click();

        // Capture Screenshot
        File screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        // Create Screenshot Folder
        Files.createDirectories(
                Paths.get(System.getProperty("user.dir"), "screenshots"));

        // Save Screenshot
        Files.copy(
                screenshot.toPath(),
                Paths.get(System.getProperty("user.dir"),
                        "screenshots", "Accessibility.png"),
                StandardCopyOption.REPLACE_EXISTING
        );

        System.out.println("Screenshot captured successfully!");
    }

    @AfterTest
    public void tearDown()
    {
        if (driver != null)
        {
            driver.quit();
        }
    }
}
