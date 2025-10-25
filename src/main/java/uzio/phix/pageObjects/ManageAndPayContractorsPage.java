package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.LinkedHashMap;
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
import uzio.phix.utilities.ExcelUtils;

public class ManageAndPayContractorsPage extends BaseTestClass {

	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;

	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Manage and Pay')]")
	public WebElement manageAndPayContractorLink;
	
	@FindBy(xpath = "(//a[contains(text(),'Manage and Pay')])[2]")
	public WebElement manageAndPayContractorLink2;

	@FindBy(xpath = "//button[contains(text(),'Contractors')]")
	public WebElement addcontractorsbtn;

	@FindBy(xpath = "//select[@id='page.data.contractor.contractorType']/following-sibling::span/span[1]")
	public WebElement contractortypearrowlink;


	@FindBy(id = "firstName")
	public WebElement firstname_txtbox;

	@FindBy(id = "lastName")
	public WebElement lastname_txtbox;

	@FindBy(id = "contractorSSN_1")
	public WebElement ssn1_txtbox;

	@FindBy(id = "contractorSSN_2")
	public WebElement ssn2_txtbox;

	@FindBy(id = "contractorSSN_3")
	public WebElement ssn3_txtbox;

	@FindBy(xpath = "//input[contains(@name,'addressLine1')]")
	public WebElement addressline1_txtbox;

	@FindBy(xpath = "//input[contains(@name,'addressLine2')]")
	public WebElement addressline2_txtbox;

	@FindBy(xpath = "//input[contains(@name,'city')]")
	public WebElement city_txtbox;

	@FindBy(xpath="//input[contains(@name,'zip')]")
	public WebElement zipcode_txtbox;


	@FindBy(xpath = "//select[contains(@name,'county')]/following-sibling::span/span[1]")
	public WebElement countyarrowLink;

	@FindBy(xpath = "//select[@name='page.data.contractor.state']/following-sibling::span/span[1]")
	public WebElement statearrowLink;

	@FindBy(xpath = "(//label[@class='customRadio customRadioInline active'])[1]")
	public WebElement fixedpayrb;

	@FindBy(xpath = "(//label[@class='customRadio customRadioInline offsetL20 activeB'])[1]")
	public WebElement hourlyraterb;

	@FindBy(name="page.data.contractor.hourlyRate")
	public WebElement hourlyrate_txtbox;


	@FindBy(xpath = "//input[@value='CHECK']")
	public WebElement checkrb;


	@FindBy(xpath = "//label[@class='customRadio customRadioInline offsetL20 activeB active']")
	public WebElement directdepositrb;


	@FindBy(name="page.data.contractor.routingNumber")
	public WebElement routingnumber_txtbox;	

	@FindBy(xpath = "//select[@id='page.data.contractor.accountType']/following-sibling::span/span[1]")
	public WebElement accounttypearrowLink;	

	@FindBy(name="page.data.contractor.accountNumber")
	public WebElement accountnumber_txtbox;	

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement saveBtn;

	@FindBy(name="amount_1")
	public WebElement amount_txtbox;

	@FindBy(xpath = "//div/label[contains(.,'Add Note:')]/following-sibling::textarea")
	public WebElement addnotestextarea;

	@FindBy(xpath = "//button[contains(.,'Approve')]")
	public WebElement approvebtn;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbtn;

	@FindBy(xpath = "(//li/button[starts-with(.,'Pay')])[1]")
	public WebElement paylink;

	@FindBy(xpath = "(//li/button[starts-with(.,'Pay History')])[1]")
	public WebElement payhistoryLink;

	@FindBy(xpath = "(//li/button[starts-with(.,'View Payment')])[1]")
	public WebElement viewpaymentlink;

	@FindBy(xpath = "(//li/a[starts-with(.,'Download Pay Statement')])[1]")
	public WebElement downloadpaystatementlink;


	@FindBy(id = "payDate")
	public WebElement paydate_txtbox;

	@FindBy(id = "paymentType")
	public WebElement paymenttype_txtbox;

	@FindBy(id="businessName")
	public WebElement businessname_txtbox;

	@FindBy(id="page.data.contractor.ein")
	public WebElement eintxtbox;

	@FindBy(id="hours")
	public WebElement hours_txtbox;

	@FindBy(xpath = "//button[contains(.,'NACHA')]")
	public WebElement nachabutton;

	@FindBy(xpath = "//button[contains(.,'Back')]")
	public WebElement backbutton;

	@FindBy(xpath = "//button[contains(@hc-tooltip,'No NACHA for check payments.')]")
	public WebElement noNACHAcheckpaymentText;

	@FindBy(xpath = "//span[contains(text(),'NACHA file has been successfully generated. You can download the file from ACH File Monitor dashboard on the Broker portal')]")
	public WebElement nachaText;

	@FindBy(xpath = "//button[@class='close']/span[@aria-hidden='true']")
	public WebElement closeicon;

	@FindBy(xpath = "//a[contains(.,'Contractor Payment Status')]")
	public WebElement contractorpaymentstatusLink;

	ApplicationCommonFunction function=new ApplicationCommonFunction();




	public void clickContractorPaymentStatusLink()
	{
		function.clickUsingwait(contractorpaymentstatusLink, "Contractor Payment Status Link");
	}

	public Map<String,String> generateNACHAFile()
	{


		Map<String,String> mapdata=new LinkedHashMap<String, String>();
		try {
			Thread.sleep(3000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
			map = ExcelUtils.getMultipleRowsFromExcel("ContractorTestData","Contractordata");
			int totalcontractorcount = ExcelUtils.getMultipleRowsFromExcel("ContractorTestData", "Contractordata").get("Contractor Type").size(); 
			Map<String, String> nachaSymbol=new LinkedHashMap<String, String>();
			for(int i=0;i<totalcontractorcount;i++)
			{
				if(!(map.get("First Name").get(i).toString().equals("NA")))
				{
					String employeeName=map.get("First Name").get(i).toString()+" "+map.get("Last Name").get(i).toString();
					nachaSymbol.put(employeeName, map.get("Payment Method").get(i).toString());
				}
				if(!(map.get("Business").get(i).toString().equals("NA")))
				{
					String employeeName=map.get("Business").get(i).toString();
					nachaSymbol.put(employeeName, map.get("Payment Method").get(i).toString());

				}

			}
			// List<WebElement> totalemployee=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
			List<WebElement> employeeText=driver.findElements(By.xpath("//td[contains(@class,'preText')]/a"));
			List<String> employeeKey=new ArrayList<String>();


			for(int i=0;i<employeeText.size();i++)
			{
				employeeKey.add(employeeText.get(i).getText().toString());

			}

			/*
			   for(int i=0;i<totalcontractorcount;i++)
			   {
					childTest.log(Status.PASS, MarkupHelper.createLabel("***********************Iteration  "+(i+1)+" Started********************************************************", ExtentColor.GREEN));
			        if(nachaSymbol.get(employeeKey.get(i)).toString().equals("Direct Deposit"))
			        {
			        List<WebElement> totalemployees=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));

			        totalemployees.get(i).click();
			     	 Thread.sleep(3000);
			        function.clickUsingwait(driver.findElement(By.xpath("(//li/button[starts-with(.,'Pay History')])["+(i+1)+"]")), "clicked on pay history link");
			   	    Thread.sleep(3000);
			        driver.findElement(By.xpath("//button[@class='hc-three-dots']")).click();
					 Thread.sleep(3000);
					 function.clickUsingwait(viewpaymentlink, "view payment link");
			          Thread.sleep(3000);

						 String paydateValue=paydate_txtbox.getAttribute("value");
						 String textEE=driver.findElement(By.xpath("//h2[@class='headingText ng-binding']")).getText();
						 String eeName[]=textEE.split(" ");
						 mapdata.put(eeName[1]+" "+eeName[2], paydateValue);

			          function.clickUsingwait(nachabutton, "Generate NACHA Button");
			          Thread.sleep(5000);
			          function.isElementPresent(nachaText, "Sucessfully verified NACHA file has been successfully generated. You can download the file from ACH File Monitor dashboard on the Broker portal");
			          function.clickUsingwait(closeicon, "close icon");
			          Thread.sleep(5000);


			        }
			        else
			        {
			        	 List<WebElement> totalemployees=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
					     totalemployees.get(i).click();
						 Thread.sleep(3000);
						 function.clickUsingwait(driver.findElement(By.xpath("(//li/button[starts-with(.,'Pay History')])["+(i+1)+"]")), "clicked on pay history link");
						 Thread.sleep(3000);
						 driver.findElement(By.xpath("//button[@class='hc-three-dots']")).click();
						 Thread.sleep(3000);
						 function.clickUsingwait(viewpaymentlink, "view payment link");
				         Thread.sleep(3000);

				          String text=noNACHAcheckpaymentText.getAttribute("hc-tooltip");
				          Thread.sleep(5000);
				          SoftAssert asserttest=new SoftAssert();
				          asserttest.assertEquals(text, "'No NACHA for check payments.'");
						  Thread.sleep(5000);

			        }



			   }*/
		}


		catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}


	public void addcontractorDetailsForEmployee(String xlsName,String subsheetName)
	{
		NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel(xlsName,subsheetName);
		try {

			Thread.sleep(7000);
			int totalcontractorcount = ExcelUtils.getMultipleRowsFromExcel(xlsName,subsheetName).get("Contractor Type").size(); 
			page.payrollDashboard();
			function.clickUsingJavascript(manageAndPayContractorLink, "Manage and Pay Contractors Link");
			for(int i=0;i<totalcontractorcount;i++)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("***********************Iteration  "+(i+1)+" Started********************************************************", ExtentColor.GREEN));
				int payhistoryLinksize=driver.findElements(By.xpath("//a[contains(.,'Pay History')]")).size();
				if(payhistoryLinksize>0)
				{
					WebElement payhistoryLink=driver.findElement(By.xpath("//a[contains(.,'Pay History')]"));
					function.clickUsingJavascript(payhistoryLink, "");	
				}

				int size=driver.findElements(By.xpath("(//a[contains(.,'Manage and Pay Contractors')])[2]")).size();
				if(size>0)
				{
					driver.findElement(By.xpath("(//a[contains(.,'Manage and Pay Contractors')])[2]")).click();	
				}
				function.moveToElement(addcontractorsbtn, "Add Contractors Button");
				function.clickUsingJavascript(addcontractorsbtn, "Add Contractors Button");

				function.clickUsingJavascript(contractortypearrowlink, "Contractor type arrow Link"); 
				Thread.sleep(5000);
				function.clickUsingwait(driver.findElement(By.xpath("//li/div[contains(.,'"+map.get("Contractor Type").get(i)+"')]")), "Contractor type "+map.get("Contractor Type").get(i)+" selected from dropdown");
				if(map.get("Contractor Type").get(i).toString().equals("Business"))
				{
					function.enterData(businessname_txtbox, map.get("Business").get(i).toString(), "Business Name Entered"); 
					Thread.sleep(5000);
					eintxtbox.click();
					function.enterOnlyData(eintxtbox, map.get("EIN").get(i).toString(), "EIN  Entered"); 


				}
				else
				{
					function.enterData(firstname_txtbox, map.get("First Name").get(i).toString(), "First Name Entered"); 
					function.enterData(lastname_txtbox, map.get("Last Name").get(i).toString(), "Last Name Entered"); 
					function.enterData(ssn1_txtbox, map.get("SSN1").get(i).toString(), "SSN First Part Entered"); 
					function.enterData(ssn2_txtbox, map.get("SSN2").get(i).toString(), "SSN Second Part Entered"); 
					function.enterData(ssn3_txtbox, map.get("SSN3").get(i).toString(), "SSN Third Part Entered"); 
				}
				function.moveToElement(city_txtbox, "");
				function.enterDataAndPressEnterkey(addressline1_txtbox, map.get("Address Line1").get(i).toString(), "Address Line1 Entered"); 
				function.enterData(addressline2_txtbox, map.get("Address Line2").get(i).toString(), "Address Line2 Entered"); 
				Thread.sleep(5000);
				function.enterData(city_txtbox, map.get("City").get(i).toString(), "City Entered"); 
				Thread.sleep(5000);
				zipcode_txtbox.click();
				function.enterOnlyData(zipcode_txtbox, map.get("Zip Code").get(i).toString(), "Zip code Entered"); 
				Thread.sleep(5000);
				function.clickUsingwait(countyarrowLink, "County type arrow Link");  
				Thread.sleep(5000);
				function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(i)+"')]")), "City value "+map.get("City").get(i)+" selected from dropdown");
				//function.clickUsingwait(statearrowLink, "State type arrow Link");  
				//Thread.sleep(5000);
				//function.clickUsingwait(driver.findElement(By.xpath("//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(i)+"')]")), "State value "+map.get("State").get(i)+" selected from dropdown");

				if (map.get("Pay Type").get(i).toString().equals("Fixed Pay")) {

					function.clickUsingwait(fixedpayrb, "Fixed Type radio button");  


				} 
				else {

					function.clickUsingwait(hourlyraterb, "Hourly type radio button");  
					function.enterData(hourlyrate_txtbox, map.get("Rate").get(i).toString(), "Rate Entered"); 


				}
				Thread.sleep(3000);
				if (map.get("Payment Method").get(i).toString().equals("Direct Deposit")) {

					function.clickUsingwait(directdepositrb, "Direct Deposit radio button");  

					function.enterData(routingnumber_txtbox, map.get("Routing Number").get(i).toString(), "Routing Number Entered"); 

					function.clickUsingwait(accounttypearrowLink, "Account type arrow Link"); 
					Thread.sleep(3000);

					function.clickUsingwait(driver.findElement(By.xpath("//li[contains(.,'"+map.get("Account Type").get(i)+"')]")), "Account Type value "+map.get("Account Type").get(i)+" selected from dropdown");

					function.enterData(accountnumber_txtbox, map.get("Account Number").get(i).toString(), "Account Number Entered"); 




				} 
				else {

					driver.findElement(By.xpath("//input[@value='CHECK']")).click();

				}




				function.clickUsingwait(saveBtn, "Save button"); 
				Thread.sleep(9000);
				if(map.get("Contractor Type").get(i).toString().equals("Business"))
				{

					
				}

				else
				{
					String employeeName=map.get("First Name").get(i).toString()+" "+map.get("Last Name").get(i).toString();
					String ssn=map.get("SSN1").get(i).toString()+"-"+map.get("SSN2").get(i).toString()+"-"+map.get("SSN3").get(i).toString();
					String contractortype=map.get("Contractor Type").get(i).toString();
					Thread.sleep(3000);
					WebElement element=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+employeeName+"')]][td[contains(.,'"+contractortype+"')]][td[contains(.,'"+ssn+"')]]/td/div/button"));
					function.isElementPresent(element, "Verified Saved Employee Details");
					function.clickUsingwait(element, "click on three dot for EE name "+employeeName+" ");
					function.clickUsingwait(paylink, "clicked on pay link");

					
				}


				childTest.log(Status.PASS, MarkupHelper.createLabel("**************************Iteration "+(i+1)+" Completed*************************", ExtentColor.GREEN));



			}

			int size=driver.findElements(By.xpath("(//a[contains(.,'Manage and Pay Contractors')])[2]")).size();
			if(size>0)
			{
				driver.findElement(By.xpath("(//a[contains(.,'Manage and Pay Contractors')])[2]")).click();	
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	
	
	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public List<WebElement> yesdeletebutton;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement canceldeletebutton;
	
	@FindBy(xpath = "//a[@ng-click='backToPayContractors()']")
	public WebElement backtopaycontractorLink;
	
	
	public void checkDeleteContractor()
	{
		
		try {
			
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Nick')]]/td//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotLink, "Three dot Link for contractor");
			
			WebElement deleteenaabled=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Nick')]]/td//button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(.,'Delete')]"));
			function.clickUsingJavascript(deleteenaabled, "delete button");

			if(yesdeletebutton.size()>0)
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully verified Contractor data and We are able to delete if payroll is not in Draft state ", ExtentColor.GREEN));
                 getScreenshot("1");
				function.clickUsingJavascript(canceldeletebutton, "Cancel button");
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to verify Contractor data and We are able to delete if payroll is not in Draft state ", ExtentColor.RED));
				getScreenshot("2");
				
			}
			
			function.clickUsingJavascript(startcontractorpayrollLink, "Start Contractor payroll Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			
			function.clickUsingJavascript(backtopaycontractorLink, "Back to pay contractor button");
			function.clickUsingJavascript(manageAndPayContractorLink2, "Manage and pay contractor button");
			WebElement threedotLink2=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Nick')]]/td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(threedotLink2, "Three dot Link for contractor");
            getScreenshot("3");
			WebElement deletedisabled=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Nick')]]/td//button[@class='hc-three-dots']/following-sibling::ul/li[@class='disabled']/button[contains(.,'Delete')]"));
			function.isElementPresent(deletedisabled, "Delete Disable button");
			getScreenshot("3");
			ApplicationCommonFunction.refresh();
			ApplicationCommonFunction.waitForElement(7);
			function.clickUsingJavascript(resumecontractorpayrollLink, "Resume contractor Link");
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			WebElement threedotUpdatedLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Nick')]]/td//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotUpdatedLink, "Three dot Link for contractor");
			
			WebElement deleteenaabled2=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Nick')]]/td//button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(.,'Delete')]"));
			function.clickUsingJavascript(deleteenaabled2, "delete button");
			function.clickUsingJavascript(yesbtn, "yes button");
			ApplicationCommonFunction.waitForElement(7);
		} catch (Exception e) {
           e.printStackTrace();
		}
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	@FindBy(xpath = "//button[contains(.,'Start Contractor Payroll')]")
	public WebElement startcontractorpayrollLink;
	
	@FindBy(xpath = "//button[contains(.,'Resume Contractor Payroll')]")
	public WebElement resumecontractorpayrollLink;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelbutton;
	
	@FindBy(id="payDate")
	public WebElement paydatetxtbox;
	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continuebutton;
	
	@FindBy(xpath = "//span[contains(text(),'Please select at least one contractor to continue.')]")
	public WebElement noselectcontractormessagetxt;
	
	@FindBy(xpath = "//span[contains(text(),'Please select at least one contractor to continue.')]/../../button")
	public WebElement crossiconLink;
	
	@FindBy(xpath = "(//div[input[@ref='eInput']])[1]")
	public WebElement selectallcontractorcb;
	
	@FindAll({
	@FindBy(xpath = "//span[contains(text(),'Please enter hours or payment for Aiken Barden; Alexandar Bradely; Bar, Adam ; Barden, Aldrich ; Bradely, Aaron ; Buttler, Jos ; Chrish Jordan; Eon Morgan.')]")
    ,	@FindBy(xpath = "//span[contains(text(),'Please enter hours or payment for Aiken Barden; Alexandar Bradely; Bar, Adam ; Barden, Aldrich ; Bradely, Aaron ; Buttler, Jos ; Chrish Jordan; Eon Morgan; Jones, Nick .')]")

	})
	public WebElement nohoursandpaymentdetailstxt;
	
	@FindBy(xpath = "//span[contains(text(),'Please enter hours or payment for Aiken Barden; Alexandar Bradely; Bar, Adam ; Barden, Aldrich ; Bradely, Aaron ; Buttler, Jos ; Chrish Jordan; Eon Morgan; Jones, Nick .')]")
    public WebElement prodnohoursandpaymentdetailstxt;
	
	
	@FindBy(xpath = "//button[contains(text(),'Approve Payroll')]")
	public WebElement approvepayrollbutton;
	
	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "//a[contains(.,'Cancel')]")
	public WebElement cancelButton;
	
	@FindBy(xpath = "(//div[@ref='eCenterViewport']/div/div)[1]/div[5]")
	public WebElement griddata;
	
	
	@FindBy(xpath = "//div[contains(text(),'Skip For Now')]")
	public WebElement skipfornow;
	
	@FindBy(xpath = "//input[@class='customabc']")
	public WebElement compensationtxtbox;
	
	@FindBy(xpath = "//div[@aria-label='Press SPACE to select this row.']/div[@col-id='personalinfo-contractorName']")
	public WebElement selectcolumntxtbox;
	
	
	
	public void runContractorPayrollAndValidateErrorMessage()
	{

		try {

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.payrollDashboard();
			function.clickUsingJavascript(manageAndPayContractorLink, "Manage and Pay Contractors Link");
			function.clickUsingJavascript(startcontractorpayrollLink, "Start Contractor payroll Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
            function.isElementPresent(noselectcontractormessagetxt, "Please select at least one contractor to continue.");
            function.clickUsingwait(crossiconLink, "");
            Thread.sleep(5000);
            function.clickUsingwait(selectallcontractorcb, "");
			function.clickUsingJavascript(continuebutton, "Continue button");
            Thread.sleep(5000);
			function.isElementPresent(nohoursandpaymentdetailstxt, "Please enter hours or payment for Aiken Barden; Alexandar Bradely; Bar, Adam ; Barden, Aldrich ; Bradely, Aaron ; Buttler, Jos ; Chrish Jordan; Eon Morgan.");
			
			WebElement selectbox=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[3]"));
			Actions action=new Actions(driver);
			action.click(selectbox).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("10");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox5=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[5]"));
			action.click(selectbox5).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("20");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox6=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[6]"));
			action.click(selectbox6).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("30");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			WebElement selectbox8=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[8]"));
			action.click(selectbox8).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);

			WebElement selectbox2=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[2]"));
			action.click(selectbox2).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("10");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox4=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[4]"));
			action.click(selectbox4).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("20");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox7=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[7]"));
			action.click(selectbox7).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("30");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			WebElement selectbox9=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[9]"));
			action.click(selectbox9).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			getScreenshot("payroll");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(5000);
			function.clickUsingJavascript(cancelButton, "Cancel button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(5000);
			getScreenshot("payroll");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	public void approvepayroll()
	{

		try {

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.payrollDashboard();
			function.clickUsingJavascript(manageAndPayContractorLink, "Manage and Pay Contractors Link");
			function.clickUsingJavascript(startcontractorpayrollLink, "Start Contractor payroll Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			 Thread.sleep(5000);
			function.isElementPresent(noselectcontractormessagetxt, "Please select at least one contractor to continue.");
            function.clickUsingwait(crossiconLink, "");
            Thread.sleep(5000);
            function.clickUsingwait(selectallcontractorcb, "");
			function.clickUsingJavascript(continuebutton, "Continue button");
            Thread.sleep(5000);
			function.isElementPresent(nohoursandpaymentdetailstxt, "Please enter hours or payment for Aiken Barden; Alexandar Bradely; Bar, Adam ; Barden, Aldrich ; Bradely, Aaron ; Buttler, Jos ; Chrish Jordan; Eon Morgan.");
			
			WebElement selectbox=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[3]"));
			Actions action=new Actions(driver);
			action.click(selectbox).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("10");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox5=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[5]"));
			action.click(selectbox5).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("20");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox6=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[6]"));
			action.click(selectbox6).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("30");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			WebElement selectbox8=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[8]"));
			action.click(selectbox8).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);

			WebElement selectbox2=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[2]"));
			action.click(selectbox2).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("10");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox4=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[4]"));
			action.click(selectbox4).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("20");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox7=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[7]"));
			action.click(selectbox7).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("30");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			WebElement selectbox9=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[9]"));
			action.click(selectbox9).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			Map<String, List<String>> earningmapexcel=ExcelUtils.getMultipleRowsFromExcel("ContractorTestData", "earningGrid");
			Map<String, List<String>> earningmapui=new LinkedHashMap<>();
			List<WebElement> earninggriddata=driver.findElements(By.xpath("(//div[@col-id='earnings-compensationDollars'])/span"));
			 List<String> earninglist=new ArrayList<String>();
			for(int i=0;i<earninggriddata.size();i++)
			{
				
				earninglist.add(earninggriddata.get(i).getText());
			}
			
			earningmapui.put("compensation", earninglist);
			//--> 2-10 for all data
			function.clickUsingJavascript(continuebutton, "Continue button");
			getScreenshot("payroll");
			Map<String, List<String>> approvepayrollmapexcel=ExcelUtils.getMultipleRowsFromExcel("ContractorTestData", "approvePayroll");
			Map<String, List<String>> approvepayrollmapUI=new LinkedHashMap<>();
			List<WebElement> approvegriddata=driver.findElements(By.xpath("(//table[@dt-instance='dtModel.dtInstance']//tbody/tr/td[4])"));
			 List<String> approvelist=new ArrayList<String>();
			for(int i=0;i<approvegriddata.size();i++)
			{
				
				approvelist.add(approvegriddata.get(i).getText());
			}
		
			// --> 1--8
			 String hoursTotal=driver.findElement(By.xpath("//tfoot/tr/th[3]")).getText();
			 String totalfooterValue=driver.findElement(By.xpath("//tfoot/tr/th[4]")).getText();
			 approvelist.add(hoursTotal);
			 approvelist.add(totalfooterValue);
			 approvepayrollmapUI.put("compensation", approvelist);
			 
			 if(earningmapexcel.equals(earningmapui) && approvepayrollmapexcel.equals(approvepayrollmapUI))
			 {
				 
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Compared the data on earning grid and before approve payroll", ExtentColor.GREEN));

			 }
			 
			 else
			 {
				 
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to compare the data on earning grid and before approve payroll", ExtentColor.RED));
 
			 }
			 
			function.clickUsingJavascript(approvepayrollbutton, "approve payroll button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(5000);
			getScreenshot("payroll");
			function.clickUsingJavascript(skipfornow, "skip button");
			getScreenshot("payroll");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public void approveContractorPayrollForProd()
	{


		try {

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.payrollDashboard();
			ApplicationCommonFunction.waitForElement(7);
			function.clickUsingJavascript(manageAndPayContractorLink, "Manage and Pay Contractors Link");
			function.clickUsingJavascript(startcontractorpayrollLink, "Start Contractor payroll Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			 Thread.sleep(5000);
			function.isElementPresent(noselectcontractormessagetxt, "Please select at least one contractor to continue.");
            function.clickUsingwait(crossiconLink, "");
            Thread.sleep(5000);
            function.clickUsingwait(selectallcontractorcb, "");
			function.clickUsingJavascript(continuebutton, "Continue button");
            Thread.sleep(5000);
			function.isElementPresent(prodnohoursandpaymentdetailstxt, "//span[contains(text(),'Please enter hours or payment for Aiken Barden; Alexandar Bradely; Bar, Adam ; Barden, Aldrich ; Bradely, Aaron ; Buttler, Jos ; Chrish Jordan; Eon Morgan; Jones, Nick .')]");
			
			WebElement selectbox=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[3]"));
			Actions action=new Actions(driver);
			action.click(selectbox).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("10");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox5=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[5]"));
			action.click(selectbox5).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("20");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox6=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[6]"));
			action.click(selectbox6).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("30");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			WebElement selectbox8=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationHours'])[8]"));
			action.click(selectbox8).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);

			WebElement selectbox2=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[2]"));
			action.click(selectbox2).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("10");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox4=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[4]"));
			action.click(selectbox4).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("20");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox7=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[7]"));
			action.click(selectbox7).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("30");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			WebElement selectbox9=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[9]"));
			action.click(selectbox9).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			WebElement selectbox10=driver.findElement(By.xpath("(//div[@col-id='earnings-compensationDollars'])[10]"));
			action.click(selectbox10).sendKeys(Keys.ENTER).build().perform();
			compensationtxtbox.clear();
			compensationtxtbox.sendKeys("50");
			action.sendKeys(Keys.TAB).build().perform();
			Thread.sleep(5000);
			
			Map<String, List<String>> earningmapexcel=ExcelUtils.getMultipleRowsFromExcel("ProdContractor", "earningGrid");
			Map<String, List<String>> earningmapui=new LinkedHashMap<>();
			List<WebElement> earninggriddata=driver.findElements(By.xpath("(//div[@col-id='earnings-compensationDollars'])/span"));
			 List<String> earninglist=new ArrayList<String>();
			for(int i=0;i<earninggriddata.size();i++)
			{
				
				earninglist.add(earninggriddata.get(i).getText());
			}
			
			earningmapui.put("compensation", earninglist);
			//--> 2-10 for all data
			function.clickUsingJavascript(continuebutton, "Continue button");
			getScreenshot("payroll");
			Map<String, List<String>> approvepayrollmapexcel=ExcelUtils.getMultipleRowsFromExcel("ProdContractor", "approvePayroll");
			Map<String, List<String>> approvepayrollmapUI=new LinkedHashMap<>();
			List<WebElement> approvegriddata=driver.findElements(By.xpath("(//table[@dt-instance='dtModel.dtInstance']//tbody/tr/td[4])"));
			 List<String> approvelist=new ArrayList<String>();
			for(int i=0;i<approvegriddata.size();i++)
			{
				
				approvelist.add(approvegriddata.get(i).getText());
			}
		
			// --> 1--8
			 String hoursTotal=driver.findElement(By.xpath("//tfoot/tr/th[3]")).getText();
			 String totalfooterValue=driver.findElement(By.xpath("//tfoot/tr/th[4]")).getText();
			 approvelist.add(hoursTotal);
			 approvelist.add(totalfooterValue);
			 approvepayrollmapUI.put("compensation", approvelist);
			 
			 if(earningmapexcel.equals(earningmapui) && approvepayrollmapexcel.equals(approvepayrollmapUI))
			 {
				 
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Compared the data on earning grid and before approve payroll", ExtentColor.GREEN));

			 }
			 
			 else
			 {
				 
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to compare the data on earning grid and before approve payroll", ExtentColor.RED));
 
			 }
			 
			function.clickUsingJavascript(approvepayrollbutton, "approve payroll button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(5000);
			getScreenshot("payroll");
			function.clickUsingJavascript(skipfornow, "skip button");
			getScreenshot("payroll");
		} catch (Exception e) {
			e.printStackTrace();
		}

	
	}
	
	
	
	
	
	public void resumePayroll()
	{
		
		
		try {
			
			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.payrollDashboard();
			function.clickUsingJavascript(manageAndPayContractorLink, "Manage and Pay Contractors Link");
			
			
			function.clickUsingJavascript(startcontractorpayrollLink, "Start Contractor payroll Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	


}
