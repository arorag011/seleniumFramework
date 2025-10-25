package uzio.phix.utilities;

import java.io.IOException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.mailUtility.SendMail;

/**
 * 
 * This class runs as an engine of the API automation suite. All the pre and post test logic is written in this class.
 *  
 * @author anil.mishra
 */
public class APIBaseClass  extends ReportUtils {

	/**
	 * 
	 * Current project path
	 * 
	 */
	public static String root = System.getProperty("user.dir");

	/**
	 * 
	 * Runs before the test automation suite. Runs to launch report.
	 * 
	 * @throws IOException
	 * 
	 */
	@BeforeSuite
	public void reports() {
		try{
			Reusables com=new Reusables();
			com.cleanDirecctory("AutomationResultReports");
			com.cleanDirecctory("downloadFolder");
			LaunchReport();
		}catch(IOException e) {
			System.out.println("Reports cannot be launched");
		}
	}

	/**
	 * 
	 * GetClass method run to create the current class as the "TEST" in the report.
	 * 
	 */
	@BeforeClass
	public void getclass() {
		Parenttest = ReportUtils.extent.createTest(this.getClass().getSimpleName());

	}


	/**
	 * 
	 * This methods runs before every test methods(Test case). 
	 * To generate nodes for every test method in the report.
	 * 
	 */

	public void createNode(String Name) {
		childTest = ReportUtils.Parenttest.createNode(Name);

	}


	/**
	 * This method will run after every test method and add data in the nodes of the report
	 * 
	 * @param result
	 * @throws IOException 
	 * 
	 */
	@AfterMethod
	public void getResult(ITestResult result) throws IOException
	{	
		if(result.getStatus() == ITestResult.FAILURE)
		{
			childTest.log(Status.FAIL, MarkupHelper.createLabel(result.getMethod().getDescription(), ExtentColor.RED));
			childTest.fail(result.getThrowable());
		}else if(result.getStatus() == ITestResult.SKIP)
		{
			childTest.log(Status.SKIP, MarkupHelper.createLabel(result.getMethod().getDescription(), ExtentColor.YELLOW));
			childTest.skip(result.getThrowable());
		}else if(result.getStatus() == ITestResult.SUCCESS) {
			childTest.info(MarkupHelper.createLabel(result.getMethod().getDescription(), ExtentColor.GREEN));
		}
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * This method runs after the complete suite gets run. 
	 * It is used to flush all the results in the final report.
	 * Once Report generated  email will  be send to all stack holders. 
	 * 
	 */
	@AfterSuite
	public void closure(){
		try {
			ReportUtils.FlushReport();
			Thread.sleep(30000);
			Reusables com=new Reusables();
			com.copyFile("\\AutomationResultReports", "\\ReportBackup");
			SendMail.sendMailToAll();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

}

