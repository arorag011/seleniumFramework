package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.CompanyaddjobsMasterDuplicatePOSTRequestPage;
import uzio.phix.apiUtilitiesforTest.GetAllearningERGetRequestPage;
import uzio.phix.utilities.APIBaseClass;

public class GetAllearningERGETReuquestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CompanyaddjobsMasterDuplicatePOSTRequestPage page=new CompanyaddjobsMasterDuplicatePOSTRequestPage();
			page.cleanupExcelResultForPOSTRequest(Environment,"GetAllEarningForER","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get All Earning From Compmany Completed")
	public void getAllEarning(String Environment)
	{
		createNode("getAllEarning");
		try {
			
			GetAllearningERGetRequestPage page=new GetAllearningERGetRequestPage();
			page.getallearningDataFromCompany(Environment,"GetAllEarningForER","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get All Earning From Company ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 3)
	public void copyReportDataFile(String Environment)
	{
		createNode("copyReportData");
		try {
			
			GetAllearningERGetRequestPage page=new GetAllearningERGetRequestPage();			
			page.copyReport(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
}
