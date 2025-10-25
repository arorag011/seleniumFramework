package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollEERegularPayTypeChangePage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollEERegularPayTypeChangeTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Modify employee paytype and pay rate Completed")
	public void modifyHourlyPayType(String Environment) throws InterruptedException   {
		createNode("modifyHourlyPayType");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollEERegularPayTypeChangePage page = PageFactory.initElements(driver, PayrollEERegularPayTypeChangePage.class);
		
			try {
				String userName=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);

				boolean flag=page.modifyRegularHourlyPayType(userName);
				if(flag)
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Modified employee paytype and pay rate ", ExtentColor.GREEN));

					
				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Modify employee paytype and pay rate ", ExtentColor.RED));
					Assert.assertTrue(false);

				}
				
			}catch(Exception e) {
				getScreenshot("ModifyEmployeePaytype");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Modify employee paytype and pay rate ", ExtentColor.RED));

			}
		}
		


	
}