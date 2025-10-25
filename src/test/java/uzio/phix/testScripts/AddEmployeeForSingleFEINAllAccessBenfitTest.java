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


public class AddEmployeeForSingleFEINAllAccessBenfitTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For OH And PA  State By Manually Completed")
	public void createEEByUI(String Environment) throws InterruptedException   {
		createNode("CreatingEEManually");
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
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "SingleFEINWithAll");
				String childcompany=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
				benefitPage.impersonateEmployeePage(childcompany);
				/*
				Map<String, List<String>> mapee=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "SingleFEINWithAll");

				int size=mapee.get("EmailId").size();
				System.out.println(size);
				for(int i=0;i<size;i++)
				{
				page.createEEManuallyForWithoutSSN(i,"BenefitTestData","SingleFEINWithAll",11);
				}
				*/
				ExcelUtils.modifyEmployeesBenefitDataToCensus("Employee_Census_Benefit_PA",10,"BenefitTestData","SingleFEINWithAll");
				AddEmployeeByCensusUploadPage commonpage = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
				
				commonpage.uploadcensusForEE("Employee_Census_Benefit_PA.xlsm");
			   				
			}catch(Exception e) {
				getScreenshot("createEEByUI");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		


	
}