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
import uzio.phix.pageObjects.ProductionCustomDocumentPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionCustomDocumentTest extends BaseTestClass {



	@Parameters("Environment")
	@Test(priority =1 , description = "Execution From BR Portal able to download custom document Completed")
	public void createAndShareCustomDocumentFromBR(String Environment)  {
		createNode("createAndShareCustomDocumentFromBR");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.createCustomDocumentUploadOnlyFromBR(map.get("companyName").get(0));
			page.createCustomDocumentConfigAndUploadFromBR(map.get("companyName").get(0));

		}catch(Exception e) {
			getScreenshot("createAndShareCustomDocumentFromBR");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download Custom Document!", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =2 ,description = "Execution From ER Portal able to download custom document Completed")
	public void ShareCustomDocumentFromER(String Environment)  {
		createNode("ShareCustomDocumentFromER");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.shareCustomDocumentFromERPortal();

		}catch(Exception e) {
			getScreenshot("ShareCustomDocumentFromER");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Share Custom Document!", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =3 ,  description = "Execution From Sign custom document by EE login Completed")
	public void signDocumentBRByEE(String Environment)  {
		createNode("signDocumentBRByEE");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("EE_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.signDocumentAndDownloadDocumentbyEEForBR();

		}catch(Exception e) {
			getScreenshot("signDocumentBRByEE");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Sign Custom Document!", ExtentColor.RED));

		}
	}
	
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution From BR Portal able to download custom document Completed")
	public void downloadCustomDocumentFromBR(String Environment)  {
		createNode("downloadCustomDocumentFromBR");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.downloadCustomDoumentFromBR(map.get("companyName").get(0));

		}catch(Exception e) {
			getScreenshot("downloadCustomDocumentFromBR");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download Custom Document!", ExtentColor.RED));

		}
	}

	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution From ER Portal able to download custom document Completed")
	public void createAndShareCustomDocumentFromER(String Environment)  {
		createNode("createAndShareCustomDocumentFromER");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.createAndShareCustomDocumentFromERPortal();

		}catch(Exception e) {
			getScreenshot("downloadCustomDocumentFromER");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download Custom Document!", ExtentColor.RED));

		}
	}

	@Parameters("Environment")
	@Test(priority =6 , description = "Execution From Sign custom document by EE login Completed")
	public void signDocumentByEE(String Environment)  {
		createNode("signDocumentByEE");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("EE_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.signDocumentAndDownloadDocumentbyEE();

		}catch(Exception e) {
			getScreenshot("signDocumentByEE");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Sign Custom Document!", ExtentColor.RED));

		}
	}
	
	
	@Parameters("Environment")
	@Test(priority =7 ,description = "Execution From ER Portal able to download custom document Completed")
	public void downloadCustomDocumentFromER(String Environment)  {
		createNode("downloadCustomDocumentFromER");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProductionCustomEmployeeDocument","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ProductionCustomDocumentPage page=PageFactory.initElements(driver, ProductionCustomDocumentPage.class);
			page.downloadDocumentByERLogin();

		}catch(Exception e) {
			getScreenshot("downloadCustomDocumentFromER");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download Custom Document!", ExtentColor.RED));

		}
	}
	
	
}