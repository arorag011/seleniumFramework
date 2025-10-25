package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.utilities.BaseTestClass;


public class AddCensusUploadForTimeTrackingUATTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For TimeTracking By Census Upload Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("addEmployeeByCensusUpload");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		NewERCreationPage timetrackingpage = PageFactory.initElements(driver, NewERCreationPage.class);

		
			try {
				page.uploadcensusForEE("Employee_Census_UAT_FL_TimeTracking.xlsm");
				
				timetrackingpage.addJobCode();
          
			   				
			}catch(Exception e) {
				getScreenshot("addFLEmployeeByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census ", ExtentColor.RED));

			}
		}
		


	
}