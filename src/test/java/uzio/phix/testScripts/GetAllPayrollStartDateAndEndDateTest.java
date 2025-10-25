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


public class GetAllPayrollStartDateAndEndDateTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Fetching Start and End Date of Payroll Completed")
	public void getallPayollStartEndDate(String Environment) throws InterruptedException   {
		createNode("getallPayollStartEndDate");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningForER","POSTSc1");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			page.getStartAndEndDate(Environment,"POSTSc1");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Fetching Start and End Date of Payroll Completed")
	public void getallPayollStartEndDateSC2(String Environment) throws InterruptedException   {
		createNode("getallPayollStartEndDate");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningForER","POSTSc1");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			page.getStartAndEndDate(Environment,"NegativePOSTRequest");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For Fetching Start and End Date of Payroll Completed")
	public void getallPayollStartEndDateSC3(String Environment) throws InterruptedException   {
		createNode("getallPayollStartEndDate");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningForER","POSTSc1");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			page.getStartAndEndDateSC4TO7(Environment,"NegativeSalaryPOST");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



}