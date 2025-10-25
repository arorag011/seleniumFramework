package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ProductionPayrollReportDownloadPage;
import uzio.phix.utilities.BaseTestClass;


public class UATPayrollReportDownloadTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Download Payroll Report For WA Completed")
	public void downloadPayrollReport(String Environment) throws InterruptedException   {
		createNode("downloadPayrollReport");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			eepage.openemployerLoginPage(Environment);
			String userName="uzioemployer55555@mailinator.com";
			String password="Qwerty12";
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductionPayrollReportDownloadPage page = PageFactory.initElements(driver, ProductionPayrollReportDownloadPage.class);
		
			try {
				page.downloadAndverifyReport();			
			}catch(Exception e) {
				getScreenshot("downloadPayrollReport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download and verify Payroll report", ExtentColor.RED));

			}
		}
		


	
}