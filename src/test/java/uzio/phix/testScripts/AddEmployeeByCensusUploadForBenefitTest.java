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
import uzio.phix.utilities.Reusables;


public class AddEmployeeByCensusUploadForBenefitTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For UT State By Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Census Upload FOr Benefit");
		try {
			brokerLogin(Environment);
		}catch(Exception e) {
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
				String parentcompany=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
				benefitPage.impersonateEmployeePage(parentcompany);
				Map<String, List<String>> mapee=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "MultiFEINCensusParentEmployer");

				
				int size=mapee.get("EmailId").size();
				System.out.println(size);
				for(int i=0;i<size;i++)
				{
				page.createEEManuallyForParentER(i,"BenefitTestData","MultiFEINCensusParentEmployer",13);
				}
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				
				Map<String, List<String>> mapLatest=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "MultiFEINCensusParentEmployer");

				for(int i=0;i<size;i++)
				{
					
					benefitPage.sendRegistartionLinkForEE(mapLatest.get("EmailId").get(i).toString().replace("uzio", "").replace("@mailinator.com", ""));
			           
				}
				
				
				
				
				benefitPage.logoutBroker();
				for(int i=0;i<size;i++)
				{
				benefitPage.getregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", mapLatest.get("EmailId").get(i), Environment,"MultiFEINCensusParentEmployer");
			    
				}
				
			   				
			}catch(Exception e) {
				getScreenshot("CensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		


	
}