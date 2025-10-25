package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CustomReportPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollCustomReportTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Custom Payroll Report Completed")
	public void setupandReadPayrollCustomReport(String Environment) throws InterruptedException   {
		createNode("setupandReadPayrollCustomReport");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		CustomReportPage page = PageFactory.initElements(driver, CustomReportPage.class);
		
			try {
				page.setupPayrollReport();
				page.readpayrollcustomReportGridData();
			}catch(Exception e) {
				getScreenshot("setupandReadHRCustomReport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Custom Payroll Report", ExtentColor.RED));

			}
		}
		


	
}