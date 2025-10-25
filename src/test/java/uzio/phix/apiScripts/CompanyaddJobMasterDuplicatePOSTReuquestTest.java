package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.CompanyaddjobsMasterDuplicatePOSTRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class CompanyaddJobMasterDuplicatePOSTReuquestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc1");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc2");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc3");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc4");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc5");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Add Job in Parent ER in Master Completed")
	public void postjobinMasterSc1(String Environment)
	{
		createNode("postjobinMaster");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.postRequestaddjobsinMaster(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc1");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs in Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 3,description = " Add Job in Parent ER in Master Completed")
	public void postjobinMasterSc2(String Environment)
	{
		createNode("postjobinMaster");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.postRequestaddDuplicatejobsinMaster(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc2");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs in Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 4,description = " Add Job in Parent ER in Master Completed")
	public void postjobinMasterSc3(String Environment)
	{
		createNode("postjobinMaster");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.postRequestaddjobsinMaster(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc3");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs in Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 5,description = " Add Job in Parent ER in Master Completed")
	public void postjobinMasterSc4(String Environment)
	{
		createNode("postjobinMaster");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.postRequestaddDuplicatejobsinMaster(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc4");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs in Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 6,description = " Add Job in Parent ER in Master Completed")
	public void postjobinMasterSc5(String Environment)
	{
		createNode("postjobinMaster");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.postRequestaddjobsinMaster(Environment,"MasterDupicateGETAndPOSTJOBS","PostSc5");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add jobs in Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	

	@Parameters("Environment")
	@Test(priority = 7,description = " Copy Report Data  Completed")
	public void copyReportData(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.copyReport(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
