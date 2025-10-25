package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.ProductiondownloadCheckAndPaystubPage;
import uzio.phix.utilities.BaseTestClass;


public class ProductionDownloadCheckAndPayStubTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Downloading Paystub and Check Stub From Payroll History successfully Completed")
	public void downloadPaystubandcheckStubFromPayrollHistory(String Environment) throws InterruptedException   {
		createNode("downloadPaystubandcheckStubFromPayrollHistory");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProductiondownloadCheckAndPaystubPage uipage = PageFactory.initElements(driver, ProductiondownloadCheckAndPaystubPage.class);

			try {
				
			uipage.downloadCheckAndPaystubFromPayrollHistory();	
				
			}catch(Exception e) {
				getScreenshot("PayrollGrid");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed to Download PayStub and Check stub ", ExtentColor.RED));

			}
		}
		

	


	
}