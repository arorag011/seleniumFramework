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
import uzio.phix.pageObjects.PayrolDeleteJobFromMasterPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class DeleteJobForEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For deleteing Jobs From Master Completed")
	public void deleteJobsFromMasterSc1(String Environment) throws InterruptedException   {
		createNode("deleteJobsFromMaster");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","GETSc2");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.deleteJobsFromMasterSc2(Environment);
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed TO delete the Job", ExtentColor.RED));

			e.printStackTrace();
		}
	}

	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For deleteing Jobs From EE Completed")
	public void deleteJobsFromEELevel(String Environment) throws InterruptedException   {
		createNode("deleteJobsFromMaster");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","GETSc2");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.deleteJobsFromMasterEESc3(Environment);
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed TO delete the Job", ExtentColor.RED));

			e.printStackTrace();
		}
	}

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For deleteing Jobs From EE Completed")
	public void changeHoursForJobName(String Environment) throws InterruptedException   {
		createNode("changeHoursForJobName");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","GETSc2");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.changeHoursForEEJob(Environment);
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed TO delete the Job", ExtentColor.RED));

			e.printStackTrace();
		}
	}


	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For deleteing Jobs From EE Completed")
	public void deleteJobsFromMasterSc5(String Environment) throws InterruptedException   {
		createNode("deleteJobsFromMaster");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","GETSc2");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.deleteJobsFromMasterSc5(Environment);
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed TO delete the Job", ExtentColor.RED));

			e.printStackTrace();
		}
	}


}