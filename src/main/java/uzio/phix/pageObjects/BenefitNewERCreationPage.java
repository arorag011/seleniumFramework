package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class BenefitNewERCreationPage extends BaseTestClass {
	public static String employerName="";
	
	@FindBy(xpath = "//button[contains(.,'Add Employer')]")
	public WebElement adderBtn;
	
	@FindBy(xpath = "//button[contains(.,'Enter Manually')]")
	public WebElement enterManuallyBtn;
	
	@FindBy(name="employer.companyName")
	public WebElement companyName_txtbox;
	
	@FindBy(name="employer.sic")
	public WebElement employerSic_txtbox;
	
	@FindBy(name="employer.currentFullTimeEmployees")
	public WebElement numberoffulltimeEmployee_txtbox;
	
	@FindBy(name="employer.address.streetAddressLine1")
	public WebElement addressline1_txtbox;
	
	@FindBy(name="employer.address.streetAddressLine2")
	public WebElement addressline2_txtbox;
	
	@FindBy(name="employer.address.zip")
	public WebElement zipcode_txtbox;
	
	@FindBy(name="employer.address.city")
	public WebElement city_txtbox;
	
	@FindBy(name="employer.firstName")
	public WebElement firstName_txtbox;
	
	@FindBy(name="employer.lastName")
	public WebElement lastName_txtbox;
	
	@FindBy(name="employer.emailId")
	public WebElement emailId_txtbox;
	
	@FindBy(xpath = "//button[@class='btn btn-primary']")
	public WebElement addClientListBtn;
	
	@FindBy(xpath = "//button[contains(.,'Ok')]")
	public WebElement okBtn;
	
	@FindBy(id="searchEmployers")
	public WebElement searchemployers_txtbox;

	@FindBy(xpath = "//button[@ng-click='manageEmployersController.vm.search()']")
	public WebElement searchemployersBtn;
	
	@FindBy(xpath = "//a[span[contains(.,'Employees')]]")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//button[contains(.,'Give Access to Employer')]")
	public WebElement giveAccessEmployerLink;
	
	@FindBy(xpath = "(//button[contains(text(),'Send Registration Link')])[1]")
	public WebElement sendregistartioneeLink;
	
	@FindBy(xpath = "//a[contains(.,'Act on behalf of the employer')]")
	public WebElement giveActBehalfEmployerLink;
	
	@FindBy(xpath = "//a[contains(.,'Act on behalf of the employee')]")
	public WebElement giveActBehalfEmployeeLink;
	
	@FindBy(xpath = "//button[contains(.,'Give Access to Employees')]")
	public WebElement giveAccessEmployeeLink;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesBtn;
	
	@FindBy(xpath = "//button[contains(.,'Send Registration Link')]")
	public WebElement sendRegistrationLink;
	
	@FindBy(id="userId")
	public WebElement userName_txtbox;
	
	@FindBy(id="password")
	public WebElement password_txtbox;
	
	@FindBy(id="confirmPassword")
	public WebElement cpass_txtbox;
	
	@FindBy(id="create_account")
	public WebElement continueBtn;
	
	@FindBy(xpath = "//button[@value='Submit']")
	public WebElement createAccountBtn;
	
	@FindBy(xpath = "//button[contains(.,'Skip the tour')]")
	public WebElement skiptourBtn;
	
	@FindBy(xpath = "//a[contains(.,'Manage Product Modules')]")
	public WebElement manageProductModuleLink;
	
	@FindBy(xpath = "//div[contains(.,'Uzio Payroll')]/label")
	public WebElement uzioPayrollCB;
	
	@FindBy(xpath = "//button[contains(.,'Submit')]")
	public WebElement submitBtn;

    @FindBy(xpath = "//button[contains(.,'Add Another Work Location')]")
    public WebElement addAnotherworkLocationLink;
	
	@FindBy(id="empWorkLocations[0].workLocationName")
	public WebElement worklocationNametxtbox;
	
	@FindBy(id="zip_")
	public WebElement zipcodeTxtbox;
	
	@FindBy(name = "emailId")
	public WebElement newusername_txtbox;
	
	@FindAll({
		@FindBy(name="password"),
		@FindBy(xpath = "(//input[@type='password'])[1]")}
		
	)
	public WebElement newuserpassword_txtbox;
	
	@FindAll({
		@FindBy(name="confirmPassword"),
		@FindBy(xpath = "(//input[@type='password'])[2]")}
		
	)
	public WebElement confirmpass_txtbox;
	
	@FindAll({
		@FindBy(xpath="//label[@class='customCheckBox ng-scope']"),
		@FindBy(xpath = "//label[contains(@class,'ant-checkbox-wrapper')]/span")}
		
	)
	public WebElement accept_cb;
	
	@FindAll({
		@FindBy(xpath="//button[contains(.,'Register as Employer')]"),
		@FindBy(xpath = "//input[@value='Register as Employer']")}
		
	)
	public WebElement registeremployer_button;
	
	@FindAll({
		@FindBy(xpath="//button[contains(.,'Register as Employee')]"),
		@FindBy(xpath = "//input[@value='Register as Employee']")}
		
	)
	
	public WebElement registeremployee_button;
	
	@FindBy(xpath = "//input[@value='Register as Broker']")
	public WebElement registerBroker_button;
	
	@FindBy(xpath = "//button[contains(.,'Department')]")
	public WebElement addnewdeptbtn;
	
	@FindBy(name = "deptName")
	public WebElement deptname_txtbox;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebtn;
	
	@FindBy(xpath = "//button[contains(.,'Job Title')]")
	public WebElement addnewjobtitlebtn;
	
	@FindBy(xpath = "//a[contains(.,'Company')][contains(.,'Details')]")
	public WebElement compantdetailslink;
	
	@FindBy(xpath = "//a[contains(@href,'clients')]")
	public WebElement clientLink;
	
	@FindBy(xpath = "//select[@name='employer.address.county']/following-sibling::span/span[1]")
	public WebElement countyarrowLink;
	
	@FindBy(xpath = "//button[contains(.,'Confirm')]")
	public WebElement confirmBtn;
	
	@FindBy(xpath = "(//button[@class='btn btn-link']/span)[2]")
	public WebElement employerprofileeditLink;
	
	@FindBy(xpath = "//label[@for='yesParentCompany']")
	public WebElement parentcompanyyesbtn;
	
	@FindBy(name="clientOrganization.parentEin")
	public WebElement parentEin_txtbox;
	
	@FindBy(xpath = "//span[contains(.,'Exit Workflow')]")
	public WebElement exitworkflowBtn;
	
	@FindBy(xpath = "//input[@name='employer.federalEmployerIdentificationNumber']")
	public WebElement eintxtbox;
	
	@FindBy(xpath = "//button[@data-dismiss='alert']/span[1]")
	public WebElement alertcrossLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;
	
	@FindBy(xpath = "//a[contains(.,'Clients')]")
	public WebElement clientsLink;
	
	@FindBy(xpath = "//button[@id='filterType']/span[2]")
	public WebElement filtertypearrowLink;
	
	@FindBy(xpath = "//label[@for='status_employeeName']")
	public WebElement emailidrb;
	
	@FindBy(xpath = "//td/a[contains(@href,'employee')][contains(@href,'workflow')]")
	public WebElement companyNametxt;
	
	@FindBy(xpath = "//button[contains(.,'Send')]")
	public WebElement sendbutton;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	public void exitWorkFlow()
	{
		
		try {
			Thread.sleep(3000);
			function.clickUsingJavascript(alertcrossLink, "Cross Icon");
			function.clickUsingJavascript(clientsLink, "Clients Link");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public String getCompanyName()
	{
		String text="";
		try {
			text=companyNametxt.getText();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return text;
		
	}
	
	
	public void logoutBroker()
	{
		
		try {
			Thread.sleep(3000);
			function.clickUsingJavascript(exitworkflowBtn, "Exit workflow");
			Thread.sleep(3000);
			function.clickUsingJavascript(yesBtn, "Yes button");
			driver.navigate().refresh();
			Thread.sleep(13000);
			driver.findElement(By.xpath("//a[@data-toggle='dropdown']")).click();
			driver.findElement(By.xpath("//button[@class='btn btn-link'][contains(.,'Log out')]")).click();
			Thread.sleep(120000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void logoutFromBrokerPortal()
	{
		
		try {
			Thread.sleep(15000);
			WebElement togglearrow=driver.findElement(By.xpath("//a[@data-toggle='dropdown']"));
			function.clickUsingJavascript(togglearrow, "");
			
			Thread.sleep(3000);
			WebElement logoutarrow=driver.findElement(By.xpath("//button[@class='btn btn-link'][contains(.,'Log out')]"));
			function.clickUsingJavascript(logoutarrow, "");
			Thread.sleep(15000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void parentEmployerCreation(String sheetname,String xlsName,int number,String sheetName, int cellNumber)
	{
		
		try {
			
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterDataUsingwait(companyName_txtbox, companyName, "Company Name");
			function.enterDataUsingwait(numberoffulltimeEmployee_txtbox,  "12", "Number Of full time Employee");
			function.enterDataUsingwait(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterDataUsingwait(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterDataUsingwait(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterDataUsingwait(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			
			int randomnumber=function.generateRandomNumber();
			String ein="";
			if(String.valueOf(randomnumber).length()<5)
			{
				if(String.valueOf(randomnumber).length()==3)
				{
				ein="18"+String.valueOf(randomnumber);
				}
				if(String.valueOf(randomnumber).length()==4)
				{
				ein="1"+String.valueOf(randomnumber);
				}
				if(String.valueOf(randomnumber).length()==2)
				{
				ein="137"+String.valueOf(randomnumber);
				}
			}
			else
			{
				ein=String.valueOf(randomnumber);
			}
			String EIN="1133"+ein;
			ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName,1, cellNumber, emailid);
			
			ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName, 1,3, EIN);
			
			
			Map<String, List<String>> mapein=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", sheetName);
             eintxtbox.click();
             Thread.sleep(3000);
			function.enterDataUsingwait(eintxtbox, mapein.get("EIN").get(0).toString(), "EIN");
			String lastName="employer"+number;
			function.enterDataUsingwait(lastName_txtbox,  lastName, "Last Name");
			function.enterDataUsingwait(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
           {
			function.clickUsingwait(countyarrowLink, "click on county arrow Link");
            driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
           }
			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
			Thread.sleep(3000);
            function.clickUsingJavascript(okBtn, "OK Button");
            Thread.sleep(5000);
            //for department
            function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
            Thread.sleep(5000);
			function.enterDataUsingwait(deptname_txtbox, "Department" , "Department");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(2000);
            
            //for job title
            function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Job Title" , "Job title");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(compantdetailslink, "Company Details Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(savebtn, "Save Button");

            function.clickUsingJavascript(clientLink, "Client Link");
            Thread.sleep(5000);
            function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
            Thread.sleep(3000);
           driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            function.clickUsingJavascript(giveAccessEmployerLink, "Give Access Employer Link");
            Thread.sleep(7000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            Thread.sleep(3000);
            function.clickUsingJavascript(giveAccessEmployeeLink, "Give Access Employees Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(sendbutton, "Send Button");
            Thread.sleep(3000);
			
		}
		 catch (Exception e) {
		e.printStackTrace();
		}
		
	}
	
	public void EmployerCreationForSingleFEIN(String sheetname,String xlsName,int number,String sheetName, int cellNumber)
	{
		
		try {
			
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterDataUsingwait(companyName_txtbox, companyName, "Company Name");
			function.enterDataUsingwait(numberoffulltimeEmployee_txtbox,  "12", "Number Of full time Employee");
			function.enterDataUsingwait(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterDataUsingwait(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterDataUsingwait(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterDataUsingwait(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			
			ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName,1, cellNumber, emailid);
             eintxtbox.click();
			String lastName="employer"+number;
			function.enterDataUsingwait(lastName_txtbox,  lastName, "Last Name");
			function.enterDataUsingwait(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
           {
			function.clickUsingwait(countyarrowLink, "click on county arrow Link");
            driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
           }
			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
            function.clickUsingJavascript(okBtn, "OK Button");
            Thread.sleep(5000);
            //for department
            function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Department" , "Department");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(2000);
            
            //for job title
            function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Job Title" , "Job title");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(compantdetailslink, "Company Details Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(savebtn, "Save Button");

            function.clickUsingJavascript(clientLink, "Client Link");
            Thread.sleep(5000);
            function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
            Thread.sleep(3000);
           driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            function.clickUsingJavascript(giveAccessEmployerLink, "Give Access Employer Link");
            Thread.sleep(7000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(5000);
            
            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            Thread.sleep(3000);
            function.clickUsingJavascript(giveAccessEmployeeLink, "Give Access Employees Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(7000);
            function.clickUsingJavascript(sendbutton, "send Button");
            
			/*
			 * function.clickUsingJavascript(driver.findElement(By.xpath(
			 * "//tr/td[a/span[text()='"+companyName+
			 * "']]/following-sibling::td//button[@class='hc-three-dots']")),
			 * "Three Dot Button"); Thread.sleep(7000);
			 * function.clickUsingJavascript(sendRegistrationLink,
			 * "Send Registration Link"); Thread.sleep(5000);
			 * function.clickUsingJavascript(yesBtn, "Yes Button"); Thread.sleep(3000);
			 */
			
		}
		 catch (Exception e) {
		e.printStackTrace();
		}
		
	}
	public void childEmployerCreation(String sheetname,String xlsName,int number,String sheetName,int cellNumber,String EIN)
	{
		
		try {
			
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterDataUsingwait(companyName_txtbox, companyName, "Company Name");
			function.enterDataUsingwait(numberoffulltimeEmployee_txtbox,  "12", "Number Of full time Employee");
			function.enterDataUsingwait(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterDataUsingwait(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterDataUsingwait(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterDataUsingwait(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			
			
			ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName, 1,cellNumber, emailid);
			
			
			
			String lastName="employer"+number;
			function.enterDataUsingwait(lastName_txtbox,  lastName, "Last Name");
			function.enterDataUsingwait(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
           {
			function.clickUsingwait(countyarrowLink, "click on county arrow Link");
            driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
           }
			
			
			
			
			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
            function.clickUsingJavascript(okBtn, "OK Button");
            Thread.sleep(5000);
            //for department
            function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Department" , "Department");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(2000);
            
            //for job title
            function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Job Title" , "Job title");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(compantdetailslink, "Company Details Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(savebtn, "Save Button");
           

        	
            

            function.clickUsingJavascript(clientLink, "Client Link");
            Thread.sleep(5000);
            function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
            Thread.sleep(3000);
           driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            function.clickUsingJavascript(giveAccessEmployerLink, "Give Access Employer Link");
            Thread.sleep(7000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            Thread.sleep(3000);
            function.clickUsingJavascript(giveAccessEmployeeLink, "Give Access Employees Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(9000);
            function.clickUsingJavascript(sendbutton, "send Button");
            Thread.sleep(3000);
            function.clickUsingJavascript(clientLink, "Client Link");
            Thread.sleep(5000);
            function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
            Thread.sleep(3000);

            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td/a/span[text()='"+companyName+"']")), ""+companyName+"company Link");

            function.clickUsingJavascript(employerprofileeditLink, "Edit link");
            function.clickUsingJavascript(parentcompanyyesbtn, "Save Button");
            function.enterAndPressEnterUsingAction(parentEin_txtbox, EIN, "Enter EIN");
            function.clickUsingJavascript(savebtn, "Save Button");
			
		}
		 catch (Exception e) {
		e.printStackTrace();
		}
		
	}
	public String getregisterEmployerURL(String DBUrl,String DBport,String DBSID,String DBUserName,String DBPassword,String columnName,String employerName,String Enviornment)
	{
		String data="";
		try {
			Thread.sleep(120000);
			if(Enviornment.equalsIgnoreCase("teamadmin"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body,163, 25697)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject like '%Uzio!%' \r\n" + 
						"					and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				data=data.replace("\"","");
				
				if(!(data.startsWith("https")))
				{
					String querynew="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body,163, 25695)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
							"and ns_subject like '%Uzio!%' \r\n" + 
							"					and rownum <= 1 order by 1 desc";
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			data=DBUtils.FetchColumnValue(querynew, columnName);
			System.out.println("Query ==> "+querynew);
			
				}

				System.out.println("Query ==> "+query);

				System.out.println("URL ==> "+data);
				
			}
			if(Enviornment.equalsIgnoreCase("UAT"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 147, 24283)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject = 'Register on Uzio!' \r\n" + 
						"					and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println("URL ==> "+data);
				
			}
			if(Enviornment.equalsIgnoreCase("QA05"))
			{ 
					
			String query="select UTL_RAW.CAST_TO_VARCHAR2\r\n" + 
					"(DBMS_LOB.SUBSTR(ns_body, 186, 24318)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
					" and ns_subject = 'Register on Uzio!'\r\n" + 
					"and rownum <= 1 order by 1 desc";
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			data=DBUtils.FetchColumnValue(query, columnName);
			System.out.println("Url "+data);
		}
			if(Enviornment.equalsIgnoreCase("PHIX1301"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 166, 25543)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject like '%UZIO%' \r\n" + 
						"					and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println("URL ==> "+data);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
		
		
	}
	
	public String getregisterEmployeeURL(String DBUrl,String DBport,String DBSID,String DBUserName,String DBPassword,String columnName,String employerName,String Enviornment,String sheetName)
	{
		String data="";
		try {
			Thread.sleep(60000);
			if(Enviornment.equalsIgnoreCase("teamadmin"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 117, 16830)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject = 'Register on Uzio!' \r\n" + 
						"and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println(query);
				if(!(data.startsWith("https")))
						{
					
					String querynew="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 117, 16918)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
							"and ns_subject = 'Register on Uzio!' \r\n" + 
							"and rownum <= 1 order by 1 desc";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
					
						}
				System.out.println("URL ==> "+data);
				
				
			}
			if(Enviornment.equalsIgnoreCase("phix1301"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 120, 16926)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject like '%Register%' \r\n" + 
						"and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println(query);
				
				if(data.isEmpty())
				{
					String querynew="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 120, 16913)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
							"and ns_subject like '%Register on%' \r\n" + 
							"and rownum <= 1 order by 1 desc";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
					data=data.replaceAll("\"", "");
					
				}
				else if(!(data.startsWith("https")))
				{
			
					String querynew="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 120, 16913)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
							"and ns_subject like '%Register%' \r\n" + 
							"and rownum <= 1 order by 1 desc";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
			
				}
				System.out.println("URL ==> "+data);
				
				
			}
			if(Enviornment.equalsIgnoreCase("UAT"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 127, 16503)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject = 'Register on Uzio!' \r\n" + 
						"					and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println(query+" URL ==> "+data);
				 String []s2=data.split("\"");
				 
				 data=s2[1];
				
			}
			if(Enviornment.equalsIgnoreCase("QA05"))
			{ 
					
			String query="select UTL_RAW.CAST_TO_VARCHAR2\r\n" + 
					"(DBMS_LOB.SUBSTR(ns_body, 186, 24318)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
					" and ns_subject = 'Register on Uzio!'\r\n" + 
					"and rownum <= 1 order by 1 desc";
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			data=DBUtils.FetchColumnValue(query, columnName);
			System.out.println("Url "+data);
		}
			driver.get(data);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData",sheetName);
			String password=map.get("password").get(0);
		
			function.enterData(newuserpassword_txtbox, password, "Password");
			function.enterData(confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			Thread.sleep(5000);
			function.clickUsingAction(registeremployee_button, "Register as Employee");
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
		
		
	}
	
	
	
	public String getregisterBrokerURL(String DBUrl,String DBport,String DBSID,String DBUserName,String DBPassword,String columnName,String employerName,String Enviornment,String sheetName)
	{
		String data="";
		try {
			Thread.sleep(120000);
			if(Enviornment.equalsIgnoreCase("teamadmin"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 175, 16601)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject = 'Welcome to Uzio!' \r\n" + 
						"and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println("URL ==> "+data);
				
				
			}
			if(Enviornment.equalsIgnoreCase("UAT"))
			{
				String query="select UTL_RAW.CAST_TO_VARCHAR2 (DBMS_LOB.SUBSTR(ns_body, 147, 24283)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
						"and ns_subject = 'Register on Uzio!' \r\n" + 
						"					and rownum <= 1 order by 1 desc";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println("URL ==> "+data);
				
			}
			if(Enviornment.equalsIgnoreCase("QA05"))
			{ 
					
			String query="select UTL_RAW.CAST_TO_VARCHAR2\r\n" + 
					"(DBMS_LOB.SUBSTR(ns_body, 186, 24318)) test from ns_email where ns_toemail = '"+employerName+"'\r\n" + 
					" and ns_subject = 'Register on Uzio!'\r\n" + 
					"and rownum <= 1 order by 1 desc";
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			data=DBUtils.FetchColumnValue(query, columnName);
			System.out.println("Url "+data);
		}
			driver.get(data);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData",sheetName);
			String password=map.get("password").get(0);
		
			function.enterData(newuserpassword_txtbox, password, "Password");
			function.enterData(confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			function.clickUsingAction(registerBroker_button, "Register as Broker");
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
		
		
	}
	public void sendRegistartionLinkForEE(String companyName)
	{
		
		
		try {
			WebElement element=driver.findElement(By.xpath("//tr/td[a[contains(.,'"+companyName+"')]]/following-sibling::td//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(element, " three dot link for "+companyName+"");
            WebElement userregistraionLink=driver.findElement(By.xpath("(//button[contains(text(),'Send Registration Link')])[contains(@ng-click,'"+companyName+"')]"));
			function.clickUsingJavascript(userregistraionLink, "Send Registration Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(30000);
		} catch (Exception e) {
			e.printStackTrace(); 
		}
	}
	
	@FindBy(xpath = "//div[@class='alert alertDark alert-success']/button[@class='close']/span")
	public WebElement closeiconbutton;
	public void registerUserAndEnterSecondworkLocation(String url,String Environment,String sheetnameforSecondaryWorkLocation,String xlsName,int number)
	{
		
		try {
			driver.navigate().refresh();
			Thread.sleep(7000);
			function.clickUsingJavascript(closeiconbutton, "close icon link");
			driver.findElement(By.xpath("//a[@data-toggle='dropdown']")).click();
			driver.findElement(By.xpath("//button[@class='btn btn-link'][contains(.,'Log out')]")).click();
			Thread.sleep(7000);
			driver.get(url);
			System.out.println("Url ==> "+url);
			String valuenumber=String.valueOf(number);
			String updatedvalue="employer"+valuenumber;
			employerName=updatedvalue;
			function.createUserDetailsAndUpdatePropertyFile(Environment, number);
			String employerUserName = Reusables.DevPropReader("EmployerUserName", Environment);
			String employerPassword = Reusables.DevPropReader("EmployerPassword", Environment);
			if (Environment.equalsIgnoreCase("teamadmin") || Environment.equalsIgnoreCase("UAT")|| Environment.equalsIgnoreCase("phix1301")||Environment.equalsIgnoreCase("QA05"))
			{
				function.enterData(newuserpassword_txtbox, employerPassword, "Password");
				function.enterData(confirmpass_txtbox, employerPassword, "confirmpassword");
				function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
				function.clickUsingAction(registeremployer_button, "Register as Employer");
				Thread.sleep(7000);
				try {
					EmployerLogin(Environment);
				}catch(InterruptedException e) {
					getScreenshot("EmployerLogin");
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
					return;
				}
			}
			else {
				function.enterDataUsingwait(userName_txtbox, employerUserName, "User Name Text box");
				function.enterDataUsingwait(password_txtbox, employerPassword, "Password Text box");
				function.enterDataUsingwait(cpass_txtbox, employerPassword, "Confirm Password Text box");
				function.clickUsingJavascript(continueBtn, "Continue Button");
				
			}

			Thread.sleep(7000);
			Map<String, List<String>> secondmap = ExcelUtils.getMultipleRowsFromExcel(xlsName,
					sheetnameforSecondaryWorkLocation);
			for(int i=0;i<secondmap.get("Work Location Name").size();i++) {
				
				Thread.sleep(2000);
				function.clickUsingJavascript(addAnotherworkLocationLink, "Add Another Work Location Link");
				function.enterOnlyData(driver.findElement(By.xpath("//input[@name='empWorkLocations["+i+"].workLocationName']")), secondmap.get("Work Location Name").get(i).toString(),
						"Work Location Name");
				function.clickUsingwait(driver.findElement(By.xpath("//input[@name='empWorkLocations["+i+"].zipCode']")), "zip code");
				function.enterDataUsingwait(driver.findElement(By.xpath("//input[@name='empWorkLocations["+i+"].zipCode']")), secondmap.get("Zip Code").get(i).toString(), "Zip code");
				Thread.sleep(1500);
				System.out.println(secondmap.get("County").get(i));
				if(!(secondmap.get("County").get(i).equals("NA"))) {
					function.scrollIntoElement(driver.findElement(By.xpath("(//select[@name='empWorkLocations["+i+"].county']//following-sibling::span)")), "Scroll to county drop down");
					function.clickUsingJavascript(driver.findElement(By.xpath("(//select[@name='empWorkLocations["+i+"].county']//following-sibling::span)")), "Click on county drop down");
					Thread.sleep(1000);
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='"+secondmap.get("County").get(i)+"']")), "");
				}
			}
			Thread.sleep(3000);
			function.clickUsingJavascript(createAccountBtn, "Create Account Button");
			Thread.sleep(10000);
			int confirmbtnSize=driver.findElements(By.xpath("//button[contains(.,'Confirm ')]")).size();
			if(confirmbtnSize>0)
			{
				function.clickUsingJavascript(confirmBtn, "confirm Button");
			}
			Thread.sleep(3000);
			function.clickUsingJavascript(skiptourBtn, "Skip the Tour Button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void registerUserEmployer(String url,String Environment,String sheetnameforSecondaryWorkLocation,String xlsName,int number)
	{
		
		try {
			driver.navigate().refresh();
			Thread.sleep(7000);
			driver.findElement(By.xpath("//a[@data-toggle='dropdown']")).click();
			driver.findElement(By.xpath("//button[@class='btn btn-link'][contains(.,'Log out')]")).click();
			Thread.sleep(7000);
			driver.get(url);
			System.out.println("Url ==> "+url);
			String valuenumber=String.valueOf(number);
			String updatedvalue="employer"+valuenumber;
			employerName=updatedvalue;
			function.createUserDetailsAndUpdatePropertyFile(Environment, number);
			String employerUserName = Reusables.DevPropReader("EmployerUserName", Environment);
			String employerPassword = Reusables.DevPropReader("EmployerPassword", Environment);
			if (Environment.equalsIgnoreCase("phix1301")||Environment.equalsIgnoreCase("teamadmin") || Environment.equalsIgnoreCase("UAT")||Environment.equalsIgnoreCase("QA05"))
			{
				function.enterData(newuserpassword_txtbox, employerPassword, "Password");
				function.enterData(confirmpass_txtbox, employerPassword, "confirmpassword");
				function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
				function.clickUsingAction(registeremployer_button, "Register as Employer");
				Thread.sleep(7000);
				try {
					EmployerLogin(Environment);
				}catch(InterruptedException e) {
					getScreenshot("EmployerLogin");
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
					return;
				}
			}
			else {
				function.enterDataUsingwait(userName_txtbox, employerUserName, "User Name Text box");
				function.enterDataUsingwait(password_txtbox, employerPassword, "Password Text box");
				function.enterDataUsingwait(cpass_txtbox, employerPassword, "Confirm Password Text box");
				function.clickUsingJavascript(continueBtn, "Continue Button");
				
			}

			
			function.clickUsingJavascript(skiptourBtn, "Skip the Tour Button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void clickOnClientLink()
	{
		
		try {
			Thread.sleep(15000);
			function.clickUsingJavascript(clientsLink, "clicents link");
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void impersonateEmployeePage(String companyName)
	{
		
		try {
			  function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
	            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
	            Thread.sleep(3000);

	            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
	            function.clickUsingJavascript(giveActBehalfEmployerLink, "Act on the behalf of Employer Link");
	            Thread.sleep(7000);
	            function.clickUsingJavascript(eemainMenuLink, " Employee Link");

		} catch (Exception e) {

		e.printStackTrace();
		}
		
		
		
	}
	
	public void impersonateEmployeePageByEmail(String email)
	{
		
		try {
			
            function.clickUsingJavascript(filtertypearrowLink, "Filter type arrow");
            function.clickUsingJavascript(emailidrb, "Email id radio button");

            
			
			  function.enterDataUsingwait(searchemployers_txtbox, email, "Enter data for search company");
	            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
	            Thread.sleep(3000);

	            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[contains(.,'"+email+"')]]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
	            function.clickUsingJavascript(giveActBehalfEmployerLink, "Act on the behalf of Employer Link");
	            Thread.sleep(7000);
	            function.clickUsingJavascript(eemainMenuLink, " Employee Link");

		} catch (Exception e) {

		e.printStackTrace();
		}
		
		
		
	}
	
	
	public void impersonateERToEmployeePage(String eeName)
	{
		
		try {
			    Thread.sleep(15000);
                function.clickUsingJavascript(eemainMenuLink, "employee main menu link");
                Thread.sleep(7000);
	            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[contains(.,'"+eeName+"')]]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
                Thread.sleep(3000);

	            WebElement element=driver.findElement(By.xpath("//li/button[contains(text(),'Act on behalf of the employee')][contains(@ng-click,'"+eeName+"')]"));
	            
	            function.clickUsingwait(element, "Act on the behalf of Employee Link");
	            function.clickUsingJavascript(confirmBtn, "confirm Button");
	            Thread.sleep(7000);

		} catch (Exception e) {

		e.printStackTrace();
		}
		
		
		
	}
	
	public void searchEmployer(String xlsName,String sheetName)
	{
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);
			String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
            Thread.sleep(3000);
           driver.findElement(By.xpath("//tr/td/a/span[text()='"+companyName+"']")).click();
           Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void sendRegistartionLinkAndRegisterEE(String Environment,String XlsName,String SheetName,int index)
	{
		
		try {
			Map<String, List<String>> mapee=ExcelUtils.getMultipleRowsFromExcel(XlsName, SheetName);

			int size=mapee.get("EmailId").size();
			System.out.println(size);
			
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			
			Map<String, List<String>> mapLatest=ExcelUtils.getMultipleRowsFromExcel(XlsName, SheetName);

			sendRegistartionLinkForEE(mapLatest.get("EmailId").get(index).toString().replace("uzio", "").replace("@mailinator.com", ""));
			
			logoutBroker();
			
			
			getregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", mapLatest.get("EmailId").get(index), Environment,SheetName);
		    
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	

	public void employerCreationForBroker(String sheetname,String xlsName,String sheetName,int number)
	{
		
		try {
			
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterDataUsingwait(companyName_txtbox, companyName, "Company Name");
			function.enterDataUsingwait(numberoffulltimeEmployee_txtbox,  "12", "Number Of full time Employee");
			function.enterDataUsingwait(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterDataUsingwait(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterDataUsingwait(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterDataUsingwait(firstName_txtbox, "uzio", "First Name");
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", sheetName);

			function.enterDataUsingwait(lastName_txtbox,  maptestData.get("LastName").get(0), "Last Name");
			function.enterDataUsingwait(emailId_txtbox,  maptestData.get("EmailId").get(0).toString(), "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
           {
			function.clickUsingwait(countyarrowLink, "click on county arrow Link");
            driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
           }
			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
			Thread.sleep(3000);
            function.clickUsingJavascript(okBtn, "OK Button");
            Thread.sleep(5000);
            //for department
            function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Department" , "Department");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(2000);
            
            //for job title
            function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
            Thread.sleep(2000);
			function.enterDataUsingwait(deptname_txtbox, "Job Title" , "Job title");
            function.clickUsingJavascript(savebtn, "Save Button");
            Thread.sleep(5000);
            function.clickUsingJavascript(compantdetailslink, "Company Details Link");
            Thread.sleep(5000);
            function.clickUsingJavascript(savebtn, "Save Button");

            function.clickUsingJavascript(clientLink, "Client Link");
            Thread.sleep(5000);
            function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
            function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
            Thread.sleep(3000);
           driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

            function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
            function.clickUsingJavascript(giveAccessEmployerLink, "Give Access Employer Link");
            Thread.sleep(7000);
            function.clickUsingJavascript(yesBtn, "Yes Button");
            Thread.sleep(7000);
            function.clickUsingJavascript(sendbutton, "Send button");
            Thread.sleep(5000);
			/*
			 * function.clickUsingJavascript(driver.findElement(By.xpath(
			 * "//tr/td[a/span[text()='"+companyName+
			 * "']]/following-sibling::td//button[@class='hc-three-dots']")),
			 * "Three Dot Button"); Thread.sleep(3000);
			 * function.clickUsingJavascript(giveAccessEmployeeLink,
			 * "Give Access Employees Link"); Thread.sleep(5000);
			 * function.clickUsingJavascript(yesBtn, "Yes Button"); Thread.sleep(5000);
			 * function.clickUsingJavascript(driver.findElement(By.xpath(
			 * "//tr/td[a/span[text()='"+companyName+
			 * "']]/following-sibling::td//button[@class='hc-three-dots']")),
			 * "Three Dot Button"); Thread.sleep(3000);
			 * function.clickUsingJavascript(sendRegistrationLink,
			 * "Send Registration Link"); Thread.sleep(3000);
			 * function.clickUsingJavascript(yesBtn, "Yes Button");
			 */
            Thread.sleep(3000);
			
		}
		 catch (Exception e) {
		e.printStackTrace();
		}
		
	}
	
	
	
}
