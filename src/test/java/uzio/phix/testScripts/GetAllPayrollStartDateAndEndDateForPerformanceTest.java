package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.GetAllPayrollStartAndEndDatePage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class GetAllPayrollStartDateAndEndDateForPerformanceTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Fetching Start and End Date of Payroll for 2000EE Completed")
	public void getallPayollStartEndDateFor2000EEPerf(String Environment) throws InterruptedException   {
		createNode("getallPayollStartEndDateFor2000EEPerf");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningPOSTForPerformance","2000EEPOST");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			page.getStartAndEndDateForPerformance(Environment,"2000EEPOST");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Fetching Start and End Date of Payroll For 300EE Completed")
	public void getallPayollStartEndDateFor300EE(String Environment) throws InterruptedException   {
		createNode("getallPayollStartEndDateFor300EE");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningPOSTForPerformance","300EEPOST");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			page.getStartAndEndDateForPerformance(Environment,"300EEPOST");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}




}