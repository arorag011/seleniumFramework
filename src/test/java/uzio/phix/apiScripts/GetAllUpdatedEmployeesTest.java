package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.GetUpdatedEmployeesGetRequestPage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class GetAllUpdatedEmployeesTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Environment,"GETupdatedEmployees","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get All details of added EE Completed")
	public void getUpdatedaddedEEs(String Environment)
	{
		createNode("getUpdatedaddedEEs");
		try {
			
			GetUpdatedEmployeesGetRequestPage page=new GetUpdatedEmployeesGetRequestPage();
			page.getUpdatedaddedEmployees(Environment,"GETupdatedEmployees","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get All details of added EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 3,description = " Get All details of Updated EE Completed")
	public void getUpdatedupdatedEEs(String Environment)
	{
		createNode("getUpdatedupdatedEEs");
		try {
			
			GetUpdatedEmployeesGetRequestPage page=new GetUpdatedEmployeesGetRequestPage();
			page.getUpdatedupdatedEmployees(Environment,"GETupdatedEmployees","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get All details of updated EEs", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 4,description = " Get All details of Deleted EE Completed")
	public void getUpdateddeletedEEs(String Environment)
	{
		createNode("getUpdateddeletedEEs");
		try {
			
			GetUpdatedEmployeesGetRequestPage page=new GetUpdatedEmployeesGetRequestPage();
			page.getUpdateddeletedEmployees(Environment,"GETupdatedEmployees","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get All details of deleted EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 5)
	public void copyReportDataFile(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CommonFunctionRestAPI.copyFile(Environment,"GETupdatedEmployees.xlsx", "APIReportData.xlsx");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
}
