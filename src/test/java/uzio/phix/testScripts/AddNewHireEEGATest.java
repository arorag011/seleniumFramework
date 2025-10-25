package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.utilities.BaseTestClass;


public class AddNewHireEEGATest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding New Hire Employee By Census Upload Completed")
	public void addNewHireEEByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Two New Hire Employees");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		
			try {
				page.uploadcensusForEE("Employee_Census_NewHire_GA.xlsm");
				
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("addNewHireEEByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to to create Employee by Census Upload ", ExtentColor.RED));

			}
		}
		


	
}