package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.PayrollERLevelExemptionNYPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class PayrollERLevelFITExemptionNYTest extends BaseTestClass {

		
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Changing Employer Level Exemption Completed")
		


	public void changeERLevelExemption(String Environment) throws InterruptedException   {
		createNode("changeERLevelExemption");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		PayrollERLevelExemptionNYPage statetaxpage = PageFactory.initElements(driver, PayrollERLevelExemptionNYPage.class);

			try {
				String userName=Reusables.DevPropReader("EEUSERNAME_FOURTH", Environment);
				statetaxpage.changeERStateTax(userName.split(" ")[0].toString());
				
			}catch(Exception e) {
				getScreenshot("changeERLevelExemption");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to change Employer Level Exemption", ExtentColor.RED));

			}
		}
		


	
}