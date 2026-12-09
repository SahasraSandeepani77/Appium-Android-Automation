import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class Take_Screenshorts
{
   public AndroidDriver driver;

   @BeforeTest
   public void setUp() throws MalformedURLException {
       String appiumServerUrl = "http://127.0.0.1:4723";

       DesiredCapabilities dc = new DesiredCapabilities();
       dc.setCapability("platformName", "Android");
       dc.setCapability("appium:automationName", "Uiautomator2");
       dc.setCapability("appium:app", System.getProperty("user.dir")+"/app/ApiDemos.apk");

       driver = new AndroidDriver(new URL(appiumServerUrl),dc);

   }


   @Test
   public void Ntest()
   {
       driver.findElement(AppiumBy.accessibilityId("Accessibility")).click();
   }

   @AfterTest
   public void tearDown()
   {
       driver.quit();
   }

}
