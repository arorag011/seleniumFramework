package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.PayrolDeleteJobFromMasterPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class CompanyMasterDeleteJobFromMasterScn5APITest extends BaseTestClass {

	
	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For deleteing Jobs From Parent Completed")
	public void deleteJobsFromParentScenario5(String Environment) throws InterruptedException   {
		createNode("deleteJobsFromParentScenario5");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.deleteParentJobSceanrio5(Environment);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For deleteing Jobs From Child1 Completed")
	public void deleteJobsFromChild1Scenario5(String Environment) throws InterruptedException   {
		createNode("deleteJobsFromChild1Scenario5");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.deletechild1JobforSceanrio5(Environment);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Edit Jobs From Parent Completed")
	public void editJobsFromParentScenario5(String Environment) throws InterruptedException   {
		createNode("editJobsFromParentScenario5");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.editParentJobsforSceanrio5(Environment);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For Edit Jobs From Child1 Completed")
	public void editJobsFromChild1Scenario5(String Environment) throws InterruptedException   {
		createNode("editJobsFromChild1Scenario5");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			PayrolDeleteJobFromMasterPage page=PageFactory.initElements(driver, PayrolDeleteJobFromMasterPage.class);
			page.editChild1JobsForScenario5(Environment);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



}