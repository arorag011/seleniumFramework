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

public class AddJobForEEPOSTRequestPage extends APIBaseClass {
	
	
	
	
	
	
	/**
	 * Summary: This method is used to post Request in Master Jobs
	 * API : /payroll/addJobInJobsMaster
	 */
	
	public void postRequestaddjobsinMaster(String Enviornment,String ExcelName,String SubsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String parameter=map.get("employeeIdentifier").get(i);
			String jsonData=map.get("jsonData").get(i);
			String responsecode=CommonFunctionRestAPI.postRequestwithParameter(enviornmentURL, baseurl, parameter,username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 1, responsecode);	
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
	
	public void postRequestaddDuplicatejobsinMaster(String Enviornment,String ExcelName,String SubsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("400"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,ExcelName, SubsheetName, i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public void cleanupExcelResultForPOSTRequest(String Enviornment,String ExcelName,String SubsheetName)
	{
		
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Enviornment,ExcelName, SubsheetName);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void copyReport(String Environment)
	{
		
		try {
			CommonFunctionRestAPI.copyFile(Environment,"MasterDupicateGETAndPOSTJOBS.xlsx", "APIReportData.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	

}
