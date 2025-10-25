package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.CompanyMasteraddjobsMasterPOSTRequestPage;
import uzio.phix.apiUtilitiesforTest.CompanyMastergetJobsMasterGetRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class CompanyMastergetJobMasterGETTReuquestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyMastergetJobsMasterGetRequestPage page=new CompanyMastergetJobsMasterGetRequestPage();
			page.cleanupExcelResultForGETRequest(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get Job From Parent ER in Master Completed")
	public void getjobsParentinMaster(String Environment)
	{
		createNode("getjobsParentinMaster");
		try {
			
			CompanyMastergetJobsMasterGetRequestPage page=new CompanyMastergetJobsMasterGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 3,description = " Get Job From Child1 ER in Master Completed")
	public void getjobsChild1FromMaster(String Environment)
	{
		createNode("getjobsChild1FromMaster");
		try {
			
			CompanyMastergetJobsMasterGetRequestPage page=new CompanyMastergetJobsMasterGetRequestPage();
			page.getJobsFromChild1AndValidateData(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Child1 Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 4,description = " Get Job From Child2 ER in Master Completed")
	public void getjobsChild2FromMaster(String Environment)
	{
		createNode("getjobsChild2FromMaster");
		try {
			
			CompanyMastergetJobsMasterGetRequestPage page=new CompanyMastergetJobsMasterGetRequestPage();
			page.getJobsFromChild2AndValidateData(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Child1 Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 5,description = " Copy Report Data  Completed")
	public void copyReportData(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CompanyMasteraddjobsMasterPOSTRequestPage page=new CompanyMasteraddjobsMasterPOSTRequestPage();
			page.copyReport(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
