package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.CompanyMasteraddjobsMasterPOSTRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class CompanyMasteraddJobMasterPOSTReuquestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyMasteraddjobsMasterPOSTRequestPage page=new CompanyMasteraddjobsMasterPOSTRequestPage();
			page.cleanupExcelResultForPOSTRequest(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Add Job in Parent ER in Master Completed")
	public void postjobParentinMaster(String Environment)
	{
		createNode("postjobParentinMaster");
		try {
			
			CompanyMasteraddjobsMasterPOSTRequestPage page=new CompanyMasteraddjobsMasterPOSTRequestPage();
			page.postRequestaddParentjobsinMaster(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 3,description = " Add Job in Child1 ER in Master Completed")
	public void postjobChild1inMaster(String Environment)
	{
		createNode("postjobChild1inMaster");
		try {
			
			CompanyMasteraddjobsMasterPOSTRequestPage page=new CompanyMasteraddjobsMasterPOSTRequestPage();
			page.postRequestaddChild1jobsinMaster(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs for Child in Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 4,description = " Copy Report Data  Completed")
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
