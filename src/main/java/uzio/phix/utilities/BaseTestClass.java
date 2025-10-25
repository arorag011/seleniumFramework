package uzio.phix.utilities;

import java.io.IOException;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.listeners.EnvReaderListener;
import uzio.phix.mailUtility.SendMail;
import uzio.phix.pageObjects.BrokerLoginPageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.EmployerLoginPageObjects;

/**
 * 
 * This class runs as an engine of the automation suite. All the pre and post test logic is written in this class.
 *  
 * @author Gaurav Arora
 */
public class BaseTestClass  extends ReportUtils {

	/**
	 * 
	 *Selenium WebDriver instance
	 * 
	 */
	public static WebDriver driver=null;
	/**
	 * 
	 * Current project path
	 * 
	 */
	public static String root = System.getProperty("user.dir");

	/**
	 * 
	 * Runs before the test automation suite. Runs to launch report.
	 * 
	 * @throws IOException
	 * 
	 */
	@BeforeSuite
	public void reports() {
		try{
			Reusables com=new Reusables();
			com.cleanDirecctory("AutomationResultReports");
			com.cleanDirecctory("downloadFolder");
			LaunchReport();
		}catch(IOException e) {
			System.out.println("Reports cannot be launched");
		}
	}

	/**
	 * 
	 * GetClass method run to create the current class as the "TEST" in the report.
	 * 
	 */
	@BeforeClass
	public void getclass() {
		Parenttest = ReportUtils.extent.createTest(this.getClass().getSimpleName());

	}

	/**
	 * @author Anil
	 * This methods runs before every test methods(Test case). 
	 * 
	 * @throws IOException
	 * 
	 */
	@BeforeMethod
	@Parameters("browser")
	public void Launch_Browser(ITestResult res, String browser) throws IOException{
		
		
    String jenkinsBrowserName=System.getenv("BrowserName");
    String executionMode=System.getenv("ExecutionMode");
    System.out.println("ExecutionMode ===> "+executionMode);
    System.out.println("Browser Name===> "+jenkinsBrowserName);
		
		if(jenkinsBrowserName==null)
		{
			jenkinsBrowserName=browser;
		}
		if(executionMode==null)
		{
		driver=createInstance(jenkinsBrowserName,"RealTime");
		}
		else if(executionMode.equalsIgnoreCase("RealTime"))
		{
		driver=createInstance(jenkinsBrowserName,"RealTime");
		}
		else
		{
			driver=createInstance(jenkinsBrowserName,executionMode);
			
		}
		DriverFactory.getInstance().setDriver(driver);
		driver=DriverFactory.getInstance().getDriver();
		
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


	/**
	 * This method will run after every test method and add data in the nodes of the report
	 * 
	 * @param result
	 * @throws IOException 
	 * 
	 */
	@AfterMethod
	public void getResult(ITestResult result) throws IOException
	{	
		if(result.getStatus() == ITestResult.FAILURE)
		{
			getScreenshot(result.getMethod().getMethodName());
			childTest.log(Status.FAIL, MarkupHelper.createLabel(result.getMethod().getDescription(), ExtentColor.RED));
			childTest.fail(result.getThrowable());
		}else if(result.getStatus() == ITestResult.SKIP)
		{
			childTest.log(Status.SKIP, MarkupHelper.createLabel(result.getMethod().getDescription(), ExtentColor.YELLOW));
			childTest.skip(result.getThrowable());
		}else if(result.getStatus() == ITestResult.SUCCESS) {
			childTest.info(MarkupHelper.createLabel(result.getMethod().getDescription(), ExtentColor.GREEN));
		}
		try {
			 DriverFactory.getInstance().removeDriver();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		ExcelUtils utils = new ExcelUtils();
		if(!utils.isTestCasePresent(root+"/src/main/resources/Assets/TestCases.xlsx", result.getMethod().getMethodName())) {
			utils.addTestCaseToSheet(root+"/src/main/resources/Assets/TestCases.xlsx", result.getMethod().getMethodName(), result.getMethod().getDescription());
		}
	}

	/**
	 * 
	 * This method runs after the complete suite gets run. 
	 * It is used to flush all the results in the final report.
	 * Once Report generated  email will  be send to all stack holders. 
	 * 
	 */
	@AfterSuite
	public void closure(){
		try {
			String jenkinsapiXmlFile=System.getenv("APISuiteName");
	           Map<String, String> allparameters=EnvReaderListener.parameters;
	           String apikey="";
	           if(allparameters.containsKey("report"))
	           {
	            apikey=allparameters.get("report");
	           }
				if(!(jenkinsapiXmlFile !=null || !apikey.equals("")))
				{
			ReportUtils.FlushReport();
			Thread.sleep(30000);
			Reusables com=new Reusables();
			com.copyFile("\\AutomationResultReports", "\\ReportBackup");
			SendMail.sendMailToAll();
			Runtime.getRuntime().exec("taskkill /f /im chromedriver.exe");
			Runtime.getRuntime().exec("taskkill /f /im geckodriver.exe");
				}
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
			String base64Screenshot =scrShot.getScreenshotAs(OutputType.BASE64);
			childTest.addScreenCaptureFromBase64String(base64Screenshot).getModel().getMedia().get(0);
			
		}catch(Exception i) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Can't take screenshots due to file input issues for "+fileName, ExtentColor.PINK));
		}
	}
	
	public void getScreenshotForOtherBrowser(String fileName,WebDriver driver)  {
		try {
			TakesScreenshot scrShot =((TakesScreenshot)driver);
			String base64Screenshot =scrShot.getScreenshotAs(OutputType.BASE64);
			childTest.addScreenCaptureFromBase64String(base64Screenshot).getModel().getMedia().get(0);
			
		}catch(Exception i) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Can't take screenshots due to file input issues for "+fileName, ExtentColor.PINK));
		}
	}

	/**
	 * Hovers mouse on the element located by locator(xpath/id etc.)
	 * 
	 * @param by
	 * 
	 */
	public void mouseHover(By by){
		Actions act = new Actions(driver);
		WebElement e = driver.findElement(by);
		act.moveToElement(e).perform();
	}

	/**
	 * Method to login broker, made common so that can be used in other test methods.
	 * 
	 * @param Environment
	 * @throws InterruptedException
	 */

	@Parameters("Environment")
	public void brokerLogin(String Environment) throws InterruptedException {
		BrokerLoginPageObjects brLogin = PageFactory.initElements(driver, BrokerLoginPageObjects.class);
		driver.navigate().refresh();
		Thread.sleep(5000);
		brLogin.openBrokerLoginPage(Environment);
		System.out.println("Broker URL Opened");
		brLogin.authBRlogin(Environment);
		System.out.println("Logged In Sucessfully");
		
	}
	
	/**
	 * Method to login CSR, made common so that can be used in other test methods.
	 * 
	 * @param Environment
	 */
	@Parameters("Environment")
	public void CSRLogin(String Environment) {
		CSRLoginPageObjects csrLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
		csrLogin.openLoginPage(Environment);
		csrLogin.CSRLogin(Environment);
	}
	
	/**
	 * Method to login CSR, made common so that can be used in other test methods.
	 * 
	 * @param Environment
	 */
	
	@Parameters("Environment")
	public void EmployerLogin(String Environment) throws InterruptedException {
		EmployerLoginPageObjects erLogin = PageFactory.initElements(driver, EmployerLoginPageObjects.class);
		erLogin.openEmployerLoginPage(Environment);
		String loginType=Reusables.DevPropReader("EmployerUserName", Environment);
		if(loginType.equalsIgnoreCase("true")) {
			erLogin.ExistingEmployerFormBasedLogin(Environment);
			Thread.sleep(7000);
		}
		
		else {
			erLogin.AuthEmployer_login(Environment);
			Thread.sleep(12000);
		}
		
	}
	/**
	 * Purpose: This method is used to create Instance of particular Browser
	 * @author Anil
	 * @param browser
	 * @return Webdriver
	 */
	public  WebDriver createInstance(String browser,String executionMode)
	{
	
   		try {

			if(browser.trim().equalsIgnoreCase("chrome")) {
				Map<String, Object> prefs=new LinkedHashMap<String, Object>();  
				prefs.put("profile.default_content_settings.popups", 0);
				prefs.put("download.prompt_for_download", "false");
			    prefs.put("download.default_directory",System.getProperty("user.dir")+"\\downloadFolder");         
			    ChromeOptions options = new ChromeOptions();
			    
			    if(executionMode.equalsIgnoreCase("headless"))
			    {
			    options.addArguments("headless");
			    }
			    options.setExperimentalOption("prefs", prefs);
			    options.addArguments("--remote-allow-origins=*");
				driver = new ChromeDriver(options);
				
			}else if(browser.trim().equalsIgnoreCase("firefox")){
				
				FirefoxProfile fxProfile = new FirefoxProfile();
				fxProfile.setPreference("browser.download.folderList",2);
				fxProfile.setPreference("browser.download.manager.showWhenStarting",false);
				fxProfile.setPreference("browser.download.dir",System.getProperty("user.dir")+"\\downloadFolder");
				fxProfile.setPreference("browser.helperApps.neverAsk.saveToDisk","text/csv,application/java-archive,application/zip, application/x-msexcel,application/excel,image/png,image/jpeg,text/html,text/plain");
				FirefoxOptions option = new FirefoxOptions();
				option.setProfile(fxProfile);    
				driver = new FirefoxDriver(option); 

			}
			
			else if(browser.trim().equalsIgnoreCase("edge")){
				
				Map<String, Object> prefs=new LinkedHashMap<String, Object>(); 
			    prefs.put("download.default_directory",System.getProperty("user.dir")+"\\downloadFolder"); 
			    prefs.put("profile.default_content_settings.popups", 0);
				prefs.put("download.prompt_for_download", "false");
			    EdgeOptions options = new EdgeOptions();  
			    options.setExperimentalOption("prefs", prefs);
				driver = new EdgeDriver(options); 

			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().deleteAllCookies();
		} catch (Exception e) {
			e.printStackTrace();
		}
	return driver;

}
}

