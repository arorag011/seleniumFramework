package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.PayrollReportDownloadWAPage;
import uzio.phix.utilities.BaseTestClass;


public class ScheduleBenefitReportTest extends BaseTestClass {







	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Benefit Change Report for Schedule is Completed")
	public void benefitchangeScheduleReport(String Environment) throws InterruptedException   {
		createNode("benefitchangeScheduleReport");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			PayrollReportDownloadWAPage page=PageFactory.initElements(driver, PayrollReportDownloadWAPage.class);
			String userName="uzioemployer65255@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			page.downloadBenefitScheduleReport();
			getScreenshot("benefitchangeScheduleReport");
			
		}catch(Exception e) {
			getScreenshot("benefitchangeScheduleReport");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Benefit Change Report for Schedule", ExtentColor.RED));

		}
	}

	

}