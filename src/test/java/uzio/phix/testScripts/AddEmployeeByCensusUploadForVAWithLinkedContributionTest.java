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
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.pageObjects.ProposalCreationAndApprovePage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class AddEmployeeByCensusUploadForVAWithLinkedContributionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For FL State By Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Add VA State Five Employee By Census Upload");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		ProposalCreationAndApprovePage propPage2=PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);

			try {
				NewERCreationPage newpage = PageFactory.initElements(driver, NewERCreationPage.class);
				
				ExcelUtils.modifyEmployeesDataToCensus("Employee_Census_Proposal_VA",1,"ProposalCreationWithAllCategoryTestData","EEData");
				AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
				page.uploadcensusForEE("Employee_Census_Proposal_VA.xlsm");
				Thread.sleep(5000);
				driver.navigate().refresh();
				Thread.sleep(15000);
				propPage2.sendRegistrationLinkForEE();
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData", "EEData");
				String emailid=maptestData.get("EmailId").get(0);
				newpage.getNewregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);

			    
          
			   				
			}catch(Exception e) {
				getScreenshot("addFLEmployeeByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census ", ExtentColor.RED));

			}
		}
		


	
}