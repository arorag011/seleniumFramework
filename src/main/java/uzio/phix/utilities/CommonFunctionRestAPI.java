package uzio.phix.utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.io.FileUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;


public class CommonFunctionRestAPI extends APIBaseClass{


	public static String mainResponseCode="";
	public static String mainResponse="";
	
	/**
	 * This Method is used to parse Json Array Data
	 * @param responsebody
	 * @param key
	 * @return
	 */

	public static String parseJsonArray(String responsebody,String key)
	{

		String name="";
		try {
			JSONArray array=new JSONArray(responsebody);
			for(int i=0;i<array.length();i++)
			{

				JSONObject jsonobj=array.getJSONObject(i);
				Object value= jsonobj.get(key);
				name=value.toString();
				System.out.println(key+" ==> "+value);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return name;

	}

	/**
	 * This Method is used to fetched the list of response corresponding Key 
	 * @param responsebody
	 * @param key
	 * @return
	 */
	public static List<String> parseJsonArrayData(String responsebody,String key)
	{
		List<String> list=new ArrayList<>();


		try {
			JSONArray array=new JSONArray(responsebody);
			for(int i=0;i<array.length();i++)
			{

				JSONObject jsonobj=array.getJSONObject(i);
				Object value= jsonobj.get(key);
				list.add(value.toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}



	/**
	 * final String POST_PARAMS = "{\r\n"
					+ "  \"hourlyPayRate\": 10,\r\n"
					+ "  \"jobCode\": \"sh101\",\r\n"
					+ "  \"jobIdentifier\": \"j\",\r\n"
					+ "  \"jobName\": \"secoond\"\r\n"
					+ "}";
	 * 
	 * @param POST_PARAMS
	 */
	public static String postRequestwithParameter(String baseurl,String apiurl,String parameter,String username,String companyId,String jsonData) {

		String responseCodeValue="";

		try {

			String requesturl=baseurl+apiurl+"/"+parameter;
			System.out.println(jsonData);
			URL obj = new URL(requesturl);
			HttpURLConnection postConnection = (HttpURLConnection) obj.openConnection();
			postConnection.setRequestMethod("POST");
			String password="";
			postConnection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			postConnection.setRequestProperty("companyId", companyId);
			postConnection.setRequestProperty("Content-Type", "application/json");


			postConnection.setDoOutput(true);
			OutputStream os = postConnection.getOutputStream();
			os.write(jsonData.getBytes());
			os.flush();
			os.close();


			int responseCode = postConnection.getResponseCode();
			System.out.println("POST Response Code :  " + responseCode);
			responseCodeValue=String.valueOf(responseCode);

			if (responseCode == HttpURLConnection.HTTP_CREATED) { 
				BufferedReader in = new BufferedReader(new InputStreamReader(
						postConnection.getInputStream()));
				String inputLine;
				StringBuffer response = new StringBuffer();

				while ((inputLine = in .readLine()) != null) {
					response.append(inputLine);
				}

				in .close();

				System.out.println(response.toString());
			} 

			else {

				System.out.println("POST Request Completed");
			}

		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return responseCodeValue;
	}


	/**
	 * final String POST_PARAMS = "{\r\n"
					+ "  \"hourlyPayRate\": 10,\r\n"
					+ "  \"jobCode\": \"sh101\",\r\n"
					+ "  \"jobIdentifier\": \"j\",\r\n"
					+ "  \"jobName\": \"second\"\r\n"
					+ "}";
	 * 
	 * @param POST_PARAMS
	 * username--> API Key
	 * Company Id--> EIN 
	 */
	public static String postRequestwithoutParameter(String baseurl,String apiurl,String username,String companyId,String jsonData) {

		String responseCodeValue="";

		try {

			String requesturl=baseurl+apiurl;
			System.out.println(jsonData);
			URL obj = new URL(requesturl);
			HttpURLConnection postConnection = (HttpURLConnection) obj.openConnection();
			postConnection.setRequestMethod("POST");
			String password="";
			postConnection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			postConnection.setRequestProperty("companyId", companyId);
			postConnection.setRequestProperty("Content-Type", "application/json");


			postConnection.setDoOutput(true);
			OutputStream os = postConnection.getOutputStream();
			os.write(jsonData.getBytes());
			os.flush();
			os.close();


			int responseCode = postConnection.getResponseCode();
			responseCodeValue=String.valueOf(responseCode);
			System.out.println("POST Response Code :  " + responseCode);
			if (responseCode == HttpURLConnection.HTTP_CREATED) { 
				BufferedReader in = new BufferedReader(new InputStreamReader(
						postConnection.getInputStream()));
				String inputLine;
				StringBuffer response = new StringBuffer();

				while ((inputLine = in .readLine()) != null) {
					response.append(inputLine);
				}

				in .close();
				mainResponse=response.toString();
			} else if(responseCode == HttpURLConnection.HTTP_BAD_REQUEST) {
				BufferedReader in = new BufferedReader(new InputStreamReader(
						postConnection.getErrorStream()));
				String inputLine;
				StringBuffer response = new StringBuffer();

				while ((inputLine = in .readLine()) != null) {
					response.append(inputLine);
				}

				in .close();
				mainResponse=response.toString();
			}

			else {
				
				System.out.println("POST Operation done!!");
			}

		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return responseCodeValue;
	}


	/**
	 * This method is used to get the data by Get Request
	 * @param apiurl
	 * @param username
	 * @param companyId 
	 * @return
	 */

	public static String getRequest(String baseurl,String apiurl,String username,String companyId) {
		String mainresult="";
		try {
			String requesturl=baseurl+apiurl;
			URL urlForGetRequest = new URL(requesturl);
			String readLine = null;
			HttpURLConnection conection = (HttpURLConnection) urlForGetRequest.openConnection();
			conection.setRequestMethod("GET");
			String password="";
			conection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			conection.setRequestProperty("companyId", companyId);
			conection.setRequestProperty("Content-Type", "application/json");

			int responseCode = conection.getResponseCode();
			
			mainResponseCode=String.valueOf(responseCode);
			if (responseCode == HttpURLConnection.HTTP_OK) {
				BufferedReader in = new BufferedReader(
						new InputStreamReader(conection.getInputStream()));
				StringBuffer response = new StringBuffer();
				while ((readLine = in .readLine()) != null) {

					response.append(readLine);
				} 

				in .close();
				System.out.println(responseCode);
				mainresult=response.toString();
			} 

			else {

				System.out.println("GET Request done!!");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return mainresult;

	}

	
	
	
	
	public static String getRequest(String baseurl,String apiurl,String username) {
		String mainresult="";
		try {
			String requesturl=baseurl+apiurl;
			URL urlForGetRequest = new URL(requesturl);
			String readLine = null;
			HttpURLConnection conection = (HttpURLConnection) urlForGetRequest.openConnection();
			conection.setRequestMethod("GET");
			String password="";
			conection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			conection.setRequestProperty("Content-Type", "application/json");

			int responseCode = conection.getResponseCode();
			
			mainResponseCode=String.valueOf(responseCode);
			if (responseCode == HttpURLConnection.HTTP_OK) {
				BufferedReader in = new BufferedReader(
						new InputStreamReader(conection.getInputStream()));
				StringBuffer response = new StringBuffer();
				while ((readLine = in .readLine()) != null) {

					response.append(readLine);
				} 

				in .close();
				System.out.println(responseCode);
				mainresult=response.toString();
			} 

			else {

				System.out.println("GET Request done!!");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return mainresult;

	}



	public static String getRequest(String baseurl,String apiurl,String parameter,String username,String companyId) {
		String mainresult="";
		try {
			String requesturl=baseurl+apiurl+"/"+parameter;
			URL urlForGetRequest = new URL(requesturl);
			String readLine = null;
			HttpURLConnection conection = (HttpURLConnection) urlForGetRequest.openConnection();
			conection.setRequestMethod("GET");
			String password="";
			conection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			conection.setRequestProperty("companyId", companyId);
			conection.setRequestProperty("Content-Type", "application/json");

			int responseCode = conection.getResponseCode();

			mainResponseCode=String.valueOf(responseCode);
			if (responseCode == HttpURLConnection.HTTP_OK) {
				BufferedReader in = new BufferedReader(
						new InputStreamReader(conection.getInputStream()));
				StringBuffer response = new StringBuffer();
				while ((readLine = in .readLine()) != null) {

					response.append(readLine);
				} 

				in .close();
				System.out.println(responseCode);
				mainresult=response.toString();
			} 

			else {

				System.out.println("GET Request done!!");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return mainresult;

	}




	
	/**
	 * final String PUT_PARAMS = "{\r\n"
					+ "  \"hourlyPayRate\": 10,\r\n"
					+ "  \"jobCode\": \"sh101\",\r\n"
					+ "  \"jobIdentifier\": \"j\",\r\n"
					+ "  \"jobName\": \"secoond\"\r\n"
					+ "}";
	 * 
	 * @param PUT_PARAMS 
	 */
	public static void putRequestwithParamter(String baseurl,String apiurl,String parameter,String username,String companyId,String jsonData) {



		try {

			String requesturl=baseurl+apiurl+"/"+parameter;
			System.out.println(jsonData);
			URL obj = new URL(requesturl);
			HttpURLConnection postConnection = (HttpURLConnection) obj.openConnection();
			postConnection.setRequestMethod("PUT");
			String password="";
			postConnection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			postConnection.setRequestProperty("companyId", companyId);
			postConnection.setRequestProperty("Content-Type", "application/json");


			postConnection.setDoOutput(true);
			OutputStream os = postConnection.getOutputStream();
			os.write(jsonData.getBytes());
			os.flush();
			os.close();


			int responseCode = postConnection.getResponseCode();
			System.out.println("PUT Response Code :  " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_CREATED) { 
				BufferedReader in = new BufferedReader(new InputStreamReader(
						postConnection.getInputStream()));
				String inputLine;
				StringBuffer response = new StringBuffer();

				while ((inputLine = in .readLine()) != null) {
					response.append(inputLine);
				}

				in .close();

				System.out.println(response.toString());
			} 

			else {

				System.out.println("PUT Request Completed");
			}

		}

		catch (Exception e) {
			e.printStackTrace();
		}
	}


	/**
	 * final String PUT_PARAMS = "{\r\n"
					+ "  \"hourlyPayRate\": 10,\r\n"
					+ "  \"jobCode\": \"sh101\",\r\n"
					+ "  \"jobIdentifier\": \"j\",\r\n"
					+ "  \"jobName\": \"second\"\r\n"
					+ "}";
	 * 
	 * @param PUT_PARAMS  
	 * username--> API Key
	 * Company Id--> EIN
	 */
	public static String putRequestwithoutParameter(String baseurl,String apiurl,String username,String companyId,String jsonData) {

		String responseCodeValue="";

		try {

			String requesturl=baseurl+apiurl;
			System.out.println(jsonData);
			URL obj = new URL(requesturl);
			HttpURLConnection postConnection = (HttpURLConnection) obj.openConnection();
			postConnection.setRequestMethod("PUT");
			String password="";
			postConnection.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(
							(username + ":" + password).getBytes()
							)
					);
			postConnection.setRequestProperty("companyId", companyId);
			postConnection.setRequestProperty("Content-Type", "application/json");


			postConnection.setDoOutput(true);
			OutputStream os = postConnection.getOutputStream();
			os.write(jsonData.getBytes());
			os.flush();
			os.close();


			int responseCode = postConnection.getResponseCode();
			responseCodeValue=String.valueOf(responseCode);
			System.out.println("PUT Response Code :  " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_CREATED) { 
				BufferedReader in = new BufferedReader(new InputStreamReader(
						postConnection.getInputStream()));
				String inputLine;
				StringBuffer response = new StringBuffer();

				while ((inputLine = in .readLine()) != null) {
					response.append(inputLine);
				}

				in .close();

				System.out.println(response.toString());
			} 

			else {

				System.out.println("PUT Operation done!!");
			}

		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return responseCodeValue;
	}



	/**
	 * This method will return set of Map corresponding JSon data
	 * @param data
	 * @return
	 */

	public 	Map<String, List<String>> createMapforJson(String data)
	{
		Map<String, List<String>> map=null;
		try {

			List<String> key=CommonFunctionRestAPI.parseJsonArrayData(data, "earningName");
			List<String> taxbilitytype=CommonFunctionRestAPI.parseJsonArrayData(data, "taxabilityType");
			List<String> paidearning=CommonFunctionRestAPI.parseJsonArrayData(data, "paidEarning");
			List<String> hourlybasedearning=CommonFunctionRestAPI.parseJsonArrayData(data, "hourlyBasedEarning");
			List<String> displayorder=CommonFunctionRestAPI.parseJsonArrayData(data, "displayOrder");
			List<String> earningidentifier=CommonFunctionRestAPI.parseJsonArrayData(data, "earningIdentifier");

			List<String> row1=new ArrayList<>();
			List<String> row2=new ArrayList<>();
			List<String> row3=new ArrayList<>();
			List<String> row4=new ArrayList<>();
			List<String> row5=new ArrayList<>();
			List<String> row6=new ArrayList<>();

			for(int i=0;i<taxbilitytype.size()/taxbilitytype.size();i++)
			{

				row1.add(taxbilitytype.get(0));
				row1.add(paidearning.get(0));
				row1.add(hourlybasedearning.get(0));
				row1.add(displayorder.get(0));
				row1.add(earningidentifier.get(0));

				row2.add(taxbilitytype.get(1));
				row2.add(paidearning.get(1));
				row2.add(hourlybasedearning.get(1));
				row2.add(displayorder.get(1));
				row2.add(earningidentifier.get(1));

				row3.add(taxbilitytype.get(2));
				row3.add(paidearning.get(2));
				row3.add(hourlybasedearning.get(2));
				row3.add(displayorder.get(2));
				row3.add(earningidentifier.get(2));

				row4.add(taxbilitytype.get(3));
				row4.add(paidearning.get(3));
				row4.add(hourlybasedearning.get(3));
				row4.add(displayorder.get(3));
				row4.add(earningidentifier.get(3));

				row5.add(taxbilitytype.get(4));
				row5.add(paidearning.get(4));
				row5.add(hourlybasedearning.get(4));
				row5.add(displayorder.get(4));
				row5.add(earningidentifier.get(4));

				row6.add(taxbilitytype.get(5));
				row6.add(paidearning.get(5));
				row6.add(hourlybasedearning.get(5));
				row6.add(displayorder.get(5));
				row6.add(earningidentifier.get(5));

			}


			List<List<String>> mainlist=new ArrayList<List<String>>();
			mainlist.add(row1);
			mainlist.add(row2);
			mainlist.add(row3);
			mainlist.add(row4);
			mainlist.add(row5);
			mainlist.add(row6);
			map=new LinkedHashMap<>();

			for(int i=0;i<key.size();i++)
			{

				map.put(key.get(i), mainlist.get(i));

			}

			System.out.println(map);



		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;

	}




	/**
	 * This method is used to copy file from one folder to Another
	 * @param actualFile
	 * @param expectedFile
	 */
	public static void copyFile(String Environment,String actualFile,String expectedFile)
	{

		try {
			String path=System.getProperty("user.dir");
			String actual=path+"\\APITestDataFolder\\"+Environment+"\\"+actualFile;
			String expected=path+"\\AutomationResultReports\\"+expectedFile;
			File source = new File(actual);
			File dest = new File(expected);
			FileUtils.copyFile(source, dest);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	/**
	 * This method is used to copy file from one folder to Another
	 * @param actualFile
	 * @param expectedFile
	 */
	public static void copyTestDataFile(String Environment,String actualFile,String expectedFile)
	{

		try {
			String path=System.getProperty("user.dir");
			String actual=path+"\\src\\main\\resources\\Assets\\"+actualFile;
			String expected=path+"\\AutomationResultReports\\"+expectedFile;
			File source = new File(actual);
			File dest = new File(expected);
			FileUtils.copyFile(source, dest);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public boolean compareTwoMap(Map<String, List<String>> apimap,Map<String, List<String>> xlsmap)
	{
		boolean flag=false;
		try {

			if(apimap.equals(xlsmap))
			{
				flag=true;

				childTest.log(Status.PASS, MarkupHelper.createLabel("Successfully Validated Data from Xls "+xlsmap+" to API "+apimap+" and Result ==> "+flag+" ", ExtentColor.GREEN));

			}
			else
			{
				flag=false;
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate Data from Xls "+xlsmap+" to API "+apimap+" and Result ==> "+flag+" ", ExtentColor.RED));

			}

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate Data ", ExtentColor.RED));

			e.printStackTrace();
		}
		return flag;

	}

	public void cleanupExcelResult(String Enviornment,String xlsName,String subsheetName)
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,xlsName,subsheetName);


			for(int i=0;i<map.get("Result").size();i++)
			{

				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 0, "NA");	
				ExcelUtils.setExcelAPISingleCellValue(Enviornment,xlsName, subsheetName, i+1, 1, "NA");	

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public static void writedatainJSONFile(String Enviornment,String fileName,String jsonresponse)
	{
		String path=System.getProperty("user.dir")+"\\APITestDataFolder\\"+"\\"+Enviornment+"\\"+fileName+".json";
		try {
			FileWriter file = new FileWriter(path);
			file.write(jsonresponse);
			file.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public static String readJsonFile(String Enviornment,String fileName)
	{
		String path=System.getProperty("user.dir")+"\\APITestDataFolder\\"+"\\"+Enviornment+"\\"+fileName+".json";
		String result="";
		try{    
			FileInputStream fin=new FileInputStream(path);    
			int i=0;    
			while((i=fin.read())!=-1){  
				result=result+(char)i;
			}    
			fin.close();    
		}catch(Exception e){System.out.println(e);

		}   
		return result;
	}  

	
	public static String ReadJSONDataAsString(String Enviornment,String file)
	{
		String result="";
		String path=System.getProperty("user.dir")+"\\APITestDataFolder\\"+"\\"+Enviornment+"\\"+file+".json";

		try {
			
			 result = new String(Files.readAllBytes(Paths.get(path)));
		} catch (Exception e) {
			
		}
		return result;
	}
	
	
	public static Map<String, List<String>> createDefaultJobs(String Enviornment)
	{
		
		Map<String, List<String>> mapdata=new TreeMap<>();
		try {
			
			String jobNames[]= {"Primary Job"};
			String jobCodes[]= {"001"};
			String jobidentifier[]= {"c3c3f91c-93ea-72c2-e053-0100007f59da"};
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
	
	
	public String datacreationforperf()
	{
		String data="";
		try {

			String start="{";
			String end="}";
			String firsttop="{\r\n"
					+ "  \"employeeEarnings\": [";
			
			String firstappend="\"";
			String middleappend="\": \"";
			String middleappend_second="\": ";
			String lastappend_second=",";
			String lastappend="\",";
			String aftereveryset="},";
			String nextline="\r\n";
			String lastEnd="],\r\n"
					+ "  \"endDate\": \"05/08/2023\",\r\n"
					+ "  \"payFrequency\": \"Bi-Weekly\",\r\n"
					+ "  \"startDate\": \"04/25/2023\"\r\n"
					+ "} ";
			
			String earningIdentifier_label="earningIdentifier";
			String employeeIdentifier_label="employeeIdentifier";
			String hourlyPayRate_label="hourlyPayRate";
			String jobCode_label="jobCode";
			String jobName_label="jobName";
			String payAmount_label="payAmount";
			String payHours_label="payHours";
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("testing", "LoginData");
			for(int i=0;i<map.get("earningIdentifier").size();i++)
			{
				
			String earningIdentifier_value=map.get("earningIdentifier").get(i);
			String employeeIdentifier_value=map.get("employeeIdentifier").get(i);
			String hourlyPayRate_value=map.get("hourlyPayRate").get(i);
			String jobCode_value=map.get("jobCode").get(i);
			String jobName_value=map.get("jobName").get(i);
			String payAmount_value=map.get("payAmount").get(i);
			String payHours_value=map.get("payHours").get(i);
			
			
			String result=
			start+firstappend+earningIdentifier_label+middleappend+earningIdentifier_value+lastappend+
			firstappend+employeeIdentifier_label+middleappend+employeeIdentifier_value+lastappend+
			firstappend+hourlyPayRate_label+middleappend_second+hourlyPayRate_value+lastappend_second+
			firstappend+jobCode_label+middleappend+jobCode_value+lastappend+
			firstappend+jobName_label+middleappend+jobName_value+lastappend+
			firstappend+payAmount_label+middleappend_second+payAmount_value+lastappend_second+
			firstappend+payHours_label+middleappend_second+payHours_value+
			aftereveryset;
			data=data+result;
			System.out.println(data.length());
			System.out.println(map.get("jobName").get(0));
			if(i==map.get("earningIdentifier").size()-1)
			{
				data=firsttop+data.substring(0, data.length()-1)+lastEnd;
				
			}
			}
			System.out.println(data);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}
	
	public String getRequestByBatFile(String Enviornment,String batfile)
	{
		String result="";
		
		try {
			String path=System.getProperty("user.dir")+"\\APITestDataFolder\\"+Enviornment+"\\"+batfile;
			Runtime r = Runtime.getRuntime();
			Process pr = r.exec(path);

			BufferedReader stdInput = new BufferedReader(
			    new InputStreamReader( pr.getInputStream() ));

			String s ;
			while ((s = stdInput.readLine()) != null) {
				if(s.startsWith("["))
				{
			    result=result+s;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
}


