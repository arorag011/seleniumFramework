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

public class GetEmployeeEEUUIDFutureValuePage extends APIBaseClass {
	
	
	
	public void getallEEUUIDInfoFutureValue(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);

			for(int i=0;i<6;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String futurevalue=map.get("eeUUID").get(i)+"/"+map.get("futurevalue").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,futurevalue,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			String expected=map.get("Base Response").get(i);
			
			if(jsonData.equals(expected))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("GetAll Employee Future Value PASSED Sucessfully And Matched Both Json Data "+jsonData+" and "+expected+" ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" GetAll Employee Future Value API FAILED  and Unable to compare Mismatched Both Json Data "+jsonData+" and "+expected+"", ExtentColor.RED));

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
	
	
}
