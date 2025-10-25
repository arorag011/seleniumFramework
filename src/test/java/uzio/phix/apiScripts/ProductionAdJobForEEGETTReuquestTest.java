package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.ProductionAddJobForEEGetRequestPage;
import uzio.phix.apiUtilitiesforTest.CompanyaddjobsMasterDuplicatePOSTRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class ProductionAdJobForEEGETTReuquestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.cleanupExcelResultForPOSTRequest(Environment,"EELevelGETAndPOSTJOBS","GETSc1");
			page.cleanupExcelResultForPOSTRequest(Environment,"EELevelGETAndPOSTJOBS","GETSc2");
			page.cleanupExcelResultForPOSTRequest(Environment,"EELevelGETAndPOSTJOBS","GETSc3");
			page.cleanupExcelResultForPOSTRequest(Environment,"EELevelGETAndPOSTJOBS","GETSc4");
			page.cleanupExcelResultForPOSTRequest(Environment,"EELevelGETAndPOSTJOBS","GETSc5");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get Job From Parent ER in Master Completed")
	public void getjobsSc1(String Environment)
	{
		createNode("getjobsSc1");
		try {
			
			ProductionAddJobForEEGetRequestPage page=new ProductionAddJobForEEGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"EELevelGETAndPOSTJOBS","GETSc1");
			page.getJobsFromMasterData(Environment,"EELevelGETAndPOSTJOBS","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 3,description = " Get Job From Parent ER in Master Completed")
	public void getjobsSc2(String Environment)
	{
		createNode("getjobsSc2");
		try {
			
			ProductionAddJobForEEGetRequestPage page=new ProductionAddJobForEEGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"EELevelGETAndPOSTJOBS","GETSc2");
			page.getJobsFromMasterData(Environment,"EELevelGETAndPOSTJOBS","GETSc2");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 4,description = " Get Job From Parent ER in Master Completed")
	public void getjobsSc3(String Environment)
	{
		createNode("getjobsSc3");
		try {
			
			ProductionAddJobForEEGetRequestPage page=new ProductionAddJobForEEGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"EELevelGETAndPOSTJOBS","GETSc3");
			page.getJobsFromMasterData(Environment,"EELevelGETAndPOSTJOBS","GETSc3");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 5,description = " Get Job From Parent ER in Master Completed")
	public void getjobsSc4(String Environment)
	{
		createNode("getjobsSc4");
		try {
			
			ProductionAddJobForEEGetRequestPage page=new ProductionAddJobForEEGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"EELevelGETAndPOSTJOBS","GETSc4");
			page.getJobsFromMasterData(Environment,"EELevelGETAndPOSTJOBS","GETSc4");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 6,description = " Get Job From Parent ER in Master Completed")
	public void getjobsSc5(String Environment)
	{
		createNode("getjobsSc5");
		try {
			
			ProductionAddJobForEEGetRequestPage page=new ProductionAddJobForEEGetRequestPage();
			page.getJobsFromMasterAndValidateDataSc5(Environment,"EELevelGETAndPOSTJOBS","GETSc5");
			page.getJobsFromMasterData(Environment,"EELevelGETAndPOSTJOBS","GETSc5");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 7,description = " Copy Report Data  Completed")
	public void copyReportData(String Environment)
	{
		createNode("copyReportData");
		try {
			
			ProductionAddJobForEEGetRequestPage page=new ProductionAddJobForEEGetRequestPage();
			page.copyReport(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
