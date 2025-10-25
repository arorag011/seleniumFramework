package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.GenerateReconPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class GenerateReconForUATSanityTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Generating Recon And Validating Tax page Completed")
	public void generateReconCase(String Environment) throws InterruptedException   {
		createNode("generateReconCase");
		CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
		try {
			CSRLogin.openLoginPage(Environment);
			CSRLogin.CSRLogin(Environment);
			String csrName=Reusables.DevPropReader("CSRUserId", Environment);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Logged In With CSR "+csrName+"", ExtentColor.GREEN));
		   GenerateReconPage page = PageFactory.initElements(driver, GenerateReconPage.class);
		   page.generateReconForUAT(Environment," uzioemployer75645@mailinator.com");
		   
			   				
			}catch(Exception e) {
				getScreenshot("generateReconCase");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Generate Recon", ExtentColor.RED));

			}
		}
		


	
}