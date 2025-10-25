package uzio.phix.utilities;
import java.io.File;
import java.io.IOException;
import java.net.URL;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import uzio.phix.mailUtility.SendMail;

public class MobileBaseClass extends ReportUtils {

	public static WebDriver driver;
	public static AndroidDriver dvr;
	public static DesiredCapabilities capabilities = new DesiredCapabilities();
	public static String root = System.getProperty("user.dir");
	
	public static String sysdate = getSysDate();
	
	@BeforeSuite
	public void reports() {
		try{
			Reusables com=new Reusables();
			com.cleanDirecctory("AutomationResultReports");
			LaunchReport();
		}catch(IOException e) {
			System.out.println("Reports cannot be launched");
		}
	}
	
	
	@BeforeClass
	public void getclass() {
		Parenttest = ReportUtils.extent.createTest(this.getClass().getSimpleName());

	}
	
	/**
	 * 
	 * This methods runs before every test methods(Test case). 
	 * To generate nodes for every test method in the report.
	 * 
	 */

	public void createNode(String Name) {
		childTest = ReportUtils.Parenttest.createNode(Name);

	}
	
	/* * 
	 * This method runs after the complete suite gets run. 
	 * It is used to flush all the results in the final report.
	 * Once Report generated  email will  be send to all stack holders. 
	 * 
	 */
	@AfterSuite
	public void closure(){
		try {
			ReportUtils.FlushReport();
			Thread.sleep(30000);
			Reusables com=new Reusables();
			com.copyFile("\\AutomationResultReports", "\\ReportBackup");
			SendMail.sendMailToAll();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * Method created to take screenshots.
	 * It takes filename as the parameter.
	 * 
	 * @param fileName
	 * @throws IOException 
	 * 
	 */
	public void getScreenshot(String fileName)  {
		try {
			TakesScreenshot scrShot =((TakesScreenshot)driver);
			File SrcFile=scrShot.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(SrcFile, new File(root+"/Screenshots/"+fileName+".png"));
			childTest.addScreenCaptureFromPath(root+"/Screenshots/"+fileName+".png");
		}catch(IOException i) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Can't take screenshots due to file input issues", ExtentColor.PINK));
		}
	}


	@BeforeMethod
	public void playStorestartApplication(){
		try {
            String apkfile=System.getenv("APK File Selection");
            if(apkfile!=null)
            {
            	installAppstartApplication();
            }
            else
            {
			capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");

			capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "Emulator7");

			capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			 String androidVersion=System.getenv("Android Version");
			 if(androidVersion==null)
			 {
				 
				 capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
 
			 }
			 else
			 {
			 if(androidVersion.equals("Android 12"))
			 {
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
			 }
			 else if(androidVersion.equals("Android 11"))
			 {
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5556");
			 }
			 else if(androidVersion.equals("Android 10"))
			 {
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5558");
			 }
			 }
			capabilities.setCapability("appPackage", "com.android.vending");
			capabilities.setCapability("appActivity", "com.google.android.finsky.activities.MainActivity");
			Thread.sleep(3000);
			driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
			Thread.sleep(17000);

            }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void installAppstartApplication(){
		try {
			String path=System.getProperty("user.dir")+"\\androidapk\\Production.apk";

			capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");

			capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "Emulator7");

			capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			
			 String androidVersion=System.getenv("Android Version");
			 if(androidVersion==null)
			 {
				 
				 capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
 
			 }
			 else
			 {
			 if(androidVersion.equals("Android 12"))
			 {
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5554");
			 }
			 else if(androidVersion.equals("Android 11"))
			 {
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5556");
			 }
			 else if(androidVersion.equals("Android 10"))
			 {
			capabilities.setCapability(MobileCapabilityType.UDID, "emulator-5558");
			 }
			 }

			capabilities.setCapability(MobileCapabilityType.APP, path);
			Thread.sleep(3000);
			driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
			Thread.sleep(17000);


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
