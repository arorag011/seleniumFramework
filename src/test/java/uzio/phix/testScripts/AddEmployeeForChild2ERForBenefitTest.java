package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.BenefitNewERCreationPage;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class AddEmployeeForChild2ERForBenefitTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For VA State By Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Census Upload FOr Benefit");
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		BenefitNewERCreationPage benefitPage=PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		
		
			try {
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "MultiFEINCensusParentEmployer");
				String childcompany=map.get("Child2Employer").get(0).replace("employer", "").replace("@mailinator.com", "");
				benefitPage.impersonateEmployeePage(childcompany);
				for(int i=0;i<6;i++)
				{
				page.createEEManuallyWithSameEmail(i, "BenefitTestData", "MultiFEINCensusParentEmployer");
				}
			
				for(int i=6;i<12;i++)
				{
				page.createEEManuallyForChildERByTestData(i, "BenefitTestData", "MultiFEINCensusParentEmployer");
				}
			
			   				
			}catch(Exception e) {
				getScreenshot("CensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		


	
}