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

public class CompanyMasterGETAndPOSTNegativeRequestPage extends APIBaseClass {
	
	
	
	
	
	
	/**
	 * Summary: This method is used to post Request in Master Jobs
	 * API : /payroll/addJobInJobsMaster
	 */
	
	public void negativePOSTRequest(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","NegativeTestingPOST");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<2;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("400") || responsecode.equals("401"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingPOST", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingPOST", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingPOST", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingPOST", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	/**
	 * Summary: This method is used to GET Request in Master Jobs
	 * API : /payroll/getJobsFromJobsMaster
	 */
	
	public void negativeGETRequest(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","NegativeTestingGET");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, username, companyId);
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			if(responsecode.equals("400") || responsecode.equals("401"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET", i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET", i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET", i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET", i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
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
			function.cleanupExcelResult(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingGET");
			function.cleanupExcelResult(Enviornment,"PayrollGETAndPOSTJOBS", "NegativeTestingPOST");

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
