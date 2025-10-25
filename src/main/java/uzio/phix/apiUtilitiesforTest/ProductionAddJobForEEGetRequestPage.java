package uzio.phix.apiUtilitiesforTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.APIBaseClass;
import uzio.phix.utilities.CommonFunctionRestAPI;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;

public class ProductionAddJobForEEGetRequestPage extends APIBaseClass {
	
	
	
	public void getJobsFromMasterAndValidateData(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);

			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String parameter=map.get("employeeIdentifier").get(i);
			String expecteddata=map.get("EEJob_BaseData").get(i);
			String hourly=map.get("Hourly").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, parameter,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			
			
			String key[]= {"jobName","jobCode","jobIdentifier","hourlyPayRate"};
			Map<String, List<String>> actualmapData=parseGetRequest(jsonData, key);
			System.out.println(actualmapData);
			List<String> listactualupdated=new ArrayList<>();
			String keyactual="";
			for(Map.Entry<String, List<String>> data:actualmapData.entrySet())
			{
				listactualupdated=data.getValue();
				keyactual=data.getKey();
				
			}
			
			listactualupdated.remove(1);
			actualmapData.clear();
			actualmapData.put(keyactual, listactualupdated);
			Map<String, List<String>> expectedmapData=parseGetRequest(expecteddata, key);
			System.out.println(expectedmapData);
			Map<String, List<String>> datamap=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,"deleteJob");

			List<String> list1=new ArrayList<String>();
			list1.add(map.get("jobCode").get(i));
			list1.add(hourly);
			expectedmapData.put(datamap.get("jobName").get(0), list1);
			
			
			if(actualmapData.equals(expectedmapData))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Matched Both Json Data "+actualmapData+" and "+expectedmapData+" ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" Unable to compare Mismatched Both Json Data "+actualmapData+" and "+expectedmapData+"", ExtentColor.RED));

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
	
	public void getJobsFromMasterAndValidateDataSc5(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);

			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			String parameter=map.get("employeeIdentifier").get(i);
			String expecteddata=map.get("EEJob_BaseData").get(i);
			String hourly=map.get("Hourly").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, parameter,username, companyId);
			
			
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			
			
			
			String key[]= {"jobName","jobCode","jobIdentifier","hourlyPayRate"};
			Map<String, List<String>> actualmapData=parseGetRequest(jsonData, key);
			System.out.println(actualmapData);
			
			Map<String, List<String>> actualmapDataupdated=new TreeMap<String, List<String>>();
			
			for(Map.Entry<String, List<String>> map1:actualmapData.entrySet())
			{
				
				String s1=map1.getKey();
				List<String> list1=map1.getValue();
				list1.remove(1);
				actualmapDataupdated.put(s1, list1);
				
			}
			
			Map<String, List<String>> expectedmapData=parseGetRequest(expecteddata, key);
			System.out.println(expectedmapData);
			Map<String, List<String>> datamap=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,"deleteJob");

			//String identifer1=getJobIndentifierFromDB(Enviornment, xlsName, subsheetName,datamap.get("jobName").get(1));
			List<String> list1=new ArrayList<String>();
			list1.add(map.get("jobCode").get(i));
			
			list1.add(hourly);
			expectedmapData.put(datamap.get("jobName").get(1), list1);
			if(actualmapDataupdated.equals(expectedmapData))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Matched Both Json Data "+actualmapData+" and "+expectedmapData+" ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" Unable to compare Mismatched Both Json Data "+actualmapData+" and "+expectedmapData+"", ExtentColor.RED));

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
	
	
	
	
	public String getJobIndentifierFromDB(String Enviornment,String xlsName,String subSheetName,String jobName)
	{
		String identifier="";
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subSheetName);

			String DBUrl=Reusables.DevPropReader("DBURL", Enviornment);
			String DBport=Reusables.DevPropReader("port", Enviornment);
			String DBSID=Reusables.DevPropReader("SID", Enviornment);
			String DBUserName=Reusables.DevPropReader("UserName", Enviornment);
			String DBPassword=Reusables.DevPropReader("Password", Enviornment);
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			for(int i=0;i<1;i++)
			{
			String query="select identifier from job_details where ein='"+map.get("CompanyId").get(i)+"' and job_name='"+jobName+"' order by updated_date";
			 identifier=DBUtils.FetchColumnValue(query, "IDENTIFIER");
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subSheetName, i+1, 19, identifier);	

			}
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return identifier;
		
		
	}
	
	public static Map<String, List<String>> createDefaultJobs(String Enviornment)
	{
		
		Map<String, List<String>> mapdata=new TreeMap<>();
		try {
			
			String jobNames[]= {"Break","Primary Job"};
			String jobCodes[]= {"000","001"};
			String jobidentifier[]= {"c3c3f91c-93e9-72c2-e053-0100007f59da","c3c3f91c-93ea-72c2-e053-0100007f59da"};
			for(int i=0;i<jobNames.length;i++)
			{
				List<String> list=new ArrayList<>();
			
			list.add(jobCodes[i]);
			list.add(jobidentifier[i]);
			mapdata.put(jobNames[i], list);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;
		
	}
	
	
	
	public void cleanupExcelResultForGETRequest(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Enviornment,xlsName, subsheetName);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	public void copyReport(String Environment)
	{
		
		try {
			CommonFunctionRestAPI.copyFile(Environment,"EELevelGETAndPOSTJOBS.xlsx", "APIReportData.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	public static Map<String, List<String>> parseGetRequest(String responsebody,String[] key)
	{
		Map<String, List<String>> map=new TreeMap<String,List<String>>();
		
		try {
			JSONArray array=new JSONArray(responsebody);
			for(int i=0;i<array.length();i++)
			{

				String mapkeydata="";
				List<String> mapvalue=new ArrayList<>();
				for(int k=0;k<key.length;k++)
				{
				JSONObject jsonobj=array.getJSONObject(i);
				Object value= jsonobj.get(key[k]);
				String data=value.toString();
				if(k==0)
				{
					mapkeydata=data;
				}
				else
				{
					mapvalue.add(data);
				}
				
			}
				map.put(mapkeydata, mapvalue);
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;

	}
	
	
	
	public Map<String, String> getParentRequestXLSData(String Enviornment,String xlsName,String subsheetName)
	{
		Map<String, String> map=new TreeMap<String,String>();
		try {
			Map<String, List<String>> xlsmap=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			

			for(int i=0;i<3;i++)
			{
			map.put(xlsmap.get("jobCode").get(i), xlsmap.get("jobName").get(i));
			}
			map.put("Primary Job", "001");
			map.put("Break", "000");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
		
		
		
		
	}
	
	
	
	
	public Map<String, List<String>> readxlsParentGETdata(String Enviornment,String xlsName,String subsheetName)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			for(int i=0;i<1;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName").get(i);
			String jobcode=map.get("jobCode").get(i);
			String jobidentifier=map.get("JobIdentifier").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			
			}
			Map<String, List<String>> primarymap=CommonFunctionRestAPI.createDefaultJobs(Enviornment);
			apimap.putAll(primarymap);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	
	
	
	
	public Map<String, List<String>> readxlschild1GETdata(String Enviornment,String xlsName,String subSheetName)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subSheetName);
			for(int i=3;i<6;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName").get(i);
			String jobcode=map.get("jobCode").get(i);
			String jobidentifier=map.get("JobIdentifier").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			}
			Map<String, List<String>> primarymap=CommonFunctionRestAPI.createDefaultJobs(Enviornment);
			apimap.putAll(primarymap);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	public Map<String, List<String>> readxlsChild2GETdata(String Enviornment)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			apimap=CommonFunctionRestAPI.createDefaultJobs(Enviornment);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	public void getJobsFromMasterData(String Enviornment,String xlsName,String subsheetName)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI Master").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, username, companyId);
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String key[]= {"jobName","jobCode","jobIdentifier"};
			Map<String, List<String>> getmapData=parseGetRequest(jsonData, key);
			System.out.println(getmapData);
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 11, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 12, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 13, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 11, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 12, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 13, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			Thread.sleep(7000);
			Map<String, List<String>> xlsmap=readxlsParentGETdata(Enviornment,xlsName,subsheetName);
			
			
			Map<String, List<String>> actualmap=new TreeMap<String, List<String>>();
			Map<String, List<String>> expectedmap=new TreeMap<String, List<String>>();

			String actualkey="";
			List<String> actualList=new ArrayList<String>();
			
			String expectedkey="";
			List<String> expectedList=new ArrayList<String>();
			
			for(Map.Entry<String, List<String>> actual:getmapData.entrySet())
			{
				actualkey=actual.getKey();
				actualList=actual.getValue();
				actualList.remove(1);
				actualmap.put(actualkey, actualList);
				
			}
			for(Map.Entry<String, List<String>> exected:xlsmap.entrySet())
			{
				expectedkey=exected.getKey();
				expectedList=exected.getValue();
				expectedList.remove(1);
				expectedmap.put(expectedkey, expectedList);
				
			}
			
			
			function.compareTwoMap(actualmap, expectedmap);
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	

}
