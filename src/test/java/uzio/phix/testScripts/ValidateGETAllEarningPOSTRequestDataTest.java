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


public class ValidateGETAllEarningPOSTRequestDataTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Validating Weekly,Bi-Weekly,Monthly And Semi-Monthly EE POST call and Job data Completed")
	public void validateEarningPOSTCallData(String Environment) throws InterruptedException   {
		createNode("validateEarningPOSTCallData");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningForER","POSTSc1");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			
			page.validateWeeklyPOSTData(Environment);
			page.validateWeeklyEEData(Environment);
			
			page.validateBiWeeklyPOSTData(Environment);
			page.validateBiWeeklyEEData(Environment);
			
			
			
			page.validateSemiMonthlyPOSTData(Environment);
			page.validateSemiMonthlyEEData(Environment);
			
			page.validateMonthlyEEData(Environment);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
}