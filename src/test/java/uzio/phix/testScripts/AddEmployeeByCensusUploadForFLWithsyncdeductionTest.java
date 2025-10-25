package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.pageObjects.ProposalCreationAndApprovePage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class AddEmployeeByCensusUploadForFLWithsyncdeductionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For FL State By Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Add FL State Five Employee By Census Upload");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		//ProposalNewERAndEECreationPage propPage=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
		ProposalCreationAndApprovePage propPage2=PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);

			try {
				NewERCreationPage newpage = PageFactory.initElements(driver, NewERCreationPage.class);
				propPage2.addEEManually(0, "ProposalPayrollData", "EEDataDeduction", 10);
				propPage2.sendRegistrationLinkForEE();
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("ProposalPayrollData", "EEDataDeduction");
				String emailid=maptestData.get("EmailId").get(0);
				newpage.getNewregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);

				/*
				 * Map<String, List<String>>
				 * maptestDatacensus=ExcelUtils.getMultipleRowsFromCensus(
				 * "Employee_Census_FL_LinkedDeduction","Employee Details");
				 * 
				 * String userName=maptestDatacensus.get("Official Email*").get(0);
				 * propPage.loginharakirimailEmailAndChangePassword(userName);
				 */
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("addFLEmployeeByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census ", ExtentColor.RED));

			}
		}
		


	
}