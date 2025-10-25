package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.GenerateACHMTSPTSAndRTSPage;
import uzio.phix.pageObjects.GenerateReconPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class ZOHOGenerateACHMTSAndRTSTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Generating ACH PTS RTS For ZOHO Completed")
	public void generateACHMTSRTSAndW2file(String Environment) throws InterruptedException   {
		createNode("generateACHMTSRTSAndW2file");
		try {
			CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
			try {
				CSRLogin.openLoginPage(Environment);
				CSRLogin.CSRLogin(Environment);
				String csrName=Reusables.DevPropReader("CSRUserId", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Logged In With CSR "+csrName+"", ExtentColor.GREEN));
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("CSR cannot login", ExtentColor.RED));
			return;
		}
		
			GenerateACHMTSPTSAndRTSPage mainPage = PageFactory.initElements(driver, GenerateACHMTSPTSAndRTSPage.class);
			GenerateReconPage mainPage2 = PageFactory.initElements(driver, GenerateReconPage.class);
			String employername="uzioemployer81626@mailinator.com";
			String client=employername.replace("@mailinator.com", "").replace("uzio", "");
		    mainPage.generateAndValidateACHFileForZOHO(client);
		    mainPage.generateptsAndValidatesFiles(client);
		    mainPage.generateRTSAndValidatefile(client);
		    mainPage2.generateReconForZOHO(employername);
		
		}catch(Exception e) {
				getScreenshot("generateACHMTSRTSAndW2file");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to download and Verify ACH, PTS,RTS and W2 File For ZOHO", ExtentColor.RED));

			}
		}
		


	
}