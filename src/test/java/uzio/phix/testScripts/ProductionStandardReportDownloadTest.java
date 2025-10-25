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
import uzio.phix.pageObjects.ProductionPayrollReportDownloadPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionStandardReportDownloadTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Download Standard Report Completed")
	public void downloadStandardReport(String Environment) throws InterruptedException   {
		createNode("downloadStandardReport");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			
			
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("StandardProdReport","LoginData");
			String userName=map.get("ER_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionPayrollReportDownloadPage page = PageFactory.initElements(driver, ProductionPayrollReportDownloadPage.class);
		
			try {
				page.downloadStandardReportForProd();		
			}catch(Exception e) {
				getScreenshot("downloadPayrollReport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download and verify Payroll report", ExtentColor.RED));

			}
		}
		

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Download Benefit Report Completed")
	public void downloadBenefitReport(String Environment) throws InterruptedException   {
		createNode("downloadStandardReport");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("StandardProdReport","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("BR_Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionPayrollReportDownloadPage page = PageFactory.initElements(driver, ProductionPayrollReportDownloadPage.class);
		
			try {
				page.downloadBenefitReportForProd();		
			}catch(Exception e) {
				getScreenshot("downloadPayrollReport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download and verify Payroll report", ExtentColor.RED));

			}
		}
		

	
}