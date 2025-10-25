package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NewERCreationPage;
import uzio.phix.pageObjects.ZOHOUATSanityPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class ZOHONewCandidateRegistartionTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For New ZOHO Candidate Registartion Completed")
	public void zohoCandidateRegistartion(String Environment) throws InterruptedException   {
		createNode("zohoCandidateRegistartion");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			String userName="uzioemployer81626@mailinator.com";
			String password="Testing@123";
			eepage.openemployerLoginPage(Environment);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);

			ZOHOUATSanityPage zohopage=PageFactory.initElements(driver, ZOHOUATSanityPage.class);
			zohopage.sendRegistartionLink();

		}catch(Exception e) {
			getScreenshot("zohoCandidateRegistartion");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Register ZOHO Candidate ", ExtentColor.RED));

		}
	}


	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For Registering Candidate Completed")
	public void registerAllCandidate(String Environment) throws InterruptedException   {
		createNode("registerAllCandidate");


		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployeeLoginPage(Environment);
			NewERCreationPage erregisterPage=PageFactory.initElements(driver, NewERCreationPage.class);

			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			
			for(int i=0;i<map.get("workEmail").size();i++)
			{
			String emailid=map.get("workEmail").get(i);
			
			erregisterPage.registerEEForZOHO(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
			}
		}catch(Exception e) {
			getScreenshot("registerAllCandidate");
			childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Register ZOHO All user ", ExtentColor.RED));

		}
	}





}