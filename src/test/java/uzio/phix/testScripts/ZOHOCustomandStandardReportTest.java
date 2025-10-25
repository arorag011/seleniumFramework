package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CustomReportPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;


public class ZOHOCustomandStandardReportTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Custom HR Report Completed")
	public void setupandReadHRCustomReportForZOHO(String Environment) throws InterruptedException   {
		createNode("setupandReadHRCustomReportForZOHO");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		CustomReportPage page = PageFactory.initElements(driver, CustomReportPage.class);

		try {
			page.downloadStatndardsReports();
			page.setupPayrollReportForZOHO();
			page.DownloadsaveAndRunReport();
		}catch(Exception e) {
			getScreenshot("setupandReadHRCustomReportForZOHO");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Custom HR Report", ExtentColor.RED));

		}
	}




}