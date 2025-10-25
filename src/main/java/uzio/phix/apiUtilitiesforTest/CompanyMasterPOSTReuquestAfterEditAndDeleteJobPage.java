package uzio.phix.apiUtilitiesforTest;

import java.util.List;
import java.util.Map;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;

public class CompanyMasterPOSTReuquestAfterEditAndDeleteJobPage extends APIBaseClass {
	
	
	
	
	
	
	/**
	 * Summary: This method is used to post Request in Master Jobs
	 * API : /payroll/addJobInJobsMaster
	 */
	
	public void postRequestaddParentjobsinMaster(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<2;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	/**
	 * Summary: This method is used to post Request in Master Jobs
	 * API : /payroll/addJobInJobsMaster
	 */
	
	public void postRequestaddChild1jobsinMaster(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=2;i<4;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	public void cleanupExcelResultForPOSTRequest(String Enviornment)
	{
		
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void copyReport(String Environment)
	{
		
		try {
			CommonFunctionRestAPI.copyFile(Environment,"PayrollGETAndPOSTJOBS.xlsx", "APIReportData.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	

}
