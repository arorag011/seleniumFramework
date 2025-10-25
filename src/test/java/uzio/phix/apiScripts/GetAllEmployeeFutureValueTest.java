package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.GetAllEmployeeFutureValuePage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class GetAllEmployeeFutureValueTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Environment,"GETEmployeeFutureValue","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get Get all the active and terminated employees’ information Completed")
	public void getAllEEinfoandFutureValue(String Environment)
	{
		createNode("getAllEEinfoandFutureValue");
		try {
			
			GetAllEmployeeFutureValuePage page=new GetAllEmployeeFutureValuePage();
			page.getallEEFutureValue(Environment,"GETEmployeeFutureValue","GETSc1");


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
			
			CommonFunctionRestAPI.copyFile(Environment,"GETEmployeeFutureValue.xlsx", "APIReportData.xlsx");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
}
