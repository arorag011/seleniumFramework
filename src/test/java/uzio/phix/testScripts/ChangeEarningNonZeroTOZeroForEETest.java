package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.GetAllPayrollStartAndEndDatePage;
import uzio.phix.utilities.BaseTestClass;


public class ChangeEarningNonZeroTOZeroForEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Resetting Earning Zero to NonZero Completed")
	public void resettingEarningatEELevelToZero(String Environment) throws InterruptedException   {
		createNode("resettingEarningatEELevelToZero");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
		
			try {
				page.resetearningsAndPayArteHourNonZeroToZero();;
				
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("resettingEarningatEELevel");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Resetting Earning Zero to NonZero", ExtentColor.RED));

			}
		}
		


	
}