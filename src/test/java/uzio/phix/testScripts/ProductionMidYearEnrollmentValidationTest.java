package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.MidYearEnrollmentPage;
import uzio.phix.pageObjects.ProposalNewERAndEECreationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionMidYearEnrollmentValidationTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Mid Year Enrollment Completed")
	public void midyearEnrollment(String Environment) throws InterruptedException   {
		createNode("midyearEnrollment");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("MidYearCreationTestData","LoginData");
			String userName=map.get("BR_Email").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);


			MidYearEnrollmentPage midyearpage = PageFactory.initElements(driver, MidYearEnrollmentPage.class);

			ProposalNewERAndEECreationPage mainpage = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


			
		    mainpage.validationMidYearForProd(Environment);	
			midyearpage.downloadtemplateforEnrollmentForProd(Environment);
			midyearpage.validateviewEnrollmentAndGroupSetupForProd();

		}catch(Exception e) {
			getScreenshot("midyearEnrollment");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create mid year enrollment", ExtentColor.RED));

		}
	}




}