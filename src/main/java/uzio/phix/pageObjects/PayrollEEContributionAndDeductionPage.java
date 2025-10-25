package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import junit.framework.Assert;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrollEEContributionAndDeductionPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(id="displayName")
	public WebElement contributionnametxtbox;

	@FindBy(xpath = "//select[@id='deductionLink']/following-sibling::span/span[1]")
	public WebElement deductiondropdownLink;

	@FindBy(xpath = "//div[contains(.,'Basic Life and AD&D')]")
	public WebElement basiclifeAdandDlink;
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//a[span[contains(text(),'Deductions')]]")
	public WebElement deductionSideMenuLink;
	
	@FindBy(xpath = "//a[span[contains(text(),'Contributions')]]")
	public WebElement contributionSideMenuLink;
	
	@FindBy(xpath = "//a[contains(.,'Deductions')][contains(.,'Company')]")
	public WebElement companydeductionLink;
	
	@FindBy(xpath = "//a[contains(.,'Contribution')][contains(.,'Company')]")
	public WebElement companycontriLink;
	
	@FindBy(xpath = "//button[contains(text(),'Add Deduction')]")
	public WebElement addDeductionbtn;
	
	@FindBy(xpath = "//select[@name='masterDeduction']/following-sibling::span/span[1]")
	public WebElement deductionNamearrowLink;
	
	@FindBy(name="totalAmountOwed_1")
	public WebElement totalAmountOwedtxtxbox;
	
	@FindBy(name="effectiveStartDate")
	public WebElement effectivestartdatetxtbox;
	
	@FindBy(id="effectiveEndDate")
	public WebElement effectiveenddatetxtbox;
	
	@FindBy(id="agencyName")
	public WebElement agenyName_txtbox;
	
	@FindBy(id="caseNumber")
	public WebElement caseNumber;
	
	@FindBy(xpath = "//button[contains(.,'Add Another Deduction Schedule')]")
	public WebElement plusiconAddanotherdeductionlink;
	
	@FindBy(name="amountNextSch_1")
	public WebElement amountPerPay2txtxbox;
	
	@FindBy(id="effectiveStartDateNextSch")
	public WebElement effectiveStartDateNextxtbox;
	
	@FindBy(id="effectiveEndDateNextSch")
	public WebElement effectiveEndDateNexttxtbox;
	
	@FindBy(xpath ="//button[contains(.,'Save')]")
	public WebElement saveBtn;

	@FindBy(xpath = "//p[@class='text-center ng-binding']")
	public WebElement upcomingPayrollDate;
	
	@FindBy(xpath = "//button[contains(.,'Add Contribution')]")
	public WebElement addContributionbtn;
	
	@FindBy(name="contributionName")
	public WebElement contributionNamedd;
	
	@FindBy(xpath = "//a[contains(@href,'earnings')]")	
	public WebElement earningsSideMenuLink;
	
	@FindBy(xpath = "//button[contains(.,'Add Earning')]")	
	public WebElement addearningBtn;
	
	@FindBy(xpath = "//select[@name='earningName']/following-sibling::span/span[1]")	
	public WebElement earningNamearrowdd;
	
	@FindBy(name="amount_1")
	public WebElement amountPerpaytxtbox;
	
	@FindBy(id="effectiveStartDate")
	public WebElement effectiveearningstartDatetxtbox;
	
	@FindBy(name="annualLimit_1")
	public WebElement annualmaximuminputbox;
	
	@FindBy(xpath = "//tr[td/a[contains(.,'Group Term Life Insurance')]]/td/div/button")
	public WebElement earningthreedotsLink;
	
	@FindBy(xpath = "//a[contains(.,'Group Term Life Insurance')]")
	public WebElement grouplifeinsuranceLink;
	
	@FindBy(xpath = "//button[@title='Edit']")
	public WebElement editbutton;
	
	@FindBy(name="amount_1")
	public WebElement amountperpay_txtbox;
	
	@FindBy(xpath = "//button[contains(.,'Save and Exit')]")
	public WebElement saveandexitbutton;
	

	@FindBy(id="percentageAmount_1")
	public WebElement percentageAmount_txtbox;
	
	@FindBy(xpath = "//a[contains(.,'Contribution - Percent of Gro')]")
	public WebElement contributiongrosspayLink;
	
	@FindBy(xpath = "//a[contains(.,'Vision Pre-tax - Gross pay')]")
	public WebElement visionPretaxLink;
	
	@FindBy(xpath = "//a[contains(.,'401k')]")
	public WebElement deduction401kLink;
	
	@FindBy(xpath = "//button[@title='Edit Contributions']")
	
	public WebElement editcontributionlink;
	
    @FindBy(xpath = "//button[@title='Edit Deduction']")
	
	public WebElement editdeductionlink;

   @FindBy(id="contributionName")
   public WebElement contributionmasterdd;
	
	@FindBy(xpath = "(//label[contains(.,'Override')])[2]")
	public WebElement overrideeachEE_checkbox;
	
	@FindBy(xpath = "(//label[contains(.,'Override')])[1]")
	public WebElement override1eachEE_checkbox;
	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updateBtn;
	
	@FindBy(xpath = "//select[@id='masterDeduction']/following-sibling::span/span[1]")
	public WebElement deductionnamedd;
	
	@FindBy(id="stateCode")
	public WebElement issuestatedd;
	
	@FindBy(id="fipsCode")
	public WebElement fipstxtbox;
	
	@FindBy(id="reenterFipsCode")
	public WebElement reenter_fipstxtbox;
	
	
	@FindBy(xpath = "//select[@name='deductionLimitType']/following-sibling::span/span[1]")
	public WebElement deductionamountarrowLink;
	
	@FindBy(xpath = "//div[contains(text(),'No Limit')]")
	public WebElement nolimittxt;
	
	@FindBy(xpath = "//div[contains(text(),'Annually')]")
	public WebElement annuallimittxt;
	
	@FindBy(xpath = "//select[@name='isCatchupApplicable']/following-sibling::span/span[1]")
	public WebElement catchupavilablearrowLink;
	
	@FindBy(xpath = "//div[contains(text(),'No') and(not(contains(.,'Limit')))]")
	public WebElement catchupavilabletxt;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
public boolean addDeductionAndContributionEELevel(String userName) {
		
		boolean flag=false;
		try {
			NewUIUXPayrollPage page = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			//Adding Deduction at EE level
			Thread.sleep(37000);
			page.payrollDashboard();
			Thread.sleep(37000);
			String upcomingpayrolltext=upcomingPayrollDate.getText();
			String data[]=upcomingpayrolltext.split("to");
			function.clickUsingwait(eemainMenuLink,"Employees Top Menu Link");
			Thread.sleep(7000);
			WebElement userLink=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(userLink, ""+userName+" link");
			Thread.sleep(7000);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+userName, ExtentColor.GREEN));
			function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
			Thread.sleep(9000);
			function.clickUsingwait(deductionSideMenuLink,"Deduction SideMenu Link");
			Thread.sleep(12000);
					
			
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
       		map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelDeductions");                                                                            
		   int totalDeductions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelDeductions").get("Master Deductions List").size();
           int count=0;
		   for(int i=0;i<totalDeductions;i++)
           {
        	if(map.get("Auto Sync").get(i).toString().equals("No"))
        	{
        		count++;
        	}
        	
            }
		   
		   for(int i=0;i<count;i++) {
			  Thread.sleep(9000);
			  WebElement elementdeductionlink=driver.findElement(By.xpath("//button[contains(text(),'Add Deduction')]"));
        	function.clickUsingwait(elementdeductionlink,"Add Deduction button ");
        	 Thread.sleep(7000);
   			function.clickUsingwait(deductionNamearrowLink,"deduction Name arrow Link");
   			Thread.sleep(5000); 
   			if(i==0)
   			{
   				
   		  driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Deduction Name").get(i)+"')]")).click();
   				//WebElement element=  driver.findElement(By.xpath("//div[contains(text(),'Select')]"));
   		  

			  // Actions ac=new Actions(driver);
			   //ac.moveToElement(element).clickAndHold(element).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).click().build().perform();
		  
   		
   		Thread.sleep(5000);
   	     String effectivestartDate=function.changeDateSixMonthBack(data[0].trim());
		String effectiveendDate=function.changeDateSixMonthForward(data[0].trim());
		function.enterDataUsingwait(effectivestartdatetxtbox, effectivestartDate,"Effective start date textbox ");
		function.enterDataUsingwait(effectiveenddatetxtbox, effectiveendDate,"Effective End date textbox ");
	
	int linksizenolimit=driver.findElements(By.xpath("//select[@name='deductionLimitType']/following-sibling::span/span[1]")).size();
	if(linksizenolimit>0)
	{
	function.clickUsingJavascript(deductionamountarrowLink, "Deduction Amount drop down arrow Link");
		function.clickUsingwait(nolimittxt, "NO Limit");
	
	}
	Thread.sleep(5000);
		function.moveToElement(saveBtn, "");
		int size=driver.findElements(By.xpath("//select[@name='isCatchupApplicable']/following-sibling::span/span[1]")).size();
		if(size>0)
		{
		function.clickUsingwait(catchupavilablearrowLink, "Catch up avilable arrow Link");
		function.clickUsingwait(catchupavilabletxt, "No");
		}
		function.clickUsingwait(saveBtn,"save button");	
        Thread.sleep(3000);

   				
   			}
   			
   			
       		if(i==1) {
			driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Deduction Name").get(i)+"')]")).click();
       			
			String effectivestartDate=function.changeDateSixMonthBack(data[0].trim());
			function.enterDataUsingwait(effectivestartdatetxtbox, effectivestartDate,"Effective start date textbox ");
			function.enterDataUsingwait(effectiveenddatetxtbox, data[1].trim(),"Effective End date textbox ");

			function.clickUsingwait(plusiconAddanotherdeductionlink,"Add Another Deduction Schedule Link");
			function.enterData(amountPerPay2txtxbox, "20", "Amount Per Pay for Next");
			String newStartDate=function.changedonedayForwardDate(data[1].trim());
			function.enterDataUsingwait(effectiveStartDateNextxtbox, newStartDate,"Effective start Next date textbox ");
			int linksizenolimit=driver.findElements(By.xpath("//select[@name='deductionLimitType']/following-sibling::span/span[1]")).size();
			if(linksizenolimit>0)
			{
			function.clickUsingJavascript(deductionamountarrowLink, "Deduction Amount drop down arrow Link");
				function.clickUsingwait(nolimittxt, "NO Limit");
			
			}
			function.moveToElement(saveBtn, "");
			int size=driver.findElements(By.xpath("//select[@name='isCatchupApplicable']/following-sibling::span/span[1]")).size();
			if(size>0)
			{
			function.clickUsingwait(catchupavilablearrowLink, "Catch up avilable arrow Link");
			function.clickUsingwait(catchupavilabletxt, "No");
			}
			function.clickUsingwait(saveBtn,"save button");
            Thread.sleep(3000);

       		}
       		if(i==2)
       		{
       			
       			driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Deduction Name").get(i)+"')]")).click();
       			String date=data[0].trim();
       			String splitDate[]=date.split("/");
       			int month=Integer.valueOf(splitDate[0])-1;
       			String mainDate="";
       			if(month==0)
       			{
       				int year=Integer.parseInt(splitDate[2])-1;
       				String yearupdated=String.valueOf(year);
       			 mainDate=String.valueOf(12)+"/"+splitDate[1]+"/"+yearupdated;
       			}
       			if(month<10 && month>0) {
       				int month_updated=Integer.parseInt(splitDate[1].toString())-4;
       				if(String.valueOf(month_updated).length()>1)
       				{
       				 mainDate="0"+String.valueOf(month)+"/"+month_updated+"/"+splitDate[2];
       				}
       				else
       				{
       				 mainDate="0"+String.valueOf(month)+"/"+"0"+month_updated+"/"+splitDate[2];	
       				}
       			}
       			if(month>=10)
       			{
           			 mainDate=String.valueOf(month)+"/"+splitDate[1]+"/"+splitDate[2];
	
       			}
    			function.enterDataUsingwait(effectivestartdatetxtbox, mainDate,"Effective start date textbox ");
    			function.enterDataUsingwait(effectiveenddatetxtbox, mainDate,"Effective End date textbox ");

    			int linksizenolimit=driver.findElements(By.xpath("//select[@name='deductionLimitType']/following-sibling::span[@aria-disabled='false']/span[1]")).size();

    			if(linksizenolimit>0)
    			{
    			
    			function.clickUsingJavascript(deductionamountarrowLink, "Deduction Amount drop down arrow Link");
    			function.clickUsingwait(annuallimittxt, "Annual Limit");
    			
    			}
    			int annualsizetxtbox=driver.findElements(By.name("annualLimit_1")).size();
    			
    			if(annualsizetxtbox>0) {
    				
    				function.enterDataUsingwait(annualmaximuminputbox, map.get("Annual Maximum").get(i).toString(), "Annual Maximum");
    				
    			}
    			
    			function.moveToElement(saveBtn, "");
    			int size=driver.findElements(By.xpath("//select[@name='isCatchupApplicable']/following-sibling::span/span[1]")).size();
    			if(size>0)
    			{
    			function.clickUsingwait(catchupavilablearrowLink, "Catch up avilable arrow Link");
    			function.clickUsingwait(catchupavilabletxt, "No");
    			}
    			function.clickUsingwait(saveBtn,"save button");
                Thread.sleep(3000);

       			
       		}
       		if(i==3)
       		{
       			String effectivestartDate=function.changeDateSixMonthBack(data[0].trim());
    			String effectiveendDate=function.changeDateSixMonthForward(data[0].trim());
       		  driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Deduction Name").get(i)+"')]")).click();
    			//WebElement element=  driver.findElement(By.xpath("//div[contains(text(),'Select')]"));
       		  

  			  // Actions ac=new Actions(driver);
  			  // ac.moveToElement(element).clickAndHold(element).sendKeys(Keys.ARROW_DOWN).click().build().perform();
  		  
    			function.enterDataUsingwait(effectivestartdatetxtbox, effectivestartDate,"Effective start date textbox ");
    			function.enterDataUsingwait(effectiveenddatetxtbox, effectiveendDate,"Effective End date textbox ");
    			int linksizenolimit=driver.findElements(By.xpath("//select[@name='deductionLimitType']/following-sibling::span/span[1]")).size();

    			if(linksizenolimit>0)
    			{
    			function.clickUsingJavascript(deductionamountarrowLink, "Deduction Amount drop down arrow Link");
    				function.clickUsingwait(nolimittxt, "NO Limit");
    			
    			}
    			function.moveToElement(saveBtn, "");
    			int size=driver.findElements(By.xpath("//select[@name='isCatchupApplicable']/following-sibling::span/span[1]")).size();
    			if(size>0)
    			{
    			function.clickUsingwait(catchupavilablearrowLink, "Catch up avilable arrow Link");
    			function.clickUsingwait(catchupavilabletxt, "No");
    			}
    			function.clickUsingwait(saveBtn,"save button");
                Thread.sleep(3000);

       			
       		}
           }
           
         //Adding Contribution at EE level
		   Thread.sleep(5000);
			page.payrollDashboard();

           Thread.sleep(5000);
           function.clickUsingJavascript(eemainMenuLink,"Employees Top Menu Link");
           Thread.sleep(3000);
           Thread.sleep(7000);
			WebElement userLink1=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(userLink1, ""+userName+" link");
			function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
            Thread.sleep(7000);
           function.clickUsingwait(contributionSideMenuLink,"Contribution Side Menu Link");
           Thread.sleep(5000);
           Map<String, List<String>> mapcontribution = new LinkedHashMap<String, List<String>>();
       	   mapcontribution = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelContributions");
      		
           int totalcontribution= ExcelUtils.getMultipleRowsFromExcel("PayrollSetupData","CompanyLevelContributions").get("LinkedDeduction").size();
           int contrCount=0;
           for(int i=0;i<totalcontribution;i++) {
           if(mapcontribution.get("AssignContribution").get(i).toString().equals("No")) 
      		{
      		
        	   contrCount++;
      		}
      		}
           
           for(int i=0;i<contrCount;i++) {
        	   
        	function.clickUsingwait(addContributionbtn,"addContribution ");
        	Thread.sleep(5000);
       		String contributionName=mapcontribution.get("ContributionName").get(i).toString();
       		function.selectDropDownValue(contributionNamedd, contributionName, "Contribution Name");
       		function.clickUsingwait(saveBtn,"save button");
       		Thread.sleep(7000);
       		}
           
           
           //Adding Earning at EE level
			page.payrollDashboard();

           Thread.sleep(5000);
           function.clickUsingJavascript(eemainMenuLink,"Employees Top Menu Link");
           Thread.sleep(12000);
			WebElement userLink2=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(userLink2, ""+userName+" link");
			function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
			 Thread.sleep(9000);
           function.clickUsingwait(earningsSideMenuLink, "Earning Side Menu");
           Thread.sleep(5000);
          List<String> earningList=new ArrayList<String>();
          earningList.add("Group Term Life Insurance");
          earningList.add("Mileage reimbursement");
          
          List<String> amountPerPay=new ArrayList<String>();
          amountPerPay.add("100");
          amountPerPay.add("1000");
          
          for(int i=0;i<earningList.size();i++)
          {
          function.clickUsingJavascript(addearningBtn, "Add earning Button");
          Thread.sleep(5000);
          function.clickUsingJavascript(earningNamearrowdd, "Earning Name drop down");
          driver.findElement(By.xpath("//div[contains(text(),'"+earningList.get(i)+"')]")).click(); 
          String effectivestartDate=function.changeDateSixMonthBack(data[0].trim());
          function.enterData(amountPerpaytxtbox, amountPerPay.get(i).toString(), "Amount Per Pay entered");
		  function.enterDataUsingwait(effectiveearningstartDatetxtbox, effectivestartDate,"Effective start date textbox ");
		  function.clickUsingwait(saveBtn,"save button");
          Thread.sleep(3000);

          }
          flag=true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	} 	
	
    @FindBy(xpath = "//a[contains(.,'Get')]")
    public WebElement getstartedLink;
    
	
	public boolean addDeductionEELevel(String userName) {
		
		boolean flag=false;
		try {
			Thread.sleep(5000);
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//function.clickUsingwait(getstartedLink,"Get Started Link");
			//Adding Deduction at EE level
			//WebElement element=driver.findElement(By.xpath("//img[contains(@src,'employer')]"));
			//function.clickUsingJavascript(element, "Home button");
			Thread.sleep(5000);
			uipage.payrollDashboard();
			String upcomingpayrolltext=upcomingPayrollDate.getText();
			String data[]=upcomingpayrolltext.split("to");
			function.clickUsingJavascript(eemainMenuLink,"Employees Top Menu Link");
			Thread.sleep(5000);
			WebElement username=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(username, "");
			Thread.sleep(3000);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+userName, ExtentColor.GREEN));
			function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
			Thread.sleep(3000);
			function.clickUsingJavascript(deductionSideMenuLink,"Deduction SideMenu Link");
			Thread.sleep(3000);
			Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
       		map = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","GarnishmentDeductions");                                                                            
		   int totalDeductions = ExcelUtils.getMultipleRowsFromExcel("PayrollSetupEDC_AdditionalData","GarnishmentDeductions").get("Master Deductions List").size();
			function.clickUsingwait(addDeductionbtn,"Add Deduction  Link");
			Thread.sleep(5000);
		   for(int i=0;i<totalDeductions;i++)
           {
        	
       	    driver.findElement(By.xpath("//span[@id='masterDeduction-button']/span[1]")).click();
       	    Thread.sleep(5000);
			driver.findElement(By.xpath("//div[contains(text(),'"+map.get("Deduction Name").get(i)+"')]")).click();
			Thread.sleep(5000);
			String effectivestartDate=function.changeDateSixMonthBack(data[0].trim());
			function.enterDataUsingwait(effectivestartdatetxtbox, effectivestartDate,"Effective start date textbox ");
			
			
			function.enterDataUsingwait(agenyName_txtbox, "Agency name", "Agency Name");
			function.enterDataUsingwait(caseNumber, "20", "Case Number");


			
			
			function.selectDropDownValue(issuestatedd, "WA", "WA state");
			function.enterDataUsingwait(fipstxtbox, "13579", "FIPS");
			function.enterDataUsingwait(reenter_fipstxtbox, "13579", "FIPS");

			function.clickUsingwait(saveBtn,"save button");
            Thread.sleep(3000);
       	
           }
		  
        
           
          
          flag=true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	} 	
	
public void EditEarningDeductioncontributionEELevel(String userName) {
		
		try {
			
			//Adding Deduction at EE level
			Thread.sleep(5000);
			function.clickUsingwait(eemainMenuLink,"Employees Top Menu Link");
			Thread.sleep(7000);
			WebElement elementusername=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(elementusername, "");
			Thread.sleep(9000);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+userName, ExtentColor.GREEN));
			function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
			Thread.sleep(5000);
			
			
			
			function.clickUsingJavascript(earningsSideMenuLink,"Earning Side emnu Link SideMenu Link");
			
			 function.clickUsingJavascript(grouplifeinsuranceLink,"Group Term Life Insurance");
			
			 function.clickUsingJavascript(editbutton,"Edit button");
			Thread.sleep(3000);
			 function.enterDataUsingwait(amountperpay_txtbox,"2000","Entered Life Insurance");
			 
			 function.clickUsingJavascript(saveBtn,"Save button");
			 Thread.sleep(3000);
			function.clickUsingwait(deductionSideMenuLink,"Deduction SideMenu Link");
			
			

			function.clickUsingwait(deduction401kLink,"401k Link");
			Thread.sleep(3000);
			function.clickUsingwait(editdeductionlink,"Edit Link");
			Thread.sleep(7000);
			int flag=driver.findElements(By.xpath("(//label[contains(.,'at Employee Level')]/input[contains(@class,'active')])[2]")).size();
			if(flag==0)
			{
			function.clickUsingwait(overrideeachEE_checkbox,"Override at Employee Level checkbox");
			}
			
			function.enterDataUsingwait(percentageAmount_txtbox, "5", "Amount per Pay");
            function.clickUsingJavascript(updateBtn, "Update Button");
			
            Thread.sleep(3000);
			function.clickUsingJavascript(contributionSideMenuLink,"Contribution SideMenu Link");
			
			function.clickUsingwait(contributiongrosspayLink,"Contribution - Percent of Gross Pay Link");

			function.clickUsingwait(editcontributionlink,"Edit Link");
			int flag1=driver.findElements(By.xpath("(//label[contains(.,'at Employee Level')]/input[contains(@class,'ng-valid ng-dirty ng-valid-parse ng-touched ng-not-empty active ng-modified')])[1]")).size();
			if(flag1==0)
			{
			function.clickUsingwait(override1eachEE_checkbox,"Override at Employee Level checkbox");
			}
			
			Thread.sleep(3000);
			function.enterDataUsingwait(percentageAmount_txtbox, "5", "Amount per Pay");
            function.clickUsingJavascript(updateBtn, "Update Button");
			
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	} 






public void validateDeleteEaringSceanrio(String userName) {
	
	try {
		
		//Adding Deduction at EE level
		Thread.sleep(5000);
		function.clickUsingJavascript(payrollMainMenuLink,"Payroll Top Menu Link");
		Thread.sleep(5000);
		function.clickUsingwait(eemainMenuLink,"Employees Top Menu Link");
		Thread.sleep(5000);
		WebElement elementEELink=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
		function.clickUsingJavascript(elementEELink, "");
		Thread.sleep(9000);
		childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+userName, ExtentColor.GREEN));
		function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
		Thread.sleep(3000);
		function.clickUsingwait(earningsSideMenuLink,"Earning SideMenu Link");
		Thread.sleep(5000);
		function.clickUsingJavascript(earningthreedotsLink, "three dot link for Group Term Life Insurance");
		Thread.sleep(3000);
		int size=driver.findElements(By.xpath("(//button[@hc-tooltip='\"Payroll has been started for this employee. Please approve or cancel the started payroll to continue this action.\"'])[1]")).size();
		
		if(size>0)
		{
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
	
		}
		
		
	}
	
	catch (Exception e) {
		e.printStackTrace();
	}
	}


public void addEarningDeductioncontributionEELevel(String userName) {
	
	try {
		
		//Adding Deduction at EE level
		Thread.sleep(5000);
		function.clickUsingwait(eemainMenuLink,"Employees Top Menu Link");
		Thread.sleep(15000);
		WebElement elementEELink=driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
		function.clickUsingJavascript(elementEELink, "");
		Thread.sleep(9000);
		childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+userName, ExtentColor.GREEN));
		function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
		Thread.sleep(3000);
		function.clickUsingwait(deductionSideMenuLink,"Deduction SideMenu Link");
		function.clickUsingwait(addDeductionbtn,"Add Deduction Button");
		Thread.sleep(3000);
		function.clickUsingwait(deductionnamedd," Deduction arrow dropdown");
		Thread.sleep(3000);
		WebElement element=driver.findElement(By.xpath("//div[contains(text(),'401k_Draft')]"));
		function.clickUsingwait(element, "selected 401k_Draft from dropdown");
		String date=ApplicationCommonFunction.getCurrentSystemDate();
		function.enterDataUsingwait(effectiveearningstartDatetxtbox, date, "Entered today Date");
        function.clickUsingJavascript(saveBtn, "Save button");
        Thread.sleep(3000);
		function.clickUsingwait(contributionSideMenuLink,"Contribution SideMenu Link");
		function.clickUsingwait(addContributionbtn,"Add Contribution Button");
		Thread.sleep(3000);
        function.selectDropDownValue(contributionmasterdd, "401k_Draft", "contribution name selected");
        function.clickUsingJavascript(saveBtn, "Save button");
		
		
		Thread.sleep(3000);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	
	
}


public void adddeductionAndContributionBasicLife()
{

	try {

		function.clickUsingJavascript(payrollMainMenuLink,"Payroll Top Menu Link");
		function.clickUsingJavascript(companydeductionLink,"Company deduction Link");

		function.clickUsingJavascript(addDeductionbtn,"Add Dedcution");

		driver.findElement(By.xpath("//span[@id='masterDeduction-button']/span[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[contains(.,'Basic Life and AD&D')]")).click();
		
		function.clickUsingJavascript(saveandexitbutton,"Save And exit button");
		
		function.clickUsingJavascript(payrollMainMenuLink,"Payroll Top Menu Link");
		function.clickUsingJavascript(companycontriLink,"Company Contribution Link");
		function.clickUsingJavascript(addContributionbtn,"Add Contribution button");
		function.enterDataUsingwait(contributionnametxtbox, "Basic Life Contribution", "Basic Life Contribution");
		function.clickUsingJavascript(deductiondropdownLink,"deduction dropdown arrow");
		function.clickUsingJavascript(basiclifeAdandDlink,"Basic life AD&D Link");
		function.clickUsingJavascript(saveandexitbutton,"Save And exit button");

		
	} catch (Exception e) {
		e.printStackTrace();
	}
}




}