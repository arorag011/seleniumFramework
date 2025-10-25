package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NetPayDistributionFlatDollorPage;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationALPage;
import uzio.phix.utilities.BaseTestClass;


public class NetPayDistributionFlatDollorTest extends BaseTestClass {



	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Verify Net Pay Distribution for Flat dollor with different combination of paycheck amount Completed")
	public void netPayDistributionWithFlatDollor(String Environment) throws InterruptedException   {
		createNode("netPayDistributionWithFlatDollor");

		NetPayDistributionFlatDollorPage netpayPage=PageFactory.initElements(driver, NetPayDistributionFlatDollorPage.class);

		try {
			EmployerLogin(Environment);
			PayrollRunGridVerificationALPage page = PageFactory.initElements(driver, PayrollRunGridVerificationALPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			
			netpayPage.flatDollorScenario1();
			netpayPage.flatDollorScenario2();
			netpayPage.flatDollorScenario3();

			uipage.payrollDashboard();
			Thread.sleep(3000);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			netpayPage.unCheckEE();

			page.clickOnContinueButton();
			page.clickOnContinueButton();
			netpayPage.flatDollorScenario4();
			netpayPage.flatDollorScenario5();
			
		}catch(Exception e) {
			getScreenshot("netPayDistributionWithFlatDollor");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Verify Net Pay Distribution for Flat dollor with different combination of paycheck amount", ExtentColor.RED));

		}
	}






}