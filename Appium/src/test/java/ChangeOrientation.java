import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class ChangeOrientation {
  public AndroidDriver driver;
  ScreenOrientation currentorientation;

  @BeforeTest
  public void PhonesetUp() throws MalformedURLException {
    String appiumServerUrl = "http://127.0.0.1:4723";

    DesiredCapabilities dc = new DesiredCapabilities();
    dc.setCapability("platformName", "Android");
    dc.setCapability("appium:automationName", "Uiautomator2");
    dc.setCapability("appium:appPackage", "com.android.settings");
    dc.setCapability("appium:appActivity", ".Settings");

    driver = new AndroidDriver(new URL(appiumServerUrl), dc);
  }

  @Test
  public void App() {
    currentorientation = driver.getOrientation();
    System.out.println(currentorientation);

    driver.rotate(ScreenOrientation.LANDSCAPE);
    currentorientation = driver.getOrientation();
    System.out.println(currentorientation);

  }

  // @AfterTest
  // public void tearDown()
  // {
  // driver.quit();
  // }

}