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
import uzio.phix.pageObjects.ManageAndPayContractorsPage;
import uzio.phix.pageObjects.PayrollReportDownloadWAPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionManageAndPayContractorTest extends BaseTestClass {
	

	@Parameters("Environment")
	@Test(priority =1,enabled = false,description = "Execution For Adding contractor Completed")
	public void addcontractor(String Environment) throws InterruptedException   {
		createNode("addcontractor");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProdContractor","Login");

			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		
		    ManageAndPayContractorsPage page = PageFactory.initElements(driver, ManageAndPayContractorsPage.class);
				
			   page.addcontractorDetailsForEmployee("ContractorTestData","Contractordata");
			   				
			}catch(Exception e) {
				getScreenshot("addcontractor");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Add contractor ", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For validating error message and approve payroll Completed")
	public void validateerrorMessageAndApprovePayroll(String Environment) throws InterruptedException   {
		createNode("validateerrorMessageAndApprovePayroll");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProdContractor","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		eepage.openemployerLoginPage(Environment);
		String userName=map.get("EmailId").get(0);
		String password=map.get("Password").get(0);
		eepage.employeeOREmployerLoginUsingTestData(userName, password);
	
		ManageAndPayContractorsPage page = PageFactory.initElements(driver, ManageAndPayContractorsPage.class);
			try {
				
			    page.runContractorPayrollAndValidateErrorMessage();
			   				
			}catch(Exception e) {
				getScreenshot("addcontractor");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to approve payroll ", ExtentColor.RED));

			}
		}
		
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For approve payroll Completed")
	public void approvePayroll(String Environment) throws InterruptedException   {
		createNode("approvePayroll");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProdContractor","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		eepage.openemployerLoginPage(Environment);
		String userName=map.get("EmailId").get(0);
		String password=map.get("Password").get(0);
		eepage.employeeOREmployerLoginUsingTestData(userName, password);
	
		ManageAndPayContractorsPage page = PageFactory.initElements(driver, ManageAndPayContractorsPage.class);
			try {
				
			    page.approveContractorPayrollForProd();
			   				
			}catch(Exception e) {
				getScreenshot("addcontractor");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to approve payroll ", ExtentColor.RED));

			}
		}
		
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For download Reports Completed")
	public void runReport(String Environment) throws InterruptedException   {
		createNode("runReport");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProdContractor","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		eepage.openemployerLoginPage(Environment);
		String userName=map.get("EmailId").get(0);
		String password=map.get("Password").get(0);
		eepage.employeeOREmployerLoginUsingTestData(userName, password);
	
		PayrollReportDownloadWAPage mainpage = PageFactory.initElements(driver, PayrollReportDownloadWAPage.class);
			try {
				
                mainpage.downloadAndverifyContractorReport();
			   				
			}catch(Exception e) {
				getScreenshot("runReport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to download Reports ", ExtentColor.RED));

			}
		}
	
	
	
	@Parameters("Environment")
	@Test(priority =5  ,description  = "Execution For Adding contractor Completed")
	public void addAndDeletecontractorwithandwithoutResumePayroll(String Environment) throws InterruptedException   {
		createNode("addAndDeletecontractorwithandwithoutResumePayroll");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProdContractor","Login");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		eepage.openemployerLoginPage(Environment);
		String userName=map.get("EmailId").get(0);
		String password=map.get("Password").get(0);
		eepage.employeeOREmployerLoginUsingTestData(userName, password);
	
		ManageAndPayContractorsPage page = PageFactory.initElements(driver, ManageAndPayContractorsPage.class);
			try {
				
			   page.addcontractorDetailsForEmployee("ContractorTestData","ContractordataForDelete");
			   page.checkDeleteContractor();	
			}catch(Exception e) {
				getScreenshot("addcontractor");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Delete contractor ", ExtentColor.RED));

			}
		}
		
	
	
		
	
}