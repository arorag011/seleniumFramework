package uzio.phix.apiUtilitiesforTest;

import java.util.List;
import java.util.Map;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.CommonFunctionRestAPI;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;

public class GetUpdatedEmployeesGetRequestPage extends APIBaseClass {
	
	
	
	public void getUpdatedaddedEmployees(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			List<String> time=ApplicationCommonFunction.getCurrentUtcDateTime();
			String timedata=time.get(0)+"T"+time.get(1)+"%3A"+time.get(2)+"%3A"+time.get(3).split("\\.")[0]+"Z"+"?changeType=added&page=1&size=25";
			
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i)+"/"+timedata;
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			String expected1="Va-001";
			String expected2=time.get(0);
           
			if(jsonData.contains(expected1) && jsonData.contains(expected2))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("GetUpdated EEs Details PASSED Sucessfully And Matched Both Json Data "+jsonData+"  ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" GetUpdated EEs Details FAILED  and Unable to compare Mismatched Both Json Data "+jsonData+"", ExtentColor.RED));

			}
			
			
			
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	public void getUpdatedupdatedEmployees(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			List<String> time=ApplicationCommonFunction.getCurrentUtcDateTime();
			String timedata=time.get(0)+"T"+time.get(1)+"%3A"+time.get(2)+"%3A"+time.get(3)+"Z"+"?changeType=updated&page=1&size=25";
			
			for(int i=1;i<2;i++)
			{
			
			String baseurl=map.get("API URI").get(i)+"/"+timedata;
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			String expected1="Va-001";
			String expected2=time.get(0);
           
			if(jsonData.contains(expected1) && jsonData.contains(expected2))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("GetUpdated EEs Details PASSED Sucessfully And Matched Both Json Data "+jsonData+"  ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" GetUpdated EEs Details FAILED  and Unable to compare Mismatched Both Json Data "+jsonData+"", ExtentColor.RED));

			}
			
			
			
			
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public void getUpdateddeletedEmployees(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			List<String> time=ApplicationCommonFunction.getCurrentUtcDateTime();
			String timedata=time.get(0)+"T"+time.get(1)+"%3A"+time.get(2)+"%3A"+time.get(3)+"Z"+"?changeType=deleted&page=1&size=25";
			
			for(int i=2;i<3;i++)
			{
			
			String baseurl=map.get("API URI").get(i)+"/"+timedata;
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			String expected1="Va-001";
			String expected2=time.get(0);
           
			if(jsonData.contains(expected1) && jsonData.contains(expected2))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("GetUpdated EEs Details PASSED Sucessfully And Matched Both Json Data "+jsonData+"  ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" GetUpdated EEs Details FAILED  and Unable to compare Mismatched Both Json Data "+jsonData+"", ExtentColor.RED));

			}
			
			
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public void copyReport(String Environment)
	{
		
		try {
			CommonFunctionRestAPI.copyFile(Environment,"GetAllEarningForER.xlsx", "APIReportData.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
