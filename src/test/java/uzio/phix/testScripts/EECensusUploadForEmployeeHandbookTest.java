package uzio.phix.testScripts;

import java.util.List;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.HireOnboardingPage;
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class EECensusUploadForEmployeeHandbookTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For MN State By Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Add MN state Five Employee By Census Upload");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		HireOnboardingPage onbaordingpage = PageFactory.initElements(driver, HireOnboardingPage.class);
		
			try {
				List<String> emaillist=onbaordingpage.AddEmployeesDataToCensus();
				page.uploadcensusForEE("Employee_Census_MN_HireonBoarding.xlsm");
               NewERCreationPage newpage = PageFactory.initElements(driver, NewERCreationPage.class);
               String emailid=emaillist.get(2);
               String lastname=emailid.replace("Adam", "").replace("@mailinator.com", "").replace("uzio", "");
            	onbaordingpage.sendRegistrationLinkForEE(lastname);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				newpage.getNewregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);

			    
          
			   				
			}catch(Exception e) {
				getScreenshot("addMNEmployeeByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		


	
}