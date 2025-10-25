package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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


public class NewERCreationPage extends BaseTestClass {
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

	@FindBy(xpath = "(//div[label[contains(text(),'Address')]]//input)[1]")
	public WebElement addressline1_txtbox;

	@FindBy(xpath = "(//div[label[contains(text(),'Address')]]//input)[2]")
	public WebElement addressline2_txtbox;

	@FindBy(xpath = "//div[label[contains(text(),'Zip Code')]]//input")
	public WebElement zipcode_txtbox;

	@FindBy(xpath = "//div[label[contains(text(),'City')]]//input")
	public WebElement city_txtbox;

	@FindBy(xpath = "//div[label[contains(text(),'First Name')]]//input")
	public WebElement firstName_txtbox;

	@FindBy(xpath = "//div[label[contains(text(),'Last Name')]]//input")
	public WebElement lastName_txtbox;

	@FindBy(xpath = "//div[label[contains(text(),'Email ID')]]//input")
	public WebElement emailId_txtbox;

	@FindBy(xpath = "//button[@class='btn btn-primary']")
	public WebElement addClientListBtn;

	@FindBy(xpath = "//button[contains(.,'Ok')]")
	public WebElement okBtn;


	@FindBy(id="searchEmployers")
	public WebElement searchemployers_txtbox;

	@FindBy(xpath = "//button[@ng-click='manageEmployersController.vm.search()']")
	public WebElement searchemployersBtn;

	@FindBy(xpath = "//button[contains(text(),'Update')]")
	public WebElement updatebutton;

	@FindBy(xpath = "//button[contains(.,'Give Access to Employer')]")
	public WebElement giveAccessEmployerLink;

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

	@FindBy(xpath = "//button[contains(.,'Save and Continue')]")
	public WebElement saveandcontinueBtn;

	@FindBy(xpath = "//a[contains(.,'Manage Product Modules')]")
	public WebElement manageProductModuleLink;

	@FindBy(xpath = "//div[contains(.,'Uzio Payroll')]/label")
	public WebElement uzioPayrollCB;

	@FindBy(xpath = "//div[contains(.,'Time Tracking')]/label")
	public WebElement uziotimetrackingCB;

	@FindBy(xpath = "//div[contains(.,'Time Off')]/label")
	public WebElement uziotimeoffCB;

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

	//@FindAll({
	//@FindBy(name="password"),
	@FindBy(xpath = "(//input[@type='password'])[1]")
	//}

	//)
	public WebElement newuserpassword_txtbox;

	//@FindAll({
	//@FindBy(name="confirmPassword"),
	@FindBy(xpath = "(//input[@type='password'])[2]")
	//}

	//)
	public WebElement confirmpass_txtbox;



	//@FindAll({
	//@FindBy(xpath="//label[@class='customCheckBox ng-scope']"),
	@FindBy(xpath = "//label[contains(@class,'ant-checkbox-wrapper')]/span")
	//}

	//)
	public WebElement accept_cb;

	//@FindAll({
	@FindBy(xpath="//button[contains(.,'Register as Employer')]")
	//,
	//@FindBy(xpath = "//input[@value='Register as Employer']")}

	//)
	public WebElement registeremployer_button;

	@FindBy(xpath = "//a[contains(text(),'Departments')]")
	public WebElement departmentsLink;

	@FindBy(xpath = "//a[contains(text(),'Job')]")
	public WebElement jobtitlesLink;

	@FindBy(xpath = "//a[contains(text(),'Work')]")
	public WebElement workLocationsLink;

	@FindBy(xpath = "//a[contains(.,'Department')]")
	public WebElement addnewdeptbtn;

	@FindBy(xpath = "//button[contains(.,'Add Department')]")
	public WebElement adddeptbtn;

	@FindBy(xpath = "//button[contains(.,'Add Job Title')]")
	public WebElement addjobtitlesbtn;

	@FindBy(xpath = "//button[contains(text(),'Add Work Location')]")
	public WebElement addLocationbtn;

	@FindBy(name = "deptName")
	public WebElement deptname_txtbox;


	@FindBy(name="jobName")
	public WebElement jobname_txtbox;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebtn;

	@FindBy(xpath = "//a[contains(.,'Job Title')]")
	public WebElement addnewjobtitlebtn;

	@FindBy(xpath = "//a[contains(.,'Company')][contains(.,'Details')]")
	public WebElement compantdetailslink;

	@FindBy(xpath = "//a[contains(@href,'clients')]")
	public WebElement clientLink;

	@FindBy(xpath = "//select[contains(@name,'county')]/following-sibling::span/span[1]")
	public WebElement countyarrowLink;

	@FindBy(xpath = "//button[contains(.,'Confirm ')]")
	public WebElement confirmBtn;
	@FindAll({
		@FindBy(xpath = "//button[contains(.,'Register as Employee')]"),
		@FindBy(xpath = "//input[@value='Register as Employee']")
	})
	public WebElement registeremployee_button;

	@FindBy(xpath = "//button[div[contains(.,'Add Job')]]")
	public WebElement addjobcodebutton;


	@FindBy(id="jobcode")
	public WebElement jobcodetxtbox;

	@FindBy(id="jobname")
	public WebElement jobnametxtbox;

	@FindBy(xpath = "//a[b[@class='caret']]")
	public WebElement accountinformationarrowLink;

	@FindBy(xpath = "//a[contains(@href,'company')]")
	public WebElement companyinformationLink;

	@FindBy(xpath = "//li[a[span[contains(text(),'Company Information')]]]")
	public WebElement companyinformationicon;

	@FindBy(xpath = "//li/a/span[contains(text(),'Company Information')]")
	public WebElement companyinformationiconLink;

	@FindBy(xpath = "//a[contains(.,'Master')]")
	public WebElement companymasterLink;

	@FindBy(xpath = "//span[contains(.,'Upload Logo')]")
	public WebElement uploadlogoimg;

	@FindBy(xpath = "//div[contains(.,'Hire & On-boarding')]/label")
	public WebElement hireonboardingCB;

	@FindBy(xpath = "//div[contains(.,'Employee Onboarding Documents')]/label")
	public WebElement eeonboardingdocumentCB;

	@FindBy(xpath = "//div[contains(.,'Compliance Documents')]/label")
	public WebElement compliancedocumentscb;

	@FindBy(xpath = "//div[contains(.,'Future Hire On-boarding')]/label")
	public WebElement futurehireonboardingcb;

	@FindBy(id="upload-logo")
	public WebElement logoimage;
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	@FindBy(xpath = "//button[contains(text(),'Send')][@log-action='Send']")
	public WebElement sendbutton;

	@FindBy(xpath = "//span[@class='icn-companyInformation']")
	public WebElement companyinfoicon;

	@FindBy(xpath = "//span[contains(text(),'Company Information')]")
	public WebElement companyinfoLink;

	@FindBy(xpath = "//a[contains(text(),'Company Master')]")
	public WebElement companymastersidemenuLink;

	public void employerCreation(String sheetname,String xlsName,int number,String secondaryWL)
	{

		try {
			Thread.sleep(10000);

			function.clickUsingJavascript(adderBtn, "Add Employer Button");
			function.clickUsingJavascript(enterManuallyBtn, "Add Employer Button");
			Thread.sleep(5000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterData(companyName_txtbox, companyName, "Company Name");
			function.enterData(numberoffulltimeEmployee_txtbox,  map.get("Number of Full Time Employees").get(0).toString(), "Number Of full time Employee");
			function.moveToElement(zipcode_txtbox, "");
			function.enterData(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterData(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			//function.enterDataUsingwait(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterData(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			String lastName="employer"+number;
			function.enterData(lastName_txtbox,  lastName, "Last Name");
			function.enterData(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
			{
				function.scrollIntoElement(countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
			}
			else
			{

				function.scrollIntoElement(countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				WebElement countyfirstLink=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li/div)[2]"));
				function.clickUsingwait(countyfirstLink, "");
			}
			function.scrollIntoElement(uploadlogoimg, "");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\uziologo.png";
			logoimage.sendKeys(path);
			List<WebElement> clienttypetaxdd=driver.findElements(By.xpath("//select[@name='taxFilingClientType']/following-sibling::span/span[1]"));
			if(clienttypetaxdd.size()>0)
			{

				function.clickUsingJavascript(clienttypetaxdd.get(0),"");
				WebElement taxddLink=driver.findElement(By.xpath("//div[contains(text(),'ASO')]"));
				function.clickUsingwait(taxddLink, "Tax type ASO Link");
			}
			Thread.sleep(8000);
			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
			Thread.sleep(35000);
			function.clickUsingJavascript(okBtn, "ok Button");
			Thread.sleep(5000);
			//for department
			function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(adddeptbtn, "Add  Department Button");

			function.enterData(deptname_txtbox, "Department" , "Department");
			function.clickUsingJavascript(savebtn, "Save Button");
			Thread.sleep(2000);



			//for job title

			function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(addjobtitlesbtn, "Add JOb Titles Button");

			function.enterData(jobname_txtbox, "Job Title" , "Job title");
			function.clickUsingJavascript(savebtn, "Save Button");

			Thread.sleep(2000);
			function.clickUsingJavascript(workLocationsLink, "Work Location Link");

			// start

			Map<String, List<String>> secondmap = ExcelUtils.getMultipleRowsFromExcel(xlsName,secondaryWL);
			for(int i=0;i<secondmap.get("Work Location Name").size();i++) {

				Thread.sleep(2000);
				function.clickUsingJavascript(addLocationbtn, "Add Location Link");
				Thread.sleep(5000);
				//function.clickUsingJavascript(addAnotherworkLocationLink, "Add Another Work Location Link");
				function.enterOnlyData(worklocationNameupdatedtxtbox, secondmap.get("Work Location Name").get(i).toString(),
						"Work Location Name");




				function.clickUsingwait(zipcode_txtbox, "zip code");
				function.enterOnlyData(zipcode_txtbox, secondmap.get("Zip Code").get(i).toString(), "Zip code");
				function.enterAndPressEnterUsingAction(addressline1_txtbox, secondmap.get("Address Line 1").get(i).toString(), "Address Line");
				function.enterData(city_txtbox, secondmap.get("City").get(i).toString(), "City");

				Thread.sleep(1500);
				System.out.println(secondmap.get("County").get(i));
				if(!(secondmap.get("County").get(i).equals("NA"))) {
					function.scrollIntoElement(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Scroll to county drop down");
					function.clickUsingJavascript(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Click on county drop down");
					Thread.sleep(1000);
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='"+secondmap.get("County").get(i)+"']")), "");
					Thread.sleep(5000);


				}
				else
				{
					function.scrollIntoElement(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Scroll to county drop down");
					function.clickUsingJavascript(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Click on county drop down");
					Thread.sleep(1000);
					WebElement countyfirstLink=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li/div)[2]"));
					function.clickUsingwait(countyfirstLink, "");

				}

				function.clickUsingJavascript(savebtn, "Save  Button");
			}

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(8000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			//function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			//function.clickUsingJavascript(giveAccessEmployerLink, "Give Access Employer Link");
			Thread.sleep(5000);
			//function.clickUsingJavascript(yesBtn, "Yes Button");
			//Thread.sleep(9000);
			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(9000);
			function.scrollIntoElement(giveAccessEmployeeLink, "");
			function.clickUsingJavascript(giveAccessEmployeeLink, "Give Access Employees Link");
			Thread.sleep(25000);
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(12000);
			function.clickUsingJavascript(sendbutton, "send Button");
			Thread.sleep(9000);
			//function.clickUsingJavascript(yesBtn, "Yes Button");
			//Thread.sleep(9000);
			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(10000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");


			function.clickUsingJavascript(sendRegistrationLink, "Send Registration Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(yesBtn, "Yes Button");

			Thread.sleep(3000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr[td[contains(.,'"+emailid+"')]]/td/a/span")).click();
			function.clickUsingJavascript(manageProductModuleLink, "Manage Product Module Link");



			int sizepayroll=driver.findElements(By.xpath("//label[contains(@class,'active')][contains(.,'Uzio Payroll')]")).size();

			if(sizepayroll==0)
			{
				function.clickUsingJavascript(uzioPayrollCB, "UZIO Payroll Checkbox");
			}
			int sizeHB=driver.findElements(By.xpath("//label[contains(@class,'active')][contains(.,'Hire & On-boarding')]")).size();
			if(sizeHB==0)
			{
				function.clickUsingJavascript(hireonboardingCB, "Hire onboarding Checkbox");
			}
			int size=driver.findElements(By.xpath("//label[contains(@class,'active')][contains(.,'Employee Onboarding Documents')]")).size();
			if(size==0)
			{
				function.clickUsingJavascript(eeonboardingdocumentCB, "Employee Onboarding Documents Checkbox");
			}
			Thread.sleep(7000);

			function.clickUsingJavascript(futurehireonboardingcb, "Future Hire onboarding Checkbox");
			function.clickUsingJavascript(submitBtn, "Submit Button");

		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void employerCreationwithHireonboarding(String sheetname,String xlsName,int number)
	{

		try {
			Thread.sleep(10000);
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Thread.sleep(5000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterData(companyName_txtbox, companyName, "Company Name");
			function.enterData(numberoffulltimeEmployee_txtbox,  map.get("Number of Full Time Employees").get(0).toString(), "Number Of full time Employee");
			function.moveToElement(zipcode_txtbox, "");
			function.enterData(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterData(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterData(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterData(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			String lastName="employer"+number;
			function.enterData(lastName_txtbox,  lastName, "Last Name");
			function.enterData(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
			{
				function.scrollIntoElement(countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
			}
			function.scrollIntoElement(uploadlogoimg, "");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\uziologo.png";
			logoimage.sendKeys(path);

			List<WebElement> clienttypetaxdd=driver.findElements(By.xpath("//select[@name='taxFilingClientType']/following-sibling::span/span[1]"));
			if(clienttypetaxdd.size()>0)
			{

				function.clickUsingJavascript(clienttypetaxdd.get(0),"");
				WebElement taxddLink=driver.findElement(By.xpath("//div[contains(text(),'ASO')]"));
				function.clickUsingwait(taxddLink, "Tax type ASO Link");
			}
			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
			Thread.sleep(15000);
			function.clickUsingJavascript(okBtn, "ok Button");
			Thread.sleep(5000);
			//for department
			function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(adddeptbtn, "Add  Department Button");

			function.enterData(deptname_txtbox, "Department" , "Department");
			function.clickUsingJavascript(savebtn, "Save Button");
			Thread.sleep(2000);



			//for job title

			function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(addjobtitlesbtn, "Add JOb Titles Button");

			function.enterData(jobname_txtbox, "Job Title" , "Job title");
			function.clickUsingJavascript(savebtn, "Save Button");

			Thread.sleep(5000);
			function.clickUsingJavascript(workLocationsLink, "Work Location Link");
			function.clickUsingJavascript(addLocationbtn, "Add Location Link");


			// start

			Map<String, List<String>> secondmap = ExcelUtils.getMultipleRowsFromExcel(xlsName,"Secondary Work Location");
			for(int i=0;i<secondmap.get("Work Location Name").size();i++) {

				Thread.sleep(2000);
				//function.clickUsingJavascript(addAnotherworkLocationLink, "Add Another Work Location Link");
				function.enterOnlyData(worklocationNameupdatedtxtbox, secondmap.get("Work Location Name").get(i).toString(),
						"Work Location Name");




				function.clickUsingwait(zipcode_txtbox, "zip code");
				function.enterData(zipcode_txtbox, secondmap.get("Zip Code").get(i).toString(), "Zip code");
				function.enterAndPressEnterUsingAction(addressline1_txtbox, secondmap.get("Address Line 1").get(i).toString(), "Address Line");
				function.enterData(city_txtbox, secondmap.get("City").get(i).toString(), "City");

				Thread.sleep(1500);
				System.out.println(secondmap.get("County").get(i));
				if(!(secondmap.get("County").get(i).equals("NA"))) {
					function.scrollIntoElement(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Scroll to county drop down");
					function.clickUsingJavascript(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Click on county drop down");
					Thread.sleep(1000);
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='"+secondmap.get("County").get(i)+"']")), "");
					Thread.sleep(5000);


				}

				function.clickUsingJavascript(savebtn, "Save  Button");
			}

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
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

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");


			function.clickUsingJavascript(sendRegistrationLink, "Send Registration Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(yesBtn, "Yes Button");

			Thread.sleep(3000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr[td[contains(.,'"+emailid+"')]]/td/a/span")).click();
			function.clickUsingJavascript(manageProductModuleLink, "Manage Product Module Link");
			function.clickUsingJavascript(uzioPayrollCB, "UZIO Payroll Checkbox");
			function.clickUsingJavascript(hireonboardingCB, "Hire onboarding Checkbox");
			function.clickUsingJavascript(compliancedocumentscb, "Compliance documents Checkbox");
			function.clickUsingJavascript(futurehireonboardingcb, "Future Hire onboarding Checkbox");
			//function.clickUsingJavascript(uziotimetrackingCB, "TimeTracking Checkbox");
			// function.clickUsingJavascript(uziotimeoffCB, "Time Off Checkbox");
			function.clickUsingJavascript(submitBtn, "Submit Button");

		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void employerCreationWithTimeOff(String sheetname,String xlsName,int number)
	{

		try {

			Thread.sleep(10000);
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Thread.sleep(5000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterData(companyName_txtbox, companyName, "Company Name");
			function.enterData(numberoffulltimeEmployee_txtbox,  map.get("Number of Full Time Employees").get(0).toString(), "Number Of full time Employee");
			function.moveToElement(zipcode_txtbox, "");
			function.enterData(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterData(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterData(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterData(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterData(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			String lastName="employer"+number;
			function.enterData(lastName_txtbox,  lastName, "Last Name");
			function.enterData(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
			{
				function.scrollIntoElement(countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
			}
			function.scrollIntoElement(uploadlogoimg, "");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\uziologo.png";
			logoimage.sendKeys(path);

			List<WebElement> clienttypetaxdd=driver.findElements(By.xpath("//select[@name='taxFilingClientType']/following-sibling::span/span[1]"));
			if(clienttypetaxdd.size()>0)
			{

				function.clickUsingJavascript(clienttypetaxdd.get(0),"");
				WebElement taxddLink=driver.findElement(By.xpath("//div[contains(text(),'ASO')]"));
				function.clickUsingwait(taxddLink, "Tax type ASO Link");
			}

			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
			Thread.sleep(15000);
			function.clickUsingJavascript(okBtn, "ok Button");
			Thread.sleep(5000);
			//for department
			function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(adddeptbtn, "Add  Department Button");

			function.enterData(deptname_txtbox, "Department" , "Department");
			function.clickUsingJavascript(savebtn, "Save Button");
			Thread.sleep(2000);



			//for job title

			function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(addjobtitlesbtn, "Add JOb Titles Button");

			function.enterData(jobname_txtbox, "Job Title" , "Job title");
			function.clickUsingJavascript(savebtn, "Save Button");

			Thread.sleep(5000);
			function.clickUsingJavascript(workLocationsLink, "Work Location Link");
			function.clickUsingJavascript(addLocationbtn, "Add Location Link");


			// start

			Map<String, List<String>> secondmap = ExcelUtils.getMultipleRowsFromExcel(xlsName,"Secondary Work Location");
			for(int i=0;i<secondmap.get("Work Location Name").size();i++) {

				Thread.sleep(2000);
				//function.clickUsingJavascript(addAnotherworkLocationLink, "Add Another Work Location Link");
				function.enterOnlyData(worklocationNameupdatedtxtbox, secondmap.get("Work Location Name").get(i).toString(),
						"Work Location Name");




				function.clickUsingwait(zipcode_txtbox, "zip code");
				function.enterData(zipcode_txtbox, secondmap.get("Zip Code").get(i).toString(), "Zip code");
				function.enterAndPressEnterUsingAction(addressline1_txtbox, secondmap.get("Address Line 1").get(i).toString(), "Address Line");
				function.enterData(city_txtbox, secondmap.get("City").get(i).toString(), "City");

				Thread.sleep(1500);
				System.out.println(secondmap.get("County").get(i));
				if(!(secondmap.get("County").get(i).equals("NA"))) {
					function.scrollIntoElement(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Scroll to county drop down");
					function.clickUsingJavascript(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Click on county drop down");
					Thread.sleep(1000);
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='"+secondmap.get("County").get(i)+"']")), "");
					Thread.sleep(5000);


				}

				function.clickUsingJavascript(savebtn, "Save  Button");
			}

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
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

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");


			function.clickUsingJavascript(sendRegistrationLink, "Send Registration Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(yesBtn, "Yes Button");

			Thread.sleep(3000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr[td[contains(.,'"+emailid+"')]]/td/a/span")).click();
			function.clickUsingJavascript(manageProductModuleLink, "Manage Product Module Link");
			function.clickUsingJavascript(uzioPayrollCB, "UZIO Payroll Checkbox");
			function.clickUsingJavascript(uziotimeoffCB, "Time Off Checkbox");
			function.clickUsingJavascript(submitBtn, "Submit Button");

		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void employerCreationwithTimeTrackingAccess(String sheetname,String xlsName,int number)
	{

		try {

			Thread.sleep(10000);
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Thread.sleep(5000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterData(companyName_txtbox, companyName, "Company Name");
			function.enterData(numberoffulltimeEmployee_txtbox,  map.get("Number of Full Time Employees").get(0).toString(), "Number Of full time Employee");
			function.moveToElement(zipcode_txtbox, "");
			function.enterData(addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterData(addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			ApplicationCommonFunction.waitForElement(5);
			function.enterDataUsingwait(zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterData(city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterData(firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			String lastName="employer"+number;
			function.enterData(lastName_txtbox,  lastName, "Last Name");
			function.enterData(emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
			{
				function.scrollIntoElement(countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
			}
			function.scrollIntoElement(uploadlogoimg, "");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\uziologo.png";
			logoimage.sendKeys(path);
			List<WebElement> clienttypetaxdd=driver.findElements(By.xpath("//select[@name='taxFilingClientType']/following-sibling::span/span[1]"));
			if(clienttypetaxdd.size()>0)
			{

				function.clickUsingJavascript(clienttypetaxdd.get(0),"");
				WebElement taxddLink=driver.findElement(By.xpath("//div[contains(text(),'ASO')]"));
				function.clickUsingwait(taxddLink, "Tax type ASO Link");
			}

			function.clickUsingJavascript(addClientListBtn, "Add Client List Button");
			Thread.sleep(15000);
			function.clickUsingJavascript(okBtn, "ok Button");
			Thread.sleep(5000);
			//for department
			function.clickUsingJavascript(addnewdeptbtn, "Add New Department Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(adddeptbtn, "Add  Department Button");

			function.enterData(deptname_txtbox, "Department" , "Department");
			function.clickUsingJavascript(savebtn, "Save Button");
			Thread.sleep(2000);



			//for job title

			function.clickUsingJavascript(addnewjobtitlebtn, "Add New Job Title Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(addjobtitlesbtn, "Add JOb Titles Button");

			function.enterData(jobname_txtbox, "Job Title" , "Job title");
			function.clickUsingJavascript(savebtn, "Save Button");

			Thread.sleep(5000);
			function.clickUsingJavascript(workLocationsLink, "Work Location Link");
			function.clickUsingJavascript(addLocationbtn, "Add Location Link");


			// start

			Map<String, List<String>> secondmap = ExcelUtils.getMultipleRowsFromExcel(xlsName,"Secondary Work Location");
			for(int i=0;i<secondmap.get("Work Location Name").size();i++) {

				Thread.sleep(2000);
				//function.clickUsingJavascript(addAnotherworkLocationLink, "Add Another Work Location Link");
				function.enterOnlyData(worklocationNameupdatedtxtbox, secondmap.get("Work Location Name").get(i).toString(),
						"Work Location Name");




				function.clickUsingwait(zipcode_txtbox, "zip code");
				function.enterData(zipcode_txtbox, secondmap.get("Zip Code").get(i).toString(), "Zip code");
				function.enterAndPressEnterUsingAction(addressline1_txtbox, secondmap.get("Address Line 1").get(i).toString(), "Address Line");
				function.enterData(city_txtbox, secondmap.get("City").get(i).toString(), "City");

				Thread.sleep(1500);
				System.out.println(secondmap.get("County").get(i));
				if(!(secondmap.get("County").get(i).equals("NA"))) {
					function.scrollIntoElement(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Scroll to county drop down");
					function.clickUsingJavascript(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Click on county drop down");
					Thread.sleep(1000);
					function.clickUsingwait(driver.findElement(By.xpath("//div[text()='"+secondmap.get("County").get(i)+"']")), "");
					Thread.sleep(5000);


				}

				function.clickUsingJavascript(savebtn, "Save  Button");
			}

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			//function.clickUsingJavascript(giveAccessEmployerLink, "Give Access Employer Link");
			//Thread.sleep(7000);
			//function.clickUsingJavascript(yesBtn, "Yes Button");
			//Thread.sleep(5000);
			//function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(giveAccessEmployeeLink, "Give Access Employees Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(9000);
			function.clickUsingJavascript(sendbutton, "send Button");

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");


			function.clickUsingJavascript(sendRegistrationLink, "Send Registration Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(yesBtn, "Yes Button");

			Thread.sleep(3000);
			function.enterData(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr[td[contains(.,'"+emailid+"')]]/td/a/span")).click();
			function.clickUsingJavascript(manageProductModuleLink, "Manage Product Module Link");
			function.clickUsingJavascript(uzioPayrollCB, "UZIO Payroll Checkbox");

			int sizett= driver.findElements(By.xpath("//label[@class='customCheckBox grayText ng-binding active'][contains(.,'Time Tracking')]")).size();

			if(sizett==0)
			{

				WebElement element= driver.findElement(By.xpath("//label[contains(.,'Time Tracking')]"));
				function.clickUsingJavascript(element, "");
			}

			//   function.clickUsingJavascript(uziotimetrackingCB, "TimeTracking Checkbox");
			function.clickUsingJavascript(submitBtn, "Submit Button");

		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}


	@FindBy(name="hourlyRate_1")
	public WebElement hourlyRatetxtbox;

	public void addJobCode() {
		try {
			function.moveToElement(companyinformationicon, "Company Information ICON");
			function.clickUsingJavascript(companyinformationiconLink, "Company Information link");
			function.clickUsingJavascript(companymasterLink, "Company Master Link");
			NewUIUXPayrollPage upage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			upage.clickonProjectAndJOb();
			function.clickUsingJavascript(addjobcodebutton, "Add Job Code button");
			function.enterData(jobcodetxtbox, "003", "003");
			function.enterData(jobnametxtbox, "Testing", "Testing");
			function.enterData(hourlyRatetxtbox, "20", "20");
			function.clickUsingJavascript(savebtn, "Save Button");
			function.clickUsingJavascript(addjobcodebutton, "Add Job Code button");
			function.enterData(jobcodetxtbox, "004", "004");
			function.enterData(jobnametxtbox, "Development", "Development");
			function.enterData(hourlyRatetxtbox, "20", "20");
			function.clickUsingJavascript(savebtn, "Save Button");
			Thread.sleep(7000);

		} catch (Exception e) {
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
				String query="SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 16584 FOR 163) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'\r\n"
						+ "    limit 1;";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);


				if(!(data.startsWith("https")))
				{
					String querynew="SELECT\r\n"
							+ "    SUBSTRING(ns_body::text FROM 16585 FOR 163) AS test\r\n"
							+ "FROM\r\n"
							+ "    ns_email\r\n"
							+ "where\r\n"
							+ "    ns_toemail = '"+employerName+"'\r\n"
							+ "    and ns_subject like '%Register on Uzio!%'\r\n"
							+ "    limit 1;";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
					System.out.println("Query ==> "+querynew);

				}

				System.out.println("Query ==> "+query);

				System.out.println("URL ==> "+data);

			}
			if(Enviornment.equalsIgnoreCase("UAT"))
			{
				String query="SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 16331 FOR 147) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'\r\n"
						+ "    limit 1;";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println(query+"URL ==> "+data);

				if(!(data.startsWith("https")))
				{
					String querynew="SELECT\r\n"
							+ "    SUBSTRING(ns_body::text FROM 16330 FOR 147) AS test\r\n"
							+ "FROM\r\n"
							+ "    ns_email\r\n"
							+ "where\r\n"
							+ "    ns_toemail = '"+employerName+"'\r\n"
							+ "    and ns_subject like '%Register on Uzio!%'\r\n"
							+ "    limit 1;";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
					System.out.println("Query ==> "+querynew);

				}

			}
			if(Enviornment.equalsIgnoreCase("PHIX1301"))
			{
				String query="SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 16359 FOR 166) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'\r\n"
						+ "    limit 1;";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println(query+"URL ==> "+data);
				if(!(data.startsWith("https")))
				{
					String querynew="SELECT\r\n"
							+ "    SUBSTRING(ns_body::text FROM 16358 FOR 166) AS test\r\n"
							+ "FROM\r\n"
							+ "    ns_email\r\n"
							+ "where\r\n"
							+ "    ns_toemail = '"+employerName+"'\r\n"
							+ "    and ns_subject like '%Register on Uzio!%'\r\n"
							+ "    limit 1;";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
					System.out.println("Query ==> "+querynew);

				}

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
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;


	}

	@FindBy(xpath = "//span[contains(.,'Exit Workflow')]")
	public WebElement exitworkflowBtn;

	@FindBy(name="workLocationName")
	public WebElement worklocationNameupdatedtxtbox;

	@FindBy(name="zipCode")
	public WebElement zipNameupdatedtxtbox;






	public void registerUserAndEnterSecondworkLocation(String url,String Environment,String sheetnameforSecondaryWorkLocation,String xlsName,int number)
	{

		try {
			function.clickUsingJavascript(exitworkflowBtn, "Exit workflow");
			function.clickUsingJavascript(yesBtn, "Yes button");

			driver.get(url);
			System.out.println("Url ==> "+url);
			String valuenumber=String.valueOf(number);
			String updatedvalue="employer"+valuenumber;
			employerName=updatedvalue;
			function.createUserDetailsAndUpdatePropertyFile(Environment, number);
			String employerUserName = Reusables.DevPropReader("EmployerUserName", Environment);
			String employerPassword = Reusables.DevPropReader("EmployerPassword", Environment);
			if (Environment.equalsIgnoreCase("teamadmin") || Environment.equalsIgnoreCase("UAT")||Environment.equalsIgnoreCase("QA05")||Environment.equalsIgnoreCase("phix1301") )
			{
				function.enterData(newuserpassword_txtbox, employerPassword, "Password");
				function.enterData(confirmpass_txtbox, employerPassword, "confirmpassword");
				function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
				function.clickUsingAction(registeremployer_button, "Register as Employer");
				Thread.sleep(17000);
				try {
					EmployerLogin(Environment);
				}catch(InterruptedException e) {
					getScreenshot("EmployerLogin");
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
					return;
				}
			}
			else {


				function.enterData(userName_txtbox, employerUserName, "User Name Text box");
				function.enterData(password_txtbox, employerPassword, "Password Text box");
				function.enterData(cpass_txtbox, employerPassword, "Confirm Password Text box");
				function.clickUsingJavascript(continueBtn, "Continue Button");

			}


			Thread.sleep(15000);
			function.clickUsingJavascript(skiptourBtn, "Skip the Tour Button");
			Thread.sleep(15000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public String getNewregisterEmployeeURL(String DBUrl,String DBport,String DBSID,String DBUserName,String DBPassword,String columnName,String employerName,String Enviornment)
	{
		String data="";
		try {
			Thread.sleep(120000);
			if(Enviornment.equalsIgnoreCase("teamadmin"))
			{
				String query="	SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 17078 FOR 117) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				System.out.println(query);
				if(!(data.startsWith("https")))
				{

					String querynew="	SELECT\r\n"
							+ "    SUBSTRING(ns_body::text FROM 17076 FOR 117) AS test\r\n"
							+ "FROM\r\n"
							+ "    ns_email\r\n"
							+ "where\r\n"
							+ "    ns_toemail = '"+employerName+"'\r\n"
							+ "    and ns_subject like '%Register on Uzio!%'";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);

				}
				System.out.println("URL ==> "+data);


			}
			if(Enviornment.equalsIgnoreCase("phix1301"))
			{
				String query="	SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 17079 FOR 120) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);


				System.out.println(query+"URL ==> "+data);


			}
			if(Enviornment.equalsIgnoreCase("UAT"))
			{
				String query="	SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 17047 FOR 101) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				if(!data.startsWith("https"))
				{
					String querynew="	SELECT\r\n"
							+ "    SUBSTRING(ns_body::text FROM 17045 FOR 101) AS test\r\n"
							+ "FROM\r\n"
							+ "    ns_email\r\n"
							+ "where\r\n"
							+ "    ns_toemail = '"+employerName+"'\r\n"
							+ "    and ns_subject like '%Register on Uzio!%'";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
				}
				//	String updateddata[]=data.split("\"");
				//	data=updateddata[1];
				System.out.println("Url "+data);

			}
			if(Enviornment.equalsIgnoreCase("QA05"))
			{ 

				String query="	SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 17078 FOR 117) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				String updateddata[]=data.split("\"");
				data=updateddata[0];
				System.out.println("Url "+data);
			}
			driver.get(data);
			String password="Testing@123";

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





	public void registerEEForZOHO(String DBUrl,String DBport,String DBSID,String DBUserName,String DBPassword,String columnName,String employerName,String Enviornment)
	{
		String data="";
		try {

			if(Enviornment.equalsIgnoreCase("UAT"))
			{
				String query="	SELECT\r\n"
						+ "    SUBSTRING(ns_body::text FROM 17096 FOR 101) AS test\r\n"
						+ "FROM\r\n"
						+ "    ns_email\r\n"
						+ "where\r\n"
						+ "    ns_toemail = '"+employerName+"'\r\n"
						+ "    and ns_subject like '%Register on Uzio!%'";
				DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
				data=DBUtils.FetchColumnValue(query, columnName);
				if(!data.startsWith("https"))
				{
					String querynew="	SELECT\r\n"
							+ "    SUBSTRING(ns_body::text FROM 17097 FOR 101) AS test\r\n"
							+ "FROM\r\n"
							+ "    ns_email\r\n"
							+ "where\r\n"
							+ "    ns_toemail = '"+employerName+"'\r\n"
							+ "    and ns_subject like '%Register on Uzio!%'";
					DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
					data=DBUtils.FetchColumnValue(querynew, columnName);
				}
				System.out.println("Url "+data);

			}
			driver.get(data);
			String password="Testing@123";

			function.enterData(newuserpassword_txtbox, password, "Password");
			function.enterData(confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			Thread.sleep(5000);
			function.clickUsingAction(registeremployee_button, "Register as Employee");
			Thread.sleep(7000);

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void addWorkLocations(String xlsName,String subsheetWL)
	{
		try {
			//function.clickUsingJavascript(workLocationsLink, "Work Location Link");
			Map<String, List<String>> secondmap = ExcelUtils.getMultipleRowsFromExcel(xlsName,subsheetWL);
			for(int i=0;i<secondmap.get("Work Location Name").size();i++) {

				ApplicationCommonFunction.waitForElement(5);
				function.clickUsingJavascript(addLocationbtn, "Add Location Link");
				ApplicationCommonFunction.waitForElement(5);
				function.enterOnlyData(worklocationNameupdatedtxtbox, secondmap.get("Work Location Name").get(i).toString(),"Work Location Name");
				function.clickUsingwait(zipcode_txtbox, "zip code");
				function.enterOnlyData(zipcode_txtbox, secondmap.get("Zip Code").get(i).toString(), "Zip code");
				function.enterAndPressEnterUsingAction(addressline1_txtbox, secondmap.get("Address Line 1").get(i).toString(), "Address Line");
				//function.enterData(city_txtbox, secondmap.get("City").get(i).toString(), "City");
				ApplicationCommonFunction.waitForElement(5);
				System.out.println(secondmap.get("County").get(i));

				function.scrollIntoElement(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Scroll to county drop down");
				function.clickUsingJavascript(driver.findElement(By.xpath("(//span[contains(@id,'county')]/span)[1]")), "Click on county drop down");
				ApplicationCommonFunction.waitForElement(2);
				WebElement countyfirstLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'"+secondmap.get("County").get(i).toString()+"')]"));
				function.clickUsingwait(countyfirstLink, "");
				function.clickUsingJavascript(savebtn, "Save  Button");
				ApplicationCommonFunction.waitForElement(10);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}




	public void reachWorkLocationsPage()
	{

		try {

			function.moveToElement(companyinfoicon, "Company Information icon");
			function.clickUsingJavascript(companyinfoLink, "Company Information Link");
			function.clickUsingJavascript(companymastersidemenuLink, "Company Master side menu Link");
		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	@FindBy(xpath = "//span[contains(text(),'Federal Tax Withholding')]")
	public WebElement fITEELink;


	@FindBy(xpath = "//span[contains(text(),'State Tax Withholding')]")
	public WebElement sITEELink;

	@FindBy(xpath = "//span[contains(text(),'Payment Method')]")
	public WebElement paymentmethodEELink;


	@FindBy(xpath = "//span[contains(text(),'SOC Code')]")
	public List<WebElement> soccodeLink;

	@FindBy(name="socCode")
	public WebElement soccodetextbox;

	@FindBy(id="effectiveDate")
	public WebElement soccodedatetextbox;

	@FindBy(xpath = "//div[@ng-if='page.data.nextEECode']")
	public List<WebElement> nextEELink;


	@FindBy(id = "routingNumber")
	WebElement routingNumber;

	@FindBy(xpath = "//select[@id ='accountType']/following-sibling::span")
	WebElement accountTypeDropDown;

	@FindBy(xpath= "//div[text()='Savings']")
	WebElement savingAccnt;

	@FindBy(xpath = "//div[text()='Checking']")
	WebElement checkingAccnt;

	@FindBy(id= "accountNumber")
	WebElement accountNumber;

	@FindBy(id="reAccountNumber")
	WebElement confirmAccntNumber;

	@FindBy(xpath = "//div[@id='DataTables_Table_0_info']")
	public WebElement eecounttext;

	@FindBy(xpath = "(//button[@class='hc-three-dots'])[1]")
	public WebElement eethreedotLink;

	@FindBy(xpath = "(//button[contains(text(),'Payroll Set Up')])[1]")
	public WebElement payrollsetupLink;



	public void commonSetupEEPayroll()
	{

		try {
			ApplicationCommonFunction.waitForElement(7);
			String message=eecounttext.getText();
			String splitmessage[]=message.split("of");
			String number[]=splitmessage[1].trim().split(" ");
			function.clickUsingJavascript(eethreedotLink, "Three dot Link");
			function.clickUsingJavascript(payrollsetupLink, "Payroll setup Link");
			A: for(int i=0;i<Integer.parseInt(number[0]);i++)
			{
				function.clickUsingJavascript(fITEELink, "FIT Link");
				function.clickUsingJavascript(savebtn, "Save button");
				ApplicationCommonFunction.waitForElement(2);

				function.clickUsingJavascript(sITEELink, "SIT Link");
				function.clickUsingJavascript(savebtn, "Save button");
				ApplicationCommonFunction.waitForElement(2);

				function.clickUsingJavascript(paymentmethodEELink, "Payment Method");
				long time=System.currentTimeMillis();
				String str=String.valueOf(time);
				ApplicationCommonFunction.waitForElement(5);
				accountTypeDropDown.click();
				ApplicationCommonFunction.waitForElement(2);
				savingAccnt.click();
				routingNumber.sendKeys("021000021");
				accountNumber.sendKeys(str.substring(0, 10));
				confirmAccntNumber.sendKeys(str.substring(0, 10));
				function.clickUsingJavascript(savebtn, "Save button");
				ApplicationCommonFunction.waitForElement(2);

				if(soccodeLink.size()>0) {
					function.clickUsingJavascript(soccodeLink.get(0), "");
					ApplicationCommonFunction.waitForElement(5);
					soccodetextbox.sendKeys(str.substring(0, 5));
					ApplicationCommonFunction.waitForElement(7);
					String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
					soccodedatetextbox.sendKeys(todayDate);
					function.clickUsingJavascript(savebtn, "Save button");
				}
				ApplicationCommonFunction.waitForElement(2);
				if(nextEELink.size()>0)
				{

					function.clickUsingJavascript(nextEELink.get(0), "Next EE Link");
				}
				else
				{
					break A;
				}


			}

		} catch (Exception e) {
			e.printStackTrace();
		}




	}





}
