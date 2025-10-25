package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.GetAllCompanyClassesPage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class GetAllCompanyClassesTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReport(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Environment,"GetAllCompanyClasses","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Get All Compmany Classes Completed")
	public void getAllCompanyclasses(String Environment)
	{
		createNode("getAllCompanyclasses");
		try {
			
			GetAllCompanyClassesPage page=new GetAllCompanyClassesPage();
			page.getallCompanyClases(Environment,"GetAllCompanyClasses","GETSc1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Get All Company Classes ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	@Parameters("Environment")
	@Test(priority = 3)
	public void copyReportDataFile(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CommonFunctionRestAPI.copyFile(Environment,"GetAllCompanyClasses.xlsx", "APIReportData.xlsx");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}
	
	
}
