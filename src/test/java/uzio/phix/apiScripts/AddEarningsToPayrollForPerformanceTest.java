package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.AddAllEarningsToPayrollPage;
import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;

public class AddEarningsToPayrollForPerformanceTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReportAfterChangeinJob(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Environment,"AddAllEarningPOSTForPerformance", "2000EEPOST");
			function.cleanupExcelResult(Environment,"AddAllEarningPOSTForPerformance", "300EEPOST");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Addearning to Payroll for 300 and 2000EE Completed")
	public void postjobaddEarningDataToPayrollForPerformance(String Environment)
	{
		createNode("postjobaddEarningDataToPayrollForPerformance");
		try {
			
			AddAllEarningsToPayrollPage page=new AddAllEarningsToPayrollPage();
			page.postRequestaddEarningsfor2000EEperformance(Environment);
			page.postRequestaddEarningsfor300EEperformance(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable TO Addearning to Payroll for 300 and 2000EE  ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	

	@Parameters("Environment")
	@Test(priority = 3,description = " Copy Report Data  Completed")
	public void copyReportDataAfterChangeinJob(String Environment)
	{
		createNode("copyReportData");
		try {
			
			CommonFunctionRestAPI.copyFile(Environment,"AddAllEarningPOSTForPerformance.xlsx", "APIReportData.xlsx");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
