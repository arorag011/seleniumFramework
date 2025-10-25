/*
 * package uzio.phix.testScripts;
 * 
 * import java.net.MalformedURLException; import java.net.URL;
 * 
 * import org.openqa.selenium.support.PageFactory; import
 * org.testng.annotations.Test;
 * 
 * import io.appium.java_client.android.AndroidDriver; import
 * io.appium.java_client.android.nativekey.AndroidKey; import
 * io.appium.java_client.android.nativekey.KeyEvent; import
 * uzio.phix.pageObjects.MobileAppLoginPage; import
 * uzio.phix.pageObjects.MobileHomePage; import
 * uzio.phix.pageObjects.UzioMobileAppInitialPage; import
 * uzio.phix.utilities.MobileBaseClass;
 * 
 * public class MobileLoginTestCases extends MobileBaseClass {
 * 
 * @Test public void employeeLoginAuth0() throws MalformedURLException { dvr =
 * new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
 * dvr.pressKey(new KeyEvent(AndroidKey.HOME)); MobileHomePage homepage =
 * PageFactory.initElements(dvr, MobileHomePage.class); homepage.openUzioApp();
 * UzioMobileAppInitialPage intialPage = PageFactory.initElements(dvr,
 * UzioMobileAppInitialPage.class); intialPage.skipToLogin(); MobileAppLoginPage
 * loginpage = PageFactory.initElements(dvr, MobileAppLoginPage.class);
 * loginpage.Login();
 * 
 * }
 * 
 * }
 */