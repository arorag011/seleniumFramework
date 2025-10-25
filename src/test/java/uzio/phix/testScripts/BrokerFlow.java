package uzio.phix.testScripts;

import java.io.IOException;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BrokerAddEmployerPageObjects;
import uzio.phix.pageObjects.BrokerClientListingPageObjects;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ReportUtils;
import uzio.phix.utilities.Reusables;

/**
 * This class contains test cases for broker flow in payroll
 * 
 * @author Gaurav Arora
 *
 */
public class BrokerFlow  extends BaseTestClass {
		
	@Parameters("Environment")
	@Test( priority = 1, description = "Broker is loging in, create a new employer and giving access to employer successfully")
	public void BrokerCreatingEmployer(String Environment) throws IOException{
		createNode("BrokerCreatingEmployer");
		
		try {
			brokerLogin(Environment);
		} catch (InterruptedException e1) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel(e1.getMessage(), ExtentColor.RED));
		}	
		BrokerHomePageObjects BR_home_page = PageFactory.initElements(driver, BrokerHomePageObjects.class);
		try {
			Assert.assertEquals(BR_home_page.getUserName(), Reusables.DevPropReader("BRUserName", Environment));
		}catch(AssertionError e) {
			getScreenshot("LoggedinUser");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("The user name is not correct", ExtentColor.ORANGE));

		}
		BR_home_page.navigateToEmployersPage();	
		BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
		BR_Clients.navigateToAddEmployerPage();
		BrokerAddEmployerPageObjects BR_AddER = PageFactory.initElements(driver, BrokerAddEmployerPageObjects.class);
		BR_AddER.addEmployer();
		try { 
			BR_Clients.SearchforClient(Reusables.EmployerEmail);
			Assert.assertEquals(BR_Clients.searchedEmployerEmail, Reusables.EmployerEmail);
		}catch(AssertionError e) {
			getScreenshot("ClientEmail");
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createLabel("The employer email is not correct", ExtentColor.RED));
			ReportUtils.childTest.log(Status.FAIL,
					MarkupHelper.createLabel("Employer Email is not correct", ExtentColor.RED));
		}
		try { 
			BR_Clients.EmployerProvideAccess();
			Assert.assertEquals(BR_Clients.alertMessage, "Great! This client has been given access to the platform.");
		}catch(AssertionError e) { 
			getScreenshot("EmployerAccessSuccessMessage");
			ReportUtils.childTest.log(Status.WARNING, MarkupHelper.
					createLabel("Warning-- The error message seems incorrect", ExtentColor.RED));
		}
	}
}
