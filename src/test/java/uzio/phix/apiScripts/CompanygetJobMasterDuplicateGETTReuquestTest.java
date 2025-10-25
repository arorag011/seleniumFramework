package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.CompanyaddjobsMasterDuplicatePOSTRequestPage;
import uzio.phix.apiUtilitiesforTest.CompanygetJobsDuplicateGetRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class CompanygetJobMasterDuplicateGETTReuquestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc1");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc2");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc3");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc4");
			page.cleanupExcelResultForPOSTRequest(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc5");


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
			
			CompanygetJobsDuplicateGetRequestPage page=new CompanygetJobsDuplicateGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc1","Sc1","Sc1_BaseData");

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
			
			CompanygetJobsDuplicateGetRequestPage page=new CompanygetJobsDuplicateGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc2","Sc2","Sc2_BaseData");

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
			
			CompanygetJobsDuplicateGetRequestPage page=new CompanygetJobsDuplicateGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc3","Sc3","Sc3_BaseData");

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
			
			CompanygetJobsDuplicateGetRequestPage page=new CompanygetJobsDuplicateGetRequestPage();
			page.getJobsFromMasterAndValidateData(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc4","Sc4","Sc4_BaseData");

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
			
			CompanygetJobsDuplicateGetRequestPage page=new CompanygetJobsDuplicateGetRequestPage();
			page.getJobsFromMasterAndValidateDataSc5(Environment,"MasterDupicateGETAndPOSTJOBS","GETSc5","Sc5","Sc5_BaseData");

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
			
			CompanygetJobsDuplicateGetRequestPage page=new CompanygetJobsDuplicateGetRequestPage();
			page.copyReport(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
