package uzio.phix.testScripts;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.GenerateACHMTSPTSAndRTSPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class GenerateACHMTSAndRTSTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Mid Year Enrollment Completed")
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
			//String employername=Reusables.DevPropReader("EmployerUserName", Environment);
			String employername=mainPage.loginBasedOnEnv(Environment);
			String client=employername.replace("@mailinator.com", "").replace("uzio", "");
			mainPage.generateACHFile(client);
			mainPage.ptsgeneratedFiles(client);
			mainPage.generateMTSfile(client);
			mainPage.generateRTSfile(client);
			mainPage.generatew2file(client);


		}catch(Exception e) {
			getScreenshot("generateACHMTSRTSAndW2file");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Create mid year enrollmentdownload and Verify ACH, PTS,MTS,RTS and W2 File", ExtentColor.RED));

		}
	}




}