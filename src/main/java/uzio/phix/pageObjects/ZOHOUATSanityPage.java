package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;

public class ZOHOUATSanityPage extends BaseTestClass{



	@FindBy(xpath = "//div/a[contains(text(),'Candidates')]")
	public WebElement candidatesLink;

	@FindBy(xpath = "//input[@id='plusBtn']")
	public WebElement plusbutton;


	@FindBy(xpath = "//input[@data-name='First Name']")
	public WebElement firstnametxtbox;

	@FindBy(xpath = "//input[@data-label='Middle Name']")
	public WebElement middlenametxtbox;

	@FindBy(xpath = "//input[@data-name='Last Name']")
	public WebElement  lastnametxtbox;

	@FindBy(xpath = "(//input[@class='cxBorderBottom '])[1]")
	public WebElement mobiletxtbox;

	@FindBy(xpath = "//input[@data-name='Email']")
	public WebElement   emailtxtbox;


	@FindBy(xpath = "//input[@data-name='Secondary Email']")
	public WebElement secondaryemailtxtbox;

	@FindBy(xpath = "//input[@data-label='Social Security Numb']")
	public WebElement ssntxtbox;

	@FindBy(xpath = "//input[@data-label='Date of Birth']")
	public WebElement  dobtxtbox;

	@FindBy(id="employeeDob")
	public WebElement prospectdobtxtbox;


	@FindBy(xpath = "//input[@data-label='Street']")
	public WebElement  streettxtbox ;

	@FindBy(xpath = "//input[@data-label='Zip Code']")
	public WebElement  zipcodetxtbox;


	@FindBy(xpath = "//input[@data-label='City']")
	public WebElement citytxtbox;

	@FindBy(xpath = "//input[@data-label='State']")
	public WebElement statetxtbox;

	@FindBy(xpath = "//input[@data-label='Country']")
	public WebElement countrytxtbox;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[2])[1]")
	public WebElement  candidatesarrowLink;

	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[9]")
	public WebElement  employmenttypearrowLink;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[11]")
	public WebElement  paytypearrowLink;

	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[12]")
	public WebElement  genderarrowLink;

	@FindBy(xpath = "//input[@data-label='Job Title']")
	public WebElement  jobtitletxtbox;

	@FindBy(xpath = "//input[@data-label='Pay Amount']")
	public WebElement payamounttxtbox;

	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[14]")
	public WebElement  payfrequencyarrowLink ;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[15]")
	public WebElement federalfillingstatusarrowLink  ;

	@FindBy(xpath = "//input[@data-label='Federal Dependent Total Claim']")
	public WebElement  federaldeptotalclaimedtxtbox;

	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[16]")
	public WebElement   statefillingsgtatusarrowLink;


	@FindBy(xpath = "//input[@data-label='State Exemption Claimed']")
	public WebElement statteexemptionclaimedttxbox ;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[17]")
	public WebElement sourcearrowLink;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[18]")
	public WebElement  paymentmethodarrowLink;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[19]")
	public WebElement accountypearrow;


	@FindBy(xpath = "//input[@data-label='Bank Routing']")
	public WebElement bankroutingtxtbox;


	@FindBy(xpath = "//input[@data-label='Bank Account']")
	public WebElement bankaccount ;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[20]")
	public WebElement deductionamountarrowLink;


	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single']/span[1])[21]")
	public WebElement workercompensationcodearrowLink;


	@FindBy(id="login_id")
	public WebElement usernamezohotztbox;

	@FindBy(xpath = "//button/span[contains(text(),'Next')]")
	public WebElement nextbutton;


	@FindBy(id="password")
	public WebElement passwordzohotztbox;

	@FindBy(xpath = "//button/span[contains(text(),'Sign in')]")
	public WebElement signinbutton;


	@FindBy(xpath = "//span[@aria-labelledby='select2-Crm_Leads_FIRSTNAME_SALUTATION-container']/span[1]")
	public WebElement sirnamearrowLink;


	@FindBy(xpath = "//input[@data-label='Additional Deduction']")
	public WebElement additionaldeductiontxtbox;


	@FindBy(id="saveLeadsBtn")
	public WebElement savebutton;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savechbutton;


	ApplicationCommonFunction function=new ApplicationCommonFunction();



	public void loginInZOHO()
	{

		try {
			driver.get("https://recruitsandbox.zoho.com/");

			function.enterDataUsingwait(usernamezohotztbox, "gaurav.arora@uzio.com", "gaurav.arora@uzio.com");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.enterDataUsingwait(passwordzohotztbox, "Qwerty@12", "Qwerty@12");
			function.clickUsingJavascript(signinbutton, "Sign In button");
			Thread.sleep(7000);
			getScreenshot("ZOHOLogin");



		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	@FindBy(xpath = "//button[contains(.,'Later')]")
	public List<WebElement> laterbutton;

	public void createCandidates(int index)
	{


		try {


			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			int ssn=ApplicationCommonFunction.generateNineDigitRandomNumber();
			function.clickUsingJavascript(candidatesLink, "Candidates Link");
			function.clickUsingJavascript(plusbutton, "plus button");

			function.clickUsingwait(sirnamearrowLink, "First Name arrow Link");			
			WebElement firstnamesirname=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[contains(text(),'"+map.get("First Name title").get(index)+"')]"));
			function.clickUsingwait(firstnamesirname, ""+map.get("First Name title").get(index)+"");

			if(!(map.get("First Name").get(index).equals("NA")))
			{
				function.enterData(firstnametxtbox, map.get("First Name").get(index), map.get("First Name").get(index));
			}
			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				function.enterData(middlenametxtbox, map.get("Middle Name").get(index), map.get("Middle Name").get(index));
			}
			System.out.println( map.get("Last Name").get(index).toString()+String.valueOf(ssn));
			function.enterData(lastnametxtbox, map.get("Last Name_Old").get(index).toString()+String.valueOf(ssn), map.get("Last Name_Old").get(index));
			Thread.sleep(5000);
			function.enterData(mobiletxtbox, map.get("Mobile").get(index),map.get("Mobile").get(index));

			String worksemail="works"+String.valueOf(ssn)+"@mailinator.com";
			String personalemail="personal"+String.valueOf(ssn)+"@mailinator.com";
			ExcelUtils.setExcelSingleCellValue("ZOHO","All Data Set", index+1, 32, personalemail);
			ExcelUtils.setExcelSingleCellValue("ZOHO","All Data Set", index+1, 33, worksemail);

			String LatNamedata=map.get("Last Name_Old").get(index).toString()+String.valueOf(ssn);
			ExcelUtils.setExcelSingleCellValue("ZOHO","All Data Set", index+1, 3, LatNamedata);

			function.enterData(emailtxtbox, worksemail, ""+worksemail+"");
			function.enterData(secondaryemailtxtbox, personalemail, ""+personalemail+"");

			if(index==9)
			{

				String finalssn=String.valueOf(ssn).substring(0, 3)+"-"+String.valueOf(ssn).substring(3, 5)+"-"+String.valueOf(ssn).substring(5, 9);
				function.enterData(ssntxtbox, String.valueOf(finalssn), " "+finalssn+" enetered");
				ExcelUtils.setExcelSingleCellValue("ZOHO","All Data Set", index+1, 5, finalssn);
			}
			else
			{
				function.enterData(ssntxtbox, String.valueOf(ssn), " "+ssn+" enetered");
				ExcelUtils.setExcelSingleCellValue("ZOHO","All Data Set", index+1, 5, String.valueOf(ssn));
			}

			function.enterData(dobtxtbox,map.get("Date of Birth").get(index), ""+map.get("Date of Birth").get(index)+"");


			function.enterData(zipcodetxtbox, map.get("Zip").get(index), ""+map.get("Zip").get(index)+"");
			WebElement ziplink=driver.findElement(By.xpath("(//li[@class='ui-menu-item']/a)[1]"));
			function.clickUsingJavascript(ziplink, "clicked on Zip Link");
			function.enterData(streettxtbox, map.get("Street").get(index), ""+map.get("Street").get(index)+"");


			//CNF INFO
			function.moveToElement(paytypearrowLink, "Federal Filling status arrow Link");

			function.clickUsingwait(employmenttypearrowLink, "Employment Type");
			WebElement eetype=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Employment Type").get(index)+"')]"));
			function.clickUsingwait(eetype, ""+map.get("Employment Type").get(index)+"");

			WebElement workstartdate=driver.findElement(By.xpath("//input[@data-displaylabel='Work Start Date']"));
			function.enterDataUsingwait(workstartdate, ApplicationCommonFunction.getCurrentSystemDate(), ApplicationCommonFunction.getCurrentSystemDate());
			function.moveToElement(payfrequencyarrowLink, "pay frequency arrow Link");
			function.clickUsingwait(paytypearrowLink, "Pay Type");
			WebElement paytype=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Pay Type").get(index)+"')]"));
			function.clickUsingwait(paytype, ""+map.get("Pay Type").get(index)+"");
			Thread.sleep(10000);

			function.clickUsingwait(genderarrowLink, "Gender arrow");
			WebElement gendertype=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Gender").get(index)+"')]"));
			function.clickUsingwait(gendertype, ""+map.get("Gender").get(index)+"");
			Thread.sleep(10000);

			WebElement paytypetxtbox=driver.findElement(By.xpath("//input[@data-zcqa='Pay Amount']"));
			function.enterData(paytypetxtbox, map.get("PayAmount").get(index), ""+map.get("PayAmount").get(index)+"");

			function.moveToElement(statefillingsgtatusarrowLink, "");
			function.clickUsingwait(payfrequencyarrowLink, "Pay Frequency");
			WebElement payfrequency=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
			function.clickUsingwait(payfrequency, ""+map.get("Pay Frequency").get(index)+"");
			Thread.sleep(10000);
			WebElement filling=driver.findElement(By.xpath("//input[@data-label='State Exemption Claimed']"));
			function.moveToElement(filling, "");

			function.clickUsingwait(federalfillingstatusarrowLink, "Federal Filling status arrow Link");
			WebElement federalfillingstatus=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Federal Filing Status").get(index)+"')]"));
			function.clickUsingwait(federalfillingstatus, ""+map.get("Federal Filing Status").get(index)+"");


			function.enterDataUsingwait(federaldeptotalclaimedtxtbox, map.get("Federal Dependent Total Claim").get(index), ""+map.get("Federal Dependent Total Claim").get(index)+"");


			function.clickUsingwait(statefillingsgtatusarrowLink, "State Filling status arrow Link");
			WebElement statefillingstatus=driver.findElement(By.xpath("(//li/span[starts-with(text(),'"+map.get("State Filing Status").get(index)+"')])[1]"));
			function.clickUsingwait(statefillingstatus, ""+map.get("State Filing Status").get(index)+"");
			Thread.sleep(15000);

			function.enterOnlyData(statteexemptionclaimedttxbox, map.get("State Exemption Claimed").get(index), ""+map.get("State Exemption Claimed").get(index)+"");

			function.moveToElement(paymentmethodarrowLink, "Payment method arrow Link");//need to add source then this
			function.moveToElement(bankaccount, "Payment method arrow Link");
			Thread.sleep(15000);
			function.clickUsingAction(paymentmethodarrowLink, "Payment method arrow Link");
			Thread.sleep(5000);
			WebElement paymentmethod=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Payment Method").get(index)+"')]"));
			function.clickUsingwait(paymentmethod, ""+map.get("Payment Method").get(index)+"");

			function.moveToElement(deductionamountarrowLink, "deduction amount arrow Link");
			function.clickUsingwait(accountypearrow, "Account type arrow Link");
			Thread.sleep(5000);
			WebElement accountype=driver.findElement(By.xpath("//span[@class='select2-dropdown select2-dropdown--below']//span[starts-with(text(),'"+map.get("Account Type").get(index)+"')]"));
			function.clickUsingwait(accountype, ""+map.get("Account Type").get(index)+"");

			function.enterDataUsingwait(bankroutingtxtbox, map.get("Bank Routing").get(index), ""+map.get("Bank Routing").get(index)+"");

			function.enterDataUsingwait(bankaccount, map.get("Bank Account").get(index), ""+map.get("Bank Account").get(index)+"");

			function.moveToElement(statefillingsgtatusarrowLink, "Deduction amount arrow Link");
			Thread.sleep(5000);
			function.clickUsingwait(deductionamountarrowLink, "Deduction amount arrow Link");
			Thread.sleep(5000);
			WebElement deductionamount=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/span[contains(text(),'"+map.get("Deduction Amount").get(index)+"')]"));
			function.clickUsingwait(deductionamount, ""+map.get("Deduction Amount").get(index)+"");

			function.enterDataUsingwait(additionaldeductiontxtbox, map.get("additionaldeduction").get(index), ""+map.get("additionaldeduction").get(index)+"");


			function.clickUsingwait(workercompensationcodearrowLink, "Worker compensation code arrow Link");
			WebElement workercompensationcode=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Workers Compensation Code").get(index)+"')]"));
			function.clickUsingwait(workercompensationcode, ""+map.get("Workers Compensation Code").get(index)+"");

			function.clickUsingwait(savebutton, "Save button");


			Thread.sleep(15000);
			WebElement changestatusLink=driver.findElement(By.xpath("//span[@id='detail_status_link']/a"));
			function.clickUsingwait(changestatusLink, "Change status Link");

			Thread.sleep(10000);
			int oksize=driver.findElements(By.xpath("//input[@value='OK'][contains(@onclick,'popupnew')]")).size();
			if(oksize>0)
			{

				WebElement okbutton=driver.findElement(By.xpath("//input[@value='OK'][contains(@onclick,'popupnew')]"));
				function.clickUsingwait(okbutton, "Ok button");
			}
			Thread.sleep(10000);
			WebElement newLink=driver.findElement(By.xpath("//div[@id='change-status-select-sbox']/span[contains(text(),'New')]"));
			function.clickUsingJavascript(newLink, "New arrow Link");
			Thread.sleep(10000);

			int searchhiresize=driver.findElements(By.xpath("//input[@id='change-status-select-ssearch']")).size();
			WebElement searchhire=driver.findElement(By.xpath("(//input[@id='change-status-select-ssearch'])["+searchhiresize+"]"));
			function.enterDataUsingwait(searchhire, "Hired", "Hired");

			int hiredLinksize=driver.findElements(By.xpath("(//li[contains(text(),'Hired')])")).size();
			WebElement hiredLink=driver.findElement(By.xpath("(//li[contains(text(),'Hired')])["+hiredLinksize+"]"));
			function.clickUsingwait(hiredLink, "Hired Link");


			WebElement updatebutton=driver.findElement(By.xpath("//input[contains(text(),'Update')]"));
			function.clickUsingwait(updatebutton, "Update button");
			Thread.sleep(10000);


		} catch (Exception e) {

			e.printStackTrace();
		}

	}


	public void validatesAllCandidates(int index)
	{


		try {
			function.clickUsingJavascript(candidatesLink, "Candidates Link");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			String name=map.get("Last Name").get(index);

			WebElement candidate=driver.findElement(By.xpath("//tr[td/a[contains(text(),'"+name+"')]]/td/div[contains(text(),'Hired')]"));
			function.isElementPresent(candidate, name);
			getScreenshot("AllCandidates");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//img[@data-zcqa='profile_picture']")
	public WebElement profilepicturelink;

	@FindBy(xpath = "//a[contains(.,'Sign Out')]")
	public WebElement signoutlink;

	public void signoutZOHO()
	{

		try {
			function.clickUsingJavascript(profilepicturelink, "Profile picture Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(signoutlink, "signout Link");
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}


	@FindBy(xpath = "//a[contains(.,'Prospective Employees')]")
	public WebElement prospectemployeeLink;

	@FindBy(xpath = "//button[contains(text(),'Continue')]")
	public WebElement continuebutton;

	@FindBy(xpath = "//span[contains(text(),'Continue')]")
	public WebElement continue2button;


	@FindBy(xpath = "//label[@for='searchProspectiveEmployees']/span[2]")
	public WebElement searchEELink;

	@FindBy(id="searchProspectiveEmployees")
	public WebElement searchtxtbox;

	@FindBy(xpath = "(//button[@class='hc-three-dots'])[2]")
	public WebElement threedotLink;

	@FindBy(xpath = "//button[contains(text(),'Onboard')]")
	public WebElement onboardeelink;

	@FindBy(name="employee.hireDate")
	public WebElement onbaordhiredatetxtbox;

	@FindBy(name="employee.noOfHours")
	public WebElement numberofhourstxtbox;

	@FindBy(name="employee.paymentDetail.hourlyRate_1")
	public WebElement hourlyratetxtbox;

	@FindBy(name="hourlyRate_1")
	public WebElement onboardhourratetxtbox;

	@FindBy(name="employee.annualSalary_1")
	public WebElement onbaordannualSalarytxtbox;

	public void reachProspectTab()
	{
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		function.clickUsingJavascript(page.eemainMenuLink, "Employees Main Menu Link");
		function.clickUsingwait(prospectemployeeLink, "Prospect EE Link");
		function.clickUsingwait(searchEELink, "Search EE Link");
	}

	public void ProspectTab()
	{
		AddEmployeeByCensusUploadPage page = PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
		function.clickUsingJavascript(page.eemainMenuLink, "Employees Main Menu Link");
		function.clickUsingwait(prospectemployeeLink, "Prospect EE Link");
	}

	public void validateallProspectEE(int index,String Environment)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");


			Thread.sleep(10000);
			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchProspectiveEmployees']/span[2]"));
			//	Actions ac=new Actions(driver);
			//ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();
			function.clickUsingJavascript(searchonboardLink, "");
			function.enterAndPressEnterUsingAction(searchfocusprospttxbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");

			Thread.sleep(10000);
			String name=map.get("Last Name").get(index);
			WebElement eeRow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+name+"')]]/td[contains(.,'Draft')]"));
			function.isElementPresent(eeRow, name);
			Thread.sleep(7000);
			WebElement eelink=driver.findElement(By.xpath("//tr/td/a[contains(.,'"+name+"')]"));
			function.clickUsingJavascript(eelink, ""+name+" link");

			String url=driver.getCurrentUrl();
			String s2[]=url.split("prospectEmployee");
			String s3[]=s2[1].split("/");
			String prospecid=s3[1];
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			String query="select * from ups_emp_direct_deposit where prospect_identifier='"+prospecid+"'";
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			String payment_method_data=DBUtils.FetchColumnValue(query, "PAYMENT_METHOD");
			String percentage_data=DBUtils.FetchColumnValue(query, "PERCENTAGE");
			String payment_method_Xls=map.get("Payment Method_DB").get(index);
			String percentage_XLS="";
			if(payment_method_Xls.equals("DIRECT_DEPOSIT"))
			{
				percentage_XLS="100";
			}
			else
			{
				percentage_XLS=null;
			}
			if(payment_method_data.equals("DIRECT_DEPOSIT"))
			{
				if(payment_method_data.equals(payment_method_Xls) && percentage_data.equals(percentage_XLS))
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Payment Method "+payment_method_data+" and "+payment_method_Xls+" and and Percentage ", ExtentColor.GREEN));

				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate Payment Method "+payment_method_data+" and "+payment_method_Xls+" and Percentage ", ExtentColor.RED));

				}
			}

			if(payment_method_data.equals("CHECK"))
			{
				if(payment_method_data.equals(payment_method_Xls) && percentage_data==percentage_XLS)
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Payment Method "+payment_method_data+" and "+payment_method_Xls+" and and Percentage ", ExtentColor.GREEN));

				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate Payment Method "+payment_method_data+" and "+payment_method_Xls+" and Percentage ", ExtentColor.RED));

				}
			}

			WebElement cancel=driver.findElement(By.xpath("//button[contains(.,'Cancel')]"));
			function.clickUsingJavascript(cancel, "Cancel button");
			Thread.sleep(7000);
			//function.clickUsingwait(searchtxtbox, "");
			//searchtxtbox.clear();
		} catch (Exception e) {
			getScreenshot("prospectEE");
			e.printStackTrace();
		}


	}


	public void clickOnOnBaord(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			Thread.sleep(17000);

			function.enterAndPressEnterUsingAction(searchtxtbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(8000);
			String name=map.get("Last Name").get(index);
			WebElement eeRow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+name+"')]]/td/div/button"));

			function.clickUsingwait(eeRow, name);
			WebElement onbaordEE=driver.findElement(By.xpath("//button[contains(text(),'Onboard')]"));
			function.clickUsingwait(onbaordEE, "Onboard Link");
			Thread.sleep(7000);
			WebElement continuebtn=driver.findElement(By.xpath("//button[contains(text(),'Continue')]"));
			function.clickUsingwait(continuebtn, "Continue button");
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void validateDeduction(int index)
	{


		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			function.clickUsingJavascript(onbaordedEELink, "Onbaorded EE link");

			String name=map.get("Last Name").get(index);
			Thread.sleep(7000);
			WebElement searchonboardLink=driver.findElement(By.xpath("//input[@id='searchForFocus']"));

			Actions ac=new Actions(driver);
			ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();
			Thread.sleep(7000);
			WebElement eeRow=driver.findElement(By.xpath("//tr/td/a[contains(.,'"+name+"')]"));

			function.clickUsingwait(eeRow, name);
			Thread.sleep(5000);
			WebElement payrollTab=driver.findElement(By.xpath("//li/a[contains(text(),'Payroll')][@ng-click='selectTab(tab)']"));
			function.clickUsingJavascript(payrollTab, "Payroll Tab");

			WebElement deductiontab=driver.findElement(By.xpath("//a[span[contains(text(),'Deductions')]]"));
			function.clickUsingJavascript(deductiontab, "Deduction tab");

			String deductionamount=map.get("Deduction Amount").get(index);
			if(deductionamount.equals("Placement Fee"))
			{
				WebElement deductionamount2=driver.findElement(By.xpath("//tr[td/a[contains(.,'Placement Fee')]][td[contains(.,'$55.00')]]/td/div/button"));
				function.isElementPresent(deductionamount2, "Placement Fee with $ 55.00");
			}
			else if(deductionamount.equals("Drug Screen"))
			{
				WebElement deductionamount1=driver.findElement(By.xpath("//tr[td/a[contains(.,'Drug Screen')]][td[contains(.,'$10.00')]]/td/div/button"));
				function.isElementPresent(deductionamount1, "Drug screen with $10.00");
			}
			else
			{

				WebElement nodeduction=driver.findElement(By.xpath("//div[contains(text(),'0 Deduction(s)')]"));
				function.isElementPresent(nodeduction, "0 Deduction");

			}


			FITAndSITTab(index);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void clickOnCompleteHiring(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			function.enterAndPressEnterUsingAction(searchtxtbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");

			String name=map.get("Last Name").get(index);
			Thread.sleep(7000);
			WebElement eeRow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+name+"')]]/td/div/button"));

			function.clickUsingwait(eeRow, name);
			WebElement onbaordEE=driver.findElement(By.xpath("//button[contains(text(),'Complete Hiring')]"));
			function.clickUsingwait(onbaordEE, "Complete Hiring");

		} catch (Exception e) {

			e.printStackTrace();
		}


	}




	public void onBoardingEE(int index)
	{

		try {
			//Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");


			function.clickUsingwait(continuebutton, "Continue button");
			function.clickUsingwait(continue2button, "Continue button");

			function.clickUsingwait(continue2button, "Continue button");





		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	@FindBy(name="firstname")
	public WebElement firstnameEEtxtbox;

	@FindBy(name="middleName")
	public WebElement middlenameEEtxtbox;

	@FindBy(name="lastName")
	public WebElement lastnameEEtxtbox;

	@FindBy(name="email")
	public WebElement emailEEtxtbox;


	@FindBy(name="phoneNumber")
	public WebElement phoneEEtxtbox;


	@FindBy(xpath = "//label[contains(@class,'active')]/input[@id='Female']")
	public WebElement femaleactiverb;

	@FindBy(xpath = "//label[contains(@class,'active')]/input[@id='Male']")
	public WebElement maleactiverb;

	@FindBy(xpath = "//label[input[@id='Male']]")
	public WebElement maledeactiverb;

	@FindBy(xpath = "//button[contains(.,'Save and Continue')]")
	public WebElement saveandcontinuebutton;


	@FindBy(xpath = "//button[contains(.,'t want to')]")
	public WebElement idonotwanttosendofferbutton;

	@FindBy(name="hireDate")
	public WebElement hiredatetxtbox;


	@FindBy(name="annualSalary_1")
	public WebElement annualSalarytxtbox;

	@FindBy(xpath = "//button[contains(text(),'Setup Self Onboarding')]")
	public WebElement setupselfonboardingbutton;

	@FindBy(name="prospectEmail")
	public WebElement prospectpersonalEmailtxtbox;

	@FindBy(name="workEmail")
	public WebElement prospectworkEmailtxtbox;

	@FindBy(xpath = "//div[label[contains(.,'Employee ID')]]//input")
	public WebElement eeidtxtbox;

	@FindBy(xpath = "//form[@name='assignDocsForm']/div[contains(.,'Offer Letters (0)')]")
	public WebElement offerlettertxt;

	@FindBy(xpath = "//form[@name='assignDocsForm']/div[contains(.,'Agreements (0)')]")
	public WebElement agreementstxt;


	@FindBy(xpath = "//form[@name='assignDocsForm']/div[contains(.,'Employee Handbooks (0)')]")
	public WebElement eehandbookstxt;


	@FindBy(xpath = "//form[@name='assignDocsForm']/div[contains(.,'Tax and Compliance Forms (10)')]")
	public WebElement taxandcomplianceformtxt;

	@FindBy(xpath = "//form[@name='assignDocsForm']/div[contains(.,'Custom (0)')]")
	public WebElement customtxt;

	@FindBy(xpath = "//p[contains(.,'You have not created any onboarding tasks to assign.')]")
	public WebElement notasktxt;


	@FindBy(xpath = "//h2[contains(.,'Onboarding Invitation Email')]")
	public WebElement onbardingeventemailtxt;

	@FindBy(xpath = "(//input[@name='subjectLine'])[1]")
	public WebElement worksemailidtxtbox;

	@FindBy(xpath = "(//input[@name='subjectLine'])[2]")
	public WebElement subjectlinetxt;


	@FindBy(xpath = "//div[@class='note-editable']")
	public WebElement notesmailbodytxtbox;

	@FindBy(xpath = "//button[@data-original-title='Insert Smart fields']")
	public WebElement insertsmartfieldlink;

	@FindBy(xpath = "//span[contains(.,'Prospect Employee Register WebLink')]")
	public WebElement annualregisterweblinklink;

	@FindBy(xpath = "//span[contains(.,'Bonus')]")
	public WebElement annualsalarylink;



	@FindBy(xpath = "//li[contains(.,'Once the employee completes the onboarding, we')][contains(.,'will notify you.')]")
	public WebElement onboardnotificationtxt;

	@FindBy(xpath = "//span[contains(.,'Send Onboarding Invitation')]")
	public WebElement sendonbardingeventlink;

	@FindBy(xpath = "//div[@role='alert'][contains(.,'Self onboarding invitation sent successfully')]")
	public WebElement selfonbrdinginvitaionsendtxt;



	/**

	1) Complete Hiring without Offer

	1.1) Without offer>Setup Self Onboarding 
	 **/
	public void setupcompletehiringCase1(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");


			String firstname=function.getValue(firstnameEEtxtbox, "FirstName");
			function.validateFieldValue(firstname, map.get("First Name").get(index));

			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue=map.get("Middle Name").get(index);
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String middlename=function.getValue(middlenameEEtxtbox, "Middle Name");
				function.validateFieldValue(middlename,middlenamevalue );
			}
			String lastname=function.getValue(lastnameEEtxtbox, "LastName");
			function.validateFieldValue(lastname, map.get("Last Name").get(index));

			String email=function.getValue(emailEEtxtbox, "Email");
			function.validateFieldValue(email, map.get("personalEmail").get(index));

			String phone=function.getValue(phoneEEtxtbox, "Mobile");
			getScreenshot("FirstValidation");
			function.validateFieldValue(phone, getPhoneNumber(map.get("Mobile").get(index)));
			String gendervalue=map.get("Gender").get(index);

			if(gendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			function.clickUsingwait(idonotwanttosendofferbutton, "No, I don't want to");
			Thread.sleep(7000);

			String date=ApplicationCommonFunction.getCurrentSystemDate();
			function.enterDataUsingwait(hiredatetxtbox, date, date);
			getScreenshot("2ndValidation");
			WebElement employmenttype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
			String employmentType=employmenttype.getText();
			function.validateFieldValue(employmentType, map.get("Employment Type").get(index));




			WebElement paytype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));
			String paytypevalue=paytype.getText();
			function.validateFieldValue(paytypevalue, map.get("Pay Type").get(index));

			String paytypeonboarded=map.get("Pay Type").get(index);
			if(paytypeonboarded.equals("Hourly"))
			{
				function.moveToElement(onboardhourratetxtbox, "");
				String hourlypayamount=function.getValue(onboardhourratetxtbox, "Hourly Pay rate");
				function.validateFieldValue(hourlypayamount, map.get("PayAmount").get(index).replace(",", ""));
				getScreenshot("Validation1");
				WebElement noofhours=driver.findElement(By.name("noOfHours"));
				function.enterDataUsingwait(noofhours, "40", "40");
			}
			else
			{

				String annualSalary=function.getValue(annualSalarytxtbox, "Annual Salary");
				function.validateFieldValue(annualSalary, map.get("PayAmount").get(index).replace(",", ""));
				function.enterDataUsingwait(annualSalarytxtbox, "10000.55", "10000.55");
			}

			WebElement payfrequency=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
			String payfrequencyvalue=payfrequency.getText();
			function.validateFieldValue(payfrequencyvalue, map.get("Pay Frequency").get(index));
			getScreenshot("3rdValidation");
			function.clickUsingJavascript(savechbutton, "Save button");
			function.clickUsingJavascript(setupselfonboardingbutton, "Set up Self onboarding button");


			String prospectpersonalemail=function.getValue(prospectpersonalEmailtxtbox, "Prospect perosnal email");
			function.validateFieldValue(prospectpersonalemail, map.get("personalEmail").get(index));


			String prospectworkemail=function.getValue(prospectworkEmailtxtbox, "Prospect work Email");
			function.validateFieldValue(prospectworkemail, map.get("workEmail").get(index));


			String eeid=function.getValue(eeidtxtbox, "Employee id");
			String eeidvalue[]=map.get("workEmail").get(index).split("works");
			String updatedeeid=eeidvalue[1].substring(3, 9);
			function.validateFieldValue(eeid, updatedeeid);
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");

			function.isElementPresent(offerlettertxt, "Offer Letter ");
			function.isElementPresent(agreementstxt, "Agreement Letter");
			function.isElementPresent(eehandbookstxt, "Employee Handbbook");
			function.isElementPresent(taxandcomplianceformtxt, "Tax and Compliance Form");
			function.isElementPresent(customtxt, "Custom ");
			getScreenshot("4thValidation");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);
			//function.isElementPresent(notasktxt, "You have not created any onboarding tasks to assign.");
			//function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.isElementPresent(onbardingeventemailtxt, "Onboarding Invitation Email");

			String worksemailvalue=function.getValue(worksemailidtxtbox, "works Email");
			function.validateFieldValue(worksemailvalue, map.get("workEmail").get(index));
			String currentdate=ApplicationCommonFunction.getCurrentSystemDate();
			function.enterDataUsingwait(subjectlinetxt, "Subject "+currentdate, " Subject "+currentdate+"");

			function.clickUsingwait(insertsmartfieldlink, "Insert smart field");
			function.clickUsingwait(annualregisterweblinklink, "Prospect Employee Register WebLink");
			function.enterOnlyData(notesmailbodytxtbox, "Mail body "+currentdate, "Mail body "+currentdate+"");

			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.isElementPresent(onboardnotificationtxt, "Once the employee completes the onboarding, we will notify you.");
			function.clickUsingJavascript(sendonbardingeventlink, " Send Onboarding Invitation button");
			function.isElementPresent(selfonbrdinginvitaionsendtxt, "Self onboarding invitation sent successfully");

			String eeName=map.get("First Name").get(index)+" "+map.get("Last Name").get(index);
			WebElement invitedEErowtxt=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]][td[contains(.,'Invited for Onboarding')]]/td/div/button"));
			getScreenshot("FifthValidation");
			function.isElementPresent(invitedEErowtxt, "Employee row for self onbaoding row");





		} catch (Exception e) {

			e.printStackTrace();
		}


	}


	public void registerEECase1(int index)
	{


		try {

			Thread.sleep(60000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			ProductionTimeOffPage page=PageFactory.initElements(driver, ProductionTimeOffPage.class);
			UATLoginSanityPage uatpage=PageFactory.initElements(driver, UATLoginSanityPage.class);
			driver.get("https://mailtrap.io/inboxes/1092341/messages");
			function.clickUsingJavascript(page.acceptbutton, "login button");
			Thread.sleep(7000);
			function.enterDataUsingwait(page.useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			Thread.sleep(15000);
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(15000);
			function.enterDataUsingwait(page.passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(page.logininbutton, "login button");
			Thread.sleep(7000);

			String password="Testing@123";


			function.enterDataUsingwait(page.quickfiltersearchbutton, map.get("workEmail").get(index), "searched email");
			WebElement searchusernameLink=driver.findElement(By.xpath("(//span[contains(text(),'"+map.get("workEmail").get(index)+"')])[1]"));
			function.clickUsingJavascript(searchusernameLink, "click on "+map.get("workEmail").get(index)+" Link");
			Thread.sleep(7000);

			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			WebElement herelink=driver.findElement(By.xpath("//a[contains(.,'link')]"));
			function.clickUsingJavascript(herelink, "click on link Link");
			Thread.sleep(7000);
			function.moveToNewWindow();



			function.enterDataUsingwait(uatpage.mailtrappasswordtxtbox, password, ""+password+"");
			function.enterDataUsingwait(uatpage.mailtrapcppasswordtxtbox, password, ""+password+"");
			function.clickUsingJavascript(uatpage.mailtrapsubmitbutton, "Submit");



			Thread.sleep(7000);


		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	@FindBy(xpath = "//button[contains(.,'Onboard Now')]")
	public WebElement onboardnowLink;

	@FindBy(xpath = "//button[contains(.,'I will do it Later')]")
	public WebElement iwilldoitlaterLink;


	@FindBy(id="firstname")
	public WebElement onboardfirstnameEEtxtbox;

	@FindBy(id="middleName")
	public WebElement onboardmiddlenameEEtxtbox;

	@FindBy(id="lastName")
	public WebElement onboardlastnameEEtxtbox;

	@FindBy(id="email")
	public WebElement onboardemailEEtxtbox;


	@FindBy(id="phoneNumber")
	public WebElement onboardphoneEEtxtbox;

	@FindBy(xpath = "//label[@for='showSSNemployeeSSN']")
	public WebElement showssncb;


	@FindBy(name="employee.ssn_1")
	public WebElement ssn1txtbox;


	@FindBy(name="employee.ssn_2")
	public WebElement ssn2txtbox;


	@FindBy(name="employee.ssn_3")
	public WebElement ssn3txtbox;

	@FindBy(xpath = "//span[contains(text(),'Headquarters')]")
	public WebElement headquartersddtxt;

	@FindBy(xpath = "//span[contains(text(),'Active')]")
	public WebElement activestatustxt;

	@FindBy(xpath = "//span[contains(text(),'Bi-Weekly')]")
	public WebElement biweeklyddtxt;


	@FindBy(xpath = "//span[contains(text(),'Hourly')]")
	public WebElement hourlyddtxt;

	@FindBy(xpath = "//span[contains(text(),'Salaried')]")
	public WebElement salariedddtxt;

	@FindBy(xpath = "//span[contains(text(),'Full Time')]")
	public WebElement fulltimeddtype;

	@FindBy(name="employee.contactDetails.email")
	public WebElement onboardpersonalemailaddresstxtbox;

	@FindBy(name="employee.contactDetails.phoneNumber")
	public WebElement onbaordphonenumbertxtbox;

	@FindBy(name="employee.contactDetails.address.streetAddressLine1")
	public WebElement onbaordaddressline1txtbox;

	@FindBy(name="employee.contactDetails.address.city")
	public WebElement onbaordcitytxtbox;

	@FindBy(name="employee.contactDetails.address.zip")
	public WebElement onbaordadzipcodetxtbox;


	@FindBy(xpath = "//span[contains(text(),'Save Employee and Send Email')]")
	public WebElement saveeandsendemailbutton;

	@FindBy(name="subject")
	public WebElement onbaordsubjecttxtbox;


	@FindBy(xpath = "//li/a[contains(text(),'Employees')][contains(@ng-click,'Listing()')]")
	public WebElement employeebreadcrulink;


	@FindBy(name="data.personalDetail.firstname")
	public WebElement onboardingfirstnameEEtxtbox;

	@FindBy(name="data.personalDetail.middleName")
	public WebElement onboardingmiddlenameEEtxtbox;

	@FindBy(name="data.personalDetail.lastName")
	public WebElement onboardinglastnameEEtxtbox;

	@FindBy(name="employee.contactDetails.emailOfficial")
	public WebElement onboardemailtxtbox;



	@FindBy(name="employee.firstname")
	public WebElement eefirstnamecase2txtbox;

	@FindBy(name="employee.middleName")
	public WebElement eemiddlenamecase2txtbox;

	@FindBy(name="employee.lastName")
	public WebElement eelastnamecase2txtbox;


	/**

	1) Complete Hiring without Offer

	1.2) Without offer>On board now 
	 **/
	public void setupcompletehiringCase2(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");


			String firstname=function.getValue(firstnameEEtxtbox, "FirstName");
			function.validateFieldValue(firstname, map.get("First Name").get(index));

			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue="";
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String middlename=function.getValue(middlenameEEtxtbox, "Middle Name");
				function.validateFieldValue(middlename,middlenamevalue );
			}
			String lastname=function.getValue(lastnameEEtxtbox, "LastName");
			function.validateFieldValue(lastname, map.get("Last Name").get(index));

			String email=function.getValue(emailEEtxtbox, "Email");
			function.validateFieldValue(email, map.get("personalEmail").get(index));

			String phone=function.getValue(phoneEEtxtbox, "Mobile");
			function.validateFieldValue(phone, getPhoneNumber(map.get("Mobile").get(index)));
			getScreenshot("FirstValidation");
			String gendervalue=map.get("Gender").get(index);

			if(gendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(10000);
			function.clickUsingwait(idonotwanttosendofferbutton, "No, I don't want to");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			function.enterDataUsingwait(hiredatetxtbox, date, date);

			WebElement employmenttype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
			String employmentType=employmenttype.getText();
			function.validateFieldValue(employmentType, map.get("Employment Type").get(index));

			getScreenshot("2ndValidation");
			WebElement paytype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));
			String paytypevalue=paytype.getText();
			function.validateFieldValue(paytypevalue, map.get("Pay Type").get(index));

			String paytypeonboarded=map.get("Pay Type").get(index);
			if(paytypeonboarded.equals("Hourly"))
			{
				getScreenshot("Hourly");
				String hourlypayamount=function.getValue(onboardhourratetxtbox, "Hourly Pay rate");
				hourlypayamount=hourlypayamount.replace(",", "");
				function.validateFieldValue(hourlypayamount, map.get("PayAmount").get(index).replace(",", ""));
				WebElement noofhours=driver.findElement(By.name("noOfHours"));
				function.enterDataUsingwait(noofhours, "40", "40");
			}
			else
			{
				getScreenshot("Salaried");
				String annualSalary=function.getValue(annualSalarytxtbox, "Annual Salary");
				annualSalary=annualSalary.replace(",", "");

				function.validateFieldValue(annualSalary, map.get("PayAmount").get(index).replace(",", ""));
				function.enterDataUsingwait(annualSalarytxtbox, "10000.55", "10000.55");
			}

			WebElement payfrequency=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
			String payfrequencyvalue=payfrequency.getText();
			function.validateFieldValue(payfrequencyvalue, map.get("Pay Frequency").get(index));
			getScreenshot("3rdValidation");
			function.clickUsingJavascript(savechbutton, "Save button");
			function.clickUsingJavascript(onboardnowLink, "onboard button");
			function.clickUsingJavascript(continuebutton, "Continue button");




			String onboardfirstname=function.getValue(eefirstnamecase2txtbox, "FirstName");
			function.validateFieldValue(onboardfirstname, map.get("First Name").get(index));


			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue="";
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String onboardmiddlename=function.getValue(eemiddlenamecase2txtbox, "Middle Name");
				function.validateFieldValue(onboardmiddlename, middlenamevalue);

			}


			String onboardlastname=function.getValue(eelastnamecase2txtbox, "LastName");
			function.validateFieldValue(onboardlastname, map.get("Last Name").get(index));

			String onboardemail=function.getValue(onboardemailtxtbox, "Email");
			function.validateFieldValue(onboardemail, map.get("workEmail").get(index));


			String onboardgendervalue=map.get("Gender").get(index);

			if(onboardgendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}


			function.clickUsingJavascript(showssncb, "Show ssn");




			String eeidvalue[]=map.get("workEmail").get(index).split("works");
			String ssn1=eeidvalue[1].substring(0, 3);
			String ssn2=eeidvalue[1].substring(3, 5);
			String ssn3=eeidvalue[1].substring(5, 9);

			String ssn1value=function.getValue(propspectssn1txtbox, "SSN1");
			function.validateFieldValue(ssn1value, ssn1);
			String ssn2value=function.getValue(propspectssn2txtbox, "SSN2");
			function.validateFieldValue(ssn2value, ssn2);
			String ssn3value=function.getValue(propspectssn3txtbox, "SSN3");
			function.validateFieldValue(ssn3value, ssn3);

			String dob=function.getValue(eedobtxtbox, "dob");
			String dobxls=map.get("Date of Birth").get(index);

			if(index<=6)
			{
				dobxls="10/10/1989";
			}
			else
			{
				dobxls="01/01/1989";
			}

			function.validateFieldValue(dob,dobxls);

			function.clickUsingJavascript(continue2button, "Continue button");

			String eeid=function.getValue(eeidtxtbox, "Employee id");
			String onbaordeeidvalue[]=map.get("workEmail").get(index).split("works");
			String updatedeeid=onbaordeeidvalue[1].substring(3, 9);
			function.validateFieldValue(eeid, updatedeeid);
			getScreenshot("FourthValidation");
			WebElement payfrequency1=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
			WebElement employmenttype1=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
			WebElement paytype1=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));

			function.isElementPresent(headquartersddtxt, "HeadQuarters selected from dropdown");
			function.isElementPresent(payfrequency1, ""+map.get("Pay Frequency").get(index)+" selected from dropdown");
			function.isElementPresent(paytype1, ""+map.get("Pay Type").get(index)+" selected from dropdown");
			function.isElementPresent(employmenttype1, ""+map.get("Employment Type").get(index)+" TIme selected from dropdown ");


			String hiredate=function.getValue(onbaordhiredatetxtbox, "Hire date");
			function.validateFieldValue(hiredate, ApplicationCommonFunction.getCurrentSystemDate());


			String paytypecondition=map.get("Pay Type").get(index);
			if(paytypecondition.equals("Hourly"))
			{
				getScreenshot("Hourly1");
				function.enterDataUsingwait(numberofhourstxtbox, "40", "40");
				function.enterDataUsingwait(hourlyratetxtbox, "100", "100");
				function.isElementPresent(hourlyddtxt, "Hourly selected from dropdown");
			}

			else
			{

				getScreenshot("Salaried2");
				WebElement eepaytypevalue=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));

				function.isElementPresent(eepaytypevalue, ""+map.get("Pay Type").get(index)+"");

				String payamountwithcomma="";
				String federalindepandchilddata1=map.get("Pay Amount").get(index).replace(",", "");
				String paysplit[]=federalindepandchilddata1.split("\\.");
				String federalindepandchilddata=paysplit[0];
				if(federalindepandchilddata.length()==4)
				{
					payamountwithcomma=federalindepandchilddata.substring(0,1)+","+federalindepandchilddata.substring(1);
				}
				if(federalindepandchilddata.length()>4)
				{
					payamountwithcomma=federalindepandchilddata.substring(0,2)+","+federalindepandchilddata.substring(2);
				}
				if(index==1 || index==4 ||index==7 || index==9)

				{
					getScreenshot("Salary1");
					String updatedpayamountwithcomma=payamountwithcomma+".55";
					String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
					function.validateFieldValue(salaryEE, updatedpayamountwithcomma);
					function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000.55", "10000.55");
				}
				else
				{
					getScreenshot("Salary2");
					String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
					function.validateFieldValue(salaryEE.replace(",", ""), "10000.55");
					function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000.55", "10000.55");


				}

			}
			getScreenshot("6thValidation");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");

			String onboardpersonalemail=function.getValue(onboardpersonalemailaddresstxtbox, "Personal Email");
			function.validateFieldValue(onboardpersonalemail, map.get("personalEmail").get(index));


			String onboardphonenumber=function.getValue(onbaordphonenumbertxtbox, "Phone Number");
			function.validateFieldValue(onboardphonenumber, getPhoneNumber(map.get("Mobile").get(index)));



			String onboardstreet=function.getValue(onbaordaddressline1txtbox, "Street");
			function.validateFieldValue(onboardstreet, map.get("Street").get(index));

			String onboardcity=function.getValue(onbaordcitytxtbox, "City");
			function.validateFieldValue(onboardcity, map.get("City").get(index));

			String onboardzip=function.getValue(onbaordadzipcodetxtbox, "Zip");
			function.validateFieldValue(onboardzip, map.get("Zip").get(index));

			WebElement onboardstate=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("State_UZIO").get(index)+"')]"));
			WebElement onboardcounty=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("County_UZIO").get(index)+"')]"));

			function.isElementPresent(onboardcounty, ""+map.get("County_UZIO").get(index)+"");
			getScreenshot("7thValidation");
			function.isElementPresent(onboardstate, ""+map.get("State_UZIO").get(index)+"");

			function.clickUsingJavascript(continue2button, "continue button");

			String onboardsubject=function.getValue(onbaordsubjecttxtbox, "Subject");
			function.validateFieldValue(onboardsubject, "Welcome to uzio81626! Activate your account today.");
			String eeName=map.get("First Name").get(index).replace("'", "");
			driver.switchTo().frame(driver.findElement(By.xpath("(//iframe)[1][contains(@title,'Rich')]")));
			WebElement name=driver.findElement(By.xpath("//p[contains(text(),'"+eeName+"')]"));
			function.isElementPresent(name, eeName);
			driver.switchTo().defaultContent();
			function.clickUsingJavascript(saveeandsendemailbutton, "Save Employee and Send Email button");
			getScreenshot("8thValidation");
			Thread.sleep(7000);
			function.clickUsingJavascript(employeebreadcrulink, "Employees breadcrumb link");
			Thread.sleep(10000);


			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			Actions ac=new Actions(driver);
			ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();

			function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(10000);
			String eefullName=map.get("Last Name").get(index);
			WebElement onbaordedEErowtxt=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]][td[contains(.,'ACTIVE')]][td[contains(.,'"+eeid+"')]][td[contains(.,'"+map.get("Employment Type").get(index)+"')]]/td/div/button"));

			function.isElementPresent(onbaordedEErowtxt, ""+eefullName+" with EE id "+eeid+"");

			validateDeduction(index);

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	/**

	1) Complete Hiring without Offer

	1.2) Without offer>i will do it later 
	 **/
	public void setupcompletehiringCase3(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");


			String firstname=function.getValue(firstnameEEtxtbox, "FirstName");
			function.validateFieldValue(firstname, map.get("First Name").get(index));


			if(map.get("Middle Name").get(index).equals("NA"))
			{
				String middlename=function.getValue(middlenameEEtxtbox, "Middle Name");

				function.validateFieldValue(middlename, "");

			}
			else
			{
				String middlename=function.getValue(middlenameEEtxtbox, "Middle Name");
				if(middlename.length()>1)
				{
					middlename=map.get("Middle Name").get(index).substring(0,1);
				}

				function.validateFieldValue(middlename, map.get("Middle Name").get(index));
			}
			String lastname=function.getValue(lastnameEEtxtbox, "LastName");
			function.validateFieldValue(lastname, map.get("Last Name").get(index));

			String email=function.getValue(emailEEtxtbox, "Email");
			function.validateFieldValue(email, map.get("personalEmail").get(index));

			String phone=function.getValue(phoneEEtxtbox, "Mobile");
			function.validateFieldValue(phone, getPhoneNumber(map.get("Mobile").get(index)));

			String gendervalue=map.get("Gender").get(index);
			getScreenshot("FirstValidation");
			if(gendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			function.clickUsingwait(idonotwanttosendofferbutton, "No, I don't want to");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			function.enterDataUsingwait(hiredatetxtbox, date, date);

			WebElement employmenttype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
			String employmentType=employmenttype.getText();
			function.validateFieldValue(employmentType, map.get("Employment Type").get(index));


			WebElement paytype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));
			String paytypevalue=paytype.getText();
			function.validateFieldValue(paytypevalue, map.get("Pay Type").get(index));

			String paytypeonboarded=map.get("Pay Type").get(index);
			if(paytypeonboarded.equals("Hourly"))
			{

				String hourlypayamount=function.getValue(onboardhourratetxtbox, "Hourly Pay rate");
				function.validateFieldValue(hourlypayamount, map.get("PayAmount").get(index).replace(",", ""));
				WebElement noofhours=driver.findElement(By.name("noOfHours"));
				function.enterDataUsingwait(noofhours, "40", "40");

			}
			else
			{

				String annualSalary=function.getValue(annualSalarytxtbox, "Annual Salary");
				annualSalary=annualSalary.substring(0, 1)+","+annualSalary.substring(1);

				function.validateFieldValue(annualSalary, map.get("PayAmount").get(index).replace(",", ""));
			}
			getScreenshot("2ndValidation");

			WebElement payfrequency=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
			String payfrequencyvalue=payfrequency.getText();
			function.validateFieldValue(payfrequencyvalue, map.get("Pay Frequency").get(index));

			function.clickUsingJavascript(savechbutton, "Save button");
			function.clickUsingJavascript(iwilldoitlaterLink, "I will do it later button");

			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchProspectiveEmployees']/span[2]"));
			Actions ac=new Actions(driver);
			ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();

			function.enterAndPressEnterUsingAction(searchfocusprospttxbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(10000);
			String lastname1=map.get("Last Name").get(index);
			WebElement eeRow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+lastname1+"')]]/td/div/button"));
			getScreenshot("3rdValidation");
			function.clickUsingwait(eeRow, lastname);
			WebElement onbaordEE=driver.findElement(By.xpath("//button[contains(text(),'Onboard')]"));
			function.clickUsingwait(onbaordEE, "Onboard Link");

			int size=driver.findElements(By.xpath("//button[contains(.,'Continue')]")).size();
			if(size>0)
			{
				WebElement continuebtn=driver.findElement(By.xpath("//button[contains(.,'Continue')]"));
				function.clickUsingwait(continuebtn, "Continue button");
			}
			Thread.sleep(7000);
			int size2=driver.findElements(By.xpath("//button[contains(text(),'Continue')]")).size();
			if(size2>0)
			{
				function.clickUsingJavascript(continuebutton, "Continue button");
			}

			String onboardfirstname=function.getValue(eefirstnamecase2txtbox, "FirstName");
			function.validateFieldValue(onboardfirstname, map.get("First Name").get(index));

			getScreenshot("4thValidation");
			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue="";
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String onboardmiddlename=function.getValue(eemiddlenamecase2txtbox, "Middle Name");
				function.validateFieldValue(onboardmiddlename, middlenamevalue);

			}
			String onboardlastname=function.getValue(eelastnamecase2txtbox, "LastName");
			function.validateFieldValue(onboardlastname, map.get("Last Name").get(index));

			String onboardemail=function.getValue(onboardemailtxtbox, "Email");
			function.validateFieldValue(onboardemail, map.get("workEmail").get(index));


			String onboardgendervalue=map.get("Gender").get(index);

			if(onboardgendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}

			getScreenshot("6thValidation");
			function.clickUsingJavascript(showssncb, "Show ssn");




			String eeidvalue[]=map.get("workEmail").get(index).split("works");
			String ssn1=eeidvalue[1].substring(0, 3);
			String ssn2=eeidvalue[1].substring(3, 5);
			String ssn3=eeidvalue[1].substring(5, 9);

			String ssn1value=function.getValue(propspectssn1txtbox, "SSN1");
			function.validateFieldValue(ssn1value, ssn1);
			String ssn2value=function.getValue(propspectssn2txtbox, "SSN2");
			function.validateFieldValue(ssn2value, ssn2);
			String ssn3value=function.getValue(propspectssn3txtbox, "SSN3");
			function.validateFieldValue(ssn3value, ssn3);

			String dob=function.getValue(eedobtxtbox, "dob");
			String dobxls=map.get("Date of Birth").get(index);

			if(index<=6)
			{
				dobxls="10/10/1989";
			}
			else
			{
				dobxls="01/01/1989";
			}
			getScreenshot("7thValidation");
			function.validateFieldValue(dob,dobxls);

			function.clickUsingJavascript(continue2button, "Continue button");

			String eeid=function.getValue(eeidtxtbox, "Employee id");
			String onbaordeeidvalue[]=map.get("workEmail").get(index).split("works");
			String updatedeeid=onbaordeeidvalue[1].substring(3, 9);
			function.validateFieldValue(eeid, updatedeeid);

			WebElement payfrequency1=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
			WebElement employmenttype1=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
			WebElement paytype1=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));

			function.isElementPresent(headquartersddtxt, "HeadQuarters selected from dropdown");
			function.isElementPresent(payfrequency1, ""+map.get("Pay Frequency").get(index)+" selected from dropdown");
			function.isElementPresent(paytype1, ""+map.get("Pay Type").get(index)+" selected from dropdown");
			function.isElementPresent(employmenttype1, ""+map.get("Employment Type").get(index)+" TIme selected from dropdown ");


			String hiredate=function.getValue(onbaordhiredatetxtbox, "Hire date");
			function.validateFieldValue(hiredate, ApplicationCommonFunction.getCurrentSystemDate());
			getScreenshot("8thValidation");
			String paytypecondition=map.get("Pay Type").get(index);
			if(paytypecondition.equals("Hourly"))
			{
				String hourvalue=function.getValue(numberofhourstxtbox, "number of hour");
				function.validateFieldValue(hourvalue, "40");
				String hourrate=function.getValue(hourlyratetxtbox, "Hourly value paytype");
				function.validateFieldValue(hourrate, map.get("PayAmount").get(index));
				WebElement horlytypedd=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));
				function.isElementPresent(horlytypedd, "Hourly selected from dropdown");
				function.enterDataUsingwait(hourlyratetxtbox, "200", "200");
			}

			else
			{

				WebElement eepaytypevalue=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));

				function.isElementPresent(eepaytypevalue, ""+map.get("Pay Type").get(index)+"");

				String payamountwithcomma="";
				String federalindepandchilddata1=map.get("Pay Amount").get(index).replace(",", "");
				String paysplit[]=federalindepandchilddata1.split("\\.");
				String federalindepandchilddata=paysplit[0];
				if(federalindepandchilddata.length()==4)
				{
					payamountwithcomma=federalindepandchilddata.substring(0,1)+","+federalindepandchilddata.substring(1);
				}
				if(federalindepandchilddata.length()>4)
				{
					payamountwithcomma=federalindepandchilddata.substring(0,2)+","+federalindepandchilddata.substring(2);
				}
				if(index==1 || index==4 ||index==7 || index==9)

				{
					String updatedpayamountwithcomma=payamountwithcomma+".55";
					String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
					function.validateFieldValue(salaryEE, updatedpayamountwithcomma);
					function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000", "10000");
				}
				else
				{
					String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
					function.validateFieldValue(salaryEE, payamountwithcomma);
					function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000", "10000");

				}
			}
			getScreenshot("9thValidation");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");

			String onboardpersonalemail=function.getValue(onboardpersonalemailaddresstxtbox, "Personal Email");
			function.validateFieldValue(onboardpersonalemail, map.get("personalEmail").get(index));


			String onboardphonenumber=function.getValue(onbaordphonenumbertxtbox, "Phone Number");
			function.validateFieldValue(onboardphonenumber, getPhoneNumber(map.get("Mobile").get(index)));



			String onboardstreet=function.getValue(onbaordaddressline1txtbox, "Street");
			function.validateFieldValue(onboardstreet, map.get("Street").get(index));

			String onboardcity=function.getValue(onbaordcitytxtbox, "City");
			function.validateFieldValue(onboardcity, map.get("City").get(index));

			String onboardzip=function.getValue(onbaordadzipcodetxtbox, "Zip");
			function.validateFieldValue(onboardzip, map.get("Zip").get(index));

			WebElement onboardstate=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("State_UZIO").get(index)+"')]"));
			WebElement onboardcounty=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("County_UZIO").get(index)+"')]"));
			getScreenshot("10thValidation");
			function.isElementPresent(onboardcounty, ""+map.get("County_UZIO").get(index)+"");

			function.isElementPresent(onboardstate, ""+map.get("State_UZIO").get(index)+"");

			function.clickUsingJavascript(continue2button, "continue button");

			String onboardsubject=function.getValue(onbaordsubjecttxtbox, "Subject");
			function.validateFieldValue(onboardsubject, "Welcome to uzio81626! Activate your account today.");
			String eeName=map.get("First Name").get(index).replace("'", "");
			driver.switchTo().frame(driver.findElement(By.xpath("(//iframe)[1][contains(@title,'Rich')]")));
			WebElement name=driver.findElement(By.xpath("//p[contains(text(),'"+eeName+"')]"));
			function.isElementPresent(name, eeName);
			driver.switchTo().defaultContent();
			function.clickUsingJavascript(saveeandsendemailbutton, "Save Employee and Send Email button");
			Thread.sleep(5000);
			function.clickUsingJavascript(employeebreadcrulink, "Employees breadcrumb link");
			Thread.sleep(10000);

			getScreenshot("11thValidation");
			WebElement searchonboardedLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			ac.click(searchonboardedLink).sendKeys(Keys.ENTER).build().perform();

			function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(10000);
			String eefullName=map.get("Last Name").get(index);
			WebElement onbaordedEErowtxt=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]][td[contains(.,'ACTIVE')]][td[contains(.,'"+eeid+"')]][td[contains(.,'"+map.get("Employment Type").get(index)+"')]]/td/div/button"));

			function.isElementPresent(onbaordedEErowtxt, ""+eefullName+" with EE id "+eeid+"");
			validateDeduction(index);



		} catch (Exception e) {
			e.printStackTrace();
		}


	}




	/**

	1) Direct On board

	 **/

	@FindBy(xpath = "//select[@id='payFrequency']/following-sibling::span/span[1]")
	public WebElement onbaordpayfrequencyarrowLink;

	@FindBy(xpath = "//select[@id='employmentType']/following-sibling::span/span[1]")
	public WebElement onbaordemploymentypearrowLink;

	@FindBy(xpath = "//select[@id='payType-button']/following-sibling::span/span[1]")
	public WebElement onbaordpaytypearrowLink;



	public void onboardTestCase4(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			if(map.get("First Name").get(index).equals("NA"))
			{
				String onboardfirstname=function.getValue(eefirstnamecase2txtbox, "FirstName");
				function.validateFieldValue(onboardfirstname, "");

			}
			else
			{
				String onboardfirstname=function.getValue(eefirstnamecase2txtbox, "FirstName");
				function.validateFieldValue(onboardfirstname, map.get("First Name").get(index));
			}
			if(index==7)
			{

				function.enterOnlyData(eefirstnamecase2txtbox, "Matt", "Matt");

			}
			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue="";
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String onboardmiddlename=function.getValue(eemiddlenamecase2txtbox, "Middle Name");
				function.validateFieldValue(onboardmiddlename, middlenamevalue);

			}
			else
			{
				String onboardmiddlename=function.getValue(eemiddlenamecase2txtbox, "Middle Name");
				function.validateFieldValue(onboardmiddlename, "");

			}


			String onboardlastname=function.getValue(eelastnamecase2txtbox, "LastName");
			function.validateFieldValue(onboardlastname, map.get("Last Name").get(index));

			String onboardemail=function.getValue(onboardemailtxtbox, "Email");
			function.validateFieldValue(onboardemail, map.get("workEmail").get(index));


			String onboardgendervalue=map.get("Gender").get(index);

			if(onboardgendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}
			getScreenshot("FirstValidation");

			function.clickUsingJavascript(showssncb, "Show ssn");




			String eeidvalue[]=map.get("workEmail").get(index).split("works");
			String ssn1=eeidvalue[1].substring(0, 3);
			String ssn2=eeidvalue[1].substring(3, 5);
			String ssn3=eeidvalue[1].substring(5, 9);

			String ssn1value=function.getValue(propspectssn1txtbox, "SSN1");
			function.validateFieldValue(ssn1value, ssn1);
			String ssn2value=function.getValue(propspectssn2txtbox, "SSN2");
			function.validateFieldValue(ssn2value, ssn2);
			String ssn3value=function.getValue(propspectssn3txtbox, "SSN3");
			function.validateFieldValue(ssn3value, ssn3);

			String dob=function.getValue(eedobtxtbox, "dob");
			String dobxls=map.get("Date of Birth").get(index);

			if(index<=6)
			{
				dobxls="10/10/1989";
			}
			else
			{
				dobxls="01/01/1989";
			}
			function.validateFieldValue(dob, dobxls);

			function.clickUsingJavascript(continue2button, "Continue button");

			String eeid=function.getValue(eeidtxtbox, "Employee id");
			String onbaordeeidvalue[]=map.get("workEmail").get(index).split("works");
			String updatedeeid=onbaordeeidvalue[1].substring(3, 9);
			function.validateFieldValue(eeid, updatedeeid);
			getScreenshot("2ndValidation");
			String payfrequencyvalue=map.get("Pay Frequency").get(index);
			if(payfrequencyvalue.equals("None"))
			{

				WebElement payfrequency1=driver.findElement(By.xpath("//select[@id='payFrequency']/following-sibling::span/span[contains(text(),'Select')]"));
				function.isElementPresent(payfrequency1, ""+map.get("Pay Frequency").get(index)+" selected from dropdown");

				function.clickUsingJavascript(onbaordpayfrequencyarrowLink, "Payfrequency Arrow Link");
				WebElement ele1=driver.findElement(By.xpath("//li/div[contains(.,'Bi-Weekly')]"));
				function.clickUsingwait(ele1, "Bi-Weekly");
			}
			else
			{

				WebElement payfrequency1=driver.findElement(By.xpath("//select[@id='payFrequency']/following-sibling::span/span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
				function.isElementPresent(payfrequency1, ""+map.get("Pay Frequency").get(index)+" selected from dropdown");
			}
			String employmenttypevalue=map.get("Employment Type").get(index);
			if(employmenttypevalue.equals("None"))
			{

				WebElement employmenttype1=driver.findElement(By.xpath("//select[@id='employmentType']/following-sibling::span/span[contains(text(),'Select')]"));
				function.isElementPresent(employmenttype1, ""+map.get("Employment Type").get(index)+" TIme selected from dropdown ");
				function.clickUsingJavascript(onbaordemploymentypearrowLink, "Employment type Arrow Link");
				WebElement ele1=driver.findElement(By.xpath("//li/div[contains(.,'Full Time')]"));
				function.clickUsingwait(ele1, "Full Time");
			}
			else
			{
				WebElement employmenttype1=driver.findElement(By.xpath("//select[@id='employmentType']/following-sibling::span/span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
				function.isElementPresent(employmenttype1, ""+map.get("Employment Type").get(index)+" TIme selected from dropdown ");
			}
			getScreenshot("3rdValidation");
			String payTypevalue=map.get("Pay Type").get(index);
			if(payTypevalue.equals("None"))
			{


				WebElement paytype1=driver.findElement(By.xpath("//select[@id='payType-button']/following-sibling::span/span[contains(text(),'Select')]"));
				function.isElementPresent(paytype1, ""+map.get("Pay Type").get(index)+" selected from dropdown");
				function.clickUsingJavascript(onbaordpaytypearrowLink, "Pay type Arrow Link");
				WebElement ele1=driver.findElement(By.xpath("//li/div[contains(.,'Hourly')]"));
				function.clickUsingwait(ele1, "Hourly");


				function.enterDataUsingwait(numberofhourstxtbox, "40", "40");

				function.enterDataUsingwait(hourlyratetxtbox,"200" ,"Hourly rate");
			}

			else
			{
				WebElement paytype1=driver.findElement(By.xpath("//select[contains(@id,'payType')]/following-sibling::span/span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));
				function.isElementPresent(paytype1, ""+map.get("Pay Type").get(index)+" selected from dropdown");
			}
			getScreenshot("4thValidation");
			function.isElementPresent(headquartersddtxt, "HeadQuarters selected from dropdown");





			String hiredate=function.getValue(onbaordhiredatetxtbox, "Hire date");
			function.validateFieldValue(hiredate, ApplicationCommonFunction.getCurrentSystemDate());


			String paytypecondition=map.get("Pay Type").get(index);
			if(!(paytypecondition.equals("None")))
			{
				if(paytypecondition.equals("Hourly"))
				{
					getScreenshot("7thtValidation");
					function.enterDataUsingwait(numberofhourstxtbox, "40", "40");

					String hoursvalue=function.getValue(hourlyratetxtbox, "Hourly rate");
					function.validateFieldValue(hoursvalue, map.get("Pay Amount").get(index));				
					function.isElementPresent(hourlyddtxt, "Hourly selected from dropdown");
				}

				else
				{
					getScreenshot("7thtValidation");
					WebElement eepaytypevalue=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));

					function.isElementPresent(eepaytypevalue, ""+map.get("Pay Type").get(index)+"");


					String federalindepandchilddata1=map.get("Pay Amount").get(index).replace(",", "");
					String paysplit[]=federalindepandchilddata1.split("\\.");
					String federalindepandchilddata=paysplit[0];
					getScreenshot("sixthValidation");
					if(federalindepandchilddata.length()==4)
					{
						federalindepandchilddata=federalindepandchilddata.substring(0,1)+","+federalindepandchilddata.substring(1);
					}
					if(federalindepandchilddata.length()>4)
					{
						federalindepandchilddata=federalindepandchilddata.substring(0,2)+","+federalindepandchilddata.substring(2);
					}
					if(index==1 || index==4 ||index==7 || index==9)

					{
						getScreenshot("7thtValidation");
						String updatedpayamountwithcomma=federalindepandchilddata+".55";
						String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
						function.validateFieldValue(salaryEE, updatedpayamountwithcomma);
						function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000", "10000");
					}
					else
					{
						getScreenshot("10thtValidation");
						String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
						function.validateFieldValue(salaryEE, federalindepandchilddata);
						function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000", "10000");


					}
				}
			}
			getScreenshot("7thtValidation");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");

			String onboardpersonalemail=function.getValue(onboardpersonalemailaddresstxtbox, "Personal Email");
			function.validateFieldValue(onboardpersonalemail, map.get("personalEmail").get(index));


			String onboardphonenumber=function.getValue(onbaordphonenumbertxtbox, "Phone Number");
			function.validateFieldValue(onboardphonenumber, getPhoneNumber(map.get("Mobile").get(index)));



			String onboardstreet=function.getValue(onbaordaddressline1txtbox, "Street");
			function.validateFieldValue(onboardstreet, map.get("Street").get(index));

			String onboardcity=function.getValue(onbaordcitytxtbox, "City");
			function.validateFieldValue(onboardcity, map.get("City").get(index));

			String onboardzip=function.getValue(onbaordadzipcodetxtbox, "Zip");
			function.validateFieldValue(onboardzip, map.get("Zip").get(index));
			getScreenshot("8thValidation");
			WebElement onboardstate=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("State_UZIO").get(index)+"')]"));
			WebElement onboardcounty=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("County_UZIO").get(index)+"')]"));

			function.isElementPresent(onboardcounty, ""+map.get("County_UZIO").get(index)+"");

			function.isElementPresent(onboardstate, ""+map.get("State_UZIO").get(index)+"");

			function.clickUsingJavascript(continue2button, "continue button");

			String onboardsubject=function.getValue(onbaordsubjecttxtbox, "Subject");
			function.validateFieldValue(onboardsubject, "Welcome to uzio81626! Activate your account today.");
			String eeName=map.get("First Name").get(index).replace("'", "");
			if(!(eeName.equals("NA")))
			{
				driver.switchTo().frame(driver.findElement(By.xpath("(//iframe)[1][contains(@title,'Rich')]")));
				WebElement name=driver.findElement(By.xpath("//p[contains(text(),'"+eeName+"')]"));
				function.isElementPresent(name, eeName);
			}
			driver.switchTo().defaultContent();
			getScreenshot("9thValidation");
			function.clickUsingJavascript(saveeandsendemailbutton, "Save Employee and Send Email button");
			Thread.sleep(10000);
			function.clickUsingJavascript(employeebreadcrulink, "Employees breadcrumb link");
			Thread.sleep(10000);


			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			Actions ac=new Actions(driver);
			ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();

			function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(10000);
			String eefullName=map.get("Last Name").get(index);
			
			if(index==7)
			{

				eeName="Matt";

			}
			WebElement onbaordedEErowtxt=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]][td[contains(.,'ACTIVE')]][td[contains(.,'"+eeid+"')]][td[contains(.,'"+map.get("Employment Type").get(index)+"')]]/td/div/button"));
			getScreenshot("10thValidation");
			function.isElementPresent(onbaordedEErowtxt, ""+eefullName+" with EE id "+eeid+"");
			validateDeduction(index);
			WebElement eebreadcrumb=driver.findElement(By.xpath("//ul[contains(@class,'breadcrumbs')]/li/a[contains(text(),'Employees')]"));
			function.clickUsingJavascript(eebreadcrumb, "Employees Link");
			Thread.sleep(17000);
			function.clickUsingwait(prospectemployeeLink, "Prospect EE Link");
			Thread.sleep(7000);

			WebElement searchonboardLink1=driver.findElement(By.xpath("//label[@for='searchProspectiveEmployees']/span[2]"));
			ac.click(searchonboardLink1).sendKeys(Keys.ENTER).build().perform();
			Thread.sleep(7000);


		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void onboardTestCase5(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			String onboardfirstname=function.getValue(eefirstnamecase2txtbox, "FirstName");
			function.validateFieldValue(onboardfirstname, map.get("First Name").get(index));

			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue="";
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String onboardmiddlename=function.getValue(eemiddlenamecase2txtbox, "Middle Name");
				function.validateFieldValue(onboardmiddlename, middlenamevalue);

			}


			String onboardlastname=function.getValue(eelastnamecase2txtbox, "LastName");
			function.validateFieldValue(onboardlastname, map.get("Last Name").get(index));

			String onboardemail=function.getValue(onboardemailtxtbox, "Email");
			function.validateFieldValue(onboardemail, map.get("workEmail").get(index));


			String onboardgendervalue=map.get("Gender").get(index);

			if(onboardgendervalue.equals("None"))
			{
				getScreenshot("3rdValidation");

				int malesize=driver.findElements(By.xpath("//label[input[@id='Female']][contains(@class,'active')]")).size();
				int femalesize=driver.findElements(By.xpath("//label[input[@id='Male']][contains(@class,'active')]")).size();
				if(malesize==0 && femalesize==0)
				{
					function.clickUsingwait(maledeactiverb, "Male radio button");
				}
			}

			function.clickUsingJavascript(showssncb, "Show ssn");




			String eeidvalue[]=map.get("workEmail").get(index).split("works");
			String ssn1=eeidvalue[1].substring(0, 3);
			String ssn2=eeidvalue[1].substring(3, 5);
			String ssn3=eeidvalue[1].substring(5, 9);

			String ssn1value=function.getValue(propspectssn1txtbox, "SSN1");
			function.validateFieldValue(ssn1value, "");
			String ssn2value=function.getValue(propspectssn2txtbox, "SSN2");
			function.validateFieldValue(ssn2value, "");
			String ssn3value=function.getValue(propspectssn3txtbox, "SSN3");
			function.validateFieldValue(ssn3value, "");

			function.enterOnlyData(propspectssn1txtbox, ssn1, ssn1);
			function.enterOnlyData(propspectssn2txtbox, ssn2, ssn2);
			function.enterOnlyData(propspectssn3txtbox, ssn3, ssn3);
			getScreenshot("FirstValidation");
			String dob=function.getValue(eedobtxtbox, "dob");
			String dobxls=map.get("Date of Birth").get(index);
			getScreenshot("3rdValidation");

			if(index<=6)
			{
				dobxls="10/10/1989";
			}
			else
			{
				dobxls="01/01/1989";
			}
			function.validateFieldValue(dob, dobxls);

			function.clickUsingJavascript(continue2button, "Continue button");

			String eeid=function.getValue(eeidtxtbox, "Employee id");
			String onbaordeeidvalue[]=map.get("workEmail").get(index).split("works");
			String updatedeeid=onbaordeeidvalue[1].substring(1, 7);
			function.validateFieldValue(eeid, updatedeeid);

			String payfrequencyvalue=map.get("Pay Frequency").get(index);
			if(payfrequencyvalue.equals("None"))
			{

				WebElement payfrequency1=driver.findElement(By.xpath("//select[@id='payFrequency']/following-sibling::span/span[contains(text(),'Select')]"));
				function.isElementPresent(payfrequency1, ""+map.get("Pay Frequency").get(index)+" selected from dropdown");

				function.clickUsingJavascript(onbaordpayfrequencyarrowLink, "Payfrequency Arrow Link");
				WebElement ele1=driver.findElement(By.xpath("//li/div[contains(.,'Bi-Weekly')]"));
				function.clickUsingwait(ele1, "Bi-Weekly");
			}
			else
			{

				WebElement payfrequency1=driver.findElement(By.xpath("//select[@id='payFrequency']/following-sibling::span/span[contains(text(),'"+map.get("Pay Frequency").get(index)+"')]"));
				function.isElementPresent(payfrequency1, ""+map.get("Pay Frequency").get(index)+" selected from dropdown");
			}
			getScreenshot("2ndValidation");
			String employmenttypevalue=map.get("Employment Type").get(index);
			if(employmenttypevalue.equals("None"))
			{

				WebElement employmenttype1=driver.findElement(By.xpath("//select[@id='employmentType']/following-sibling::span/span[contains(text(),'Select')]"));
				function.isElementPresent(employmenttype1, ""+map.get("Employment Type").get(index)+" TIme selected from dropdown ");
				function.clickUsingJavascript(onbaordemploymentypearrowLink, "Employment type Arrow Link");
				WebElement ele1=driver.findElement(By.xpath("//li/div[contains(.,'Full Time')]"));
				function.clickUsingwait(ele1, "Full Time");
			}
			else
			{
				WebElement employmenttype1=driver.findElement(By.xpath("//select[@id='employmentType']/following-sibling::span/span[contains(text(),'"+map.get("Employment Type").get(index)+"')]"));
				function.isElementPresent(employmenttype1, ""+map.get("Employment Type").get(index)+" TIme selected from dropdown ");
			}
			getScreenshot("3rdValidation");
			String payTypevalue=map.get("Pay Type").get(index);
			if(payTypevalue.equals("None"))
			{


				WebElement paytype1=driver.findElement(By.xpath("//select[@name='employee.paymentDetail.payType']/following-sibling::span/span[contains(text(),'Select')]"));
				function.isElementPresent(paytype1, ""+map.get("Pay Type").get(index)+" selected from dropdown");
				function.clickUsingJavascript(paytype1, "Pay type Arrow Link");
				WebElement ele1=driver.findElement(By.xpath("//li/div[contains(.,'Hourly')]"));
				function.clickUsingwait(ele1, "Hourly");
				getScreenshot("3rdValidation");

				function.enterDataUsingwait(numberofhourstxtbox, "40", "40");
				function.enterDataUsingwait(hourlyratetxtbox,"300" ,"Hourly rate");
				getScreenshot("FourthValidation");
			}
			else
			{
				getScreenshot("3rdValidation");
				WebElement paytype1=driver.findElement(By.xpath("//select[contains(@id,'payType')]/following-sibling::span/span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));
				function.isElementPresent(paytype1, ""+map.get("Pay Type").get(index)+" selected from dropdown");
			}
			function.isElementPresent(headquartersddtxt, "HeadQuarters selected from dropdown");




			getScreenshot("FifthValidation");
			String hiredate=function.getValue(onbaordhiredatetxtbox, "Hire date");
			function.validateFieldValue(hiredate, ApplicationCommonFunction.getCurrentSystemDate());

			String paytypecondition=map.get("Pay Type").get(index);
			if(!(paytypecondition.equals("None")))
			{
				if(paytypecondition.equals("Hourly"))
				{
					getScreenshot("3rdValidation");

					function.enterDataUsingwait(numberofhourstxtbox, "40", "40");

					String hoursvalue=function.getValue(hourlyratetxtbox, "Hourly rate");
					function.validateFieldValue(hoursvalue, map.get("Pay Amount").get(index));				
					function.isElementPresent(hourlyddtxt, "Hourly selected from dropdown");
				}

				else
				{

					WebElement eepaytypevalue=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Pay Type").get(index)+"')]"));

					function.isElementPresent(eepaytypevalue, ""+map.get("Pay Type").get(index)+"");
					getScreenshot("3rdValidation");

					String payamountwithcomma="";
					String federalindepandchilddata1=map.get("Pay Amount").get(index).replace(",", "");
					String paysplit[]=federalindepandchilddata1.split("\\.");
					String federalindepandchilddata=paysplit[0];
					if(federalindepandchilddata.length()==4)
					{
						payamountwithcomma=federalindepandchilddata.substring(0,1)+","+federalindepandchilddata.substring(1);
					}
					if(federalindepandchilddata.length()>4)
					{
						payamountwithcomma=federalindepandchilddata.substring(0,2)+","+federalindepandchilddata.substring(2);
					}
					if(index==1 || index==4 ||index==7 || index==9)

					{
						getScreenshot("3rdValidation");

						String updatedpayamountwithcomma=payamountwithcomma+".55";
						String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
						function.validateFieldValue(salaryEE, updatedpayamountwithcomma);
						function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000", "10000");
					}
					else
					{
						getScreenshot("3rdValidation");

						String salaryEE=function.getValue(onbaordannualSalarytxtbox, "Annual Salary");
						function.validateFieldValue(salaryEE, payamountwithcomma);
						function.enterDataUsingwait(onbaordannualSalarytxtbox, "10000", "10000");

					}
				}
			}
			getScreenshot("SixthValidation");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");
			function.clickUsingJavascript(continue2button, "continue button");

			String onboardpersonalemail=function.getValue(onboardpersonalemailaddresstxtbox, "Personal Email");
			function.validateFieldValue(onboardpersonalemail, map.get("personalEmail").get(index));


			String onboardphonenumber=function.getValue(onbaordphonenumbertxtbox, "Phone Number");
			function.validateFieldValue(onboardphonenumber, getPhoneNumber(map.get("Mobile").get(index)));



			String onboardstreet=function.getValue(onbaordaddressline1txtbox, "Street");
			function.validateFieldValue(onboardstreet, map.get("Street").get(index));

			String onboardcity=function.getValue(onbaordcitytxtbox, "City");
			function.validateFieldValue(onboardcity, map.get("City").get(index));

			String onboardzip=function.getValue(onbaordadzipcodetxtbox, "Zip");
			function.validateFieldValue(onboardzip, map.get("Zip").get(index));

			WebElement onboardstate=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("State_UZIO").get(index)+"')]"));
			WebElement onboardcounty=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("County_UZIO").get(index)+"')]"));

			function.isElementPresent(onboardcounty, ""+map.get("County_UZIO").get(index)+"");

			function.isElementPresent(onboardstate, ""+map.get("State_UZIO").get(index)+"");

			function.clickUsingJavascript(continue2button, "continue button");

			String onboardsubject=function.getValue(onbaordsubjecttxtbox, "Subject");
			function.validateFieldValue(onboardsubject, "Welcome to uzio81626! Activate your account today.");
			String eeName=map.get("First Name").get(index).replace("'", "");
			driver.switchTo().frame(driver.findElement(By.xpath("(//iframe)[1][contains(@title,'Rich')]")));
			WebElement name=driver.findElement(By.xpath("//p[contains(text(),'"+eeName+"')]"));
			function.isElementPresent(name, eeName);
			driver.switchTo().defaultContent();
			function.clickUsingJavascript(saveeandsendemailbutton, "Save Employee and Send Email button");
			Thread.sleep(10000);
			function.clickUsingJavascript(employeebreadcrulink, "Employees breadcrumb link");
			Thread.sleep(10000);


			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			Actions ac=new Actions(driver);
			ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();

			function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(10000);

			String eefullName=map.get("Last Name").get(index);
			String employmentype="";
			if(map.get("Employment Type").get(index).equals("None"))
			{
				employmentype="Full Time";
			}
			
			WebElement onbaordedEErowtxt=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+eeName+"')]][td[contains(.,'ACTIVE')]][td[contains(.,'"+eeid+"')]][td[contains(.,'"+employmentype+"')]]/td/div/button"));

			function.isElementPresent(onbaordedEErowtxt, ""+eefullName+" with EE id "+eeid+"");

			validateDeduction(index);
			WebElement eebreadcrumb=driver.findElement(By.xpath("//ul[contains(@class,'breadcrumbs')]/li/a[contains(text(),'Employees')]"));
			function.clickUsingJavascript(eebreadcrumb, "Employees Link");
			function.clickUsingwait(prospectemployeeLink, "Prospect EE Link");




		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//button[contains(.,'Confirm')]")
	public WebElement confirmbutton;

	@FindBy(xpath = "//div/button[contains(.,'Finish Onboarding')]")
	public WebElement finishonbaordingbutton;

	public void clickonactBehalfpropspectEE(int index)
	{


		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			int elementsize=driver.findElements(By.xpath("(//label[@for='searchProspectiveEmployees'])[1]/span[2]")).size();

			if(elementsize>0)
			{

				WebElement element=driver.findElement(By.xpath("(//label[@for='searchProspectiveEmployees'])[1]/span[2]"));

				function.clickUsingwait(element, "");
			}
			//  Thread.sleep(7000);
			//Actions ac=new Actions(driver);
			//ac.click(searchtxtbox).sendKeys(Keys.ENTER).build().perform();
			Thread.sleep(7000);

			function.enterAndPressEnterUsingAction(searchtxtbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(7000);
			String name=map.get("Last Name").get(index);
			WebElement eeRow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+name+"')]]/td/div/button"));

			function.clickUsingwait(eeRow, name);
			WebElement onbaordEE=driver.findElement(By.xpath("//button[contains(text(),'Act on Behalf of Prospect')]"));
			function.clickUsingwait(onbaordEE, "Act on Behalf of Prospect Link");
			function.clickUsingwait(confirmbutton, "Confirm button");			
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//div[@role='alert'][contains(.,'Onboarding has been finished successfully and the prospect has moved to the list of active employees.')]")
	public WebElement alertmessagefinishonbaordingtxt;
	public void searchandFinishOnBoarding(int index)
	{


		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			function.clickUsingJavascript(prospectemployeeLink, "Prospect EE Link");

			WebElement searchlink1=driver.findElement(By.xpath("(//label[@for='searchProspectiveEmployees'])[1]"));
			function.clickUsingJavascript(searchlink1, "");
			Thread.sleep(7000);
			function.enterAndPressEnterUsingAction(searchtxtbox, map.get("Last Name").get(index), ""+map.get("Last Name").get(index)+"");
			Thread.sleep(10000);
			String name=map.get("Last Name").get(index);
			WebElement eeRow=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+name+"')]][td[contains(text(),'Self Onboarding Completed')]]/td/div/button"));

			function.clickUsingwait(eeRow, ""+name+" with Self Onboarding Completed");
			WebElement finishonbaordEE=driver.findElement(By.xpath("//button[contains(text(),'Finish Onboarding')]"));
			function.clickUsingwait(finishonbaordEE, "Finish Onboarding Link");
			function.clickUsingwait(finishonbaordingbutton, "Finish onbaording button");		
			function.isElementPresent(alertmessagefinishonbaordingtxt, "Onboarding has been finished successfully and the prospect has moved to the list of active employees.");
			validateDeduction(index);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//a[contains(.,'Onboarded Employees')]")
	public WebElement onbaordedEELink;

	@FindBy(id="searchForFocus")
	public WebElement searchEEfocusttxbox;

	@FindBy(id="searchProspectiveEmployees")
	public WebElement searchfocusprospttxbox;

	public void clickonOnbaordeEEandValidateOnBaordedEE(int index)
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			function.clickUsingJavascript(onbaordedEELink, "OnBaorded Employees");

			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingwait(searchonboardLink, "search arrow link");
			String onbaordeeidvalue[]=map.get("workEmail").get(index).split("works");
			String updatedeeid=onbaordeeidvalue[1].substring(3, 9);

			Actions ac=new Actions(driver);
			ac.click(searchEEfocusttxbox).sendKeys(updatedeeid).sendKeys(Keys.ENTER).build().perform();



			WebElement onboardeEErowdata=driver.findElement(By.xpath("//tr[td[contains(.,'"+map.get("Last Name").get(index)+"')]][td[contains(.,'"+updatedeeid+"')]][td[contains(.,'ACTIVE')]][td[contains(.,'"+map.get("Employment Type").get(index)+"')]]/td/div/button"));
			function.isElementPresent(onboardeEErowdata, ""+map.get("Last Name")+" with EE id "+updatedeeid+"");



		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//button[contains(.,'Get Started')]")
	public WebElement getstartedbutton;

	@FindBy(xpath = "//label[@for='showSSNemployeeSSN']")
	public WebElement ssncb;

	@FindBy(id="employeeSSN_1")
	public WebElement propspectssn1txtbox;

	@FindBy(id="employeeSSN_2")
	public WebElement propspectssn2txtbox;

	@FindBy(id="employeeSSN_3")
	public WebElement propspectssn3txtbox;

	@FindBy(id="employeeDob")
	public WebElement eedobtxtbox;

	@FindBy(name="employeeDetail.email")
	public WebElement actprospectpersonalemailtxtbox;

	@FindBy(name="employeeDetail.phoneNumber")
	public WebElement actprospecteephonenumbertxtbox;	

	@FindBy(id="emergencyContact[0].name")
	public WebElement emergencynametxtbox;

	@FindBy(name="emergencyContact[0].phone")
	public WebElement phonenumbertxtbox;

	@FindBy(name="employeeDetail.address.addressLine1")
	public WebElement streetaddresspropspecttxtbox;

	@FindBy(name="employeeDetail.address.city")
	public WebElement cityprospecttxtbox;

	@FindBy(name="employeeDetail.address.zip")
	public WebElement zipcodeprospecttxtbox;


	@FindBy(name="childAndDependentTaxCredit_1")
	public WebElement childanddependenttxtbox;


	@FindBy(name="mstotalExemptionAmount_1")
	public WebElement totalexemptiontxtbox;

	@FindBy(xpath = "(//span[contains(text(),'No')])[1]")
	public WebElement nodd1value;

	@FindBy(xpath = "(//span[contains(text(),'No')])[2]")
	public WebElement nodd2value;

	@FindBy(xpath = "//label[@for='payHomeTaxesNo']")
	public WebElement noeeresponsibleforhometexrb;

	@FindBy(id="routingNumber")
	public WebElement routingnumbertxtbox;

	@FindBy(id="accountNumber")
	public WebElement accountnumbertxtbox;

	@FindBy(id="reAccountNumber")
	public WebElement reaccountnumbertxtbox;

	@FindBy(id="percentage_1")
	public WebElement paycheckpercentagetxbox;

	@FindBy(xpath = "//h2[contains(.,'Review')]")
	public WebElement reviewheader;

	@FindBy(xpath = "//button[contains(.,'Submit')]")
	public WebElement submitbutton;

	@FindBy(xpath = "//span[contains(.,'Congratulations!')]")
	public WebElement congratestxbox;

	@FindBy(xpath = "//span[contains(.,'Exit Workflow')]")
	public WebElement exitworkflowlink;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;


	@FindBy(name="data.personalDetail.firstname")
	public WebElement prospectfirstnameEEtxtbox;

	@FindBy(name="data.personalDetail.middleName")
	public WebElement prospectmiddlenameEEtxtbox;

	@FindBy(name="data.personalDetail.lastName")
	public WebElement prospectlastnameEEtxtbox;

	@FindBy(name="data.personalDetail.email")
	public WebElement prospectemailtxtbox;

	@FindAll({
		@FindBy(xpath = "//span[contains(text(),'Save')]"),
		@FindBy(xpath = "//button[contains(text(),'Save')]")
	})

	public WebElement saveNewbutton;


	public void validatePropspectEEdataonBehalf(int index)
	{

		try {
			Thread.sleep(15000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");


			function.moveToElement(getstartedbutton, "");
			function.clickUsingJavascript(getstartedbutton, "Let's Get Started button");

			String firstname=function.getValue(prospectfirstnameEEtxtbox, "FirstName");
			function.validateFieldValue(firstname, map.get("First Name").get(index));



			if(!(map.get("Middle Name").get(index).equals("NA")))
			{
				int middlenamesize=map.get("Middle Name").get(index).toString().length();
				String middlenamevalue=map.get("Middle Name").get(index);
				if(middlenamesize>1)
				{
					middlenamevalue=map.get("Middle Name").get(index).substring(0,1);
				}

				String middlename=function.getValue(prospectmiddlenameEEtxtbox, "Middle Name");
				function.validateFieldValue(middlename,middlenamevalue );
			}


			String lastname=function.getValue(prospectlastnameEEtxtbox, "LastName");
			function.validateFieldValue(lastname, map.get("Last Name").get(index));

			String email=function.getValue(prospectemailtxtbox, "Work Email");
			function.validateFieldValue(email, map.get("workEmail").get(index));
			function.moveToElement(ssncb, "");

			function.clickUsingJavascript(ssncb, "SSN checkbox");

			String eeidvalue[]=map.get("workEmail").get(index).split("works");
			String ssn1=eeidvalue[1].substring(0, 3);
			String ssn2=eeidvalue[1].substring(3, 5);
			String ssn3=eeidvalue[1].substring(5, 9);

			String ssn1value=function.getValue(propspectssn1txtbox, "SSN1");
			function.validateFieldValue(ssn1value, ssn1);
			String ssn2value=function.getValue(propspectssn2txtbox, "SSN2");
			function.validateFieldValue(ssn2value, ssn2);
			String ssn3value=function.getValue(propspectssn3txtbox, "SSN3");
			function.validateFieldValue(ssn3value, ssn3);
			getScreenshot("FirstValidation");
			String dob=map.get("Date of Birth").get(index);

			if(index<=6)
			{
				dob="10/10/1989";
			}
			else
			{
				dob="01/01/1989";
			}

			// Need to implement code to set DOB of xls
			String dobvalue=function.getValue(prospectdobtxtbox, "dob");
			function.validateFieldValue(dobvalue, dob);
			getScreenshot("FirstValidation");
			String gendervalue=map.get("Gender").get(index);

			if(gendervalue.equals("Female"))
			{
				function.isElementPresent(femaleactiverb, "Female selected radio button");
			}
			else
			{
				function.isElementPresent(maleactiverb, "Male selected radio button");
			}
			function.moveToElement(saveandcontinuebutton, "Save and continue button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(7000);

			String onboardphonenumber=function.getValue(actprospecteephonenumbertxtbox, "Phone Number");
			function.validateFieldValue(onboardphonenumber, getPhoneNumber(map.get("Mobile").get(index)));

			String actprospectpersonalemail=function.getValue(actprospectpersonalemailtxtbox, "Personal Email");
			function.validateFieldValue(actprospectpersonalemail, map.get("personalEmail").get(index));
			getScreenshot("2ndValidation");

			String onboardstreet=function.getValue(streetaddresspropspecttxtbox, "Street");
			function.validateFieldValue(onboardstreet, map.get("Street").get(index));

			String onboardcity=function.getValue(cityprospecttxtbox, "City");
			function.validateFieldValue(onboardcity, map.get("City").get(index));

			String onboardzip=function.getValue(zipcodeprospecttxtbox, "Zip");
			function.validateFieldValue(onboardzip, map.get("Zip").get(index));

			WebElement onboardstate=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("State_UZIO").get(index)+"')]"));
			WebElement onboardcounty=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("County_UZIO").get(index)+"')]"));

			function.isElementPresent(onboardcounty, ""+map.get("County_UZIO").get(index)+"");

			function.isElementPresent(onboardstate, ""+map.get("State_UZIO").get(index)+"");
			getScreenshot("3rdValidation");
			function.moveToElement(saveandcontinuebutton, "");

			function.enterOnlyData(phonenumbertxtbox, map.get("EmergencyPhone").get(index), map.get("EmergencyPhone").get(index));
			function.moveToElement(emergencynametxtbox, "");
			function.enterOnlyData(emergencynametxtbox, map.get("Name").get(index), map.get("Name").get(index));
			Thread.sleep(5000);
			function.moveToElement(saveandcontinuebutton, "Save and continue button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(5000);
			//FIT
			WebElement fillingstatus=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("UZIO_Filling_Status").get(index)+"')]"));
			function.isElementPresent(fillingstatus,map.get("UZIO_Filling_Status").get(index));

			getScreenshot("FIT");

			//String fitdata="";
			String federalindepandchilddata=map.get("Federal Dependent Total Claim").get(index).replace(",", "");
			/*
			if(federalindepandchilddata.length()==4)
			{
				fitdata=federalindepandchilddata.substring(0,1)+","+federalindepandchilddata.substring(1);
			}
			if(federalindepandchilddata.length()>4)
			{
				fitdata=federalindepandchilddata.substring(0,2)+","+federalindepandchilddata.substring(2);
			}
			*/

			String childandindendent=function.getValue(childanddependenttxtbox, "Child And Independent data for FIT Page");
			function.validateFieldValue(childandindendent, federalindepandchilddata);

			getScreenshot("FourthValidation");

			function.isElementPresent(nodd1value, "Do you want to stop the system from withholding Federal Income Tax ?");

			getScreenshot("5thValidation");
			WebElement nonresidentalienrb=driver.findElement(By.xpath("//label[@for='noAlien'][contains(@class,'active')]"));
			function.isElementPresent(nonresidentalienrb, "Withhold income taxes as a nonresident alien employee? ");
			function.moveToElement(saveandcontinuebutton, "Save and continue button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(15000);
			//SIT

			getScreenshot("SIT");

			WebElement fillingsttaus_statePage=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("SIT_Filling_Status").get(index)+"')]"));
			function.isElementPresent(fillingsttaus_statePage, "Single for Filling status");

			String totalexmption=function.getValue(totalexemptiontxtbox, "State Exemption Claimed");
			function.validateFieldValue(totalexmption, map.get("State Exemption Claimed").get(index));
			function.isElementPresent(nodd1value, "Do you want to stop the system from withholding State Income Tax ? ");
			/*
			if(index==1)
			{
				int fillingstatus_sit=driver.findElements(By.xpath("//span[contains(text(),'"+map.get("UZIO_Filling_Status").get(index)+"')]")).size();
				if(fillingstatus_sit>0)
				{
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated filling status  ", ExtentColor.GREEN));

				}
				else
				{
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate filling status", ExtentColor.RED));

				}
			}
			*/
			getScreenshot("SixthValidation");
			function.moveToElement(saveandcontinuebutton, "Save and continue button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");

			//Payment Method

			getScreenshot("PAyment");


			String payment_method=map.get("Payment Method").get(index);
			String method1[]=payment_method.split(" ");
			WebElement paymentmethodrb=driver.findElement(By.xpath("//label[contains(@for,'"+method1[0]+"')][contains(@class,'active')]"));
			function.isElementPresent(paymentmethodrb, map.get("Payment Method").get(index));
			if(payment_method.equals("Direct Deposit"))
			{

				WebElement accounttype=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Account Type").get(index)+"')]"));
				function.isElementPresent(accounttype, map.get("Account Type").get(index));

				String routing=function.getValue(routingnumbertxtbox, "Routing number");
				function.validateFieldValue(routing, map.get("Bank Routing").get(index));


				String account=function.getValue(accountnumbertxtbox, "Account number");
				function.validateFieldValue(account, map.get("Bank Account").get(index));


				String reaccount=function.getValue(reaccountnumbertxtbox, "Re Account number");
				function.validateFieldValue(reaccount, map.get("Bank Account").get(index));




				String paycheck=function.getValue(paycheckpercentagetxbox, "Paycheck percentage ");
				function.validateFieldValue(paycheck, "100");

				if(map.get("Bank Routing").get(index).length()<=7)
				{

					function.enterDataUsingwait(routingnumbertxtbox, "123123123", "123123123");
				}
				if(map.get("Bank Account").get(index).length()<=7)
				{
					function.enterDataUsingwait(accountnumbertxtbox, "123123456", "123123456");
					function.enterDataUsingwait(reaccountnumbertxtbox, "123123456", "123123456");
				}



			}
			else
			{

				WebElement checkrb=driver.findElement(By.xpath("//label[contains(@for,'"+method1[0]+"')][contains(@class,'active')]"));
				function.isElementPresent(checkrb, map.get("Payment Method").get(index));
			}

			function.moveToElement(saveandcontinuebutton, "Save and continue button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			function.isElementPresent(reviewheader, "Review");
			function.clickUsingJavascript(submitbutton, "Submit button");
			function.isElementPresent(congratestxbox, "Congratulations");

			function.clickUsingJavascript(exitworkflowlink, "Exit workflow ");

			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(10000);

			searchandFinishOnBoarding(index);
			Thread.sleep(10000);
			function.clickUsingJavascript(employeebreadcrulink, "Employees Breadcrumb link");
			clickonOnbaordeEEandValidateOnBaordedEE(index);


		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void clickonEELink(int index)
	{



	}

	public void saveFITAndSITPagewithPaymentMethod()
	{



	}

	@FindBy(xpath = "//a[contains(.,'State Tax Withholding')]")
	public WebElement statetaxwithholdingLink;

	@FindBy(xpath = "//a[contains(.,'Federal Tax Withholding')]")
	public WebElement fitLink;

	@FindBy(xpath = "//a[contains(.,'Payment Method')]")
	public WebElement paymentmethodLink;



	public void FITAndSITTab(int index)
	{


		try {
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			function.clickUsingwait(fitLink, "FIT Link");
			Thread.sleep(7000);
			//FIT
			WebElement fillingstatus=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("UZIO_Filling_Status").get(index)+"')]"));
			function.isElementPresent(fillingstatus,map.get("UZIO_Filling_Status").get(index));



			
			String federalindepandchilddata=map.get("Federal Dependent Total Claim").get(index).replace(",", "");
			
			String childandindendent=function.getValue(childanddependenttxtbox, "Child And Independent data for FIT Page");
			function.validateFieldValue(childandindendent, federalindepandchilddata);


			int size1=driver.findElements(By.xpath("//span[contains(text(),'Save')]")).size();
			int size2=driver.findElements(By.xpath("//button[contains(text(),'Save')]")).size();

			if(size1==1 || size2==1)
			{
				function.clickUsingJavascript(saveNewbutton, "Save button");
			}
			function.clickUsingwait(statetaxwithholdingLink, "State tax withholding Link");
			Thread.sleep(5000);
			//SIT

			WebElement fillingsttaus_statePage=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("SIT_Filling_Status").get(index)+"')]"));
			function.isElementPresent(fillingsttaus_statePage, "Single for Filling status");

			String totalexmption=function.getValue(totalexemptiontxtbox, "State Exemption Claimed");
			function.validateFieldValue(totalexmption, map.get("State Exemption Claimed").get(index));

			int size3=driver.findElements(By.xpath("//span[contains(text(),'Save')]")).size();
			int size4=driver.findElements(By.xpath("//button[contains(text(),'Save')]")).size();

			if(size3==1 || size4==1)
			{
				function.clickUsingJavascript(saveNewbutton, "Save button");
			}

			//Payment Method
			function.clickUsingwait(paymentmethodLink, "Payment method Link");


			String payment_method=map.get("Payment Method").get(index);
			if(payment_method.equalsIgnoreCase("Check"))
			{
				WebElement paymentmethodrb=driver.findElement(By.xpath("//label[contains(@for,'Che')][contains(@class,'active')]"));
				function.isElementPresent(paymentmethodrb, map.get("Payment Method").get(index));
			}
			else
			{
				String method1[]=payment_method.split(" ");
				WebElement paymentmethodrb=driver.findElement(By.xpath("//label[contains(@for,'Direct')][contains(@class,'active')]"));
				function.isElementPresent(paymentmethodrb, map.get("Payment Method").get(index));
				if(payment_method.equals("None"))
				{


					String routing=function.getValue(routingnumbertxtbox, "Routing number");
					function.validateFieldValue(routing,"");


					String account=function.getValue(accountnumbertxtbox, "Account number");
					function.validateFieldValue(account,"");


					String reaccount=function.getValue(reaccountnumbertxtbox, "Re Account number");
					function.validateFieldValue(reaccount, "");



					String paycheck=function.getValue(paycheckpercentagetxbox, "Paycheck percentage ");
					function.validateFieldValue(paycheck, "100");

					function.enterOnlyData(routingnumbertxtbox, "021000021", "021000021");
					function.enterOnlyData(accountnumbertxtbox, "123456789", "123456789");
					function.enterOnlyData(reaccountnumbertxtbox, "123456789", "123456789");
					WebElement accountarrowLink=driver.findElement(By.xpath("//select[@id='accountType']/following-sibling::span/span[1]"));
					function.clickUsingJavascript(accountarrowLink, "Account type arrow Link");
					WebElement savinglink=driver.findElement(By.xpath("//li/div[contains(.,'Savings')]"));
					function.clickUsingwait(savinglink, "Savings Link");

					function.clickUsingJavascript(saveNewbutton, "Save  button");

				}
				else if(payment_method.equals("Direct Deposit"))
				{
					/*

					String routing=function.getValue(routingnumbertxtbox, "Routing number");
					function.validateFieldValue(routing,map.get("Bank Routing").get(index));


					String account=function.getValue(accountnumbertxtbox, "Account number");
					function.validateFieldValue(account,map.get("Bank Account").get(index));


					String reaccount=function.getValue(reaccountnumbertxtbox, "Re Account number");
					function.validateFieldValue(reaccount, map.get("Bank Account").get(index));




					String paycheck=function.getValue(paycheckpercentagetxbox, "Paycheck percentage ");
					function.validateFieldValue(paycheck, "100");


					 */
				}
				else
				{

					WebElement checkrb=driver.findElement(By.xpath("//label[contains(@for,'"+method1[0]+"')][contains(@class,'active')]"));
					function.isElementPresent(checkrb, map.get("Payment Method").get(index));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}



















	public String getPhoneNumber(String re)
	{

		String output=re.replaceAll("\\+", "").replaceAll("\\(", "").replaceAll("\\)", "").replaceAll("-", "").replace(" ", "");

		if(output.length()==10)
		{

			output=output.substring(0, 3)+"-"+output.substring(3, 6)+"-"+output.substring(6, 10);
		}
		else
		{
			output=output.substring(1, 11);
			output=output.substring(0, 3)+"-"+output.substring(3, 6)+"-"+output.substring(6, 10);

		}
		return output;
	}



	@FindBy(xpath = "//input[@id='CustomizeTools']")
	public WebElement customizetoolsLink;

	@FindBy(xpath = "(//a[contains(text(),'Delete')])[1]")
	public WebElement deletebutton;

	@FindBy(xpath = "//input[@id='deleteButton']")
	public WebElement movetotrashbytton;

	@FindBy(xpath = "//a[@id='backArrowDV']")
	public WebElement backtocandidatepageLink;

	public void deleteZOHOCandidate()
	{


		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			for(int i=0;i<map.get("Last Name").size();i++)
			{
				WebElement candidateLink=driver.findElement(By.xpath("//a[contains(.,'"+map.get("Last Name").get(i)+"')]"));
				function.clickUsingJavascript(candidateLink, ""+map.get("Last Name").get(i)+"");
				function.clickUsingJavascript(customizetoolsLink, "Customized tools link");
				function.clickUsingJavascript(deletebutton, "Delete button");
				function.clickUsingJavascript(movetotrashbytton, "Yes Move TO trash button");

				function.clickUsingJavascript(backtocandidatepageLink, "Back To Candidate Page Link");
			}



		} catch (Exception e) {
			e.printStackTrace();
		}



	}
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	public void deleteEE()
	{

		try {

			function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			for(int i=0;i<map.get("Last Name").size();i++)
			{

				WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
				Actions ac=new Actions(driver);
				ac.click(searchonboardLink).sendKeys(Keys.ENTER).build().perform();

				function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(i), ""+map.get("Last Name").get(i)+"");
				Thread.sleep(10000);

				WebElement eeName=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+map.get("Last Name").get(i)+"')]]/td/div/button"));
				function.clickUsingwait(eeName, "Click on three dit link");

				WebElement deleteLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+map.get("Last Name").get(i)+"')]]/td/div/button/following-sibling::ul//button[contains(text(),'Delete')]"));
				function.clickUsingJavascript(deleteLink, "Delete Link");
				WebElement confirm=driver.findElement(By.xpath("//button[contains(.,'Confirm')]"));
				function.clickUsingJavascript(confirm, "Confirm button");
				Thread.sleep(17000);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void sendRegistartionLink()
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			function.clickUsingJavascript(eemainMenuLink, " Employees Link");
			function.clickUsingJavascript(onbaordedEELink, "OnBaorded Employees");

			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingwait(searchonboardLink, "search arrow link");
			for(int i=0;i<map.get("Last Name").size();i++)
			{
				function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(i), ""+map.get("Last Name").get(i)+"");
				Thread.sleep(5000);
				WebElement threedoteeLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'"+map.get("Last Name").get(i)+"')]]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(threedoteeLink, "Three dot link");
				WebElement sendregistartionLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+map.get("Last Name").get(i)+"')]]/td/div/button/following-sibling::ul//button[contains(text(),'Send Registration')]"));
				function.clickUsingJavascript(sendregistartionLink, "Send Registartion Link");
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(15000);
				function.clickUsingwait(searchEEfocusttxbox, "employee textbox ");
				searchEEfocusttxbox.clear();

			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void deleteallOnbaordedEE()
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			function.clickUsingJavascript(eemainMenuLink, "Employee menu link");
			function.clickUsingJavascript(onbaordedEELink, "OnBaorded Employees");

			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingwait(searchonboardLink, "search arrow link");
			for(int i=0;i<map.get("Last Name").size();i++)
			{
				function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(i), ""+map.get("Last Name").get(i)+"");
				Thread.sleep(7000);
				WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'"+map.get("Last Name").get(i)+"')]]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(threedotLink, "Three dot link");
				Thread.sleep(7000);
				WebElement deleteLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+map.get("Last Name").get(i)+"')]]/td/div/button/following-sibling::ul//button[contains(text(),'Delete')]"));
				function.clickUsingJavascript(deleteLink, "Delete Link");
				WebElement confirm=driver.findElement(By.xpath("//button[contains(.,'Confirm')]"));
				function.clickUsingJavascript(confirm, "Confirm button");
				Thread.sleep(7000);
				function.clickUsingwait(searchEEfocusttxbox, "employee textbox ");
				searchEEfocusttxbox.clear();
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	@FindBy(id="terminationDate")
	public WebElement terminatedatetxbox;

	@FindBy(xpath = "//label[@for='terminate_type_1']")
	public WebElement terminaterb;

	@FindBy(xpath = "//label[@for='terminate_yes']")
	public WebElement yesrb;

	@FindBy(xpath = "//a[contains(text(),'Terminate')]")
	public WebElement terminatelink;

	public void terminateallOnbaordedEE()
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");

			function.clickUsingJavascript(onbaordedEELink, "OnBaorded Employees");

			WebElement searchonboardLink=driver.findElement(By.xpath("//label[@for='searchForFocus']/span[2]"));
			function.clickUsingwait(searchonboardLink, "search arrow link");
			for(int i=0;i<map.get("Last Name").size();i++)
			{
				function.enterAndPressEnterUsingAction(searchEEfocusttxbox, map.get("Last Name").get(i), ""+map.get("Last Name").get(i)+"");
				WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'"+map.get("Last Name").get(i)+"')]]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(threedotLink, "Three dot link");
				WebElement terminateLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+map.get("Last Name").get(i)+"')]]/td/div/button/following-sibling::ul//button[contains(text(),'Terminate')]"));
				function.clickUsingJavascript(terminateLink, "Terminate Link");

				String date=ApplicationCommonFunction.getCurrentSystemDate();
				function.enterDataUsingwait(terminatedatetxbox, date, ""+date+" entered");

				function.clickUsingwait(terminaterb, "Retirement radio button");
				function.clickUsingwait(yesrb, "Yes radio button");

				function.clickUsingwait(terminateLink, "Terminate");

				Thread.sleep(15000);
				function.clickUsingwait(searchEEfocusttxbox, "employee textbox ");
				searchEEfocusttxbox.clear();

			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void deleteCandidate()
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			function.clickUsingJavascript(candidatesLink, "Candidates Link");
			for(int i=0;i<map.get("Last Name").size();i++)
			{

				String lastName=map.get("Last Name").get(i);

				WebElement candidateLink=driver.findElement(By.xpath("//a[contains(.,'"+lastName+"')]"));
				function.clickUsingJavascript(candidateLink, ""+lastName+" link");
				WebElement customthreedotLink=driver.findElement(By.id("CustomizeTools"));
				function.clickUsingJavascript(customthreedotLink, "Three dot link");
				WebElement deletebutton= driver.findElement(By.name("Delete2"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				WebElement movetotrash=driver.findElement(By.id("deleteButton"));
				function.clickUsingJavascript(movetotrash, "Move to Trash");
			   function.clickUsingJavascript(candidatesLink, "Candidates link");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}


}
