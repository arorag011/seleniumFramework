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
import uzio.phix.pageObjects.ManagePlanPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class ProductionManagePlanTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Manage Plan and adding Rates sucessfully Completed")
	public void managePlan(String Environment) throws InterruptedException   {
		createNode("managePlan");
		ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
		EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);


				try {
					eepage.openBrokerLoginPage(Environment);
					Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData","LoginData");
					String userName=map.get("BR_Email").get(0);
					String password=map.get("Password").get(0);
					eepage.employeeOREmployerLoginUsingTestData(userName, password);
					String eeName=map.get("ER_Email").get(0);
					String planName="Automation";
				    page.managePlanScenario(eeName,planName);
				
			   				
			}catch(Exception e) {
				getScreenshot("managePlan");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add Rate!! ", ExtentColor.RED));

			}
		}


}