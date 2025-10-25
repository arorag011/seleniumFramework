package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import junit.framework.Assert;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class QBOFunctionalityPage extends BaseTestClass {
	
	public static String company1Payrolldate="";
	public static String company2Payrolldate="";
	public static String company3Payrolldate="";
	public static String company4Payrolldate="";
	public static String company3ayrolldatePayDate="";
	public static String company4ayrolldatePayDate="";

	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;

	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//h4[contains(.,'Integrations')]")
	public WebElement integrationheader;

	@FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Integrations']")
	public WebElement enterbutton;



	@FindBy(xpath = "//button[contains(.,'Connect')]")
	public WebElement connectbutton;


	@FindBy(name="Email or User ID")
	public WebElement usernametxtbox;

	@FindBy(name="Password")
	public WebElement passwordtxbox;

	@FindBy(xpath ="//button[contains(.,'Sign In')]")
	public WebElement signinbutton;

	@FindBy(id="idsDropdownTypeaheadTextField2")
	public WebElement selectcomanydd;

	@FindBy(xpath = "//button[@class='StyledButton__Wrapper-vnaxcc-1 gYvrJh pull-right btn-next']")
	public WebElement nextbutton;

	@FindBy(xpath = "//button[@class='StyledButton__Wrapper-vnaxcc-1 gYvrJh authorize-connect-button']")
	public WebElement connectionbutton;


	@FindBy(xpath = "//h1[contains(text(),'QuickBooks Online')]")
	public WebElement quickbookonlineheader;

	@FindBy(xpath = "//a[contains(text(),'Settings')]")
	public WebElement settingslink;

	@FindBy(xpath = "//a[contains(text(),'Mapping')]")
	public WebElement mappinglink;

	@FindBy(xpath = "//button[contains(text(),'Back')]")
	public WebElement backbutton;


	@FindBy(xpath = "//label[@for='No'][input[@value='false']]")
	public WebElement selectednorb;

	@FindBy(xpath = "//label[@for='Yes'][input[@value='true']]")
	public WebElement deselectedyesrb;

	@FindBy(xpath = "//span[@id='journalEntryCriteria-button']/span[contains(text(),'Payroll Approval Date')]")
	public WebElement referncedatedd;


	@FindBy(xpath = "//span[@id='journalEntryCriteria-button']/span[contains(text(),'Pay Date')]")
	public WebElement referncepaydatedd;


	@FindBy(xpath = "//label[@for='Manual'][@class='customRadio  active']/input[@id='Manual']")
	public WebElement manualselectedrb;


	@FindBy(xpath = "//label[@for='Auto'][@class='customRadio  offsetT10']/input[@id='Auto']")
	public WebElement automaticdeselectedrb;

	@FindBy(xpath = "//label[@for='Basic'][@class='customRadio active']/input[@id='Basic']")
	public WebElement basicselectedrb;


	@FindBy(xpath = "//label[@for='Advanced'][@class='customRadio offsetT20']/input[@id='Advanced']")
	public WebElement advanceddeselectedrb;


	@FindBy(xpath = "//label[@for='Basic'][@class='customRadio']/input[@id='Basic']")
	public WebElement basicdeselectedrb;


	@FindBy(xpath = "//label[@for='Advanced'][@class='customRadio offsetT20 active']/input[@id='Advanced']")
	public WebElement advancedselectedrb;

	@FindBy(xpath = "//div[label[contains(text(),'Quickbooks Online Company')]]/input")
	public WebElement companynametxt;

	@FindBy(xpath = "//h2[contains(.,'Settings')]/button[@title='Edit']")
	public WebElement editbutton;

	@FindBy(xpath = "//p[contains(.,'You can select either Basic or Advanced Mappings for your chart of account setup.')]")
	public WebElement selectbasicadvancedheader;

	@FindBy(xpath = "//p[contains(.,'How would you like to sync your payroll data with your QuickBooks Online Account?')]")
	public WebElement automaticmanualheader;


	@FindBy(xpath = "//div[contains(text(),'You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference.')]")
	public WebElement selectprefenceheader;


	@FindBy(xpath = "//p[contains(text(),'Have you enabled class tracking or location tracking in your QuickBooks Online account?')]")
	public WebElement locationtrackingheader;


	@FindBy(xpath = "(//button[contains(text(),'Save')][@disabled='disabled'])[1]")
	public WebElement savedisabledbutton;

	@FindBy(xpath = "(//button[contains(text(),'Cancel')])[1]")
	public WebElement cancelenabledbutton;

	@FindBy(xpath = "//h2[contains(.,'Mapping (Basic)')]/button[@title='Edit']")
	public WebElement mappingbasicwithEditbutton;

	@FindBy(xpath = "//h2[contains(.,'Settings')]/button[@title='Edit']")
	public WebElement mappingadvancewithEditbutton;

	@FindBy(xpath = "//select[@name='directDeposit_']/following-sibling::span/span[contains(.,'Not Applicable')]")
	public WebElement notapplicablefordirectdepositdd;

	@FindBy(xpath = "//select[@name='checkNetPay_']/following-sibling::span/span[contains(.,'Checking')]")
	public WebElement checlingforchecknetpaytdd;


	@FindBy(xpath = "//select[@name='otherPayrollCost_']/following-sibling::span/span[contains(.,'Savings')]")
	public WebElement savingsforotherpayrollcostdd;


	@FindBy(xpath = "//select[@name='earnings_']/following-sibling::span/span[contains(.,'Advertising')]")
	public WebElement advertisingforearningtdd;


	@FindBy(xpath = "//select[@name='taxes_']/following-sibling::span/span[contains(.,'Automobile')]")
	public WebElement automobilefortaxesdd;

	@FindBy(xpath = "//select[@name='contribution_']/following-sibling::span/span[contains(.,'Bank Charges')]")
	public WebElement bankchargescontributiondd;

	@FindBy(xpath = "//select[@name='NECompensation_']/following-sibling::span/span[contains(.,'Commissions & fees')]")
	public WebElement commisionandfeefeeforNECompensationdd;

	@FindBy(xpath = "//select[@name='WC_']/following-sibling::span/span[contains(.,'Disposal Fees')]")
	public WebElement disposalfeesforWCdd;

	@FindBy(xpath = "//a[contains(.,'Disconnect')]")
	public WebElement disconnectcompanyLink;

	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//label[@for='Auto'][@class='customRadio  offsetT10 active']/input[@id='Auto']")
	public WebElement automaticselectedrb;

	@FindBy(xpath = "//label[@for='Manual'][@class='customRadio ']/input[@id='Manual']")
	public WebElement manualdeselectedrb;

	@FindBy(xpath = "//label[@for='No'][input[@value='false']]")
	public WebElement deselectednorb;

	@FindBy(xpath = "//label[@for='Yes'][input[@value='true']]")
	public WebElement selectedyesrb;

	@FindBy(xpath = "//span[@id='journalEntryCriteria-button']/span[contains(text(),'Pay Period End Date')]")
	public WebElement referncepayperiodenddatedd;

	@FindBy(xpath = "//select[@name='tracking']/following-sibling::span/span[contains(.,'Class')]")
	public WebElement classselectedtrackingdd;

	@FindBy(xpath = "//select[@name='preference_CLASS']/following-sibling::span/span[contains(.,'Division')]")
	public WebElement divsionselectedprefencedd;

	@FindBy(xpath = "//select[@name='abc_CLASS0']/following-sibling::span/span[contains(.,'Comp2_Class A')]")
	public WebElement divsion1selecteddd;

	@FindBy(xpath = "//select[@name='abc_CLASS1']/following-sibling::span/span[contains(.,'Comp2_Class B')]")
	public WebElement divsion2selecteddd;

	@FindBy(xpath = "//select[@name='abc_CLASS2']/following-sibling::span/span[contains(.,'Comp2_Class C')]")
	public WebElement divsion3selecteddd;

	@FindBy(xpath = "//select[@name='abc_CLASS3']/following-sibling::span/span[contains(.,'Comp2_Class D')]")
	public WebElement divsion4selecteddd;

	@FindBy(xpath = "//select[@name='abc_CLASS4']/following-sibling::span/span[contains(.,'Comp2_Class A')]")
	public WebElement divsion5selecteddd;

	@FindBy(xpath = "//select[@name='abc_CLASS5']/following-sibling::span/span[contains(.,'Comp2_Class B')]")
	public WebElement divsion6selecteddd;
	@FindBy(xpath = "//a[contains(.,'Division_comp2_1')]")
	public WebElement divisioncompany1Link;

	@FindBy(xpath = "//a[contains(.,'Division_comp2_2')]")
	public WebElement divisioncompany2Link;

	@FindBy(xpath = "//a[contains(.,'Division_comp2_3')]")
	public WebElement divisioncompany3Link;

	@FindBy(xpath = "//a[contains(.,'Division_comp2_4')]")
	public WebElement divisioncompany4Link;

	@FindBy(xpath = "//a[contains(.,'Division_comp2_5')]")
	public WebElement divisioncompany5Link;

	@FindBy(xpath = "//a[contains(.,'Division_comp2_6')]")
	public WebElement divisioncompany6Link;


	@FindBy(xpath = "//select[@id='tracking']/following-sibling::span/span[contains(.,'Location')]")
	public WebElement locationvaluedd;

	@FindBy(xpath = "//select[@name='preference_LOCATION']/following-sibling::span/span[contains(.,'Work Location State')]")
	public WebElement worklocationstatevaluedd;

	@FindBy(xpath = "//select[@name='abc_LOCATION0']/following-sibling::span/span[contains(.,'Comp4_Location1')]")
	public WebElement valocationvaluedd;

	@FindBy(xpath = "//select[@name='abc_LOCATION1']/following-sibling::span/span[contains(.,'Comp4_Location2')]")
	public WebElement dclocationvaluedd;

	@FindBy(xpath = "//b[contains(.,'UZIO Work Location State')]")
	public WebElement uzioworklocationstatedd;


	ApplicationCommonFunction function=new ApplicationCommonFunction();




	public void clickOnQBOLink()
	{

		try {
			Thread.sleep(17000);
			function.moveToelementAndclickUsingAction(integrationheader, enterbutton, "click on QBO Integration");

		} catch (Exception e) {
			e.printStackTrace();
		}



	}
	public void connectQBO(String Environment)
	{

		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","LoginData");
			String username=map.get("intuit_username").get(0);
			String password=map.get("intuit_password").get(0);
			function.clickUsingJavascript(connectbutton, "Connect button");
			function.enterDataUsingwait(usernametxtbox, username, ""+username+" entered");
			function.enterDataUsingwait(passwordtxbox, password, ""+password+" entered");
			function.clickUsingJavascript(signinbutton, "Sign in button");
			Thread.sleep(17000);
			
			int size=driver.findElements(By.xpath("//div[@data-testid='challengePickerLabel_EMAIL_OTP']/following-sibling::img")).size();

			if(size>0)
			{
				driver.findElement(By.xpath("//div[@data-testid='challengePickerLabel_EMAIL_OTP']/following-sibling::img")).click();
				
				String oldwindow=driver.getWindowHandle();
				
				((JavascriptExecutor)driver).executeScript("window.open('about:blank','_blank');");
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				function.moveToNewWindow();
				driver.get("https://www.google.com/intl/en-GB/gmail/about/");
				driver.findElement(By.xpath("//a[contains(.,'Sign in')]")).click();
				driver.findElement(By.name("identifier")).click();
				driver.findElement(By.name("identifier")).sendKeys("automation.qbo@uzio.com");
				driver.findElement(By.xpath("//span[contains(.,'Next')]")).click();
				driver.findElement(By.name("Passwd")).click();
				driver.findElement(By.name("Passwd")).sendKeys("System@123");
				driver.findElement(By.xpath("//span[contains(.,'Next')]")).click();
				Thread.sleep(7000);
				int nothankssize=driver.findElements(By.xpath("//button[contains(.,'No thanks')]")).size();
				if(nothankssize>0)
				{
					driver.findElement(By.xpath("//button[contains(.,'No thanks')]")).click();
				}
				driver.findElement(By.xpath("(//span[@email='do_not_reply@intuit.com'])[2]")).click();
				Thread.sleep(7000);
				//WebElement elementverification=driver.findElement(By.xpath("//p[contains(.,'Verification code:')]/following-sibling::p[1]"));
				//function.moveToElement(elementverification, "");
				String text=driver.findElement(By.xpath("//p[contains(.,'Verification code:')]/following-sibling::p[1]")).getText();
		   
				driver.close();
				driver.switchTo().window(oldwindow);
				function.enterDataUsingwait(otptext, text, "OTP "+text+"");
				driver.findElement(By.xpath("//button[contains(.,'Continue')]")).click();
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void selectCompany(String company)
	{

		try {

			function.clickUsingJavascript(selectcomanydd, "selct company textbox");
			WebElement companyLink= driver.findElement(By.xpath("//div[contains(text(),'"+company+"')]"));
			function.clickUsingJavascript(companyLink, ""+company+" selected");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.clickUsingJavascript(connectionbutton, "Connect button");
			Thread.sleep(27000);
			List<WebElement> size=driver.findElements(By.xpath("//div[contains(.,'UZIO Team thanks you for the opportunity to serve your company.')][@class='uzioLegalDialog giftCard']/span[@class='close']"));
			if(size.size()>0 && size.get(0).isDisplayed())
			{
				WebElement element=driver.findElement(By.xpath("//div[contains(.,'UZIO Team thanks you for the opportunity to serve your company.')][@class='uzioLegalDialog giftCard']/span[@class='close']"));
				
			function.clickUsingJavascript(element, "close button");
			}
			getScreenshot(company+"Connection");

		} catch (Exception e) {
			e.printStackTrace();
		}



	}








	/**
	 * Summary: This method is used to validate Automation_Company_1 data
	 */
	public void validateComany1MappingData()
	{

		try {

			function.isElementPresent(quickbookonlineheader, "QuickBooks Online");
			function.isElementPresent(settingslink, "Setting Link");
			function.isElementPresent(mappinglink, "Mapping Link");
			function.isElementPresent(backbutton, "Back button");
			function.isElementPresent(selectednorb, "No Selected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");

			function.isElementPresent(deselectedyesrb, "Yes Deselected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(referncedatedd, "Payroll Approval Date selected for You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference");
			function.isElementPresent(manualselectedrb, "Manual radio button selected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(automaticdeselectedrb, "Automatic deselected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(basicselectedrb, "Basic selected for You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(advanceddeselectedrb, "Advance deselected for You can select either Basic or Advanced Mappings for your chart of account setup.");

			String copmanyName=companynametxt.getAttribute("value");
			Assert.assertEquals(copmanyName, "Automation_Company_1");

			function.isElementPresent(editbutton, "Edit button");
			function.clickUsingJavascript(mappinglink, "Mapping Link");
			function.isElementPresent(selectbasicadvancedheader, "You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(automaticmanualheader, "How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(selectprefenceheader, "You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference.");
			function.isElementPresent(locationtrackingheader, "Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(savedisabledbutton, "save disabled button");
			function.isElementPresent(cancelenabledbutton, "Cancel button");
			function.isElementPresent(mappingbasicwithEditbutton, "Mapping (Basic) with Edit button");
			function.isElementPresent(notapplicablefordirectdepositdd, "Not Applicable selected for Bank Account (Direct Deposit Net Pay)");
			function.isElementPresent(checlingforchecknetpaytdd, "Checking selected for Bank Account (Check Net Pay)");
			function.isElementPresent(savingsforotherpayrollcostdd, "Savings selected for Bank Account (Other Payroll Cost) 	");
			function.isElementPresent(advertisingforearningtdd, "Advertising selected for Employee Earnings");
			function.isElementPresent(automobilefortaxesdd, "Automobile selected for Employer Taxes");
			function.isElementPresent(bankchargescontributiondd, "Bank charges selected for Employer Benefit Contribution");
			function.isElementPresent(commisionandfeefeeforNECompensationdd, "Commisions and fees selected for 1099 Box 7 (Non employee Compensation)");
			function.isElementPresent(disposalfeesforWCdd, "Disposal Fees selected for Workers' Compensation");

		} catch (Exception e) {
			e.printStackTrace();
		}




	}


	public void disconnectCompany()
	{

		try {
			Thread.sleep(17000);
            WebElement manageLink=driver.findElement(By.xpath("(//a[contains(text(),'Manage')])[3]"));
            function.clickUsingwait(manageLink, "");
			//function.clickUsingJavascript(backbutton, "Back button");
			function.clickUsingJavascript(disconnectcompanyLink, "Disconnect Link");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(10000);
			//function.isElementPresent(connectbutton, "Connect button");
			getScreenshot("DisconectCompanyLevel");
		} catch (Exception e) {
			e.printStackTrace();
		}



	}





	/**
	 * Summary: This method is used to validate Automation_Company_2 data
	 */
	public void validateComany2MappingData()
	{

		try {

			function.isElementPresent(quickbookonlineheader, "QuickBooks Online");
			function.isElementPresent(settingslink, "Setting Link");
			function.isElementPresent(mappinglink, "Mapping Link");
			function.isElementPresent(backbutton, "Back button");
			function.isElementPresent(deselectednorb, "No DeSelected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");

			function.isElementPresent(selectedyesrb, "Yes selected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(referncepayperiodenddatedd, "Pay Period End Date selected for You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference");

			function.isElementPresent(manualdeselectedrb, "Manual radio button Deselected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(automaticselectedrb, "Automatic selected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(basicselectedrb, "Basic selected for You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(advanceddeselectedrb, "Advance deselected for You can select either Basic or Advanced Mappings for your chart of account setup.");

			String copmanyName=companynametxt.getAttribute("value");
			Assert.assertEquals(copmanyName, "Automation_Company_2");

			function.isElementPresent(editbutton, "Edit button");
			function.isElementPresent(selectbasicadvancedheader, "You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(automaticmanualheader, "How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(selectprefenceheader, "You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference.");
			function.isElementPresent(locationtrackingheader, "Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(savedisabledbutton, "save disabled button");
			function.isElementPresent(cancelenabledbutton, "Cancel button");
			function.isElementPresent(mappingbasicwithEditbutton, "Mapping (Basic) with Edit button");


			function.isElementPresent(classselectedtrackingdd, "class selected for Select the tracking you have enabled.");
			function.isElementPresent(divsionselectedprefencedd, "Division selcted for You can map your QuickBooks Online Class to your UZIO departments, divisions, work locations, or work location states.");
			function.isElementPresent(divsion1selecteddd, "Class Mapping for Comp2_Class A");
			function.isElementPresent(divsion2selecteddd, "Class Mapping for Comp2_Class B");
			function.isElementPresent(divsion3selecteddd, "Class Mapping for Comp2_Class C");
			function.isElementPresent(divsion4selecteddd, "Class Mapping for Comp2_Class D");
			function.isElementPresent(divsion5selecteddd, "Class Mapping for Comp2_Class A");
			function.isElementPresent(divsion6selecteddd, "Class Mapping for Comp2_Class B");

			function.clickUsingJavascript(mappinglink, "Mapping Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company2");

			for(int i=0;i<map.get("Company Mapping").size();i++)
			{


				WebElement companyName=driver.findElement(By.xpath("//a[contains(text(),'"+map.get("Company Mapping").get(i)+"')]"));
				function.clickUsingJavascript(companyName, ""+map.get("Company Mapping").get(i)+"");

				WebElement bankaccountDirect=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Bank Account (Direct Deposit Net Pay)").get(i)+"')]"));
				WebElement bankaccountchecknetpay=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Bank Account (Check Net Pay)").get(i)+"')]"));
				WebElement bankaccountotherpayrollcost=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Bank Account (Other Payroll Cost)").get(i)+"')]"));
				WebElement employeeearning=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Earnings").get(i)+"')]"));
				WebElement employeetaxes=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Taxes").get(i)+"')]"));
				WebElement employerbenfitcontribution=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Benefit Contribution").get(i)+"')]"));
				WebElement nonemployeecompensation=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("1099 Box 7 (Non employee Compensation)").get(i)+"')]"));
				WebElement workercompensation=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Workers' Compensation").get(i)+"')]"));

				function.isElementPresent(bankaccountDirect, " selected "+map.get("Bank Account (Direct Deposit Net Pay)").get(i)+"");
				function.isElementPresent(bankaccountchecknetpay, "selected "+map.get("Bank Account (Check Net Pay)").get(i)+"");
				function.isElementPresent(bankaccountotherpayrollcost, "selected "+map.get("Bank Account (Other Payroll Cost)").get(i)+"");
				function.isElementPresent(employeeearning, "selected "+map.get("Employee Earnings").get(i)+"");
				function.isElementPresent(employeetaxes, "selected "+map.get("Employer Taxes").get(i)+"");
				function.isElementPresent(employerbenfitcontribution, " selected "+map.get("Employer Benefit Contribution").get(i)+"");
				function.isElementPresent(nonemployeecompensation, "selected "+map.get("Employer Benefit Contribution").get(i)+"");
				function.isElementPresent(workercompensation, "selected "+map.get("Workers' Compensation").get(i)+"");










			}





		} catch (Exception e) {
			e.printStackTrace();
		}




	}








	/**
	 * Summary: This method is used to validate Automation_Company_3 data
	 */
	public void validateComany3MappingData()
	{

		try {

			function.isElementPresent(quickbookonlineheader, "QuickBooks Online");
			function.isElementPresent(settingslink, "Setting Link");
			function.isElementPresent(mappinglink, "Mapping Link");
			function.isElementPresent(backbutton, "Back button");
			function.isElementPresent(selectednorb, "No Selected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");

			function.isElementPresent(deselectedyesrb, "Yes Deselected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(referncepaydatedd, "Pay Date selected for You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference");
			function.isElementPresent(manualselectedrb, "Manual radio button selected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(automaticdeselectedrb, "Automatic deselected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(basicdeselectedrb, "Basic selected for You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(advancedselectedrb, "Advance deselected for You can select either Basic or Advanced Mappings for your chart of account setup.");

			String copmanyName=companynametxt.getAttribute("value");
			Assert.assertEquals(copmanyName, "Automation_Company_3");

			function.isElementPresent(editbutton, "Edit button");
			function.isElementPresent(selectbasicadvancedheader, "You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(automaticmanualheader, "How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(selectprefenceheader, "You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference.");
			function.isElementPresent(locationtrackingheader, "Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(savedisabledbutton, "save disabled button");
			function.isElementPresent(cancelenabledbutton, "Cancel button");
			function.isElementPresent(mappingadvancewithEditbutton, "Settings with Edit button");




			function.clickUsingJavascript(mappinglink, "Mapping Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company3");


			//   WebElement companyName=driver.findElement(By.xpath("//a[contains(text(),'"+map.get("Link").get(0)+"')]"));
			// function.clickUsingJavascript(companyName, ""+map.get("Link").get(0)+"");

			for(int i=0;i<map.get("Employee Earnings").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Earnings").get(i)+"')]"));

				function.isElementPresent(earning, " selected "+map.get("Employee Earnings").get(i)+"");

			}


			WebElement Link2=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(1)+"')]"));
			function.clickUsingJavascript(Link2, ""+map.get("Link").get(1)+"");

			for(int i=0;i<map.get("Employee Deductions").size();i++)
			{

				WebElement deduction=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Deductions").get(i)+"')]"));

				function.isElementPresent(deduction, " selected "+map.get("Employee Deductions").get(i)+"");

			}

			WebElement Link3=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(2)+"')]"));
			function.clickUsingJavascript(Link3, ""+map.get("Link").get(2)+"");

			WebElement yesrb=driver.findElement(By.xpath("//label[@for='Yes1']/input[@name='multiplemappingEE']"));
			WebElement norb=driver.findElement(By.xpath("//label[@for='No1']/input[@name='multiplemappingEE']"));

			function.isElementPresent(norb, "NO deselected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(yesrb, "Yes selected for Do you wish to map different employee taxes to different accounts?");

			for(int i=0;i<map.get("Employee Taxes").size();i++)
			{

				WebElement eetax=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Taxes").get(i)+"')]"));

				function.isElementPresent(eetax, " selected "+map.get("Employee Taxes").get(i)+"");

			}



			WebElement yeseerb=driver.findElement(By.xpath(" //label[@for='YesER']/input[@name='multiplemapping']"));
			WebElement noeerb=driver.findElement(By.xpath("//label[@for='NoER']/input[@name='multiplemapping']"));

			function.isElementPresent(yeseerb, "NO deselected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(noeerb, "Yes selected for Do you wish to map different employer taxes to different accounts?");



			WebElement Link4=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(3)+"')]"));
			function.clickUsingJavascript(Link4, ""+map.get("Link").get(3)+"");


			function.isElementPresent(norb, "NO deselected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(yesrb, "Yes selected for Do you wish to map different employee taxes to different accounts?");

			for(int i=0;i<map.get("Employer Taxes Expense").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Taxes Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("Employer Taxes Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Taxes Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+map.get("Employer Taxes Liability").get(i)+"");

			}






			WebElement Link5=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(4)+"')]"));
			function.clickUsingJavascript(Link5, ""+map.get("Link").get(4)+"");



			for(int i=0;i<map.get("Employer Benefit Contributions Liability").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Benefit Contributions Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("Employer Benefit Contributions Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Benefit Contributions Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+map.get("Employer Benefit Contributions Liability").get(i)+"");

			}

			WebElement Link6=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(5)+"')]"));
			function.clickUsingJavascript(Link6, ""+map.get("Link").get(5)+"");



			WebElement workercom=driver.findElement(By.xpath("//td[contains(.,'No workers')]"));
			function.isElementPresent(workercom, "No workers' compensation codes exist");




			WebElement Link7=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(6)+"')]"));
			function.clickUsingJavascript(Link7, ""+map.get("Link").get(6)+"");



			for(int i=0;i<map.get("Net Payments").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Net Payments").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("Net Payments").get(i)+"");

			}


			WebElement Link8=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(7)+"')]"));
			function.clickUsingJavascript(Link8, ""+map.get("Link").get(7)+"");



			for(int i=0;i<map.get("1099 Box 7 (Nonemployee Compensation)").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"");

			}



		} catch (Exception e) {
			e.printStackTrace();
		}




	}


	/**
	 * Summary: This method is used to validate Automation_Company_4 data
	 */
	public void validateComany4MappingData()
	{

		try {

			function.isElementPresent(quickbookonlineheader, "QuickBooks Online");
			function.isElementPresent(settingslink, "Setting Link");
			function.isElementPresent(mappinglink, "Mapping Link");
			function.isElementPresent(backbutton, "Back button");
			function.isElementPresent(selectednorb, "No Selected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");

			function.isElementPresent(selectedyesrb, "Yes selected for Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(referncedatedd, "Payroll Approval Date selected for You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference");
			function.isElementPresent(manualdeselectedrb, "Manual radio button Deselected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(automaticselectedrb, "Automatic selected for How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(basicdeselectedrb, "Basic selected for You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(advancedselectedrb, "Advance deselected for You can select either Basic or Advanced Mappings for your chart of account setup.");


			function.isElementPresent(locationvaluedd, "Location selected for Select the tracking you have enabled.");

			function.isElementPresent(worklocationstatevaluedd, "Work Location selected for You can map your QuickBooks Online Location to your UZIO departments, divisions, work locations, or work location states.");

			function.isElementPresent(valocationvaluedd, "Location Mapping For VA");

			function.isElementPresent(dclocationvaluedd, "Location Mapping For DC");

			function.isElementPresent(uzioworklocationstatedd, "UZIO Work Location State");


			String copmanyName=companynametxt.getAttribute("value");
			Assert.assertEquals(copmanyName, "Automation_Company_4");

			function.isElementPresent(editbutton, "Edit button");
			function.isElementPresent(selectbasicadvancedheader, "You can select either Basic or Advanced Mappings for your chart of account setup.");
			function.isElementPresent(automaticmanualheader, "How would you like to sync your payroll data with your QuickBooks Online Account?");
			function.isElementPresent(selectprefenceheader, "You can create your journal entries in QuickBooks Online either with the pay date, pay period end date, or payroll approval date. Select your preference.");
			function.isElementPresent(locationtrackingheader, "Have you enabled class tracking or location tracking in your QuickBooks Online account?");
			function.isElementPresent(savedisabledbutton, "save disabled button");
			function.isElementPresent(cancelenabledbutton, "Cancel button");
			function.isElementPresent(mappingadvancewithEditbutton, "Settings with Edit button");




			function.clickUsingJavascript(mappinglink, "Mapping Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company4");


			//   WebElement companyName=driver.findElement(By.xpath("//a[contains(text(),'"+map.get("Link").get(0)+"')]"));
			// function.clickUsingJavascript(companyName, ""+map.get("Link").get(0)+"");

			for(int i=0;i<map.get("Employee Earnings").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Earnings").get(i)+"')]"));

				function.isElementPresent(earning, " selected "+map.get("Employee Earnings").get(i)+"");

			}


			WebElement Link2=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(1)+"')]"));
			function.clickUsingJavascript(Link2, ""+map.get("Link").get(1)+"");

			for(int i=0;i<map.get("Employee Deductions").size();i++)
			{

				WebElement deduction=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Deductions").get(i)+"')]"));

				function.isElementPresent(deduction, " selected "+map.get("Employee Deductions").get(i)+"");

			}

			WebElement Link3=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(2)+"')]"));
			function.clickUsingJavascript(Link3, ""+map.get("Link").get(2)+"");

			WebElement yesrb=driver.findElement(By.xpath("//label[@for='Yes1']/input[@name='multiplemappingEE'][@ng-value='true']"));
			WebElement norb=driver.findElement(By.xpath("//label[@for='No1']/input[@name='multiplemappingEE'][@value='false']"));

			function.isElementPresent(norb, "NO selected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(yesrb, "Yes deselected for Do you wish to map different employee taxes to different accounts?");

			for(int i=0;i<map.get("Employee Taxes").size();i++)
			{

				WebElement eetax=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employee Taxes").get(i)+"')]"));

				function.isElementPresent(eetax, " selected "+map.get("Employee Taxes").get(i)+"");

			}



			WebElement yeseerb=driver.findElement(By.xpath(" //label[@for='YesER']/input[@name='multiplemapping'][@value='true']"));
			WebElement noeerb=driver.findElement(By.xpath("//label[@for='NoER']/input[@name='multiplemapping'][@value='false']"));

			function.isElementPresent(yeseerb, "NO selected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(noeerb, "Yes deselected for Do you wish to map different employer taxes to different accounts?");



			WebElement Link4=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(3)+"')]"));
			function.clickUsingJavascript(Link4, ""+map.get("Link").get(3)+"");



			for(int i=0;i<map.get("Employer Taxes Expense").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Taxes Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("Employer Taxes Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Taxes Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+map.get("Employer Taxes Liability").get(i)+"");

			}






			WebElement Link5=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(4)+"')]"));
			function.clickUsingJavascript(Link5, ""+map.get("Link").get(4)+"");



			for(int i=0;i<map.get("Employer Benefit Contributions Liability").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Benefit Contributions Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("Employer Benefit Contributions Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Employer Benefit Contributions Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+map.get("Employer Benefit Contributions Liability").get(i)+"");

			}

			WebElement Link6_VA=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(5)+"')]"));
			function.clickUsingJavascript(Link6_VA, ""+map.get("Link").get(5)+"");



			WebElement workercom=driver.findElement(By.xpath("//td[contains(.,'No workers')]"));
			function.isElementPresent(workercom, "No workers' compensation codes exist");




			WebElement Link7=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(6)+"')]"));
			function.clickUsingJavascript(Link7, ""+map.get("Link").get(6)+"");



			for(int i=0;i<map.get("Net Payments").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("Net Payments").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("Net Payments").get(i)+"");

			}


			WebElement Link8=driver.findElement(By.xpath("//b[contains(text(),'"+map.get("Link").get(7)+"')]"));
			function.clickUsingJavascript(Link8, ""+map.get("Link").get(7)+"");



			for(int i=0;i<map.get("1099 Box 7 (Nonemployee Compensation)").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"");

			}











			Map<String, List<String>> mapVA=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company4_VA");
			WebElement link_VA=driver.findElement(By.xpath("//a[contains(text(),'"+mapVA.get("New Link").get(1)+"')]"));
			function.clickUsingJavascript(link_VA, "Virginia Link");	

			//   WebElement companyName=driver.findElement(By.xpath("//a[contains(text(),'"+map.get("Link").get(0)+"')]"));
			// function.clickUsingJavascript(companyName, ""+map.get("Link").get(0)+"");

			for(int i=0;i<mapVA.get("Employee Earnings").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employee Earnings").get(i)+"')]"));

				function.isElementPresent(earning, " selected "+mapVA.get("Employee Earnings").get(i)+"");

			}


			WebElement Link2_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(1)+"')]"));
			function.clickUsingJavascript(Link2_VA, ""+mapVA.get("Link").get(1)+"");

			for(int i=0;i<mapVA.get("Employee Deductions").size();i++)
			{

				WebElement deduction=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employee Deductions").get(i)+"')]"));

				function.isElementPresent(deduction, " selected "+mapVA.get("Employee Deductions").get(i)+"");

			}

			WebElement Link3_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(2)+"')]"));
			function.clickUsingJavascript(Link3_VA, ""+mapVA.get("Link").get(2)+"");

			WebElement yesrb_VA=driver.findElement(By.xpath("//label[@for='Yes1']/input[@name='multiplemappingEE'][@ng-value='true']"));
			WebElement norb_VA=driver.findElement(By.xpath("//label[@for='No1']/input[@name='multiplemappingEE'][@value='false']"));

			function.isElementPresent(norb_VA, "NO selected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(yesrb_VA, "Yes deselected for Do you wish to map different employee taxes to different accounts?");

			for(int i=0;i<mapVA.get("Employee Taxes").size();i++)
			{

				WebElement eetax=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employee Taxes").get(i)+"')]"));

				function.isElementPresent(eetax, " selected "+mapVA.get("Employee Taxes").get(i)+"");

			}



			WebElement yeseerb_VA=driver.findElement(By.xpath(" //label[@for='YesER']/input[@name='multiplemapping'][@value='true']"));
			WebElement noeerb_VA=driver.findElement(By.xpath("//label[@for='NoER']/input[@name='multiplemapping'][@value='false']"));

			function.isElementPresent(yeseerb_VA, "NO selected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(noeerb_VA, "Yes deselected for Do you wish to map different employer taxes to different accounts?");



			WebElement Link4_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(3)+"')]"));
			function.clickUsingJavascript(Link4_VA, ""+mapVA.get("Link").get(3)+"");



			for(int i=0;i<mapVA.get("Employer Taxes Expense").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employer Taxes Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+mapVA.get("Employer Taxes Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employer Taxes Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+mapVA.get("Employer Taxes Liability").get(i)+"");

			}






			WebElement Link5_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(4)+"')]"));
			function.clickUsingJavascript(Link5_VA, ""+mapVA.get("Link").get(4)+"");



			for(int i=0;i<mapVA.get("Employer Benefit Contributions Liability").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employer Benefit Contributions Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+mapVA.get("Employer Benefit Contributions Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Employer Benefit Contributions Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+mapVA.get("Employer Benefit Contributions Liability").get(i)+"");

			}

			WebElement Link61_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(5)+"')]"));
			function.clickUsingJavascript(Link61_VA, ""+mapVA.get("Link").get(5)+"");



			WebElement workercom_VA=driver.findElement(By.xpath("//td[contains(.,'No workers')]"));
			function.isElementPresent(workercom_VA, "No workers' compensation codes exist");




			WebElement Link7_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(6)+"')]"));
			function.clickUsingJavascript(Link7_VA, ""+mapVA.get("Link").get(6)+"");



			for(int i=0;i<mapVA.get("Net Payments").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("Net Payments").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+mapVA.get("Net Payments").get(i)+"");

			}


			WebElement Link8_VA=driver.findElement(By.xpath("//b[contains(text(),'"+mapVA.get("Link").get(7)+"')]"));
			function.clickUsingJavascript(Link8_VA, ""+mapVA.get("Link").get(7)+"");



			for(int i=0;i<mapVA.get("1099 Box 7 (Nonemployee Compensation)").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+mapVA.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+mapVA.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"");

			}







			Map<String, List<String>> map_DC=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company4_DC");

			WebElement link_DC=driver.findElement(By.xpath("//a[contains(text(),'"+map_DC.get("New Link").get(2)+"')]"));
			function.clickUsingJavascript(link_DC, "DC Link");
			//   WebElement companyName=driver.findElement(By.xpath("//a[contains(text(),'"+map.get("Link").get(0)+"')]"));
			// function.clickUsingJavascript(companyName, ""+map.get("Link").get(0)+"");

			for(int i=0;i<map_DC.get("Employee Earnings").size();i++)
			{

				WebElement earning=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employee Earnings").get(i)+"')]"));

				function.isElementPresent(earning, " selected "+map_DC.get("Employee Earnings").get(i)+"");

			}


			WebElement Link2_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(1)+"')]"));
			function.clickUsingJavascript(Link2_DC, ""+map_DC.get("Link").get(1)+"");

			for(int i=0;i<map_DC.get("Employee Deductions").size();i++)
			{

				WebElement deduction=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employee Deductions").get(i)+"')]"));

				function.isElementPresent(deduction, " selected "+map_DC.get("Employee Deductions").get(i)+"");

			}

			WebElement Link3_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(2)+"')]"));
			function.clickUsingJavascript(Link3_DC, ""+map_DC.get("Link").get(2)+"");

			WebElement yesrb_DC=driver.findElement(By.xpath("//label[@for='Yes1']/input[@name='multiplemappingEE'][@ng-value='true']"));
			WebElement norb_DC=driver.findElement(By.xpath("//label[@for='No1']/input[@name='multiplemappingEE'][@value='false']"));

			function.isElementPresent(norb_DC, "NO selected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(yesrb_DC, "Yes deselected for Do you wish to map different employee taxes to different accounts?");

			for(int i=0;i<map_DC.get("Employee Taxes").size();i++)
			{

				WebElement eetax=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employee Taxes").get(i)+"')]"));

				function.isElementPresent(eetax, " selected "+map_DC.get("Employee Taxes").get(i)+"");

			}



			WebElement yeseerb_DC=driver.findElement(By.xpath(" //label[@for='YesER']/input[@name='multiplemapping'][@value='true']"));
			WebElement noeerb_DC=driver.findElement(By.xpath("//label[@for='NoER']/input[@name='multiplemapping'][@value='false']"));

			function.isElementPresent(yeseerb_DC, "NO selected for Do you wish to map different employee taxes to different accounts?");
			function.isElementPresent(noeerb_DC, "Yes deselected for Do you wish to map different employer taxes to different accounts?");



			WebElement Link4_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(3)+"')]"));
			function.clickUsingJavascript(Link4_DC, ""+map_DC.get("Link").get(3)+"");



			for(int i=0;i<map_DC.get("Employer Taxes Expense").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employer Taxes Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map_DC.get("Employer Taxes Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employer Taxes Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+map_DC.get("Employer Taxes Liability").get(i)+"");

			}






			WebElement Link5_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(4)+"')]"));
			function.clickUsingJavascript(Link5_DC, ""+map_DC.get("Link").get(4)+"");



			for(int i=0;i<map_DC.get("Employer Benefit Contributions Liability").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employer Benefit Contributions Expense").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map_DC.get("Employer Benefit Contributions Expense").get(i)+"");

				WebElement eeliability=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Employer Benefit Contributions Liability").get(i)+"')]"));

				function.isElementPresent(eeliability, " selected "+map_DC.get("Employer Benefit Contributions Liability").get(i)+"");

			}

			WebElement Link6_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(5)+"')]"));
			function.clickUsingJavascript(Link6_DC, ""+map_DC.get("Link").get(5)+"");



			WebElement workercom_DC=driver.findElement(By.xpath("//td[contains(.,'No workers')]"));
			function.isElementPresent(workercom_DC, "No workers' compensation codes exist");




			WebElement Link7_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(6)+"')]"));
			function.clickUsingJavascript(Link7_DC, ""+map_DC.get("Link").get(6)+"");



			for(int i=0;i<map_DC.get("Net Payments").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("Net Payments").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map_DC.get("Net Payments").get(i)+"");

			}


			WebElement Link8_DC=driver.findElement(By.xpath("//b[contains(text(),'"+map_DC.get("Link").get(7)+"')]"));
			function.clickUsingJavascript(Link8_DC, ""+map_DC.get("Link").get(7)+"");



			for(int i=0;i<map_DC.get("1099 Box 7 (Nonemployee Compensation)").size();i++)
			{

				WebElement eeexp=driver.findElement(By.xpath("//span[contains(text(),'"+map_DC.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"')]"));

				function.isElementPresent(eeexp, " selected "+map_DC.get("1099 Box 7 (Nonemployee Compensation)").get(i)+"");

			}




		} catch (Exception e) {
			e.printStackTrace();
		}




	}




	@FindBy(xpath = "//div[@id='ius-mfa-email-otp-option-chevron']")
	public WebElement emailLinkforotp;

	@FindBy(xpath = "//input[@id='ius-mfa-confirm-code']")
	public WebElement otptext;

	@FindBy(xpath = "//input[@id='ius-mfa-otp-submit-btn']")
	public WebElement continuebutton;

	@FindBy(xpath = "//a[contains(.,'Sign In')]")
	public WebElement signinintuitbutton;

	
	@FindBy(name="Email")
	public WebElement inuitusernametxtbox;
	
	@FindBy(name="Password")
	public WebElement inuitpasswordtxtbox;
	
	@FindBy(name="SignIn")
	public WebElement inuitusigninbutton;
	
	
	@FindBy(xpath = "//a[contains(.,'API Docs & Tools')]")
	public WebElement apidocsandtoolsLink;
	
	@FindBy(xpath = "//a[contains(.,'Sandbox')]")
	public WebElement sandboxlink;
	
	@FindBy(xpath = "//a[contains(.,'Automation_Company_1')]")
	public WebElement automationcompany1Link;
	
	@FindBy(xpath = "//a[contains(.,'Automation_Company_2')]")
	public WebElement automationcompany2Link;
	
	@FindBy(xpath = "//a[contains(.,'Automation_Company_3')]")
	public WebElement automationcompany3Link;
	
	@FindBy(xpath = "//a[contains(.,'Automation_Company_4')]")
	public WebElement automationcompany4Link;
	
	@FindBy(xpath = "//span[contains(.,'Business overview')]")
	public WebElement businessoverviewLink;
	
	@FindBy(xpath = "(//a[contains(.,'Reports')])[1]")
	public WebElement reportslink;
	
	@FindBy(xpath = "//input[@placeholder='Find report by name']")
	public WebElement reportbynametxtbox;
	
	@FindBy(xpath = "//li[contains(text(),'Journal')]")
	public WebElement journalLink;
	
	public void setupReportForIntuit(String Company)
	{
		
		try {
			function.moveToElement(apidocsandtoolsLink, "API Docs And Tools");
			function.clickUsingJavascript(sandboxlink, "Sandbox link");
			WebElement companyLink=driver.findElement(By.xpath("//a[contains(.,'"+Company+"')]"));
			function.clickUsingJavascript(companyLink, ""+Company+" link");
			Thread.sleep(20000);
			function.moveToNewWindow();
			
			function.clickUsingJavascript(businessoverviewLink, "Business Overview Link");
			Thread.sleep(20000);
			function.clickUsingwait(reportslink, "Reports Link");
			Thread.sleep(30000);
			driver.navigate().refresh();
			Thread.sleep(90000);
			function.enterDataWithClick(reportbynametxtbox, "Journal", "Jornal entered");
			Thread.sleep(9000);
           function.clickUsingJavascript(journalLink, "Journal Link");
           Thread.sleep(30000);
           
           
           
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void validateJournalEntryForComany1()
	{
		
		try {
			
			WebElement element=driver.findElement(By.xpath("//a[contains(.,'03/01/2022')]"));
			
			function.clickUsingJavascript(element, "date link"); 
			Thread.sleep(12000);
	           
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void validateOTPofIntuit()
	{

		try {
			
			driver.get("http://developer.intuit.com/");
			Thread.sleep(10000);
			List<WebElement> list=driver.findElements(By.xpath("//button[contains(@class,'idsTSButton')]"));
			if(list.size()==0)
			{
			function.clickUsingJavascript(signinintuitbutton, "Sign In button");
			function.enterDataUsingwait(inuitusernametxtbox, "automation.qbo@uzio.com", "automation.qbo@uzio.com");
			function.enterDataUsingwait(inuitpasswordtxtbox, "Testing@123", "Testing@123");
			function.clickUsingJavascript(inuitusigninbutton, "Sign In button");
			
			
			
			int size=driver.findElements(By.xpath("//div[@id='ius-mfa-email-otp-option-chevron']")).size();

			if(size>0)
			{
				function.clickUsingJavascript(emailLinkforotp, "OTP Link");
				
				String oldwindow=driver.getWindowHandle();
				
				((JavascriptExecutor)driver).executeScript("window.open('about:blank','_blank');");
				ApplicationCommonFunction function=new ApplicationCommonFunction();
				function.moveToNewWindow();
				driver.get("https://www.google.com/intl/en-GB/gmail/about/");
				driver.findElement(By.xpath("//a[contains(.,'Sign in')]")).click();
				driver.findElement(By.name("identifier")).click();
				driver.findElement(By.name("identifier")).sendKeys("automation.qbo@uzio.com");
				driver.findElement(By.xpath("//span[contains(.,'Next')]")).click();
				driver.findElement(By.name("password")).click();
				driver.findElement(By.name("password")).sendKeys("System@123");
				driver.findElement(By.xpath("//span[contains(.,'Next')]")).click();
				Thread.sleep(7000);
				
				int nothankssize=driver.findElements(By.xpath("//button[contains(.,'No thanks')]")).size();
				if(nothankssize>0)
				{
					driver.findElement(By.xpath("//button[contains(.,'No thanks')]")).click();
				}
				
				driver.findElement(By.xpath("(//span[@email='do_not_reply@intuit.com'])[2]")).click();
				
				WebElement elementverification=driver.findElement(By.xpath("//p[contains(.,'Verification code:')]/following-sibling::p[1]"));
				function.moveToElement(elementverification, "");
				String text=driver.findElement(By.xpath("//p[contains(.,'Verification code:')]/following-sibling::p[1]")).getText();
		   
				driver.close();
				driver.switchTo().window(oldwindow);
				function.enterDataUsingwait(otptext, text, "OTP "+text+"");
				function.clickUsingJavascript(continuebutton, "continue button");
				
			}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	@FindBy(xpath = "//button[@class='btn-link filterButtonAlign ng-scope']")
	public WebElement earninguploadbutton;
	
	@FindBy(id="document")
	public WebElement fileuploadbutton;
	
	@FindBy(xpath = "//button[contains(.,'Start upload')]")
	public WebElement startuploadbutton;
	
	public void uploadEarning()
	{
		
		try {
			
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\Employee_Earning.xlsx";
			function.clickUsingJavascript(earninguploadbutton, "Earning upload button");
			fileuploadbutton.sendKeys(path);
			function.clickUsingJavascript(startuploadbutton, "Start upload button");
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void approvePayrollForCompanythreeAndFour()
	{
		
		try {
			PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			PayrollApproveForThirdPayCheckMDPage thirdPaycheck=PageFactory.initElements(driver, PayrollApproveForThirdPayCheckMDPage.class);
			PayrollRunGridVerificationPage runpage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
			page.clickonPayrollMainMenuLink();
			thirdPaycheck.clickonStartRegularPayrollButton();
			uploadEarning();
			runpage.clickOnContinueButton();
			Thread.sleep(3000);
			runpage.clickOnContinueButton();
			page.clickonApprovePayroll();
			page.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public void approvePayrollForCompanyoneAndTwo()
	{
		
		try {
			PayrollApproveAndLastPayrollPage page = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			PayrollApproveForThirdPayCheckMDPage thirdPaycheck=PageFactory.initElements(driver, PayrollApproveForThirdPayCheckMDPage.class);
			PayrollRunGridVerificationPage runpage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
			page.clickonPayrollMainMenuLink();
			thirdPaycheck.clickonStartRegularPayrollButton();
			runpage.clickOnContinueButton();
			Thread.sleep(3000);
			runpage.clickOnContinueButton();
			page.clickonApprovePayroll();
			page.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
	public void validateCompanyDataonIntuit()
	{
		
		try {
			
			driver.get(sysdate);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
@FindBy(xpath = "//button[contains(.,'Sync to QuickBooks Online')]")
public WebElement syncquickbooksonlinebutton;
	
@FindBy(xpath = "//button[contains(.,'Regular Payroll') and (contains(.,'View'))]")
public WebElement viewregularpayrollbutton;

@FindBy(xpath = "//button[contains(.,'Resync to QuickBooks Online')]")
public WebElement resyncquickbookonline;

@FindBy(xpath = "//div[h4[contains(.,'Last Payroll')]]/div/div/p[1]")
public WebElement lastpayrolldatetxt;

@FindBy(xpath = "(//div[h4[contains(.,'Last Payroll')]]//div[contains(.,'Pay Date')]/following-sibling::div)[1]")
public WebElement paydatetxt;


	
	public void syncComany1AndValidate()
	{
		
		try {
			
			function.clickUsingJavascript(syncquickbooksonlinebutton, "Sync to QuickBooks Online buuton");
			function.clickUsingJavascript(yesbutton, "Yes buuton");
			company1Payrolldate=lastpayrolldatetxt.getText();
			function.clickUsingJavascript(viewregularpayrollbutton, "View Regular Payroll buuton");
           String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement datewithlastSync=driver.findElement(By.xpath("//div[contains(text(),'Last Synced at') and (contains(text(),'"+date+"'))]"));
			function.isElementPresent(datewithlastSync, "Last Synced at with Date");
			function.isElementPresent(resyncquickbookonline, "Resync to QuickBooks Online");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void syncComany2AndValidate()
	{
		
		try {
			company2Payrolldate=lastpayrolldatetxt.getText();
			function.clickUsingJavascript(viewregularpayrollbutton, "View Regular Payroll buuton");
           String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement datewithlastSync=driver.findElement(By.xpath("//div[contains(text(),'Last Synced at') and (contains(text(),'"+date+"'))]"));
			function.isElementPresent(datewithlastSync, "Last Synced at with Date");
			function.isElementPresent(resyncquickbookonline, "Resync to QuickBooks Online");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	public void syncComany3AndValidate()
	{
		
		try {
			function.clickUsingJavascript(syncquickbooksonlinebutton, "Sync to QuickBooks Online buuton");
			function.clickUsingJavascript(yesbutton, "Yes buuton");
			company3Payrolldate=paydatetxt.getText();
			company3ayrolldatePayDate=lastpayrolldatetxt.getText();
			function.clickUsingJavascript(viewregularpayrollbutton, "View Regular Payroll buuton");
           String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement datewithlastSync=driver.findElement(By.xpath("//div[contains(text(),'Last Synced at') and (contains(text(),'"+date+"'))]"));
			function.isElementPresent(datewithlastSync, "Last Synced at with Date");
			function.isElementPresent(resyncquickbookonline, "Resync to QuickBooks Online");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void syncComany4AndValidate()
	{
		
		try {
			company4Payrolldate=ApplicationCommonFunction.getCurrentSystemDate();
			company4ayrolldatePayDate=lastpayrolldatetxt.getText();
			function.clickUsingJavascript(viewregularpayrollbutton, "View Regular Payroll buuton");
           String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement datewithlastSync=driver.findElement(By.xpath("//div[contains(text(),'Last Synced at') and (contains(text(),'"+date+"'))]"));
			function.isElementPresent(datewithlastSync, "Last Synced at with Date");
			function.isElementPresent(resyncquickbookonline, "Resync to QuickBooks Online");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	@FindBy(xpath = "//textarea[@class='memoText']")
	public WebElement memotxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Checking')]]/td[contains(.,'20,919.13')]")
	public WebElement checkingdatacompany1txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Advertising')]]/td[contains(.,'19,231.75')]")
	public WebElement advertisingdatacompany1txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Bank Charges')]]/td[contains(.,'192.30')]")
	public WebElement bankchargesdatacompany1txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Automobile')]]/td[contains(.,'1,495.08')]")
	public WebElement automobiledatacompany1txt;
	
	
	public void validateCompany1JournalEntry()
	{
		
		
		try {
			
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement dateLink=driver.findElement(By.xpath("//a[contains(.,'"+date+"')]"));
			function.clickUsingJavascript(dateLink, ""+date+" link");
			
			String actualtext=memotxt.getAttribute("value");
			String expectedtext="UZIO Regular Payroll "+company1Payrolldate.replace("to ", "");
			SoftAssert assert1=new SoftAssert();
			assert1.assertEquals(actualtext, expectedtext);
			function.isElementPresent(checkingdatacompany1txt, "checking with 20,919.13");
			function.isElementPresent(advertisingdatacompany1txt, "Advetrising with 19,231.75");
			function.isElementPresent(bankchargesdatacompany1txt, "Bank Charges with 192.30 ");
			function.isElementPresent(automobiledatacompany1txt, "Automobile with 1,495.08 ");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Savings')]][td[contains(.,'Comp2_ClassA')]]/td[contains(.,'8,357.95')]")
	public WebElement  savings1company2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Savings')]]/td[contains(.,'4,859.35')]")
	public WebElement  savings5company2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Savings')]][td[contains(.,'Comp2_ClassB')]]/td[contains(.,'8,357.95')]")
	public WebElement  savings2company2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Checking')]][td[contains(.,'Comp2_ClassB')]]/td[contains(.,'1,801.75')]")
	public WebElement  checking2company2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Checking')]][td[contains(.,'Comp2_ClassB')]]/td[contains(.,'2,083.83')]")
	public WebElement  savingsCompany2classBtxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Checking')]]/td[contains(.,'3,498.87')]")
	public WebElement  checking1Company2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Checking')]]/td[contains(.,'1,668.42')]")
	public WebElement  checkingCompany2datatxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Savings')]]/td[contains(.,'5,674.79')]")
	public WebElement  savingsCompany2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Unapplied Cash Bill Payment Expense')]][td[contains(.,'Comp2_ClassA')]]/td[contains(.,'7,692.55')]")
	public WebElement  unappliedcashbillCompany2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Advertising')]]/td[contains(.,'3,846.40')]")
	public WebElement  advertisingCompany2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Advertising')]]/td[contains(.,'7,692.80')]")
	public WebElement  advertisingCompany2datatxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Job Expenses: Cost of Labor')]][td[contains(.,'Comp2_ClassA')]]/td[contains(.,'588.48')]")
	public WebElement  jobexpensesCompany2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Insurance: Workers Compensation')]]/td[contains(.,'318.10')]")
	public WebElement  insuranceworkercompCompany2txt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Automobile')]]/td[contains(.,'588.50')]")
	public WebElement  automobileCompany2datatxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Job Expenses: Job Materials: Sprinklers and Drip Systems')]][td[contains(.,'Comp2_ClassA')]]/td[contains(.,'76.92')]")
	public WebElement  jobexpensesjobmaterialCompany2txt;
	
	
	@FindBy(xpath = "//tr[td[contains(.,'Disposal Fees')]]/td[contains(.,'38.46')]")
	public WebElement  disposalfeeCompany2datatxt;
	
	@FindBy(xpath = "//tr[td[contains(.,'Bank Charges')]]/td[contains(.,'76.92')]")
	public WebElement  bankchargesCompany2txt;
	
	@FindBy(xpath = "(//input[@class='dijitReset dijitInputInner'][@aria-label='Report end date'])[1]")
	public WebElement reportenddatetxtbox;
	
	@FindBy(xpath = "(//input[@class='dijitReset dijitInputInner'][@aria-label='Report start date'])[1]")
	public WebElement reportstartdatetxtbox;
	
	public void validateCompany2JournalEntry()
	{
		
		
		try {
			function.enterDataUsingwait(reportstartdatetxtbox,company2Payrolldate.split(" ")[2] , ""+company2Payrolldate.split(" ")[2]+"");
			function.enterDataUsingwait(reportenddatetxtbox,company2Payrolldate.split(" ")[2] , ""+company2Payrolldate.split(" ")[2]+"");
			WebElement dateLink=driver.findElement(By.xpath("//a[contains(.,'"+company2Payrolldate.split(" ")[2]+"')]"));
			function.clickUsingJavascript(dateLink, ""+company2Payrolldate.split(" ")[2]+" link");
			Thread.sleep(15000);
			String actualtext=memotxt.getAttribute("value");
			String expectedtext="UZIO Regular Payroll "+company2Payrolldate.replace("to ", "");;
			SoftAssert assert1=new SoftAssert();
			assert1.assertEquals(actualtext, expectedtext);
			
			

			function.isElementPresent(savings1company2txt, "Savings with data 8,357.95 and Comp2_ClassA");
			function.isElementPresent(savings2company2txt, "Savings with data 2,534.54 and Comp2_ClassB");
			function.isElementPresent(checking1Company2txt, "Checking  with data 3,498.87");
			function.isElementPresent(checkingCompany2datatxt, "checking with 1,668.42 with Comp2_ClassB ");
			function.isElementPresent(savings5company2txt, "Saving with 4,859.35 ");	
			
			function.isElementPresent(unappliedcashbillCompany2txt, "Unapplied Cash Bill Payment Expense with 7,692.55 and Comp2_ClassA");	
			
			function.isElementPresent(advertisingCompany2txt, "Advetrising with 3,846.40");
			function.isElementPresent(advertisingCompany2datatxt, "Advetrising with 7,692.80 ");
			function.isElementPresent(jobexpensesCompany2txt, "Job Expenses: Cost of Labor with 588.48 and Comp2_ClassA ");	
			
			function.isElementPresent(insuranceworkercompCompany2txt, "Insurance: Workers Compensation with 318.10 ");			
			function.isElementPresent(automobileCompany2datatxt, "Automobile with 588.50");
			function.isElementPresent(jobexpensesjobmaterialCompany2txt, "Job Expenses: Job Materials: Sprinklers and Drip Systems with 76.92 and Comp2_ClassA");
			function.isElementPresent(disposalfeeCompany2datatxt, "Disposal Fee with 38.46");
			function.isElementPresent(bankchargesCompany2txt, "Bank Charges with 76.92 ");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateCompany3JournalEntry()
	{
		
		
		try {
			function.enterDataUsingwait(reportstartdatetxtbox,company3Payrolldate , ""+company3Payrolldate+"");
			function.enterDataUsingwait(reportenddatetxtbox,company3Payrolldate , ""+company3Payrolldate+"");
			
			WebElement dateLink=driver.findElement(By.xpath("//a[contains(.,'"+company3Payrolldate+"')]"));
			function.clickUsingJavascript(dateLink, ""+company3Payrolldate+" link");
			String actualtext=memotxt.getAttribute("value");
			String expectedtext="UZIO Regular Payroll "+company3ayrolldatePayDate.replace("to ", "");
			SoftAssert assert1=new SoftAssert();
			assert1.assertEquals(actualtext, expectedtext);
			
			

			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company3_JournalEntry");
			
			for(int i=0;i<map.get("Account").size();i++)
			{
				
				
				WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+map.get("Account").get(i)+"')]]/td[contains(text(),'"+map.get("Credit").get(i)+"')]"));
				
				function.isElementPresent(element, ""+map.get("Account").get(i)+" with data "+map.get("Credit").get(i)+"");
				
			}
			
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'22,906.14')]][td[contains(text(),'Total')]]/td[contains(text(),'22,906.14')]"));
			function.isElementPresent(element, "Total with data 22,906.14");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateCompany4JournalEntry()
	{
		
		
		try {
			WebElement dateLink=driver.findElement(By.xpath("//a[contains(.,'"+company4Payrolldate+"')]"));
			function.clickUsingJavascript(dateLink, ""+company4Payrolldate+" link");
			String actualtext=memotxt.getAttribute("value");
			String expectedtext="UZIO Regular Payroll "+company4ayrolldatePayDate.replace("to ", "");
			SoftAssert assert1=new SoftAssert();
			assert1.assertEquals(actualtext, expectedtext);
			
			

			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("QBOUATTestData","Company4_JournalEntry");
			
			for(int i=0;i<map.get("Account").size();i++)
			{
				
				
				WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+map.get("Account").get(i)+"')]][td[contains(text(),'"+map.get("Location").get(i)+"')]]/td[contains(text(),'"+map.get("DebitAndCredit").get(i)+"')]"));
				
				function.isElementPresent(element, ""+map.get("Account").get(i)+" with data "+map.get("DebitAndCredit").get(i)+" and Location "+map.get("Location").get(i)+" ");
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	@FindBy(xpath = "//a[contains(.,'Automation_Company_1')]")
	public WebElement automatiocompany1Link;

	@FindBy(xpath = "//a[contains(.,'Automation_Company_2')]")
	public WebElement automatiocompany2Link;

	@FindBy(xpath = "//a[contains(.,'Automation_Company_3')]")
	public WebElement automatiocompany3Link;

	@FindBy(xpath = "//a[contains(.,'Automation_Company_4')]")
	public WebElement automatiocompany4Link;
	
	@FindBy(xpath = "//a[contains(.,'Automation_Company_5')]")
	public WebElement automatiocompany5Link;

	
	
	public void clickOnComapny1()
	{
		
		try {
			function.clickUsingJavascript(automatiocompany1Link, "Automation_Comapny_1 Link");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void clickOnComapny2()
	{
		
		try {
			function.clickUsingJavascript(automatiocompany1Link, "Automation_Comapny_2 Link");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnComapny3()
	{
		
		try {
			function.clickUsingJavascript(automatiocompany1Link, "Automation_Comapny_3 Link");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnComapny4()
	{
		
		try {
			function.clickUsingJavascript(automatiocompany4Link, "Automation_Comapny_4 Link");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void clickOnComapny5()
	{
		
		try {
			function.clickUsingJavascript(automatiocompany5Link, "Automation_Comapny_5 Link");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


}
