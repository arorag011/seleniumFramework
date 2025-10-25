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


public class ValidateGETAllEarningPOSTRequestDataWithNonZeroTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Validating Weekly,Bi-Weekly,Monthly And Semi-Monthly EE POST call and Job data Completed")
	public void validateEarningwithnonZeroPOSTCallData(String Environment) throws InterruptedException   {
		createNode("validateEarningwithnonZeroPOSTCallData");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningForER","POSTSc1");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			page.validateWeeklynonZeroPOSTData(Environment);
			page.validateWeeklynonZeroEEData(Environment);
			
			page.validateBiWeeklynonZeroPOSTData(Environment);
			page.validateBiWeeklynonZeroEEData(Environment);
			
			
			
			page.validateSemiMonthlynonZeroPOSTData(Environment);
			page.validateSemiMonthlynonZeroEEData(Environment);
			page.validateMonthlynonZeroEEData(Environment);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
}