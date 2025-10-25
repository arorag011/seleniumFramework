package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployerRegistrationPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.Reusables;

/**
 * This class contains the employer flow in the payroll feature.
 * 
 * @author Gaurav Arora
 *
 */
public class EmployerFlow extends BaseTestClass
{
	@Parameters("Environment")
	@Test(priority = 1, description = "Registering the created employer")
	public void RegisterEmployer(String Environment) throws InterruptedException  {
		createNode("RegisterEmployer");
		Thread.sleep(60000);
		DBUtils util = new DBUtils();
		String EmployerRegistrationURL =util.GetRegistrationLink(Reusables.EmployerEmail, Environment); 
		EmployerRegistrationPageObjects Er_registration = 
				PageFactory.initElements(driver, EmployerRegistrationPageObjects.class);

		if(Environment.equalsIgnoreCase("qa05")) {
			try {
				Er_registration.openRegistrationPage(EmployerRegistrationURL);
				Er_registration.formBasedRegistration();
				Assert.assertEquals(Er_registration.fetchedEmailId, Reusables.EmployerEmail);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Registered employer email: "
						+ ""+Reusables.EmployerEmail, ExtentColor.GREEN));
			}catch(AssertionError a) {
				childTest.log(Status.FAIL, MarkupHelper.createLabel
						("Invalid or no user email id appearing on the registration page.",
								ExtentColor.RED));
			}
		}else{
			try {
				Er_registration.openRegistrationPage(EmployerRegistrationURL);
				Assert.assertEquals(Er_registration.getUserEmail(), Reusables.EmployerEmail);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Registered employer email: "+Reusables.EmployerEmail, ExtentColor.GREEN));
			}catch(AssertionError e) {
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Invalid or no user email id appearing on the registration page.", ExtentColor.RED));
			}
			try {
				Er_registration.authBasedRegisterEmployer();
				Assert.assertEquals(Er_registration.successfulRegistrationMessage, "You have been successfully registered.");
			}catch(AssertionError a) {
				getScreenshot("EmployerRegistration");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Message is showing "+Er_registration.successfulRegistrationMessage+", which is not correct", ExtentColor.ORANGE));	
			}catch(Exception e) {
				getScreenshot("EmployerRegistration");
				childTest.log(Status.FAIL, MarkupHelper.createLabel(e.getMessage(), ExtentColor.RED));
			}
		}
	}
}
