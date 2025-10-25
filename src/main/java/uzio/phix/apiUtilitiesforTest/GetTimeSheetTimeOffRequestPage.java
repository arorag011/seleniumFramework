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

public class GetTimeSheetTimeOffRequestPage extends APIBaseClass {
	
	
	
	public void gettimeoffRequestforEmployees(String Enviornment,String xlsName,String subsheetName,String date,String timeOffType,String status)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			
			String datesplit[]=date.split("\\/");
			String timedata=map.get("EEId").get(0)+"?startDate="+datesplit[0]+"%2f"+datesplit[1]+"%2f"+datesplit[2]+"&endDate="+datesplit[0]+"%2f"+datesplit[1]+"%2f"+datesplit[2]+"&timeOffType="+timeOffType+"&status="+status+"&page=1&size=25";
					
					
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i)+"/"+timedata;
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
			String startDate="\"startDate\":\""+date+"\"";
			String endDate="\"endDate\":\""+date+"\"";
			String requestDate="\"requestDate\":\""+todayDate+"\"";
           
			if(jsonData.contains(status) && jsonData.contains(timeOffType) && jsonData.contains(startDate)
					
					&&jsonData.contains(endDate) && jsonData.contains(requestDate)
					)
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("fetched Time Off Request  Sucessfully PASSED  And Matched Both Json Data "+jsonData+"  ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" Unable to fetch Time Off Request  Sucessfully Failed  And Mismatched Both Json Data  "+jsonData+"", ExtentColor.RED));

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
	
	
	
	public void getsicktimeoffRequestforEmployees(String Enviornment,String xlsName,String subsheetName,String date,String timeOffType,String status)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			
			String datesplit[]=date.split("\\/");
			String timedata=map.get("EEId").get(1)+"?startDate="+datesplit[0]+"%2f"+datesplit[1]+"%2f"+datesplit[2]+"&endDate="+datesplit[0]+"%2f"+datesplit[1]+"%2f"+datesplit[2]+"&timeOffType="+timeOffType+"&status="+status+"&page=1&size=25";
					
					
			for(int i=1;i<2;i++)
			{
			
			String baseurl=map.get("API URI").get(i)+"/"+timedata;
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
			String startDate="\"startDate\":\""+date+"\"";
			String endDate="\"endDate\":\""+date+"\"";
			String requestDate="\"requestDate\":\""+todayDate+"\"";
           
			if(jsonData.contains(status) && jsonData.contains(timeOffType) && jsonData.contains(startDate)
					
					&&jsonData.contains(endDate) && jsonData.contains(requestDate)
					)
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("fetched Time Off Request  Sucessfully PASSED  And Matched Both Json Data "+jsonData+"  ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" Unable to fetch Time Off Request  Sucessfully Failed  And Mismatched Both Json Data  "+jsonData+"", ExtentColor.RED));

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
	
	
	public void getunPaidtimeoffRequestforEmployees(String Enviornment,String xlsName,String subsheetName,String date,String timeOffType,String status)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			
			String datesplit[]=date.split("\\/");
			String timedata=map.get("EEId").get(2)+"?startDate="+datesplit[0]+"%2f"+datesplit[1]+"%2f"+datesplit[2]+"&endDate="+datesplit[0]+"%2f"+datesplit[1]+"%2f"+datesplit[2]+"&timeOffType="+timeOffType+"&status="+status+"&page=1&size=25";
					
					
			for(int i=2;i<3;i++)
			{
			
			String baseurl=map.get("API URI").get(i)+"/"+timedata;
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
			String startDate="\"startDate\":\""+date+"\"";
			String endDate="\"endDate\":\""+date+"\"";
			String requestDate="\"requestDate\":\""+todayDate+"\"";
           
			if(jsonData.contains(status) && jsonData.contains(timeOffType) && jsonData.contains(startDate)
					
					&&jsonData.contains(endDate) && jsonData.contains(requestDate)
					)
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("fetched Time Off Request  Sucessfully PASSED  And Matched Both Json Data "+jsonData+"  ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" Unable to fetch Time Off Request  Sucessfully Failed  And Mismatched Both Json Data  "+jsonData+"", ExtentColor.RED));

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
