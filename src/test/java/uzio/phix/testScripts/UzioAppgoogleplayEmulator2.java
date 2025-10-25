package uzio.phix.testScripts;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class UzioAppgoogleplayEmulator2 {

	public static WebDriver driver;

	@Test
	public void test1(){
		try {

			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");

			capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "Emulator7");

			capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
			//capabilities.setCapability(MobileCapabilityType.APP, path);
			//capabilities.setCapability("ignoreHiddenApiPolicyError", false);
			 capabilities.setCapability("appPackage", "com.android.vending");
		        capabilities.setCapability("appActivity", "com.google.android.finsky.activities.MainActivity");
	           Thread.sleep(3000);
			driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
			Thread.sleep(33000);
			System.out.println("Test Started!");
		
			
		   WebElement glassicon= driver.findElement(By.cssSelector("android.widget.EditText[*]"));
			glassicon.click();
			Thread.sleep(13000);
			Actions action=new Actions(driver);
			WebElement searchbutton= driver.findElement(By.xpath("//android.widget.EditText[@text='Search for apps & games']"));
			
			action.click(searchbutton).sendKeys("uzio").sendKeys(Keys.ENTER).build().perform();
			//searchbutton.click();
			
			//searchbutton.sendKeys("uzio");
			Thread.sleep(17000);
			WebElement install= driver.findElement(By.xpath("//android.widget.Button[@text='Install']"));
			install.click();
			Thread.sleep(33000);
			/*
			WebElement skipbutton= driver.findElement(By.xpath("//android.widget.TextView[@text='Skip']"));
			skipbutton.click();
			Thread.sleep(13000);

			WebElement username= driver.findElement(By.xpath("//android.widget.EditText[@text='Username (Email Address)']"));
			username.sendKeys("alexandar@test.com");
*/

			//driver.quit();
			
			capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");

			capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "Emulator7");

			capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
			//capabilities.setCapability(MobileCapabilityType.APP, path);
			//capabilities.setCapability("ignoreHiddenApiPolicyError", false);
			 capabilities.setCapability("appPackage", "com.android.vending");
		        capabilities.setCapability("appActivity", "com.google.android.finsky.activities.MainActivity");
	           Thread.sleep(3000);
			driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
			Thread.sleep(8000);
			
			
			
			//WebElement glassiconuninstall= driver.findElement(By.xpath("//android.support.v7.widget.RecyclerView[@package='com.android.vending']"));
			//glassiconuninstall.click();
			//Thread.sleep(3000);
			WebElement searchbuttonuninstall= driver.findElement(By.xpath("//android.widget.EditText[@text='Search for apps & games']"));
			Actions action1=new Actions(driver);
			action1.click(searchbuttonuninstall).sendKeys("uzio").sendKeys(Keys.ENTER).build().perform();
			Thread.sleep(3000);
			WebElement uzioicon= driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc='Uzio, Uzio Inc., ']/android.widget.FrameLayout[1]/android.widget.ImageView"));
			uzioicon.click();
			Thread.sleep(7000);
			WebElement uninstallbutton= driver.findElement(By.xpath("//android.widget.Button[@text='Uninstall']"));
			uninstallbutton.click();
			
			Thread.sleep(10000);
			WebElement uninstallbutton2= driver.findElement(By.xpath("//android.widget.Button[@text='Uninstall']"));

			uninstallbutton2.click();
			Thread.sleep(13000);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
}
