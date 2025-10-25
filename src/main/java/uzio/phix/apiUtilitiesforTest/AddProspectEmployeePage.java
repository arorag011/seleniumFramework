package uzio.phix.apiUtilitiesforTest;

import java.util.List;
import java.util.Map;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.CommonFunctionRestAPI;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;

public class AddProspectEmployeePage  extends APIBaseClass {
	private String className = "";
	private String workLocationName= "";

	public void postRequestAddProspect(String Environment,String ExcelName,String SubsheetName)
	{

		try {
			ApplicationCommonFunction common = new ApplicationCommonFunction();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Environment);
			for(int i=0;i<1;i++)
			{

				String apiurl=map.get("API URI").get(i);
				String username=map.get("APIKey").get(i);
				String companyId=map.get("CompanyId").get(i);
				String prospectId = Integer.toString(common.generateRandomNumber());
				String jsonData=map.get("jsonData").get(i).
						replace("empid", prospectId).
						replace("User", "User"+prospectId).
						replace("today", ApplicationCommonFunction.getCurrentSystemDate()).
						replace("automationprospect@email.com", "automationprospect"+prospectId+"@email.com").
						replace("123456789", Integer.toString(ApplicationCommonFunction.generateNineDigitRandomNumber()));				
				String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL, 
						apiurl, 
						username, 
						companyId, 
						jsonData);
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				if(responsecode.equals("200"))
				{
					if(DBUtils.FetchColumnValue("select ein from employer_organization where id in (select employer_organization_id from prospect_employee where email = 'automationprospect"+prospectId+"@email.com')", "EIN").equalsIgnoreCase(companyId)) {
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "PASS");
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);	
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done POST Request and Response Code "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
						childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+apiurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));
						className= DBUtils.FetchColumnValue("select Name from sb_segment where ID in (select segment_id from prospect_employee where email = 'automationprospect"+prospectId+"@email.com')","Name");	
						workLocationName=DBUtils.FetchColumnValue("select work_location from prospect_employee where email = 'automationprospect"+prospectId+"@email.com'","work_location");
					}else {
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "FAIL");
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Prospect not created check by login or check if the table name updated in the DB", ExtentColor.RED));
					}
				}
				else
				{
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);	
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do POST Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
					childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+apiurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void verifyClassId(String Environment,String ExcelName,String SubsheetName) {

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,ExcelName,SubsheetName);
			if(className.equalsIgnoreCase(map.get("ClassName").get(0))) {
				ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, 1, 0, "PASS");	
				childTest.log(Status.PASS, MarkupHelper.createLabel("Class Name fetched: "+className+" and expected class name is: "+map.get("ClassName").get(0), ExtentColor.GREEN));	
			}else {
				ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, 1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, 1, 1, "");	

			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void verifyWorkLocationName(String Environment,String ExcelName,String SubsheetName) {
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,ExcelName,SubsheetName);
			if(workLocationName.equalsIgnoreCase(map.get("WorkLocationName").get(0))) {
				ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, 1, 0, "PASS");	
				childTest.log(Status.PASS, MarkupHelper.createLabel("Id fetched: "+workLocationName+" and expected is: "+map.get("WorkLocationName").get(0), ExtentColor.GREEN));	
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void verifyPostingRequestWithoutFirstAndLastName(String Environment,String ExcelName,String SubsheetName) {
		try {
			ApplicationCommonFunction common = new ApplicationCommonFunction();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Environment);
			for(int i=0;i<1;i++)
			{

				String apiurl=map.get("API URI").get(i);
				String username=map.get("APIKey").get(i);
				String companyId=map.get("CompanyId").get(i);
				String prospectId = Integer.toString(common.generateRandomNumber());
				String jsonData=map.get("jsonData").get(i).
						replace("empid", prospectId).
						replace("today", ApplicationCommonFunction.getCurrentSystemDate()).
						replace("automationprospect@email.com", "automationprospect"+prospectId+"@email.com").
						replace("123456789", Integer.toString(ApplicationCommonFunction.generateNineDigitRandomNumber()));
				String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL,apiurl,username,companyId,jsonData);
				if(responsecode.equals("400"))
				{	
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);	
					childTest.log(Status.PASS, MarkupHelper.createLabel("Post request was sent with invalid data in first name and last name hence this is exepcted code: "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
					childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+apiurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));
					if(CommonFunctionRestAPI.mainResponse.contains("Enter a valid last name")&&CommonFunctionRestAPI.mainResponse.contains("Enter a valid first name")) {
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "PASS");	
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 3, CommonFunctionRestAPI.mainResponse);
						childTest.log(Status.PASS, MarkupHelper.createLabel("Error is expected, see the API response: "+CommonFunctionRestAPI.mainResponse, ExtentColor.GREEN));

					}else {
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 3, CommonFunctionRestAPI.mainResponse);
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Incorrect error message see the API response: "+CommonFunctionRestAPI.mainResponse, ExtentColor.RED));

					}
				}
				else
				{
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);	
					childTest.log(Status.FAIL, MarkupHelper.createLabel("First name and last name are not mandatory anymore as the status code is: "+responsecode+" while the json data is "+jsonData+" ", ExtentColor.RED));
					childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+apiurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				}

			}

		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void verifyPostingWithoutHireDateAndPersonalEmail(String Environment,String ExcelName,String SubsheetName) {
		try {
			ApplicationCommonFunction common = new ApplicationCommonFunction();
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,ExcelName,SubsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Environment);
			for(int i=0;i<1;i++)
			{

				String apiurl=map.get("API URI").get(i);
				String username=map.get("APIKey").get(i);
				String companyId=map.get("CompanyId").get(i);
				String prospectId = Integer.toString(common.generateRandomNumber());
				String jsonData=map.get("jsonData").get(i).
						replace("empid", prospectId).
						replace("123456789", Integer.toString(ApplicationCommonFunction.generateNineDigitRandomNumber()));
				String responsecode=CommonFunctionRestAPI.postRequestwithoutParameter(enviornmentURL,apiurl,username,companyId,jsonData);
				if(responsecode.equals("400"))
				{	
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);	
					childTest.log(Status.PASS, MarkupHelper.createLabel("Post request was sent with blank hire and personal email id date hence this is exepcted code: "+responsecode+"  and json data "+jsonData+"  ", ExtentColor.GREEN));
					childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+apiurl+"   API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));
					if(CommonFunctionRestAPI.mainResponse.contains("Date of hire is not valid")&&CommonFunctionRestAPI.mainResponse.contains("Personal Email is not valid")) {
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "PASS");	
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 3, CommonFunctionRestAPI.mainResponse);
						childTest.log(Status.PASS, MarkupHelper.createLabel("Error is expected, see the API response: "+CommonFunctionRestAPI.mainResponse, ExtentColor.GREEN));

					}else {
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
						ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 3, CommonFunctionRestAPI.mainResponse);
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Incorrect error message see the API response: "+CommonFunctionRestAPI.mainResponse, ExtentColor.RED));

					}
				}
				else
				{
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 0, "FAIL");	
					ExcelUtils.setExcelAPISingleCellValue(Environment,ExcelName, SubsheetName, i+1, 1, responsecode);	
					childTest.log(Status.FAIL, MarkupHelper.createLabel("personal email and date of hire are not mandatory anymore or something went wrong, as the status code is: "+responsecode+" while the json data is "+jsonData+" ", ExtentColor.RED));
					childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+apiurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				}

			}

		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
