import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Test_Phone_Sms
{
   private AndroidDriver driver;
   private static final String appiumServerUrl = "http://127.0.0.1:4723";
   private static final String Mobile_Number = "555-123-4567";
   private static final String Message = "This is a test message from QA_Script";

   @BeforeTest
   public void Smssetup() throws MalformedURLException
   {


       DesiredCapabilities dc = new DesiredCapabilities();
       dc.setCapability("platformName", "Android");
       dc.setCapability("appium:automationName", "Uiautomator2");
       //dc.setCapability("appium:appPackage", "com.google.android.apps.messaging");
       //dc.setCapability("appium:appActivity", ".ui.ConversationListActivity");
       dc.setCapability("appium:udid", "emulator-5554");

       driver = new AndroidDriver(new URL(appiumServerUrl),dc);
   }

   @Test
   public void App()
   {
       driver.sendSMS(Mobile_Number,Message);

   }

   @AfterTest
   public void tearDown()
   {
       driver.quit();
   }

}
