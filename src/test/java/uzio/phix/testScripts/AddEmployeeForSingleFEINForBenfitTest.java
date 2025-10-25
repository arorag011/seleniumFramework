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


public class AddEmployeeForSingleFEINForBenfitTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For CA And NV State Completed")
	public void addEmployeeByManually(String Environment) throws InterruptedException   {
		createNode("addEmployeeByManually");
		try {
			brokerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("BrokerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Broker cannot login", ExtentColor.RED));
			return;
		}
		//AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		BenefitNewERCreationPage benefitPage=PageFactory.initElements(driver, BenefitNewERCreationPage.class);
		
		
			try {
				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				BR_Home.navigateToEmployersPage();
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "SingleFEINWithLimited");
				String childcompany=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
				benefitPage.impersonateEmployeePage(childcompany);
				/*
				Map<String, List<String>> mapee=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "SingleFEINWithLimited");
             
				int size=mapee.get("EmailId").size();
				System.out.println(size);
				for(int i=0;i<size;i++)
				{
				page.createEEManuallyForWithoutSSN(i,"BenefitTestData","SingleFEINWithLimited",11);
				}
				*/
				ExcelUtils.modifyEmployeesBenefitDataToCensus("Employee_Census_Benefit_CA",10,"BenefitTestData","SingleFEINWithLimited");
				AddEmployeeByCensusUploadPage commonpage = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
				
				commonpage.uploadcensusForEE("Employee_Census_Benefit_CA.xlsm");
			   				
			}catch(Exception e) {
				getScreenshot("addEmployeeByManually");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to create employee Manually", ExtentColor.RED));

			}
		}
		


	
}