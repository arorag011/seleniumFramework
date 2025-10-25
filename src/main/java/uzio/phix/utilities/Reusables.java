package uzio.phix.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Parameters;

/**
 * This class works as an input for other classes, all the common logics are written in this class.
 * 
 * @category Superclass
 * @author Gaurav Arora
 *
 */
public class Reusables 
{
	/**
	 * current project path
	 */
	public static String root = System.getProperty("user.dir");
	public static String EmployerRegistrationLink;
	public static String compName = random_string();
	public static int randomNumber = randmon_number();
	public static String EmployerEmail = "test"+randomNumber+"@mailinator.com" ;

	/**
	 * 
	 * @param key
	 * @return value
	 */

	@Parameters("Environment")
	public static String DevPropReader(String key, String Environment)
	{
		Properties obj = new Properties();
		
		try {
			if(Environment.trim().equalsIgnoreCase("Dev01")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/DEV01.properties");
				obj.load(objfile);
			}else if(Environment.trim().equalsIgnoreCase("qa05")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/QA05.properties");
				obj.load(objfile);
			}else if(Environment.trim().equalsIgnoreCase("PHIX1301")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/PHIX1301.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("teamadmin")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/TeamAdmin.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("UAT")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/UAT.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("production")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/ProductionEnv.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("Performance")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/Performance.properties");
				obj.load(objfile);
			}

		
			else if(Environment.trim().equalsIgnoreCase("CafepayProduction")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/CafePayProductionEnv.properties");
				obj.load(objfile);
			}
			
			else if(Environment.trim().equalsIgnoreCase("CafepayUAT")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/CafePayUATEnv.properties");
				obj.load(objfile);
			}
		
			else if(Environment.trim().equalsIgnoreCase("VangstUAT")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/VangstUATEnv.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("TechServeUAT")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/TechServeUATEnv.properties");
				obj.load(objfile);
			}
		
			else if(Environment.trim().equalsIgnoreCase("VangstProd")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/VangstProdEnv.properties");
				obj.load(objfile);
			}
		
		}catch(IOException e) {
			e.printStackTrace();
		}
		String value=obj.getProperty(key);
		return value;
	}
	
	@Parameters("Environment")
	public static String APIPropReader(String key, String Environment)
	{
		Properties obj = new Properties();
		
		try {
			
			 if(Environment.trim().equalsIgnoreCase("teamadmin")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/TeamAdminAPIEnv.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("UAT")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/UATAPIEnv.properties");
				obj.load(objfile);
			}
			else if(Environment.trim().equalsIgnoreCase("Performance")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/PerformanceAPIEnv.properties");
				obj.load(objfile);
			}
			 
			else if(Environment.trim().equalsIgnoreCase("Production")) {
				FileInputStream objfile = new FileInputStream(root+"/src/main/resources/Environments/ProductionAPIEnv.properties");
				obj.load(objfile);
			}
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		String value=obj.getProperty(key);
		return value;
	}
	/**
	 * Generates random string
	 * @return random string of 6 characters
	 */

	public static String random_string()
	{
		//Generate Random String for first name
		String ran = UUID.randomUUID().toString().replaceAll("[^a-zA-Z]+", "").substring(0, 4);
		return(ran);
	}

	/**
	 * 
	 * @return random nine digits number.
	 */

	public static int randmon_number() {
		int RanNumber = 0; 
		RanNumber = (int)((Math.random() * 90000000)+100000000); 
		return(RanNumber);
	}
	/**
	 * 
	 * @return 4 random employee names in an array list.
	 */
	public static ArrayList<String>  generateEmployeeEmail() {

		ArrayList<String> arr = new ArrayList<String>();
		for(int i=0;i<4;i++) {
			arr.add(random_string()+"."+random_string()+"@test.com");
		}		
		return(arr);
	}

	/**
	 * 
	 * @return 4 random employee SSN.
	 */
	public static ArrayList<String> generateEmployeeSSN(){
		ArrayList<String> arr = new ArrayList<String>();
		//String ran = UUID.randomUUID().toString().replaceAll("[^a-zA-Z]+", "").substring(0, 6);
		for(int i=0;i<4;i++) {
			arr.add(String.valueOf(randmon_number()));
		}		
		return(arr);
	}
	public  Date getDateFormat(Date input , String format) {
		DateFormat newFormat = new SimpleDateFormat(format);
		String strDate = newFormat.format(input);
		System.out.println(strDate);
		Date changedDate = null;
		try {
			 changedDate = new SimpleDateFormat(format).parse(strDate);
			
		}catch(ParseException e) {
			e.printStackTrace();
		}
		return(changedDate);
	}
	
	
	/**
	 * @author Anil
	 * @param folderName
	 */
	public void cleanDirecctory(String folderName)
	{
		
		try {
			String path=System.getProperty("user.dir");
			File file=new File(path+"\\"+folderName);
			FileUtils.cleanDirectory(file);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * @author Anil
	 * @param srcDir
	 * @param destDir
	 */
	public void copyFile(String srcDir,String destDir)
	{
		try {
			String path=System.getProperty("user.dir");
			File src=new File(path+srcDir);
			File dest=new File(path+destDir);
			FileUtils.copyDirectory(src, dest);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	/**
	 * @author Anil
	 * @param folderStructure
	 */
	public List<String> checkFileName(String folderStructure)
	{
		List<String> fileList=new ArrayList<String>();
		try {
			String path=System.getProperty("user.dir");
			File folder = new File(path+"\\"+folderStructure);
			File[] listOfFiles = folder.listFiles();

			for (int i = 0; i < listOfFiles.length; i++) {
			  if (listOfFiles[i].isFile()) {
				  fileList.add(listOfFiles[i].getName());
			    System.out.println("File " + listOfFiles[i].getName());
			  } else if (listOfFiles[i].isDirectory()) {
			    System.out.println("Directory " + listOfFiles[i].getName());
			  }
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileList;
		
	}
	
	
	
}
