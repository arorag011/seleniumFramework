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

public class AddAllEarningsToPayrollPage extends APIBaseClass {
	
	
	
	
	
	
	/**
	 * Summary: This method is used to post Request in Master Jobs
	 * API : /payroll/addJobInJobsMaster
	 */
	
	public void postRequestaddEarningsToPayroll(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","POSTSc1");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<4;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			jsonData=jsonData.replace("StartDateValue", map.get("StartDate").get(i)).replace("EndDateValue", map.get("EndDate").get(i));
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "POSTSc1", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "POSTSc1", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "POSTSc1", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "POSTSc1", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	public void negativeRequestaddEarningsToPayroll(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","NegativePOSTRequest");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<4;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			jsonData=jsonData.replace("StartDateValue", map.get("StartDate").get(i)).replace("EndDateValue", map.get("EndDate").get(i));
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("400"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativePOSTRequest", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativePOSTRequest", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativePOSTRequest", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativePOSTRequest", i+1, 1, responsecode);	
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
			function.cleanupExcelResult(Enviornment,"AddAllEarningForER", "POSTSc1");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void copyReport(String Environment)
	{
		
		try {
			CommonFunctionRestAPI.copyFile(Environment,"AddAllEarningForER.xlsx", "APIReportData.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void postRequestNegaiveEarningsToPayroll(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","NegativeSalaryPOST");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			jsonData=jsonData.replace("StartDateValue", map.get("StartDate").get(i)).replace("EndDateValue", map.get("EndDate").get(i));
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativeSalaryPOST", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativeSalaryPOST", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativeSalaryPOST", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "NegativeSalaryPOST", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public void postRequestPositiveEarningsToPayroll(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			//CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","PositiveSalaryPOST");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=map.get("jsonData").get(i);
			jsonData=jsonData.replace("StartDateValue", map.get("StartDate").get(i)).replace("EndDateValue", map.get("EndDate").get(i));
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "PositiveSalaryPOST", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "PositiveSalaryPOST", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "PositiveSalaryPOST", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningForER", "PositiveSalaryPOST", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	
	
	
	
	
	public void postRequestaddEarningsfor300EEperformance(String Enviornment)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningPOSTForPerformance","300EEPOST");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=CommonFunctionRestAPI.ReadJSONDataAsString(Enviornment, "300EE Request");
			jsonData=jsonData.replace("StartDateValue", map.get("StartDate").get(i)).replace("EndDateValue", map.get("EndDate").get(i));
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "300EEPOST", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "300EEPOST", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "300EEPOST", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "300EEPOST", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));
				
			}
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	
	public void postRequestaddEarningsfor2000EEperformance(String Enviornment)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningPOSTForPerformance","2000EEPOST");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String jsonData=CommonFunctionRestAPI.ReadJSONDataAsString(Enviornment, "2000EE Request");
			jsonData=jsonData.replace("StartDateValue", map.get("StartDate").get(i)).replace("EndDateValue", map.get("EndDate").get(i));
			System.out.println(jsonData);
			String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, baseurl, username, companyId, jsonData);
			
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "2000EEPOST", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "2000EEPOST", i+1, 1, responsecode);	
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "2000EEPOST", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"AddAllEarningPOSTForPerformance", "2000EEPOST", i+1, 1, responsecode);	
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));
				
			}
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}	
	
	

}
