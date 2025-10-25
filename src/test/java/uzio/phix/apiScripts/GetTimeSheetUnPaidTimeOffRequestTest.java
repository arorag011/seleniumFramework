package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.GetTimeSheetTimeOffRequestPage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class GetTimeSheetUnPaidTimeOffRequestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Environment,"GetTimeOffRequest","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get time off Request for Adam EE Completed")
	public void gettimeOffRequestEEs(String Environment)
	{
		createNode("gettimeOffRequestEEs");
		try {
			
			GetTimeSheetTimeOffRequestPage page=new GetTimeSheetTimeOffRequestPage();
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String timeOffType="Unpaid";
			String status="Requested";
			page.getunPaidtimeoffRequestforEmployees(Environment,"GetTimeOffRequest","GETSc1",date,timeOffType,status);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to check Time Off Request EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 3,description = " Get time off Request for Adam EE Completed")
	public void gettimeOffRequestDeniedEEs(String Environment)
	{
		createNode("gettimeOffRequestDeniedEEs");
		try {
			
			GetTimeSheetTimeOffRequestPage page=new GetTimeSheetTimeOffRequestPage();
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String timeOffType="Unpaid";
			String status="Denied";
			page.getunPaidtimeoffRequestforEmployees(Environment,"GetTimeOffRequest","GETSc1",date,timeOffType,status);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to checktime of request in Denied EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
	@Parameters("Environment")
	@Test(priority = 4,description = " Get time off Request for Adam EE Completed")
	public void gettimeOffRequestforApproveEEs(String Environment)
	{
		createNode("gettimeOffRequestEEs");
		try {
			
			GetTimeSheetTimeOffRequestPage page=new GetTimeSheetTimeOffRequestPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			String date=function.cuurrentDatePlusOneDays();
			String timeOffType="Unpaid";
			String status="Requested";
			page.getunPaidtimeoffRequestforEmployees(Environment,"GetTimeOffRequest","GETSc1",date,timeOffType,status);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to check Time Off Request EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 5,description = " Get time off Request for Adam EE Completed")
	public void gettimeOffRequestApproveEEs(String Environment)
	{
		createNode("gettimeOffRequestApproveEEs");
		try {
			
			GetTimeSheetTimeOffRequestPage page=new GetTimeSheetTimeOffRequestPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			String date=function.cuurrentDatePlusOneDays();
			String timeOffType="Unpaid";
			String status="Approved";
			page.getunPaidtimeoffRequestforEmployees(Environment,"GetTimeOffRequest","GETSc1",date,timeOffType,status);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to checktime of request in Denied EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
	
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority = 6,description = " Get time off Request for Adam EE Completed")
	public void gettimeOffRequestforCancelEEs(String Environment)
	{
		createNode("gettimeOffRequestforCancelEEs");
		try {
			
			GetTimeSheetTimeOffRequestPage page=new GetTimeSheetTimeOffRequestPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			String date=function.cuurrentDatePlusthreeDays();
			String timeOffType="Unpaid";
			String status="Requested";
			page.getunPaidtimeoffRequestforEmployees(Environment,"GetTimeOffRequest","GETSc1",date,timeOffType,status);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to check Time Off Request EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 5,description = " Get time off Request for Adam EE Completed")
	public void gettimeOffRequestCancelEEs(String Environment)
	{
		createNode("gettimeOffRequestCancelEEs");
		try {
			
			GetTimeSheetTimeOffRequestPage page=new GetTimeSheetTimeOffRequestPage();
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			String date=function.cuurrentDatePlusthreeDays();
			String timeOffType="Unpaid";
			String status="Cancelled";
			page.getunPaidtimeoffRequestforEmployees(Environment,"GetTimeOffRequest","GETSc1",date,timeOffType,status);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to checktime of request in Denied EE", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
	
	
	
	
	
	@Parameters("Environment")
	@Test(priority = 9)
	public void copyReportDataFile(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CommonFunctionRestAPI.copyFile(Environment,"GetTimeOffRequest.xlsx", "APIReportData.xlsx");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
}
