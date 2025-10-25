package uzio.phix.testScripts;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BrokerAddEmployerPageObjects;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.BrokerLoginPageObjects;
import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class EmployerAcceptProposalTest extends BaseTestClass {
    @Parameters("Environment")
	@Test(priority =1 , description = "Sharing proposal with employer")
	public void brokerSharingProposalWithEmployer(String Environment) throws InterruptedException   {
		createNode("brokreSharingProposalWithEmployer");
		BrokerLoginPageObjects page = PageFactory.initElements(driver, BrokerLoginPageObjects.class);
		EmployeeLoginPageObjects eePage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
		BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
		NewERCreationPage newErCreate = PageFactory.initElements(driver, NewERCreationPage.class);
        

		try {
			page.openBrokerLoginPage(Environment);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TARegressionDataSet","LoginData");
			String userName=map.get("BR_Login").get(0);
			String password=map.get("Password").get(0);
			eePage.employeeOREmployerLoginUsingTestData(userName, password);
			
				BR_Home.navigateToEmployersPage();
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				int number=function.generateRandomNumber();
				newErCreate.employerCreation("NewERData", "TARegressionDataSet", number,"Secondary Work Location");
			    
			}catch(Exception e) {
				getScreenshot("newEEValidCredentialLogin");
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Login By EE with New Valid credential ", ExtentColor.RED));	
			}
		}
	
}
