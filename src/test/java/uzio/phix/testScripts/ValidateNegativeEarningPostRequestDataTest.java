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


public class ValidateNegativeEarningPostRequestDataTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Validating WeeklyNegative Earnings POST call and Job data Completed")
	public void validateNegaiveEarningPOSTCallData(String Environment) throws InterruptedException   {
		createNode("validateNegaiveEarningPOSTCallData");

		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

		try {
			eepage.openemployerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"AddAllEarningForER","POSTSc1");
			String erName= map.get("Email").get(0);
			String password="Testing@123";
			eepage.employeeOREmployerLoginUsingTestData(erName, password);
			GetAllPayrollStartAndEndDatePage page=PageFactory.initElements(driver, GetAllPayrollStartAndEndDatePage.class);
			
			page.validateDisbaleApprovePayroll();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
}