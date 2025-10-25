package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.AddProspectEmployeePage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class AddProspectEmployeeTest extends APIBaseClass {
	
	AddProspectEmployeePage page=new AddProspectEmployeePage();
	@Parameters("Environment")
	@Test(priority = 1, description = "Add Prospect employee with all valid values")
	public void addProspectSc1(String Environment)
	{
		createNode("addProspectSc1");
		try {			
			page.postRequestAddProspect(Environment,"AddProspectAPI","PostSc1");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add prospect for the employee", ExtentColor.RED));
			e.printStackTrace();
		}

	}
	@Parameters("Environment")
	@Test(priority = 2, description = "Add Prospect with a valid class and verify if it is tagged with the employee or not.")
	public void addProspectSc2(String Environment) {
		createNode("addProspectSc2");
		try {
			
			
			page.verifyClassId(Environment,"AddProspectAPI","PostSc2&3");;

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add prospect for the employee", ExtentColor.RED));
			e.printStackTrace();
		}
		
	}
	@Parameters("Environment")
	@Test(priority = 3, description = "Add Prospect with a valid work location and verify if it is tagged with the employee or not.")
	public void addProspectSc3(String Environment) {
		createNode("addProspectSc3");
		try {			
			page.verifyWorkLocationName(Environment,"AddProspectAPI","PostSc2&3");;

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add prospect for the employee", ExtentColor.RED));
			e.printStackTrace();
		}
		
	}
	@Parameters("Environment")
	@Test(priority = 4, description = "Verify prospect addition without first and last name")
	public void addProspectSc4(String Environment) {
		createNode("addProspectSc4");
		try {			
			page.verifyPostingRequestWithoutFirstAndLastName(Environment,"AddProspectAPI","PostSc4");;

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add prospect for the employee", ExtentColor.RED));
			e.printStackTrace();
		}
		
	}
	@Parameters("Environment")
	@Test(priority = 5, description = "Verify prospect addition without Hire Date and personal email")
	public void addProspectSc5(String Environment) {
		createNode("addProspectSc5");
		try {			
			page.verifyPostingWithoutHireDateAndPersonalEmail(Environment,"AddProspectAPI","PostSc5");;

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to add prospect for the employee", ExtentColor.RED));
			e.printStackTrace();
		}
		
	}
	@Parameters("Environment")
	@Test(priority = 6,description = " Copy Report Data  Completed")
	public void copyReportData(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CommonFunctionRestAPI.copyFile(Environment,"AddProspectAPI.xlsx", "APIReportData.xlsx");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
}
