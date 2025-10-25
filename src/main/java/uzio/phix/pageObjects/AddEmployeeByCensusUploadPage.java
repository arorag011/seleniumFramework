package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;

public class AddEmployeeByCensusUploadPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Employees')]")
	public WebElement eesidemenuLink;
	
		
	@FindBy(xpath = "(//button[contains(@ng-click,'addEmployee')])[1]/span")
	public WebElement addEEPlusIcon;
	
	@FindBy(xpath = "//button[contains(.,'Upload Census')]")
	public WebElement uploadCensusBtn;
	
	@FindBy(xpath = "//span[@name='employeeList'][contains(.,'Browse')]")
	public WebElement browseBtn;
	
	@FindBy(xpath = "//button[@class='btn btn-primary start']")
	public WebElement startUploadBtn;
	
	
	@FindBy(xpath = "//button[contains(.,'Enter Manually')]")
	public WebElement entermanuallybutton;
	
	@FindBy(id= "browseField")
	WebElement fileInputLink;
	
	
	@FindBy(id="fisrtName")
	public WebElement firstNametxtbox;
	
	@FindBy(id="lastName")
	public WebElement lastNametxtbox;
	
	@FindBy(id="employeeDob")
	public WebElement employeedobtxtbox;
	
	@FindBy(xpath = "(//label[input[@name='employee.gender']])[1]")
	public WebElement malerb;
	
	
	@FindBy(name="employee.contactDetails.emailOfficial")
	public WebElement emailidtxtbox;
	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continuebtn;
	
	@FindBy(name="employee.externalEmployeeCode")
	public WebElement eecodetxtbox;
	
	@FindBy(id="dobSpouse")
	public WebElement dohtxtbox;
	
	@FindBy(xpath = "//select[@name='employee.payFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencyarrowLink;
	
	@FindBy(xpath = "(//ul[@aria-hidden='false']/li[starts-with(.,'Bi-Weekly')])[1]")
	public WebElement biweeklypayfrequencyLink;
	
	@FindBy(xpath = "//select[@name='employee.employmentType']/following-sibling::span/span[1]")
	public WebElement employmentype1arrowlink;
	
	@FindBy(xpath = "(//ul[@aria-hidden='false']/li[contains(.,'Full Time')])[1]")
	public WebElement fulltimelink;
	
	@FindBy(xpath = "//select[@name='employee.paymentDetail.payType']/following-sibling::span/span[1]")
	public WebElement paytpearrowlink;
	
	@FindBy(xpath = "(//ul[@aria-hidden='false']/li[contains(.,'Salaried')])[1]")
	public WebElement salariedpaytypeLink ;
	
	@FindBy(name="employee.annualSalary_1")
	public WebElement employeeannuualsalarytxtbox ;
	
	@FindBy(name="employee.contactDetails.address.streetAddressLine1")
	public WebElement addressline1txtbox;
	
	@FindBy(name="employee.contactDetails.address.streetAddressLine2")
	public WebElement addressline2txtbox;
	
	@FindBy(name="employee.contactDetails.address.city")
	public WebElement citytxtbox;
	
	@FindBy(name="employee.contactDetails.address.zip")
	public WebElement ziptxtbox;
	
	@FindBy(xpath = "//select[@name='employee.contactDetails.address.county']/following-sibling::span/span[1]")
	public WebElement countyarrowLink;
	
	@FindBy(xpath = "//select[@name='employee.contactDetails.address.state']/following-sibling::span/span[1]")
	public WebElement statearrowLink;
	

	@FindBy(xpath = "//button[contains(.,'Save Employee and Send Email')]")
	public WebElement saveEmployeeandSendEmailButton;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelbutton;
	
	
	
	@FindBy(name="employee.ssn_1")
	public WebElement ssn1txtbox;
	
	@FindBy(name="employee.ssn_2")
	public WebElement ssn2txtbox;
	
	@FindBy(name="employee.ssn_3")
	public WebElement ssn3txtbox;
	
	
	@FindBy(xpath = "//a[contains(.,'Home')]")
	public WebElement homebutton;
	
	
	@FindBy(xpath = "//span[contains(.,'Save Employee')]")
	public WebElement saveeebutton;
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

   public void uploadcensusForEE(String fileName)
   {
	   
	   try {
		   
		   function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
		   Thread.sleep(7000);
		   function.clickUsingJavascript(addEEPlusIcon, "Add Employee Plus Icon");
		   Thread.sleep(7000);
		   function.clickUsingJavascript(uploadCensusBtn, "Upload Census Button");
		   function.enterOnlyData(fileInputLink, Reusables.root+"/src/main/resources/Assets/"+fileName+"", "File Uploaded Succesfully");
		   Thread.sleep(7000);
		   function.clickUsingwait(startUploadBtn, "Start Upload Button");
           Thread.sleep(45000);
           driver.navigate().refresh();  
           Thread.sleep(45000);
           
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   
   @FindBy(xpath = "//span[contains(text(),'File Center')]")
   public WebElement filecentrelink;
   @FindBy(xpath = "//a[contains(text(),'Download Request')]")
   public WebElement downloadrequestLink;
   
   @FindBy(xpath = "(//a[contains(text(),'Download Employee Roster File')])[1]")
   public WebElement downloadrosterfilelink;
   
   public void downloadcensusForEE()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
		   Thread.sleep(7000);
		   function.moveToElement(filecentrelink, "File Centre");
		   function.clickUsingJavascript(filecentrelink, "File Centre Link");
           Thread.sleep(30000);
		   function.clickUsingJavascript(downloadrequestLink, "Download Request Link");
		   String date=ApplicationCommonFunction.getCurrentSystemDate();
           WebElement threedotLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+date+"')]]/td//button"));
           function.clickUsingJavascript(threedotLink, "Three dot link");
           String path=System.getProperty("user.dir");
           String downloadedFile=function.readFileName(path+"\\downloadFolder", "Multi_Client");
           if(downloadedFile.length()>0)
           
           {
           	
   			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Downloaded Census For EE "+downloadedFile, ExtentColor.GREEN));

           	
           }
           
           else
           {
           	
   			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Download Census", ExtentColor.RED));
	
           	
           }
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   
   @FindBy(xpath = "//strong[contains(text(),'Employee can not be deleted because either the proposal has been shared or a payroll has been initiated.')]")
   public WebElement eedeletetxt;
   
   public void deleteEE()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
		   
		   List<WebElement> list=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
		   
		   for(int i=0;i<list.size();i++)
		   {
			   
			   function.clickUsingJavascript(list.get(i), "three dot button");
			   List<WebElement> deletebutton=driver.findElements(By.xpath("//li/button[contains(.,'Delete')]"));
			   function.clickUsingJavascript(deletebutton.get(i), "Delete button");
			   Thread.sleep(5000);
			   function.isElementPresent(eedeletetxt, "Employee can not be deleted because either the proposal has been shared or a payroll has been initiated");
		   }
		   
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   public void uploadcensusFornextEE(String fileName)
   {
	   
	   try {
		   
		   function.clickUsingJavascript(uploadCensusBtn, "Upload Census Button");
		   function.enterOnlyData(fileInputLink, Reusables.root+"/src/main/resources/Assets/"+fileName+"", "File Uploaded Succesfully");
		   Thread.sleep(3000);
		   function.clickUsingwait(startUploadBtn, "Start Upload Button");
           Thread.sleep(15000);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   
   
   public void createEEManuallyForParentER(int index,String xlsName,String sheetName,int emailIdIndexInSheet)
   {
	   
	   try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);
			
		   int randomNumber=function.generateRandomNumber();
		   Thread.sleep(7000);
		   function.clickUsingJavascript(addEEPlusIcon, "Add Employee Plus Icon");
		   
		   function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
		   String lastname="employee"+String.valueOf(randomNumber);
		   function.enterData(firstNametxtbox, "uzio", "First Name");
		   function.enterData(lastNametxtbox, lastname, "Last Name");
		   function.enterData(employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
		   function.clickUsingJavascript(malerb, "Male radio button");
		   
		  int fourdigitNumber=function.generateFourDigitRandomNumber();
		   String updatednumberLenth=String.valueOf(fourdigitNumber);
			if(updatednumberLenth.length()==3)
			{
				fourdigitNumber=fourdigitNumber+1000;
				
			}
			if(updatednumberLenth.length()==2)
			{
				fourdigitNumber=fourdigitNumber+1000;
				
			}
			
			
		   function.enterData(ssn1txtbox, map.get("SSN1").get(index), "SSN part1");
		   Thread.sleep(3000);
		   function.enterData(ssn2txtbox, map.get("SSN2").get(index), "SSN part2");
		   Thread.sleep(3000);
		   function.enterData(ssn3txtbox, String.valueOf(fourdigitNumber), "SSN part3");
		   Thread.sleep(3000);
		  ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName,index+1, 17, String.valueOf(fourdigitNumber));
		   String eeid="uzio"+lastname+"@mailinator.com";
		   Thread.sleep(3000);
		   function.enterData(emailidtxtbox, eeid, "Employee email id");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   function.enterData(eecodetxtbox, "EEID"+randomNumber, "Employee ID");
		   Thread.sleep(3000);
		   function.enterData(dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
		   Thread.sleep(3000);
		   function.scrollIntoElement(payfrequencyarrowLink, "");
		   function.clickUsingJavascript(payfrequencyarrowLink, "Pay Frequency Link");
		   Thread.sleep(3000);
		   function.clickUsingwait(biweeklypayfrequencyLink, "Bi-Weekly Pay frequency");

		   
		   function.clickUsingJavascript(employmentype1arrowlink, "Employement type arrow link");
		   Thread.sleep(3000);
		   function.clickUsingwait(fulltimelink, "Full time Link");

		   
		   function.clickUsingJavascript(paytpearrowlink, "Pay type arrow Link");

		   function.clickUsingwait(salariedpaytypeLink, "Salaried Link");
			
		   function.enterData(employeeannuualsalarytxtbox, map.get("Annual Salary").get(index), "Employee Salary");

		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(5000);
		   function.enterData(addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
		   function.enterData(addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
		   
		   function.scrollIntoElement(ziptxtbox, "");
		   
		    function.enterData(citytxtbox, map.get("City").get(index), "City");
		    Thread.sleep(5000);
		   function.enterDataUsingwait(ziptxtbox, map.get("Zip Code").get(index), "Zip code");
		   Thread.sleep(5000);
		   Thread.sleep(5000);
		   function.clickUsingJavascript(countyarrowLink, "County arrow Link");
		   Thread.sleep(5000);
		   WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
		   function.clickUsingwait(county, "county Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statearrowLink, "State arrow Link");
		   Thread.sleep(5000);
		   WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
		   function.clickUsingwait(state, "State Link");
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   function.clickUsingJavascript(saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
		   Thread.sleep(15000);
		   function.clickUsingJavascript(eesidemenuLink, "employee menu link");
		   Thread.sleep(5000);
		 ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName,index+1, emailIdIndexInSheet, eeid);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
   }
	   
	   public void createEEManuallyForWithoutSSN(int index,String xlsName,String sheetName,int emailIdIndexInSheet)
	   {
		   
		   try {
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);
				
			   int randomNumber=function.generateRandomNumber();
			   Thread.sleep(3000);
			   function.clickUsingJavascript(addEEPlusIcon, "Add Employee Plus Icon");
			   
			   function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			   String lastname="employee"+String.valueOf(randomNumber);
			   function.enterData(firstNametxtbox, "uzio", "First Name");
			   function.enterData(lastNametxtbox, lastname, "Last Name");
			   Thread.sleep(3000);
			   function.enterData(employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
			   Thread.sleep(3000);
			   function.clickUsingJavascript(malerb, "Male radio button");
			  
			   String eeid="uzio"+lastname+"@mailinator.com";
			   function.enterData(emailidtxtbox, eeid, "Employee email id");
			   function.clickUsingJavascript(continuebtn, "Continue  button");
			   function.enterData(eecodetxtbox, "EEID"+randomNumber, "Employee ID");
			   Thread.sleep(3000);
			   function.enterData(dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
			   Thread.sleep(3000);
			   function.scrollIntoElement(payfrequencyarrowLink, "");
			   function.clickUsingJavascript(payfrequencyarrowLink, "Pay Frequency Link");
			   Thread.sleep(3000);
			   function.clickUsingwait(biweeklypayfrequencyLink, "Bi-Weekly Pay frequency");

			   
			   function.clickUsingJavascript(employmentype1arrowlink, "Employement type arrow link");
			   Thread.sleep(3000);
			   function.clickUsingwait(fulltimelink, "Full time Link");

			   
			   function.clickUsingJavascript(paytpearrowlink, "Pay type arrow Link");

			   function.clickUsingwait(salariedpaytypeLink, "Salaried Link");
				
			   function.enterData(employeeannuualsalarytxtbox, map.get("Annual Salary").get(index), "Employee Salary");

			   Thread.sleep(3000);
			   function.clickUsingJavascript(continuebtn, "Continue  button");
			   Thread.sleep(7000);
			   function.clickUsingJavascript(continuebtn, "Continue  button");
			   Thread.sleep(7000);
			   function.enterData(addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
			   function.enterData(addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
			   function.scrollIntoElement(ziptxtbox, "");
			    function.enterData(citytxtbox, map.get("City").get(index), "City");
			    Thread.sleep(3000);
			   function.enterData(ziptxtbox, map.get("Zip Code").get(index), "Zip code");
			   Thread.sleep(5000);
			   function.clickUsingJavascript(countyarrowLink, "County arrow Link");
			   Thread.sleep(5000);
			   WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
			   function.clickUsingwait(county, "county Link");
			   Thread.sleep(5000);
			   function.clickUsingJavascript(statearrowLink, "State arrow Link");
			   Thread.sleep(5000);
			   WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
			   function.clickUsingwait(state, "State Link");
			   function.clickUsingJavascript(continuebtn, "continue  button");
			   function.clickUsingJavascript(saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
			   Thread.sleep(5000);
			   function.clickUsingJavascript(homebutton, "Home button");
			   function.clickUsingJavascript(eemainMenuLink, "employee menu link");
			   Thread.sleep(5000);
			 ExcelUtils.setExcelSingleCellValue("BenefitTestData", sheetName,index+1, emailIdIndexInSheet, eeid);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		   
	   
	   
	   
   }
   
   
   
   public void createEEManuallyForChildERByTestData(int index,String xlsName,String sheetName)
   {
	   
	   try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);

		   int randomNumber=function.generateRandomNumber();
		   function.clickUsingJavascript(addEEPlusIcon, "Add Employee Plus Icon");
		   
		   function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
		   String lastname="employee"+String.valueOf(randomNumber);
		   function.enterData(firstNametxtbox, "uzio", "First Name");
		   function.enterData(lastNametxtbox, lastname, "Last Name");
		   Thread.sleep(3000);
		   function.enterData(employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
		   function.clickUsingJavascript(malerb, "Male radio button");
		   
		   function.enterData(ssn1txtbox, map.get("SSN1").get(index), "SSN part1");
		   function.enterData(ssn2txtbox, map.get("SSN2").get(index), "SSN part2");
		   function.enterData(ssn3txtbox, map.get("SSN3").get(index), "SSN part3");
		   String eeid="uzio"+lastname+"@mailinator.com";
		   function.enterData(emailidtxtbox, eeid, "Employee email id");
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   function.enterData(eecodetxtbox, "EEID"+randomNumber, "Employee ID");
		   
		   function.enterData(dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
		   function.scrollIntoElement(payfrequencyarrowLink, "");
		   Thread.sleep(3000);
		   function.clickUsingwait(payfrequencyarrowLink, "Pay Frequency Link");
		   Thread.sleep(3000);
		   function.clickUsingwait(biweeklypayfrequencyLink, "Bi-Weekly Pay frequency");
		   function.clickUsingwait(employmentype1arrowlink, "Employement type arrow link");
		   Thread.sleep(3000);
		   function.clickUsingwait(fulltimelink, "Full time Link");
		   function.clickUsingwait(paytpearrowlink, "Pay type arrow Link");
		   function.clickUsingwait(salariedpaytypeLink, "Salaried Link");
		   function.enterData(employeeannuualsalarytxtbox, map.get("Annual Salary").get(index), "Employee Salary");
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.enterData(addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
		   function.enterData(addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
		   function.scrollIntoElement(ziptxtbox, "");
		   function.enterData(citytxtbox, map.get("City").get(index), "City");
		   Thread.sleep(3000);
		   function.enterData(ziptxtbox, map.get("Zip Code").get(index), "Zip code");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(countyarrowLink, "Country arrow Link");
		   Thread.sleep(3000);
		   WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
		   function.clickUsingwait(county, "county Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statearrowLink, "State arrow Link");
		   Thread.sleep(5000);
		   WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
		   function.clickUsingwait(state, "State Link");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
		   function.clickUsingJavascript(homebutton, "Home button");
		   function.clickUsingJavascript(eemainMenuLink, "employee menu link");
		   Thread.sleep(5000);
		
		   Thread.sleep(5000);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
	   
	   
	   
   }
   
   public void createEEManuallyWithSameEmail(int index,String xlsName,String sheetName)
   {
	   
	   try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);
            int randomnumber=function.generateRandomNumber();
		   function.clickUsingJavascript(addEEPlusIcon, "Add Employee Plus Icon");
		   String eeid=map.get("EmailId").get(index);
		   function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
		   String lastname=eeid.replace("@mailinator.com", "").replace("uzio", "");
		   function.enterData(firstNametxtbox, "uzio", "First Name");
		   function.enterData(lastNametxtbox, lastname, "Last Name");
		   Thread.sleep(5000);
		   function.enterData(employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(malerb, "Male radio button");
		   
		   function.enterData(ssn1txtbox, map.get("SSN1").get(index), "SSN part1");
		   function.enterData(ssn2txtbox, map.get("SSN2").get(index), "SSN part2");
		   function.enterData(ssn3txtbox, map.get("SSN3").get(index), "SSN part3");
		   
		   function.enterData(emailidtxtbox, eeid, "Employee email id");
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   function.enterData(eecodetxtbox, "EE"+randomnumber, "Employee ID");
		   
		   function.enterData(dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
		   function.scrollIntoElement(payfrequencyarrowLink, "");
		   function.clickUsingwait(payfrequencyarrowLink, "Pay Frequency Link");
		   function.clickUsingwait(biweeklypayfrequencyLink, "Bi-Weekly Pay frequency");

		   function.clickUsingwait(employmentype1arrowlink, "Employement type arrow link");
		   function.clickUsingwait(fulltimelink, "Full time Link");
		   function.clickUsingwait(paytpearrowlink, "Pay type arrow Link");
		   function.clickUsingwait(salariedpaytypeLink, "Salaried Link");
			
		   function.enterData(employeeannuualsalarytxtbox, map.get("Annual Salary").get(index), "Employee Salary");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.enterData(addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
		   function.enterData(addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
		   function.scrollIntoElement(ziptxtbox, "");
		   function.enterData(citytxtbox, map.get("City").get(index), "City");
		   Thread.sleep(3000);
		   function.enterData(ziptxtbox, map.get("Zip Code").get(index), "Zip code");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(countyarrowLink, "Country arrow Link");
		   Thread.sleep(3000);
		   WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
		   function.clickUsingwait(county, "county Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statearrowLink, "State arrow Link");
		   Thread.sleep(5000);
		   WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
		   function.clickUsingwait(state, "State Link");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
		   Thread.sleep(7000);
		   function.clickUsingJavascript(homebutton, "Home button");
		   function.clickUsingJavascript(eemainMenuLink, "employee menu link");
		   Thread.sleep(5000);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
	   
	   
	   
   }
   
   
   public void createEEManuallyUsingTestData(int index,String xlsName,String sheetName)
   {
	   
	   try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);

		   int randomNumber=function.generateRandomNumber();
		   function.clickUsingJavascript(addEEPlusIcon, "Add Employee Plus Icon");
		   
		   function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
		   function.enterData(firstNametxtbox, "uzio", "First Name");
		   function.enterData(lastNametxtbox, map.get("LastName").get(0), "Last Name");
		   function.enterData(employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
		   function.clickUsingJavascript(malerb, "Male radio button");
		   
		  
		   function.enterData(emailidtxtbox, map.get("EmailId").get(index), "Employee email id");
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   function.enterData(eecodetxtbox, "EEID"+randomNumber, "Employee ID");
		   
		   function.enterData(dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
		   function.scrollIntoElement(payfrequencyarrowLink, "");
		   Thread.sleep(3000);
		   function.clickUsingwait(payfrequencyarrowLink, "Pay Frequency Link");
		   Thread.sleep(3000);
		   function.clickUsingwait(biweeklypayfrequencyLink, "Bi-Weekly Pay frequency");
		   function.clickUsingwait(employmentype1arrowlink, "Employement type arrow link");
		   Thread.sleep(3000);
		   function.clickUsingwait(fulltimelink, "Full time Link");
		   function.clickUsingwait(paytpearrowlink, "Pay type arrow Link");
		   function.clickUsingwait(salariedpaytypeLink, "Salaried Link");
		   function.enterData(employeeannuualsalarytxtbox, map.get("Annual Salary").get(index), "Employee Salary");
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.enterData(addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
		   function.enterData(addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
		   Thread.sleep(3000);
		   function.scrollIntoElement(ziptxtbox, "");
		   function.enterData(citytxtbox, map.get("City").get(index), "City");
		   Thread.sleep(3000);
		   function.enterData(ziptxtbox, map.get("Zip Code").get(index), "Zip code");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(countyarrowLink, "Country arrow Link");
		   Thread.sleep(3000);
		   WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
		   function.clickUsingwait(county, "county Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statearrowLink, "State arrow Link");
		   Thread.sleep(5000);
		   WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
		   function.clickUsingwait(state, "State Link");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(continuebtn, "Continue  button");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
		   function.clickUsingJavascript(homebutton, "Home button");
		   function.clickUsingJavascript(eemainMenuLink, "employee menu link");
		   Thread.sleep(5000);
		
		   Thread.sleep(5000);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
	   
	   
	   
   }
   
   
  
	
	
}
