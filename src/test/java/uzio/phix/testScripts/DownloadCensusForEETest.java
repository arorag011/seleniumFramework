package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.AddEmployeeByCensusUploadPage;
import uzio.phix.utilities.BaseTestClass;


public class DownloadCensusForEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Downloading EE Census Upload Completed")
	public void downloadCensusOfEE(String Environment) throws InterruptedException   {
		createNode("downloadCensusOfEE");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		
			try {
				page.downloadcensusForEE();
			   				
			}catch(Exception e) {
				getScreenshot("downloadcensusforEE");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to  download Employee  Census", ExtentColor.RED));

			}
		}
		


	
}