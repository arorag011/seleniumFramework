package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BenefitPlanCreationPage;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class BenefitNayyaExistingPlanEEEnrollmentTest extends BaseTestClass {

	
	
	
	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Resetting Enrollment Completed")
	public void resetEnrollment(String Environment) throws InterruptedException   {
		createNode("resetEnrollment");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BenefitPlanCreationPage planPage = PageFactory.initElements(driver, BenefitPlanCreationPage.class);


		try {
			eePage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("LoginNayyaFlowSanityTestData",Environment.toLowerCase());
			String userName=map.get("BR_Email").get(0);
			String password=map.get("BR_Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
            planPage.resetEnrollment(map.get("ER_Email").get(0));
			

		}catch(Exception e) {
			getScreenshot("resetEnrollment");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Reset Enrollment!! ", ExtentColor.RED));

		}
	}

		
	
	
	@Parameters("Environment")
	@Test(priority =2, description = "Execution of EE enrollment till review Page Completed")
	public void submitProposalbyEELogin(String Environment) throws InterruptedException   {
		createNode("submitProposalbyEELogin");
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


		try {
			eePage.openemployeeLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("LoginNayyaFlowSanityTestData",Environment.toLowerCase());
			String userName=map.get("EE_Email").get(0);
			String password=map.get("ER_Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			BenefitPlanCreationPage nayyapage = PageFactory.initElements(driver, BenefitPlanCreationPage.class);
			nayyapage.submitNayyaProposalbyEELogin();
		}catch(Exception e) {
			getScreenshot("submitProposalbyEELogin");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Submit propsal By EE login!! ", ExtentColor.RED));

		}
	}



}