package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.KioskTTFunctionalityPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProdKioskTTFunctionalityTest extends BaseTestClass {





	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For fetch Kiosk URL and Setup Kiosk  Completed")
	public void getKioskURLAndSetup(String Environment)    {
		createNode("getKioskURLAndSetup");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.reachTTSettingPage();
			kioskPage.deleteKiosk();
			String url=kioskPage.getKioskURL();
			kioskPage.openBrowserforKiosk(url);
			kioskPage.getActivationCode();
			kioskPage.addKioskNameAndActivationCode();
			//kioskPage.searchKioskPin(Environment);
			kioskPage.clickonEEKisokLink(map.get("EE1Name").get(0));
			kioskPage.handleEEPin(map.get("EE1_PIN").get(0));
			kioskPage.clockinAndClockoutForEE1(map.get("EE1Name").get(0),map.get("EE1_PIN").get(0));
			kioskPage.clickonEEKisokLink(map.get("EE2Name").get(0));
			kioskPage.handleEEPin(map.get("EE2_PIN").get(0));
			kioskPage.clockinAndClockoutForEE2(map.get("EE2Name").get(0),map.get("EE2_PIN").get(0));
			kioskPage.clickonEEKisokLink(map.get("EE3Name").get(0));
			kioskPage.handleEEPin(map.get("EE3_PIN").get(0));
			kioskPage.clockinAndClockoutForEE3(map.get("EE3Name").get(0),map.get("EE3_PIN").get(0));
			eePage.openemployerLoginPage(Environment);
			kioskPage.reachEETimeSheetPage();
			kioskPage.clickonEETimeSheetLink(map.get("EE1Name").get(0));
			kioskPage.validateEE1ClockinData();
			kioskPage.backtoEETimeSheetPage();
			kioskPage.clickonEETimeSheetLink(map.get("EE2Name").get(0));
			kioskPage.validateEE2ClockinData();
			kioskPage.backtoEETimeSheetPage();
			kioskPage.clickonEETimeSheetLink(map.get("EE3Name").get(0));
			kioskPage.validateEE3ClockinData();
			kioskPage.closeEdgeBrowser();
		}catch(Exception e) {
			getScreenshot("getKioskURLAndSetup");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to fetch Kiosk URL and Setup Kiosk!!", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =2 , description = "Execution validating Kiosk data from EE1 Portal  Completed")
	public void validateEE1KioskData(String Environment)    {
		createNode("validateEE1KioskData");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE1").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.clickOnTimeTrackingLink();
			kioskPage.validateEE1ClockinData();

		}catch(Exception e) {
			getScreenshot("validateEE1KioskData");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate Kiosk data from EE1 Portal!!", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =3 , description = "Execution validating Kiosk data from EE2 Portal  Completed")
	public void validateEE2KioskData(String Environment)    {
		createNode("validateEE2KioskData");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE2").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.clickOnTimeTrackingLink();
			kioskPage.validateEE2ClockinData();

		}catch(Exception e) {
			getScreenshot("validateEE2KioskData");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate Kiosk data from EE2 Portal!!", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =4 , description = "Execution validating Kiosk data from EE3 Portal  Completed")
	public void validateEE3KioskData(String Environment)    {
		createNode("validateEE3KioskData");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE3").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.clickOnTimeTrackingLink();
			kioskPage.validateEE3ClockinData();

		}catch(Exception e) {
			getScreenshot("validateEE1KioskData");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate Kiosk data from EE3 Portal!!", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =5 , description = "Execution for clockin for  EE2 Portal  Completed")
	public void clockinFromEE2KioskData(String Environment)    {
		createNode("clockinFromEE2KioskData");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE2").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.clockinFromEE();

		}catch(Exception e) {
			getScreenshot("validateEE2KioskData");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to clockin from EE2!!", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For clockout for EE2 from Kiosk Portal  Completed")
	public void clockoutFromKioskForEE2(String Environment)    {
		createNode("clockoutFromKioskForEE2");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.reachTTSettingPage();
			kioskPage.deleteKiosk();
			String url=kioskPage.getKioskURL();
			kioskPage.openBrowserforKiosk(url);
			kioskPage.getActivationCode();
			kioskPage.addKioskNameAndActivationCode();
			//kioskPage.searchKioskPin(Environment);
			kioskPage.clickonEEKisokLink(map.get("EE2Name").get(0));
			kioskPage.handleEEPin(map.get("EE2_PIN").get(0));
			kioskPage.ClockoutForEE2(map.get("EE2Name").get(0),map.get("EE2_PIN").get(0));
			kioskPage.closeEdgeBrowser();
		}catch(Exception e) {
			getScreenshot("clockoutFromKioskForEE2");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to clockout EE2 Kiosk!!", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =7 , description = "Execution validating Kiosk data from EE2 Portal after clockout from Kiosk  Completed")
	public void validateEE2WebData(String Environment)    {
		createNode("validateEE2WebData");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE2").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.clickOnTimeTrackingLink();
			kioskPage.validateEE2ProdClockinDataFromWeb();

		}catch(Exception e) {
			getScreenshot("validateEE2WebData");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate Kiosk data from EE2 after clockout from Kiosk Portal!!", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =8 , description = "Execution For clockin EE3 from Kiosk Completed")
	public void clockinEE3FromKiosk(String Environment)   {
		createNode("clockinEE3FromKiosk");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.reachTTSettingPage();
			kioskPage.deleteKiosk();
			String url=kioskPage.getKioskURL();
			kioskPage.openBrowserforKiosk(url);
			kioskPage.getActivationCode();
			kioskPage.addKioskNameAndActivationCode();
			//kioskPage.searchKioskPin(Environment);
			kioskPage.clickonEEKisokLink(map.get("EE3Name").get(0));
			kioskPage.handleEEPin(map.get("EE3_PIN").get(0));
			kioskPage.clockinForEE3(map.get("EE3Name").get(0),map.get("EE3_PIN").get(0));
			eePage.openemployerLoginPage(Environment);
			kioskPage.reachEETimeSheetPage();
			kioskPage.clickonEETimeSheetLink(map.get("EE3Name").get(0));
			kioskPage.validateEE3ClockinData();
			
			kioskPage.closeEdgeBrowser();
		}catch(Exception e) {
			getScreenshot("clockinEE3FromKiosk");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to For clockin EE3 from Kiosk!!", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =9 , description = "Execution validating Kiosk data from EE3 Portal  Completed")
	public void clockoutFromERWebPortal(String Environment)    {
		createNode("clockoutFromERWebPortal");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.reachEETimeSheetPage();
			kioskPage.clickonEETimeSheetLink(map.get("EE3Name").get(0));
			kioskPage.clockoutFromERPortal();

		}catch(Exception e) {
			getScreenshot("clockoutFromERWebPortal");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate Kiosk data from EE3 Portal!!", ExtentColor.RED));

		}
	}
	
	@Parameters("Environment")
	@Test(priority =12 , description = "Execution validating Kiosk data from EE3 Portal  Completed")
	public void validateEE3clockoutData(String Environment)    {
		createNode("validateEE3clockoutData");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		KioskTTFunctionalityPage kioskPage = PageFactory.initElements(driver, KioskTTFunctionalityPage.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("KioskSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE3").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			kioskPage.clickOnTimeTrackingLink();
			kioskPage.validateEE3ClockoutFromERPortalData();

		}catch(Exception e) {
			getScreenshot("validateEE3clockoutData");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to validate Kiosk data from EE3 Portal!!", ExtentColor.RED));

		}
	}


}