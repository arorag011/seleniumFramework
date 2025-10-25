package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.CompanyMasteraddjobsMasterPOSTRequestPage;
import uzio.phix.apiUtilitiesforTest.CompanyMasterGETAndPOSTNegativeRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class CompanyMasterGETAndPOSTNegativeTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyMasterGETAndPOSTNegativeRequestPage page=new CompanyMasterGETAndPOSTNegativeRequestPage();
			page.cleanupExcelResultForPOSTRequest(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get Job with Wrong Company ID in Master Completed")
	public void getjobswithWrongdetailsinMaster(String Environment)
	{
		createNode("getjobswithWrongdetailsinMaster");
		try {
			
			CompanyMasterGETAndPOSTNegativeRequestPage page=new CompanyMasterGETAndPOSTNegativeRequestPage();
			page.negativeGETRequest(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Parent Master ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 3,description = " POST Job With wrong company ID Completed")
	public void postjobswithWrongdetailsinMaster(String Environment)
	{
		createNode("postjobswithWrongdetailsinMaster");
		try {
			
			CompanyMasterGETAndPOSTNegativeRequestPage page=new CompanyMasterGETAndPOSTNegativeRequestPage();
			page.negativePOSTRequest(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get jobs in Child1 Master ", ExtentColor.RED));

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
