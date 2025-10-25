package uzio.phix.apiScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.apiUtilitiesforTest.AddAllEarningsToPayrollPage;
import uzio.phix.utilities.APIBaseClass;

public class AddEarningsToPayrollTest extends APIBaseClass {


	
	@Parameters("Environment")
	@Test(priority = 1,description = " clean up old Report data Completed")
	public void cleanupReportAfterChangeinJob(String Environment)
	{
		createNode("cleanupReport");
		try {
			
			AddAllEarningsToPayrollPage page=new AddAllEarningsToPayrollPage();
			page.cleanupExcelResultForPOSTRequest(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
	@Parameters("Environment")
	@Test(priority = 2,description = " Addearning to Payroll Completed")
	public void postjobaddEarningDataToPayroll(String Environment)
	{
		createNode("postjobaddEarningDataToPayroll");
		try {
			
			AddAllEarningsToPayrollPage page=new AddAllEarningsToPayrollPage();
			page.postRequestaddEarningsToPayroll(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to  Addearning to Payroll  ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	

	@Parameters("Environment")
	@Test(priority = 3,description = " Copy Report Data  Completed")
	public void copyReportDataAfterChangeinJob(String Environment)
	{
		createNode("copyReportData");
		try {
			
			AddAllEarningsToPayrollPage page=new AddAllEarningsToPayrollPage();
			page.copyReport(Environment);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to copy Report data ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	
}
