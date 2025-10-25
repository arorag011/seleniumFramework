package uzio.phix.testScripts;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class UzioAppEmulator {

	public static WebDriver driver;

	@Test
	public void test1(){
		try {

			String path=System.getProperty("user.dir")+"\\androidapk\\3.0_UAT_False_2Feb22.apk";
			DesiredCapabilities capabilities = new DesiredCapabilities();
			capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");

			capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "sdk_gphone64_x86_64");

			capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
			capabilities.setCapability(MobileCapabilityType.APP, path);
			//capabilities.setCapability("ignoreHiddenApiPolicyError", false);
			//capabilities.setCapability("appPackage", "com.uzioapp");

			//capabilities.setCapability("appActivity", "com.uzioapp.MainActivity");
			Thread.sleep(13000);
			driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
			Thread.sleep(33000);
			System.out.println("Test Started!");
		
			WebElement skipbutton= driver.findElement(By.xpath("//android.widget.TextView[@text='Skip']"));
			skipbutton.click();
			Thread.sleep(13000);

			WebElement username= driver.findElement(By.xpath("//android.widget.EditText[@text='Username (Email Address)']"));
			username.sendKeys("alexandar@test.com");

			WebElement password= driver.findElement(By.xpath("//android.widget.EditText[@text='Password']"));
			password.sendKeys("Testing@123");
			Thread.sleep(13000);
			WebElement loginbutton= driver.findElement(By.xpath("//android.widget.TextView[@text='LOGIN']"));
			loginbutton.click();
			Thread.sleep(17000);
			int size=driver.findElements(By.xpath("//android.widget.Button[@text='While using the app']")).size();
			if(size>0)
			{
				WebElement usingapp= driver.findElement(By.xpath("//android.widget.Button[@text='While using the app']"));
				usingapp.click();
			}
			Thread.sleep(7000);

			WebElement clockin= driver.findElement(By.xpath("//android.widget.TextView[@text='Clock In']"));
			clockin.click();


			WebElement testing= driver.findElement(By.xpath("//android.widget.TextView[@text='003 - Testing']"));
			testing.click();

			WebElement close= driver.findElement(By.xpath("//android.widget.TextView[@text='Close']"));
			close.click();
			Thread.sleep(7000);
			WebElement addnotes= driver.findElement(By.xpath("//android.widget.TextView[@text='Add Note']"));
			addnotes.click();
			Thread.sleep(7000);
			WebElement notestxtbox= driver.findElement(By.className("android.widget.EditText"));
			notestxtbox.sendKeys("Notes");
			Thread.sleep(7000);
			WebElement save= driver.findElement(By.xpath("//android.widget.TextView[@text='Save']"));
			save.click();
			Thread.sleep(7000);

			WebElement clockout= driver.findElement(By.xpath("//android.widget.TextView[@text='Clock Out']"));
			clockout.click();
			Thread.sleep(7000);

			WebElement closebutton= driver.findElement(By.xpath("//android.widget.TextView[@text='Close']"));
			closebutton.click();
			Thread.sleep(7000);

			String text=driver.findElement(By.xpath("//android.widget.TextView[@index='1']")).getText();

			System.out.println(text);






			driver.quit();

		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
}
