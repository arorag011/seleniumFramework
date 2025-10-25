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

public class GetAllCompanyDetailsPage extends APIBaseClass {
	
	
	
	public void getallCompanyDetails(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);

			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			//String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl,username);
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			String jsonData=function.getRequestByBatFile(Enviornment, "GetAllCompanyCommand.bat");
			String responsecode="";
			//String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			String expected=CommonFunctionRestAPI.readJsonFile(Enviornment, "CompanyDetailsTeamAdmin");
           
			if(jsonData.equals(expected))
			{
				responsecode="200";
				childTest.log(Status.PASS, MarkupHelper.createLabel("GetAll Earning API PASSED Sucessfully And Matched Both Json Data "+jsonData+" and "+expected+" ", ExtentColor.GREEN));
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "PASS");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+"  ", ExtentColor.GREEN));

			}
			else
			{
				responsecode="401";
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" GetAll Earning API FAILED  and Unable to compare Mismatched Both Json Data "+jsonData+" and "+expected+"", ExtentColor.RED));
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username, ExtentColor.GREEN));

			}
			
			
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
}
