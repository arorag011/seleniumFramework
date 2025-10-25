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

public class CompanyMastergetJobsMasterGetRequestScn5Page extends APIBaseClass {
	
	
	
	
	public void cleanupExcelResultForGETRequest(String Enviornment)
	{
		
		try {
			
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			function.cleanupExcelResult(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	/**
	 * Summary: This method is used to GET Request in Master Jobs
	 * API : /payroll/getJobsFromJobsMaster
	 */
	
	public void getJobsFromMasterAndValidateData(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","GETJobsAfterEditscn5Master");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=0;i<1;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, username, companyId);
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String key[]= {"jobName","jobCode","jobIdentifier"};
			Map<String, List<String>> getmapData=parseGetRequest(jsonData, key);
			System.out.println(getmapData);
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			Map<String, List<String>> xlsmap=readxlsParentGETdata(Enviornment);
			function.compareTwoMap(getmapData, xlsmap);
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	/**
	 * Summary: This method is used to GET Request in Master Jobs
	 * API : /payroll/getJobsFromJobsMaster
	 */
	
	public void getJobsFromChild1AndValidateData(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","GETJobsAfterEditscn5Master");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=1;i<2;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, username, companyId);
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String key[]= {"jobName","jobCode","jobIdentifier"};
			Map<String, List<String>> getmapData=parseGetRequest(jsonData, key);
			System.out.println(getmapData);
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			Map<String, List<String>> xlsmap=readxlschild1GETdata(Enviornment);
			function.compareTwoMap(getmapData, xlsmap);
			
			}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	/**
	 * Summary: This method is used to GET Request in Master Jobs
	 * API : /payroll/getJobsFromJobsMaster
	 */
	
	public void getJobsFromChild2AndValidateData(String Enviornment)
	{
		
		try {
			//String baseurl,String username,String companyId,String jsonData
			CommonFunctionRestAPI function=new CommonFunctionRestAPI();
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","GETJobsAfterEditscn5Master");
			String enviornmentURL=Reusables.APIPropReader("URL", Enviornment);
			for(int i=2;i<3;i++)
			{
			
			String baseurl=map.get("API URI").get(i);
			String username=map.get("APIKey").get(i);
			String companyId=map.get("CompanyId").get(i);
			
			String jsonData=CommonFunctionRestAPI.getRequest(enviornmentURL, baseurl, username, companyId);
			String responsecode=CommonFunctionRestAPI.mainResponseCode;
			String key[]= {"jobName","jobCode","jobIdentifier"};
			Map<String, List<String>> getmapData=parseGetRequest(jsonData, key);
			System.out.println(getmapData);
			if(responsecode.equals("200"))
			{
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 0, "PASS");	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 1, responsecode);	
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 4, jsonData);	

			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully done GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.GREEN));
			childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

			}
			else
			{
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 0, "FAIL");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 1, responsecode);	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "GETJobsAfterEditscn5Master", i+1, 4, jsonData);	

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to do GET Request and Response Code "+responsecode+" and json data "+jsonData+" ", ExtentColor.RED));
				childTest.log(Status.INFO, MarkupHelper.createLabel(" URI "+baseurl+" API Key "+username+" CompanyID "+companyId+" ", ExtentColor.GREEN));

				
			}
			
			CompanyMastergetJobsMasterGetRequestPage child2=new CompanyMastergetJobsMasterGetRequestPage();
			Map<String, List<String>> xlsmap=child2.readxlsChild2GETdata(Enviornment);
			function.compareTwoMap(getmapData, xlsmap);
			
			}
			
			
			
			
			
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
	
	
	
	public Map<String, String> getParentRequestXLSData(String Enviornment)
	{
		Map<String, String> map=new TreeMap<String,String>();
		try {
			Map<String, List<String>> xlsmap=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			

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
	
	public Map<String, String> getchild1RequestXLSData(String Enviornment)
	{
		Map<String, String> map=new TreeMap<String,String>();
		try {
			Map<String, List<String>> xlsmap=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			

			for(int i=3;i<5;i++)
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
	
	public Map<String, String> getchild2RequestXLSData()
	{
		Map<String, String> map=new TreeMap<String,String>();
		try {

			map.put("Primary Job", "001");
			map.put("Break", "000");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
		
		
		
		
	}
	
	
	
	public void getJobIndentifierFromDB(String Enviornment)
	{
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");

			String DBUrl=Reusables.DevPropReader("DBURL", Enviornment);
			String DBport=Reusables.DevPropReader("port", Enviornment);
			String DBSID=Reusables.DevPropReader("SID", Enviornment);
			String DBUserName=Reusables.DevPropReader("UserName", Enviornment);
			String DBPassword=Reusables.DevPropReader("Password", Enviornment);
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			for(int i=0;i<4;i++)
			{
			String query="select identifier from job_details where ein='"+map.get("CompanyId").get(i)+"' and job_name='"+map.get("jobName").get(i)+"' order by updated_date";
			String identifier=DBUtils.FetchColumnValue(query, "IDENTIFIER");
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 14, identifier);	

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void getJobIndentifierFromDBForUpdatedJobs(String Enviornment)
	{
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");

			String DBUrl=Reusables.DevPropReader("DBURL", Enviornment);
			String DBport=Reusables.DevPropReader("port", Enviornment);
			String DBSID=Reusables.DevPropReader("SID", Enviornment);
			String DBUserName=Reusables.DevPropReader("UserName", Enviornment);
			String DBPassword=Reusables.DevPropReader("Password", Enviornment);
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			for(int i=0;i<4;i++)
			{
				if(!(map.get("jobName_Updated").get(i).equals("NA")))
				{
			String query="select identifier from job_details where ein='"+map.get("CompanyId").get(i)+"' and job_name='"+map.get("jobName_Updated").get(i)+"' order by updated_date";
			String identifier=DBUtils.FetchColumnValue(query, "IDENTIFIER");
			ExcelUtils.setExcelAPISingleCellValue(Enviornment,"PayrollGETAndPOSTJOBS", "POSTJobsforScn5Master", i+1, 15, identifier);	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	public Map<String, List<String>> readxlsParentGETdata(String Enviornment)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
			for(int i=0;i<2;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName").get(i);
			String jobcode=map.get("jobCode").get(i);
			String jobidentifier=map.get("JobIdentifier").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			
			
			
			}
			Map<String, List<String>> updatedJobs=readxlsParentupdatedData(Enviornment);
			apimap.putAll(updatedJobs);
			Map<String, List<String>> defaultjobs=CommonFunctionRestAPI.createDefaultJobs(Enviornment);
			apimap.putAll(defaultjobs);
			
			} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	
	public Map<String, List<String>> readxlschild1GETdata(String Enviornment)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
			for(int i=2;i<4;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName").get(i);
			String jobcode=map.get("jobCode").get(i);
			String jobidentifier=map.get("JobIdentifier").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			
			
			
			}
			
			Map<String, List<String>> updatedJobs=readxlschild1updatedData(Enviornment);
			apimap.putAll(updatedJobs);
			Map<String, List<String>> defaultjobs=CommonFunctionRestAPI.createDefaultJobs(Enviornment);
			apimap.putAll(defaultjobs);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	public Map<String, List<String>> readxlsParentupdatedData(String Enviornment)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
			for(int i=0;i<1;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName_Updated").get(i);
			String jobcode=map.get("jobCode_Updated").get(i);
			String jobidentifier=map.get("JobIdentifier_ForUpdatedJobs").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			
			
			
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	
	public Map<String, List<String>> readxlschild1updatedData(String Enviornment)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
			for(int i=3;i<4;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName_Updated").get(i);
			String jobcode=map.get("jobCode_Updated").get(i);
			String jobidentifier=map.get("JobIdentifier_ForUpdatedJobs").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			
			
			
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	public Map<String, List<String>> readxlsChild2GETdata(String Enviornment)
	{
		Map<String, List<String>> apimap=new TreeMap<String, List<String>>();

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
			for(int i=5;i<7;i++)
			{
			List<String> list=new ArrayList<String>();
			String jobname=map.get("jobName").get(i);
			String jobcode=map.get("jobCode").get(i);
			String jobidentifier=map.get("JobIdentifier").get(i);
			
			list.add(jobcode);
			list.add(jobidentifier);
			apimap.put(jobname, list);
			
			
			
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return apimap;
		
	}
	
	
	
	

}
