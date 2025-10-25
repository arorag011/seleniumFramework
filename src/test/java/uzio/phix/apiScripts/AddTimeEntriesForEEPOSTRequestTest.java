package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.AddTimeEntriesForEmployeePage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class AddTimeEntriesForEEPOSTRequestTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.cleanupExcelResultForPOSTRequest(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc1");
			page.cleanupExcelResultForPOSTRequest(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc2");
			page.cleanupExcelResultForPOSTRequest(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc3");
			page.cleanupExcelResultForPOSTRequest(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc4");
			page.cleanupExcelResultForPOSTRequest(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc5");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Add employee's time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC1(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC1");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddtimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc1");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@Parameters("Environment")
	@Test(priority = 3,description = " Add employee's Wrong time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC2(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC2");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddWrontimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc2");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 4,description = " Add employee's correct time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC2_2(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC2_2");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddtimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc2");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
	@Parameters("Environment")
	@Test(priority = 5,description = " Add employee's wrong time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC3(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC3");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddWrontimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc3");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
	@Parameters("Environment")
	@Test(priority = 6,description = " Add employee's Correct time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC3_2(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC3_2");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddtimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc3");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 7,description = " Add employee's wrong time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC4(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC4");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddWrontimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc4");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 8,description = " Add employee's Correct time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC4_2(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC4_2");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddtimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc4");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	@Parameters("Environment")
	@Test(priority = 9,description = " Add employee's overlapped time entries directly into the time tracking system Completed")
	public void addTimeEntriesForEEPOSTSC5(String Environment)
	{
		createNode("addTimeEntriesForEEPOSTSC5");
		try {
			
			AddTimeEntriesForEmployeePage page=new AddTimeEntriesForEmployeePage();
			page.postRequestaddWrontimeentriesForEE(Environment,"AddTimeEntriesForEEPOSTCall","POSTSc5");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Add employee's time entries directly into the time tracking system ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 17,description = " Copy Report Data  Completed")
	public void copyReportData(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CommonFunctionRestAPI.copyFile(Environment,"AddTimeEntriesForEEPOSTCall.xlsx", "APIReportData.xlsx");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
