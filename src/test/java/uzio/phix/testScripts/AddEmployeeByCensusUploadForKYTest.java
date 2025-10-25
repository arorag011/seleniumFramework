package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.utilities.BaseTestClass;


public class AddEmployeeByCensusUploadForKYTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Adding Employee For KY State By Census Upload, Completed")
	public void addEmployeeByCensusUpload(String Environment) throws InterruptedException   {
		createNode("Add KY state Five Employees, By Census Upload");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		
			try {
				page.uploadcensusForEE("Employee_Census_KY.xlsm");
				
			    
          
			   				
			}catch(Exception e) {
				getScreenshot("addKYEmployeeByCensusUpload");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Upload Employee by Census", ExtentColor.RED));

			}
		}
		


	
}