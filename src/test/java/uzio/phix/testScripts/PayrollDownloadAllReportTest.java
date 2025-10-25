package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollReportDownloadWAPage;
import uzio.phix.utilities.BaseTestClass;


public class PayrollDownloadAllReportTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Download Payroll Report Completed")
	public void downloadPayrollReport(String Environment) throws InterruptedException   {
		createNode("downloadPayrollReport");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollReportDownloadWAPage page = PageFactory.initElements(driver, PayrollReportDownloadWAPage.class);
		
			try {
				page.downloadAndverifyReport();			
			}catch(Exception e) {
				getScreenshot("downloadPayrollReport");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Download and verify Payroll report", ExtentColor.RED));

			}
		}
		


	
}