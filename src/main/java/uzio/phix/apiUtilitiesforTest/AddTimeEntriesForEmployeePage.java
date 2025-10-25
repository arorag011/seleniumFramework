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

public class AddTimeEntriesForEmployeePage extends APIBaseClass {
	
	
	
	
	
	
	/**
	 * Summary: This method is used to Add employee's time entries directly into the time tracking system 
	 * API : /timetracking/timeEntries/addTimeEntriesForEmployee/{employeeUUID}

	 */
	
	public void postRequestaddtimeentriesForEE(String Enviornment,String ExcelName,String SubsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=map.get("Result").size()-1;i<map.get("Result").size();i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String parameter=map.get("employeeUUID").get(i);
			String jsonData=map.get("jsonData").get(i);
			jsonData=getJsonUpdateddata(jsonData);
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
	 * Summary: This method is used to Add employee's wrong time entries directly into the time tracking system 
	 * API : /timetracking/timeEntries/addTimeEntriesForEmployee/{employeeUUID}

	 */
	public void postRequestaddWrontimeentriesForEE(String Enviornment,String ExcelName,String SubsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<map.get("Result").size()-1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			jsonData=getJsonUpdateddata(jsonData);
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("400") || responsecode.equals("401")||responsecode.equals("402")||responsecode.equals("403")||responsecode.equals("404"))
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
	
	
	public static String getJsonUpdateddata(String josnactual)
	{
		String jsonupdated="";
		try {
			
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			String datecurrent=function.cuurrentDateMinusOneDays();
			//String datecurrent=ApplicationCommonFunction.getCurrentSystemDate();
			String date= "\"date\": \""+datecurrent+"\"";
			
			String s2[]=josnactual.split(",");
			
			for(int i=0;i<s2.length;i++)
			{
				
				if(i==1)
				{
					jsonupdated=jsonupdated+date+",";
				}
				else
				{
					jsonupdated=jsonupdated+s2[i];
					if(!(i==s2.length-1))
					{
						jsonupdated=jsonupdated+",";
					}
				}
			}
			
		} catch (Exception e) {
		e.printStackTrace();
		}
		return jsonupdated;
	}
	
	
	
	

}
