package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class KioskTTFunctionalityPage extends BaseTestClass {


	public String activationCode="";
	@FindBy(xpath = "//a[contains(.,'Time Tracking')]")
	public WebElement timetrackingLink;

	@FindBy(xpath = "//a[contains(text(),'Employees Timesheet')]")
	public WebElement employeesTimesheetLink;

	@FindBy(xpath = "//a[@ng-click='backToAttendanceDetail()']")
	public WebElement backtoattendenceLink;

	@FindBy(xpath = "//a[contains(text(),'Time Tracking Settings')]")
	public WebElement timetrackinsettingsLink;

	@FindBy(xpath = "//span[contains(text(),'Time Tracking')]")
	public WebElement timetrackingsidemenuLink;

	@FindBy(xpath = "//span[contains(text(),'Time Clocks')]")
	public WebElement timeclocksLink;

	@FindBy(xpath = "//button[@ng-click='toggleSetupComplete()']")
	public WebElement edittimeclocksettingLink;

	@FindBy(xpath = "//div[contains(text(),'Step 2: On the device')]/a")
	public WebElement kioskurlLink;

	@FindBy(name="kioskName_0")
	public WebElement kioskNametextbox;

	@FindBy(name="activationCode_0")
	public WebElement activationcodetextbox;
	
	@FindBy(xpath = "//label[@for='eeAccessEdit'][@class='customCheckBox grayText']")
	public List<WebElement> timeentrieseeaccesscb;

	@FindBy(xpath = "//button[contains(text(),'Update')]")
	public WebElement updatebutton;

	@FindBy(xpath = "//div[h1[contains(text(),'Link this device to your Time Kiosk')]]/p[2]")
	public WebElement activationCodetext;

	@FindBy(xpath = "//button[@ng-click='addKioskRow()']")
	public WebElement addkioskbutton;

	@FindBy(xpath = "//button[@class='ovIcon-delete ng-scope']")
	public WebElement crossiconbutton;

	@FindBy(xpath = "//button[@ng-click='deleteKiosk()']")
	public WebElement deletekioskYesbutton;


	@FindBy(xpath = "//a/span[contains(text(),'Time Tracking')]")
	public WebElement timetrackingEEPortalLink;

	@FindBy(xpath = "//p[contains(.,'Job3')]")
	public List<WebElement> job3clockinswitchLink;

	@FindBy(xpath = "//p[contains(.,'Job5')]")
	public List<WebElement> job5clockinswitchLink;

	@FindBy(xpath = "//select[@name='selectedJob']/following-sibling::span/span[1]/span/span[2]")
	public WebElement selectjobarrowLink;

	@FindBy(xpath = "//span[contains(text(),'004 - Job3')]")
	public List<WebElement> job3EEclockinLink;
	
	@FindBy(xpath = "//span[contains(text(),'004 - Job3')]")
	public WebElement job3EEclockinarrowLink;

	@FindBy(xpath = "//button[contains(text(),'Clock In')]")
	public WebElement clockinEELink;

	@FindBy(xpath = "//a[contains(text(),'Clock Out')]")
	public WebElement clockoutfromERportalLink;

	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;	


	ApplicationCommonFunction function=new ApplicationCommonFunction();
	WebDriver edgedriver=null;

	public void reachTTSettingPage()
	{
		try {
			ApplicationCommonFunction.waitForElement(10);
			function.scrollIntoElement(timetrackingLink, "Time Tracking Link");
			function.moveToElement(timetrackingLink, "Time Tracking Link");
			function.clickUsingJavascript(timetrackingLink, "Time Tracking Link");
			function.clickUsingJavascript(timetrackinsettingsLink, "Time Tracking Settings Link");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingwait(timeclocksLink, "Time Clocks Link");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void reachEETimeSheetPage()
	{
		try {
			ApplicationCommonFunction.waitForElement(10);
			function.scrollIntoElement(timetrackingLink, "Time Tracking Link");
			function.moveToElement(timetrackingLink, "Time Tracking Link");
			function.clickUsingJavascript(timetrackingLink, "Time Tracking Link");
			function.clickUsingJavascript(employeesTimesheetLink, "EE TimeSheet Link");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void backtoEETimeSheetPage()
	{

		function.clickUsingJavascript(backtoattendenceLink, "Time tracking Back Link");

	}


	public void clickonEETimeSheetLink(String eeName)
	{

		WebElement element=driver.findElement(By.xpath("//a[contains(text(),'"+eeName+"')]"));
		function.clickUsingJavascript(element, eeName);

	}

	public void editTimeClockSettings()
	{
		try {
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(edittimeclocksettingLink, "Edit Time Clock Setting Link");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public String getKioskURL()
	{
		String url = null;
		try {
			ApplicationCommonFunction.waitForElement(5);
			url = kioskurlLink.getText();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return url;

	}


	public void openBrowserforKiosk(String url)
	{

		try {
			edgedriver=new EdgeDriver();
			edgedriver.manage().window().maximize();
			edgedriver.get(url);
			ApplicationCommonFunction.waitForElement(15);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void addKioskNameAndActivationCode()
	{
		try {
			function.clickUsingJavascript(addkioskbutton, "add Kiosk Button");
			function.enterDataUsingwait(kioskNametextbox, "Window", "Window");
			function.enterDataUsingwait(activationcodetextbox, activationCode, activationCode);
			if(timeentrieseeaccesscb.size()>0)
			{
				function.clickUsingwait(timeentrieseeaccesscb.get(0), "Allow employees to add, edit, and delete their time entries checkbox");
			}
			function.clickUsingwait(updatebutton, "Update Button");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public String getActivationCode()
	{
		activationCode=edgedriver.findElement(By.xpath("//div[h1[contains(text(),'Link this device to your Time Kiosk')]]/p[2]")).getText();
		return activationCode;

	}


	public void closeEdgeBrowser()
	{
		edgedriver.quit();

	}



	public void deleteKiosk()
	{
		try {
			function.clickUsingJavascript(edittimeclocksettingLink, "Edit Time Clock setting Link");
			function.clickUsingJavascript(crossiconbutton, "Delete Kiosk");
			function.clickUsingJavascript(deletekioskYesbutton, "Delete Kiosk Kiosk");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void searchKioskPin(String enviornment)
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",enviornment.toLowerCase());

			ProductionTimeOffPage pagemailtrap=PageFactory.initElements(driver, ProductionTimeOffPage.class);

			String url="";

			if(enviornment.toLowerCase().equals("teamadmin"))
			{

				url="https://mailtrap.io/inboxes/2177958/messages";
			}
			else if(enviornment.toLowerCase().equals("phix1301"))
			{
				url="https://mailtrap.io/inboxes/156208/messages";
			}
			else if(enviornment.toLowerCase().equals("qa05"))
			{
				url="https://mailtrap.io/inboxes/156250/messages";	
			}
			else if(enviornment.toLowerCase().equals("uat"))
			{
				url="https://mailtrap.io/inboxes/1092341/messages";	
			}
			driver.get(url);
			ApplicationCommonFunction.waitForElement(7);
			int size=driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size();
			if(size>0)
			{
				function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");

			}
			ApplicationCommonFunction.waitForElement(7);
			function.enterDataUsingwait(pagemailtrap.useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(pagemailtrap.nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.enterDataUsingwait(pagemailtrap.passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(pagemailtrap.logininbutton, "login button");
			ApplicationCommonFunction.waitForElement(7);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
				function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");
			}
			function.enterDataUsingwait(pagemailtrap.quickfiltersearchbutton, map.get("EE1").get(0), "searched email for Kiosk Pin");
			ApplicationCommonFunction.waitForElement(20);

			WebElement emailLink=driver.findElement(By.xpath("(//span[contains(.,'"+map.get("EE1").get(0)+"')])[1]"));
			function.clickUsingJavascript(emailLink, "Kiosk Pin Email");
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			WebElement pinElement=driver.findElement(By.xpath("//p[contains(.,'You can use the below 6-digit PIN to log')]"));
			String text=pinElement.getText();
			String pin[]=text.split("in and out.");
			String updatedpin[]=pin[1].split("You can");
			String adampin=updatedpin[0].trim();
			System.out.println(adampin);
			ExcelUtils.setExcelSingleCellValue("KioskSanityTestData", enviornment,1, 5, adampin);
			driver.switchTo().defaultContent();

			function.enterDataUsingwait(pagemailtrap.quickfiltersearchbutton, map.get("EE2").get(0), "searched email for Kiosk Pin");
			ApplicationCommonFunction.waitForElement(20);

			WebElement aaronemailLink=driver.findElement(By.xpath("(//span[contains(.,'"+map.get("EE2").get(0)+"')])[1]"));
			function.clickUsingJavascript(aaronemailLink, "Kiosk Pin Email");
			WebElement aaronelement=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(aaronelement);
			WebElement aaronPinElement=driver.findElement(By.xpath("//p[contains(.,'You can use the below 6-digit PIN to log')]"));
			String aarontext=aaronPinElement.getText();
			String aaronPin[]=aarontext.split("in and out.");
			String updatedaaronpin[]=aaronPin[1].split("You can");
			String aaronpin=updatedaaronpin[0].trim();
			System.out.println(aaronpin);


			ExcelUtils.setExcelSingleCellValue("KioskSanityTestData", enviornment,1, 6, aaronpin);

			driver.switchTo().defaultContent();

			function.enterDataUsingwait(pagemailtrap.quickfiltersearchbutton, map.get("EE3").get(0), "searched email for Kiosk Pin");
			ApplicationCommonFunction.waitForElement(20);

			WebElement aikenemailLink=driver.findElement(By.xpath("(//span[contains(.,'"+map.get("EE3").get(0)+"')])[1]"));
			function.clickUsingJavascript(aikenemailLink, "Kiosk Pin Email");
			WebElement aikenelement=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(aikenelement);
			WebElement aikenPinElement=driver.findElement(By.xpath("//p[contains(.,'You can use the below 6-digit PIN to log')]"));
			String aikentext=aikenPinElement.getText();
			String aikenPin[]=aikentext.split("in and out.");
			String updatedaikenpin[]=aikenPin[1].split("You can");
			String aikenpin=updatedaikenpin[0].trim();
			System.out.println(aikenpin);
			ExcelUtils.setExcelSingleCellValue("KioskSanityTestData", enviornment,1, 7, aikenpin);

		} catch (Exception e) {
			e.printStackTrace();
		}



	}






	/**
	 * This method is used to convert pin to different parts
	 * @param numberStr
	 * @return
	 */

	public static int[] convertToDigitArray(String numberStr) {

		// Create an array to hold the digits
		int[] array = new int[numberStr.length()];

		// Fill the array with the digits
		for (int i = 0; i < numberStr.length(); i++) {
			array[i] = Character.getNumericValue(numberStr.charAt(i));
		}

		// Return the array
		return array;
	}
	public void clickonPinNumber(int arr[])
	{

		for(int i=0;i<arr.length;i++)
		{
			edgedriver.findElement(By.xpath("//a[contains(text(),'"+arr[i]+"')]")).click();
		}
	}

	public void handleEEPin(String eePin)
	{

		try {
			int arr[]=convertToDigitArray(eePin);
			clickonPinNumber(arr);
			ApplicationCommonFunction.waitForElement(3);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void clickonEEKisokLink(String ee)
	{

		try {
			edgedriver.navigate().refresh();
			ApplicationCommonFunction.waitForElement(15);
			edgedriver.findElement(By.xpath("//li[contains(.,'"+ee+"')]")).click();
			ApplicationCommonFunction.waitForElement(2);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	@FindBy(xpath = "//button[contains(text(),'Log Out')]")
	public WebElement logoutbutton;

	@FindBy(xpath = "//a[contains(text(),'Clock In')]")
	public WebElement clockinbutton;

	@FindBy(xpath = "//a[contains(text(),'Clock Out')]")
	public WebElement clockoutbutton;

	@FindBy(xpath = "//h1[contains(text(),'You are clocked In, Adam!')]")
	public WebElement adamclockinmessagetxt;

	@FindBy(xpath = "//h1[contains(text(),'You are clocked In, Aaron!')]")
	public WebElement aaronclockinmessagetxt;

	@FindBy(xpath = "//h1[contains(text(),'You are clocked In, Aiken!')]")
	public WebElement aikenclockinmessagetxt;

	@FindBy(xpath = "//h1[contains(text(),'You are Clocked Out, Adam!')]")
	public WebElement adamclockoutmessagetxt;

	@FindBy(xpath = "//h1[contains(text(),'You are Clocked Out, Aaron!')]")
	public WebElement aaronclockoutmessagetxt;

	@FindBy(xpath = "//h1[contains(text(),'You are Clocked Out, Aiken!')]")
	public WebElement aikenclockoutmessagetxt;

	@FindBy(xpath = "//h1[contains(text(),'Time entry switched successfully.')]")
	public WebElement switchtimeentrytxt;

	@FindBy(xpath = "//i[@id='switchBtn']")
	public WebElement jobswitchbutton;


	@FindBy(xpath = "//li[contains(text(),'Unscheduled')]")
	public WebElement unscheduledLink;

	@FindBy(xpath = "//li[contains(text(),'Job1')]")
	public WebElement job1Link;

	@FindBy(xpath = "//li[contains(text(),'Job2')]")
	public WebElement job2Link;

	@FindBy(xpath = "//li[contains(text(),'Job3')]")
	public WebElement job3Link;

	@FindBy(xpath = "//li[contains(text(),'Job5')]")
	public WebElement job5Link;

	@FindBy(xpath = "//li[contains(text(),'Primary Job')]")
	public WebElement primaryJobLink;



	public void clockinAndClockoutForEE1(String eeName,String eepin)
	{

		try {

			KioskTTFunctionalityPage page=PageFactory.initElements(edgedriver, KioskTTFunctionalityPage.class);
			ApplicationCommonFunction.waitForElement(3);
			page.clockinbutton.click();
			ApplicationCommonFunction.waitForElement(2);
			boolean flag=page.adamclockinmessagetxt.isDisplayed();
			if(flag)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are clocked In, Adam!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are clocked In, Adam!", ExtentColor.RED));

			}
			getScreenshotForOtherBrowser("1",edgedriver);
			clickonEEKisokLink(eeName);
			handleEEPin(eepin);
			ApplicationCommonFunction.waitForElement(3);
			page.jobswitchbutton.click();
			ApplicationCommonFunction.waitForElement(5);
			page.unscheduledLink.click();
			ApplicationCommonFunction.waitForElement(10);
			page.job1Link.click();
			ApplicationCommonFunction.waitForElement(3);
			boolean swtchtimeEntrymessage=page.switchtimeentrytxt.isDisplayed();
			getScreenshotForOtherBrowser("2",edgedriver);
			//clock out after 1 minute 
			ApplicationCommonFunction.waitForElement(60);
			if(swtchtimeEntrymessage)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Time entry switched successfully.", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Time entry switched successfully.", ExtentColor.RED));

			}
			clickonEEKisokLink(eeName);
			handleEEPin(eepin);
			ApplicationCommonFunction.waitForElement(3);
			page.clockoutbutton.click();
			ApplicationCommonFunction.waitForElement(2);
			boolean adamclockout=page.adamclockoutmessagetxt.isDisplayed();
			getScreenshotForOtherBrowser("3", edgedriver);
			ApplicationCommonFunction.waitForElement(3);
			if(adamclockout)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are Clocked Out, Adam!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are Clocked Out, Adam!", ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void clockinAndClockoutForEE2(String eeName,String eepin)
	{

		try {

			KioskTTFunctionalityPage page=PageFactory.initElements(edgedriver, KioskTTFunctionalityPage.class);
			ApplicationCommonFunction.waitForElement(3);
			page.clockinbutton.click();
			ApplicationCommonFunction.waitForElement(2);
			boolean flag=page.aaronclockinmessagetxt.isDisplayed();
			if(flag)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are clocked In, Aaron!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are clocked In, Aaron!", ExtentColor.RED));

			}
			getScreenshotForOtherBrowser("1",edgedriver);
			clickonEEKisokLink(eeName);
			handleEEPin(eepin);
			ApplicationCommonFunction.waitForElement(3);
			int job3size=page.job3clockinswitchLink.size();
			clickonEEKisokLink(eeName);
			handleEEPin(eepin);
			ApplicationCommonFunction.waitForElement(3);
			page.jobswitchbutton.click();
			ApplicationCommonFunction.waitForElement(5);
			if(job3size>0)
			{
				page.job5Link.click();
			}
			else
			{
				page.job3Link.click();
			}
			ApplicationCommonFunction.waitForElement(3);
			boolean swtchtimeEntrymessage=page.switchtimeentrytxt.isDisplayed();
			getScreenshotForOtherBrowser("2",edgedriver);
			//clock out after 1 minute 
			ApplicationCommonFunction.waitForElement(60);
			if(swtchtimeEntrymessage)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Time entry switched successfully.", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Time entry switched successfully.", ExtentColor.RED));

			}
			clickonEEKisokLink(eeName);
			handleEEPin(eepin);
			ApplicationCommonFunction.waitForElement(3);
			page.clockoutbutton.click();
			ApplicationCommonFunction.waitForElement(1);
			boolean aaronclockout=page.aaronclockoutmessagetxt.isDisplayed();
			getScreenshotForOtherBrowser("3", edgedriver);
			ApplicationCommonFunction.waitForElement(3);
			if(aaronclockout)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are Clocked Out, Aaron!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are Clocked Out, Aaron!", ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void clockinAndClockoutForEE3(String eeName,String eepin)
	{

		try {

			KioskTTFunctionalityPage page=PageFactory.initElements(edgedriver, KioskTTFunctionalityPage.class);
			ApplicationCommonFunction.waitForElement(3);
			page.clockinbutton.click();
			ApplicationCommonFunction.waitForElement(2);
			boolean flag=page.aikenclockinmessagetxt.isDisplayed();
			if(flag)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are clocked In, Aiken!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are clocked In, Aiken!", ExtentColor.RED));

			}
			getScreenshotForOtherBrowser("1",edgedriver);
			ApplicationCommonFunction.waitForElement(57);
			clickonEEKisokLink(eeName);
			handleEEPin(eepin);
			ApplicationCommonFunction.waitForElement(3);
			page.clockoutbutton.click();
			ApplicationCommonFunction.waitForElement(1);
			boolean aikenclockout=page.aikenclockoutmessagetxt.isDisplayed();
			getScreenshotForOtherBrowser("3", edgedriver);
			ApplicationCommonFunction.waitForElement(3);
			if(aikenclockout)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are Clocked Out, Aiken!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are Clocked Out, Aiken!", ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void validateEE1ClockinData()
	{

		String date=ApplicationCommonFunction.timeSheetDate();
		try {

			int job1size1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 02m')]/following-sibling::div/div[contains(text(),'Job1')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			int job1size2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 01m')]/following-sibling::div/div[contains(text(),'Job1')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();

			
			int job2size1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 00m')][span[contains(text(),'Shift: 09:00 - 17:00')]]/following-sibling::div/div[contains(text(),'Job2')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			int job2size2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 00m')][span[contains(text(),'Shift: 09:00 - 17:00')]]/following-sibling::div/div[contains(text(),'Job2')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();

			if(job1size1>0 || job1size2>0 ||job2size1>0 || job2size2>0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Adam EE Job2 Kiosk Clockin Data", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Adam EE Job2 Kiosk Clockin Data", ExtentColor.RED));

			}
			
			getScreenshot("1");

		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}

	public void validateEE2ClockinData()
	{

		String date=ApplicationCommonFunction.timeSheetDate();
		try {

			int job3size1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 01m')]/following-sibling::div/div[contains(text(),'Job3')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			int job3size2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 02m')]/following-sibling::div/div[contains(text(),'Job3')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			int job5size1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 01m')]/following-sibling::div/div[contains(text(),'Job5')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			int job5size2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 02m')]/following-sibling::div/div[contains(text(),'Job5')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			if(job3size1>0 || job3size2>0 ||job5size1>0 || job5size2>0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Aaron EE Kiosk Clockin Data", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Aaron EE Kiosk Clockin Data", ExtentColor.RED));

			}
			
			getScreenshot("1");
		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}
	
	

	public void validateEE3ClockinData()
	{

		String date=ApplicationCommonFunction.timeSheetDate();
		try {

			int elementsize1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 01m')]/following-sibling::div/div[contains(text(),'001 - Primary Job')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();
			int elementsize2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 02m')]/following-sibling::div/div[contains(text(),'001 - Primary Job')]/following-sibling::div[contains(text(),'Kiosk: Window')]")).size();

			
			if(elementsize1>0 || elementsize2>0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Aiken EE Kiosk Clockin Data", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Aiken EE Kiosk Clockin Data", ExtentColor.RED));

			}
			getScreenshot("1");
		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}
	
	public void validateEE3ClockoutFromERPortalData()
	{

		String date=ApplicationCommonFunction.timeSheetDate();
		try {

			WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 03m')]/following-sibling::div/div[contains(text(),'001 - Primary Job')]/following-sibling::div[contains(text(),'Kiosk: Window')]"));
			function.isElementPresent(element, "Aiken EE Kiosk Clockin Data");
			function.scrollIntoElement(element, "");
			getScreenshot("1");
		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}


	public void clickOnTimeTrackingLink()
	{


		function.clickUsingJavascript(timetrackingEEPortalLink, "Time Tracking EE Portal Link");
	}



	public void clockinFromEE()
	{

		try {
			ApplicationCommonFunction.waitForElement(10);
			function.moveToElement(clockinEELink, "");
			if(job3EEclockinLink.size()==0)
			{

				function.clickUsingwait(selectjobarrowLink, "Select job arrow Link");
				function.clickUsingwait(job3EEclockinarrowLink, "Job3 Link");

			}
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(clockinEELink, "Clockin EE Link");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void ClockoutForEE2(String eeName,String eepin)
	{

		try {

			KioskTTFunctionalityPage page=PageFactory.initElements(edgedriver, KioskTTFunctionalityPage.class);
			ApplicationCommonFunction.waitForElement(2);
			page.clockoutbutton.click();
			ApplicationCommonFunction.waitForElement(2);
			boolean aaronclockout=page.aaronclockoutmessagetxt.isDisplayed();
			getScreenshotForOtherBrowser("3", edgedriver);
			ApplicationCommonFunction.waitForElement(3);
			if(aaronclockout)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are Clocked Out, Aaron!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are Clocked Out, Aaron!", ExtentColor.RED));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void validateEE2ClockinDataFromWeb()
	{

		String date=ApplicationCommonFunction.timeSheetDate();
		try {

			int job3size1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 05m')]/following-sibling::div/div[contains(text(),'Job3')]/following-sibling::div/span[contains(text(),'Web')]")).size();
			int job3size2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 06m')]/following-sibling::div/div[contains(text(),'Job3')]/following-sibling::div/span[contains(text(),'Web')]")).size();
			if(job3size1>0 || job3size2>0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Aaron EE Kiosk Clockin Data", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Aaron EE Kiosk Clockin Data", ExtentColor.RED));

			}
			getScreenshot("1");
		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}

	public void validateEE2ProdClockinDataFromWeb()
	{

		String date=ApplicationCommonFunction.timeSheetDate();
		try {

			int job3size1=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 03m')]/following-sibling::div/div[contains(text(),'Job3')]/following-sibling::div/span[contains(text(),'Web')]")).size();
			int job3size2=driver.findElements(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 04m')]/following-sibling::div/div[contains(text(),'Job3')]/following-sibling::div/span[contains(text(),'Web')]")).size();
			if(job3size1>0 || job3size2>0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Aaron EE Kiosk Clockin Data", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Aaron EE Kiosk Clockin Data", ExtentColor.RED));

			}
			getScreenshot("1");
		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}


	public void clockinForEE3(String eeName,String eepin)
	{

		try {

			KioskTTFunctionalityPage page=PageFactory.initElements(edgedriver, KioskTTFunctionalityPage.class);
			ApplicationCommonFunction.waitForElement(3);
			page.clockinbutton.click();
			ApplicationCommonFunction.waitForElement(2);
			boolean flag=page.aikenclockinmessagetxt.isDisplayed();
			if(flag)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("You are clocked In, Aiken!", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("You are clocked In, Aiken!", ExtentColor.RED));

			}
			getScreenshotForOtherBrowser("1",edgedriver);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void clockoutFromERPortal()
	{
		try {
			ApplicationCommonFunction.waitForElement(5);
			String date=ApplicationCommonFunction.timeSheetDate();
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div[div[contains(.,'Now')]]/div/div/button[@class='hc-three-dots']"));
			function.clickUsingwait(threedotLink, "Three dot Link");
			function.clickUsingwait(clockoutfromERportalLink, "clock out link");
			function.clickUsingwait(yesbutton, "Yes Button");
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td/div/div[contains(text(),'0h 03m')]/following-sibling::div/div[contains(text(),'001 - Primary Job')]/following-sibling::div[contains(text(),'Kiosk: Window')]"));
			function.isElementPresent(element, "Aiken EE Kiosk Clockin Data");
			function.scrollIntoElement(element, "");
			getScreenshot("1");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


}
