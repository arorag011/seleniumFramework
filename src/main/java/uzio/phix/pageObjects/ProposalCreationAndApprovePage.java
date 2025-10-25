package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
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


public class ProposalCreationAndApprovePage extends BaseTestClass {
	public static String employerName="";


	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;

	@FindBy(xpath = "//button[contains(.,'Approve Benefit Package')]")
	public WebElement approvebenefitpackagebutton;

	@FindBy(xpath = "//button[contains(.,'Ok')]")
	public WebElement okbutton;

	@FindBy(xpath = "//button[contains(.,'Send Registration Link')]")
	public WebElement sendregistrationLink;


	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//label[@for='health']")
	public WebElement healthallcb;

	@FindBy(xpath = "//label[@for='supplemental']")
	public WebElement supplimentalallcb;

	@FindBy(xpath = "//label[@for='taxSavings']")
	public WebElement taxandsavingsallcb;


	@FindBy(xpath = "//label[@for='lifeDisability']")
	public WebElement lifeDisabilityallcb;

	@FindBy(xpath = "//label[@for='BASICLIFE']")
	public WebElement basiclifeallcb;

	@FindBy(xpath = "//label[input[@id='medical']]")
	public WebElement medicalallcb;

	@FindBy(xpath = "//button[contains(.,'Plans')]")
	public WebElement managePlansLink;

	@FindBy(xpath = "//a[contains(.,'BASIC LIFE')]")
	public WebElement basiclifeLink;

	@FindBy(xpath = "//select[@id='selectIssuer']")
	public WebElement selectplantypedd;

	@FindBy(xpath = "//button[contains(.,'Add Plan')]")
	public WebElement addplanbutton;

	@FindBy(name="guaranteeIssue_1")
	public WebElement gaurnteeissuetxtbox;

	@FindBy(name="employeeAgeFrom_0")
	public WebElement eefromagetxtbox;

	@FindBy(name="employeeAgeTo_0")
	public WebElement eetoagetxtbox;

	@FindBy(name="employeeFactor_0_1")
	public WebElement eefactortxtbox;


	@FindBy(xpath = "//input[contains(@value,'Save & Add Rate')]")
	public WebElement saveandaddratebutton;


	@FindBy(xpath = "//button[contains(.,'Back')]")
	public WebElement backbutton;

	@FindBy(xpath = "//button[contains(.,'Activate')]")
	public WebElement activatebutton;

	@FindBy(xpath = "//label[@for='planUploadTypeStrYes']")
	public WebElement plantyperb;

	@FindBy(xpath = "//select[@name='carrierCode']/following-sibling::span/span[1]")
	public WebElement carrierarrowlink;

	@FindBy(name="name")
	public WebElement plannametxtbox;


	@FindBy(name="effectiveFrom")
	public WebElement effectivefromtxtbox;

	@FindBy(name = "effectiveTo")
	public WebElement effectivetotxtbox;

	@FindBy(xpath = "//select[@name='benefitBasis']/following-sibling::span/span[1]")
	public WebElement benefitsbasisarrowlink;


	@FindBy(xpath = "//li[contains(.,'Discovery')][(contains(.,'Benefits'))]")
	public WebElement discoveryLink;


	@FindBy(xpath = "//li[contains(.,'Flat $')]")
	public WebElement flatdollorlink;

	@FindBy(name="minimumCoverageAmountLevelFlatDollar_1")
	public WebElement coverageamounttxtbox;
	@FindBy(xpath = "//a[contains(.,'MEDICAL')]")
	public WebElement medicalLink;

	@FindBy(id="searchEmployers")
	public WebElement searchemployerstxtbox;

	@FindBy(xpath = "//button[@class='btn btn-primary offsetL5']")
	public WebElement searchbutton;

	@FindBy(xpath = "//button[@id='filterType']/span[@class='caret']")
	public WebElement companynamearrowLink;


	@FindBy(xpath = "//label[@for='status_employeeID']")
	public WebElement companynamerb;

	@FindBy(xpath = "//select[@name='planType']/following-sibling::span/span[1]")
	public WebElement plantypearrowLink;

	@FindBy(xpath = "//li[contains(.,'HMO')]")
	public WebElement plantypeHMOlink;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[6].doubleValue_1")
	public WebElement drugdeductableindvidualtxtbox;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[7].grpDoubleValue_1")
	public WebElement drugdeductablefamilytxtbox;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[0].doubleValue_1")
	public WebElement drugdeductablemaxindvidualtxtbox;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[1].grpDoubleValue_1")
	public WebElement drugdeductablemaxfamilytxtbox;

	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[12].stringValue']/following-sibling::span/span[1]")
	public WebElement tier1drugsarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'No Charge')][not(contains(.,'after'))]")
	public WebElement nochargeLink;


	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[0].stringValue']/following-sibling::span/span[1]")
	public WebElement primarycarearrowLink;

	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[2].stringValue']/following-sibling::span/span[1]")
	public WebElement specialvisitsarrowLink;


	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[4].stringValue']/following-sibling::span/span[1]")
	public WebElement hospialarrowLink;

	@FindBy(xpath = "//a[contains(.,'Back to Proposal Workflow')]")
	public WebElement backtoproposalworkflowLink;

	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.medicalContribution.employeeLimit__1")
	public WebElement medicaldep1txtbox;


	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.medicalContribution.dependentLimit__1")
	public WebElement medicaldepfamilytxtbox;

	@FindBy(xpath = "//input[@id='No']/..")
	public WebElement nontobacoorb;

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void manageMedicalPlan()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			function.clickUsingJavascript(managePlansLink, "Manage plan link");

			function.clickUsingJavascript(medicalLink, "medical link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Medical')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
				String futureDate="01/01/2022";
				function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(page.savebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(backtoproposalworkflowLink, "Back to proposal workflow Link");


			}

			else
			{

				function.clickUsingJavascript(addplanbutton, "add plan button");
				function.clickUsingJavascript(plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(discoveryLink, "Discovery Link");


				function.enterDataUsingwait(plannametxtbox, "Automation Medical Plan", "Automation Medical Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(plantypearrowLink, "Plan Type arrow Link");
				function.clickUsingwait(plantypeHMOlink, "HMO Link");
				function.enterDataUsingwait(drugdeductableindvidualtxtbox, "100", "100 entered");
				function.enterDataUsingwait(drugdeductablefamilytxtbox, "100", "100 entered");
				function.enterDataUsingwait(drugdeductablemaxindvidualtxtbox, "100", "100 entered");
				function.enterDataUsingwait(drugdeductablemaxfamilytxtbox, "100", "100 entered");

				function.clickUsingJavascript(tier1drugsarrowLink, "tier1 drug Link");
				function.clickUsingwait(nochargeLink, "No Charge Link");
				function.clickUsingJavascript(specialvisitsarrowLink, "Special visit Link");
				function.clickUsingwait(nochargeLink, "No Charge Link");
				function.clickUsingJavascript(hospialarrowLink, "Hospital Link");
				function.clickUsingwait(nochargeLink, "No Charge Link");
				function.clickUsingJavascript(primarycarearrowLink, "Primary Care Link");
				function.clickUsingwait(nochargeLink, "No Charge Link");

				function.clickUsingJavascript(saveandaddratebutton, "save and add rate button");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
				String futureDate="01/01/2027";
				function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(page.savebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(threedotLink, "Three dot button");
				function.clickUsingJavascript(activatebutton, "Activate button");
				function.clickUsingJavascript(yesbutton, "Yes button");
				function.clickUsingJavascript(backtoproposalworkflowLink, "Back to proposal workflow Link");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}
	public void manageBasicLifePlan()
	{

		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			function.clickUsingJavascript(managePlansLink, "Manage Plan Link");
			function.clickUsingJavascript(basiclifeLink, "Basic life Link");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[starts-with(.,'Automation Basic Plan')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(backtoproposalworkflowLink, "Back to proposal workflow Link");

			}

			else
			{

				function.clickUsingJavascript(addplanbutton, "add plan button");
				function.clickUsingJavascript(plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(discoveryLink, "Discovery Link");

				function.enterDataUsingwait(plannametxtbox, "Automation Basic Life Plan", "Automation Basic Life Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(effectivetotxtbox, "01/01/2029", "01/01/2029 end date");
				function.clickUsingJavascript(benefitsbasisarrowlink, "Benefit basis arrow Link");
				function.clickUsingwait(flatdollorlink, "Flat dollor Link");

				function.enterDataUsingwait(coverageamounttxtbox, "100", "100 entered for Coverage Amount ");
				function.enterDataUsingwait(gaurnteeissuetxtbox, "50", "50 enetered for Guaranteed Issue");
				function.enterDataUsingwait(eefromagetxtbox, "18", "From age 18 entered");
				function.enterDataUsingwait(eetoagetxtbox, "65", "To age 65 entered");
				function.enterDataUsingwait(eefactortxtbox, "30", "30 percent for factor");
				function.clickUsingJavascript(saveandaddratebutton, "Save And Add Rates");


				Thread.sleep(5000);
				function.clickUsingJavascript(page.addrates, "Add rates link");

				function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

				String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
				String futureDate="01/01/2027";
				function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(page.rateapplicablettxbox, "1000", "Rates Applicable Per ");
				function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Rates Per Month");

				function.clickUsingJavascript(page.savebutton, "Save button");
				function.clickUsingJavascript(backbutton, "back button");
				function.clickUsingJavascript(threedotLink, "Three dot button");
				function.clickUsingJavascript(activatebutton, "Activate button");
				function.clickUsingJavascript(yesbutton, "Yes button");
				function.clickUsingJavascript(backtoproposalworkflowLink, "Back to proposal workflow Link");
				Thread.sleep(5000);

			}


		} catch (Exception e) {
			e.printStackTrace();
		}





	}

	public void exitWorkFlow()
	{

		try {
			Thread.sleep(3000);
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			function.clickUsingJavascript(page.alertcrossLink, "Cross Icon");
			function.clickUsingJavascript(page.clientsLink, "Clients Link");
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}









	public void clickOnClientLink()
	{

		try {
			Thread.sleep(5000);
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			function.clickUsingJavascript(page.clientsLink, "clicents link");
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void impersonateEmployeePage(String companyName)
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			function.enterDataUsingwait(page.searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			function.clickUsingJavascript(page.giveActBehalfEmployerLink, "Act on the behalf of Employer Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(page.eemainMenuLink, " Employee Link");

		} catch (Exception e) {

			e.printStackTrace();
		}



	}

	public void sendRegistrationLinkForEE()
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

           Thread.sleep(17000);
			function.clickUsingJavascript(threedotLink, " Three dot Link");
			function.clickUsingJavascript(sendregistrationLink, " Send Registar Link");
			function.clickUsingJavascript(page.yesbtn, " Employee Link");




		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void impersonateEmployeePageByEmail(String email)
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			function.clickUsingJavascript(page.filtertypearrowLink, "Filter type arrow");
			function.clickUsingJavascript(page.emailidrb, "Email id radio button");



			function.enterDataUsingwait(page.searchemployers_txtbox, email, "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[contains(.,'"+email+"')]]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			function.clickUsingJavascript(page.giveActBehalfEmployerLink, "Act on the behalf of Employer Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(page.eemainMenuLink, " Employee Link");

		} catch (Exception e) {

			e.printStackTrace();
		}



	}


	public void impersonateERToEmployeePage(String eeName)
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			Thread.sleep(5000);
			function.clickUsingJavascript(page.eemainMenuLink, "employee main menu link");
			Thread.sleep(3000);
			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[contains(.,'"+eeName+"')]]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(3000);

			WebElement element=driver.findElement(By.xpath("//li/button[contains(text(),'Act on behalf of the employee')][contains(@ng-click,'"+eeName+"')]"));

			function.clickUsingwait(element, "Act on the behalf of Employee Link");
			function.clickUsingJavascript(page.confirmBtn, "confirm Button");
			Thread.sleep(7000);

		} catch (Exception e) {

			e.printStackTrace();
		}



	}

	public void searchEmployer(String eeName)
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			String companyName=eeName.replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(page.searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr/td/a/span[text()='"+companyName+"']")).click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void searchEmployerbyCompanyName(String erName)
	{

		try {

			function.clickUsingJavascript(companynamearrowLink, "company Name arrow Link");
			function.clickUsingJavascript(companynamerb, "company Name Radio button");
			function.enterDataUsingwait(searchemployerstxtbox, erName, "employer name searched");
			function.clickUsingJavascript(searchbutton, "search button");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void createProposalwithBasicLifePlan(String Environment)
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			String er=Reusables.DevPropReader("EmployerUserName", Environment);
			// function.clickUsingJavascript(page.clientLink, "Client Link");
			// searchEmployerbyCompanyName(er.trim().replace("employer", "").replace("@mailinator.com", ""));
			Thread.sleep(3000);
			//  WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+er.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			// function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(page.createproposal, "Create Proposal");
			manageBasicLifePlan();
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.skipandcontinuebutton, "Skip And Continue button");
			String date= ApplicationCommonFunction.getCurrentSystemDate();
			String currentplusoneweek=function.cuurrentDatePlusSevenDays();
			function.scrollIntoElement(page.midnighttxtbox, "");
			function.enterDataUsingwait(page.openenrollmentperiodtxtbox, date, "Current Day Date");
			function.enterDataUsingwait(page.midnighttxtbox, currentplusoneweek, "Current Day Date");

			function.clickUsingJavascript(healthallcb, "Health All checkbox");
			function.clickUsingJavascript(supplimentalallcb, "Supplement All checkbox");
			function.clickUsingJavascript(taxandsavingsallcb, "Tax and savings All checkbox");
			function.clickUsingJavascript(lifeDisabilityallcb, "Life disability All checkbox");
			function.clickUsingJavascript(basiclifeallcb, "basic lifecheckbox");			  
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(page.searchbox, "");
			function.enterAndPressEnterUsingAction(page.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(page.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(page.nextbutton, "Next button");

			int buttonsize=driver.findElements(By.xpath("//button[contains(.,'Continue with existing package')]")).size();

			if(buttonsize>0)
			{
				driver.findElement(By.xpath("//button[contains(.,'Continue with existing package')]")).click();
			}
			Thread.sleep(7000);
			function.clickUsingJavascript(page.finalizebutton, "Finalize button");
			Thread.sleep(7000);
			function.clickUsingJavascript(page.sharewithemployerbutton, "Share with employer button");
			Thread.sleep(7000);
			WebElement notifyelement=driver.findElement(By.xpath("//p/span[contains(text(),'"+er.replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.isElementPresent(notifyelement, "Verified ER company name");
			function.isElementPresent(notifyelement, "Notify Client text");
			function.clickUsingJavascript(page.notifyemployerbutton, "Notify employer button");
			function.clickUsingJavascript(page.notifyemployerbutton, "Notify employer button");
			Thread.sleep(7000);
			function.isElementPresent(page.congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(page.sharedmessagetxt, "Your package has now been shared with your client! text");









		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void createProposalwithMedicalPlanPlan(String Environment)
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			String er=Reusables.DevPropReader("EmployerUserName", Environment);
			// function.clickUsingJavascript(page.clientLink, "Client Link");
			Thread.sleep(5000);
			// WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+er.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			//  function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(page.createproposal, "Create Proposal");
			manageMedicalPlan();
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.skipandcontinuebutton, "Skip And Continue button");
			String date= ApplicationCommonFunction.getCurrentSystemDate();
			String currentplusoneweek=function.cuurrentDatePlusSevenDays();
			function.scrollIntoElement(page.midnighttxtbox, "");
			function.enterDataUsingwait(page.openenrollmentperiodtxtbox, date, "Current Day Date");
			function.enterDataUsingwait(page.midnighttxtbox, currentplusoneweek, "Current Day Date");
			function.clickUsingJavascript(healthallcb, "Health All checkbox");
			function.clickUsingJavascript(supplimentalallcb, "Supplement All checkbox");
			function.clickUsingJavascript(taxandsavingsallcb, "Tax and savings All checkbox");
			function.clickUsingJavascript(lifeDisabilityallcb, "Life disability All checkbox");
			function.clickUsingJavascript(medicalallcb, "Medical checkbox");			  
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(5000);
			function.scrollIntoElement(medicaldepfamilytxtbox, "");
			function.enterDataUsingwait(page.medicaldependent1plantxtbox, "0", "medical contribution");
			function.enterDataUsingwait(page.medicaldependent1p2antxtbox, "0", "medical contribution");
			function.clickUsingJavascript(page.nextbutton, "Next button");
			function.clickUsingJavascript(page.gotitbutton, "Got it button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(page.searchbox, "");
			function.enterAndPressEnterUsingAction(page.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(page.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(page.nextbutton, "Next button");
			int buttonsize=driver.findElements(By.xpath("//button[contains(.,'Continue with existing package')]")).size();
			if(buttonsize>0)
			{
				driver.findElement(By.xpath("//button[contains(.,'Continue with existing package')]")).click();
			}
			Thread.sleep(5000);
			function.clickUsingJavascript(page.finalizebutton, "Finalize button");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.sharewithemployerbutton, "Share with employer button");
			WebElement notifyelement=driver.findElement(By.xpath("//p/span[contains(text(),'"+er.replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.isElementPresent(notifyelement, "Verified ER company name");
			function.isElementPresent(notifyelement, "Notify Client text");
			function.clickUsingJavascript(page.notifyemployerbutton, "Notify employer button");
			function.clickUsingJavascript(page.notifyemployerbutton, "Notify employer button");
			function.isElementPresent(page.congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(page.sharedmessagetxt, "Your package has now been shared with your client! text");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void verifyProposalbyERLogin()
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


			function.clickUsingJavascript(page.viewproposalLink, "View Proposal link");
			function.scrollIntoElement(page.acceptproposalbutton, "");	
			function.clickUsingJavascript(page.acceptproposalbutton, "Accept Proposal button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.sharewithemployeebutton, "Share with employee button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.gotitbutton, "Got it button");
			//function.enterDataUsingwait(page.custommessagetextare, "This is Autoamted Proposal Message", "Custom message entered");
			function.clickUsingJavascript(page.notifyemployeebutton, "Notify employees  button");
			function.clickUsingJavascript(page.notifyemployeebutton, "Notify employees  button");
			Thread.sleep(5000);
			function.isElementPresent(page.congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(page.sharedEEmessagetxt, "You have successfully created the benefits package. text");


		} catch (Exception e) {
			e.printStackTrace();
		} 

	}


	public void verifyProposalbyEE()
	{


		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			Thread.sleep(7000);
			function.clickUsingJavascript(page.mybenefitlink, "My Benefits Link");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(nontobacoorb, "Non Tobacoo radio button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");

			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");

			function.clickUsingJavascript(page.continueenrollmentbutton, "Continue Enrollment button");
			function.clickUsingJavascript(page.continuebutton, "Continue button");
			function.clickUsingJavascript(page.maritalstatusdd, "Marital status");
			function.clickUsingwait(page.maridvalue, "Marital status");

			int number=function.generateRandomNumber();
			if(!(String.valueOf(number).length()==4))
			{

				String updatedvalue= String.valueOf(number)+1;
				number=Integer.parseInt(updatedvalue);

			}
			function.enterDataUsingwait(page.erssn1txtbox, "111", "Enter SSN1 txtbox");
			function.enterDataUsingwait(page.erssn2txtbox, "22", "Enter SSN1 txtbox");
			function.enterDataUsingwait(page.erssn3txtbox, String.valueOf(number), "Enter SSN1 txtbox");

			function.clickUsingwait(page.saveandcontinuebutton, "Save And continue button");
			Thread.sleep(3000);

			function.clickUsingwait(page.saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(page.yesBtn, "Yes Button");
			/*
	          Actions ac=new Actions(driver);
	          ac.moveToElement(page.signaturedatalink).sendKeys(Keys.ENTER).click(page.signaturedatalink).build().perform();
	          function.clickUsingwait(page.saveandcontinuebutton, "Save And continue button");
			 */
			Actions ac1=new Actions(driver);
			ac1.moveToElement(page.signaturedatalink).sendKeys(Keys.ENTER).click(page.signaturedatalink).build().perform();
			function.clickUsingJavascript(page.submitbutton, "Submit Application");

			function.isElementPresent(page.electronicconsenttxt, "Electronic Form Consent");
			function.clickUsingJavascript(page.acceptbtn, "Accept button");

			function.isElementPresent(page.congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(page.eesubmitcongratestxt, "That's it. You've made your healthcare coverage decisions for the coming year.");



		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void validatePublishedStatus()
	{

		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			Thread.sleep(720000);
			function.clickUsingJavascript(page.clientLink, "Client Link");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			int size= driver.findElements(By.xpath(" //tr[td[contains(.,'Sent For Approval')]]/td[contains(.,'"+date+"')]")).size();
			if(size==2)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Published proposal creation and start date ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify Published  and proposal creation and start date ", ExtentColor.RED));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void changeproposalBackDate(String Environment)
	{


		try {

			String proposaId=driver.findElement(By.xpath("(//tr/td/a)[1]")).getText();
			String query="DO $$ \r\n"
					+ "declare\r\n"
					+ "	v_setupId VARCHAR(100) := '"+proposaId+"';\r\n"
					+ "	v_days INTEGER := 30;\r\n"
					+ "	setup RECORD;\r\n"
					+ "begin\r\n"
					+ "   \r\n"
					+ " update Employee_Family_Member set date_of_birth=date_of_birth-INTERVAL '1 days'*v_days\r\n"
					+ " where id in (\r\n"
					+ "	Select Efm.id From Employee_Family_Member Efm\r\n"
					+ "	join applicant app on (app.member_id=efm.family_member_identifier)\r\n"
					+ "	join enrollment e on (app.enrollment_id=e.id)\r\n"
					+ "	where app.RELATIONSHIP_ID <> 1\r\n"
					+ "	and e.enrollment_setup_id=v_setupId \r\n"
					+ " )\r\n"
					+ " and date_of_birth is not null;\r\n"
					+ " \r\n"
					+ " update Employee set date_of_birth=date_of_birth-INTERVAL '1 days'*v_days\r\n"
					+ " where id in (\r\n"
					+ "	Select ee.id From Employee ee\r\n"
					+ "	join applicant app on (app.member_id=ee.employee_code)\r\n"
					+ "	join enrollment e on (app.enrollment_id=e.id)\r\n"
					+ "	where app.RELATIONSHIP_ID = 1\r\n"
					+ "	and e.enrollment_setup_id=v_setupId\r\n"
					+ " )\r\n"
					+ " and date_of_birth is not null;\r\n"
					+ " \r\n"
					+ " update Employee set date_of_hire=date_of_hire-INTERVAL '1 days'*v_days\r\n"
					+ " where id in(  \r\n"
					+ "	select ee1.id from enrollment_setup setup1\r\n"
					+ "	join enrollment_setup_segment setup_segment1 on (setup1.id=setup_segment1.enrollment_setup_id)\r\n"
					+ "	join employee_summary es1 on (es1.enrl_setup_sgmt_id=setup_segment1.id)\r\n"
					+ "	join employee ee1 on (ee1.employee_code=es1.employee_code)\r\n"
					+ "	where setup1.enrollment_setup_identifier = v_setupId\r\n"
					+ ");\r\n"
					+ "\r\n"
					+ " update Employee set COVERAGE_END_DATE=COVERAGE_END_DATE-INTERVAL '1 days'*v_days\r\n"
					+ " where COVERAGE_END_DATE is not null \r\n"
					+ " and id in(  \r\n"
					+ "	select ee1.id from enrollment_setup setup1\r\n"
					+ "	join enrollment_setup_segment setup_segment1 on (setup1.id=setup_segment1.enrollment_setup_id)\r\n"
					+ "	join employee_summary es1 on (es1.enrl_setup_sgmt_id=setup_segment1.id)\r\n"
					+ "	join employee ee1 on (ee1.employee_code=es1.employee_code)\r\n"
					+ "	where setup1.enrollment_setup_identifier = v_setupId\r\n"
					+ ");\r\n"
					+ "\r\n"
					+ " update employee_salary_detail  set effective_date=effective_date-INTERVAL '1 days'*v_days\r\n"
					+ " where employee_id in(  \r\n"
					+ "	select ee1.id from enrollment_setup setup1\r\n"
					+ "	join enrollment_setup_segment setup_segment1 on (setup1.id=setup_segment1.enrollment_setup_id)\r\n"
					+ "	join employee_summary es1 on (es1.enrl_setup_sgmt_id=setup_segment1.id)\r\n"
					+ "	join employee ee1 on (ee1.employee_code=es1.employee_code)\r\n"
					+ "	where setup1.enrollment_setup_identifier = v_setupId\r\n"
					+ ");\r\n"
					+ "\r\n"
					+ "update job_history set effective_date=effective_date-INTERVAL '1 days'*v_days\r\n"
					+ " where EFFECTIVE_DATE is not null\r\n"
					+ " and employee_code in (\r\n"
					+ "	Select ee.employee_code From Employee ee\r\n"
					+ "	join applicant app on (app.member_id=ee.employee_code)\r\n"
					+ "	join enrollment e on (app.enrollment_id=e.id)\r\n"
					+ "	where app.RELATIONSHIP_ID = 1\r\n"
					+ "	and e.enrollment_setup_id=v_setupId\r\n"
					+ " );\r\n"
					+ " \r\n"
					+ " update address_history set effective_date=effective_date-INTERVAL '1 days'*v_days\r\n"
					+ " where EFFECTIVE_DATE is not null\r\n"
					+ " and employee_code in (\r\n"
					+ "	Select ee.employee_code From Employee ee\r\n"
					+ "	join applicant app on (app.member_id=ee.employee_code)\r\n"
					+ "	join enrollment e on (app.enrollment_id=e.id)\r\n"
					+ "	where app.RELATIONSHIP_ID = 1\r\n"
					+ "	and e.enrollment_setup_id=v_setupId\r\n"
					+ " );\r\n"
					+ " \r\n"
					+ "update EMPLOYER_PAYROLL_INFO set START_DATE = START_DATE-INTERVAL '1 days'*v_days\r\n"
					+ "where EMPLOYER_ORG_EIN in (\r\n"
					+ "	select eo.ein from enrollment_setup es\r\n"
					+ "	join employer_organization eo on (es.employer_organization_id=eo.id)\r\n"
					+ "	where ES.ENROLLMENT_SETUP_IDENTIFIER=v_setupId\r\n"
					+ ");\r\n"
					+ "\r\n"
					+ "update PAYROLL_DATES set PAYROLL_DATE = PAYROLL_DATE-INTERVAL '1 days'*v_days\r\n"
					+ ",CUTOFF_DATE=CUTOFF_DATE-INTERVAL '1 days'*v_days\r\n"
					+ ", PAY_PERIOD_START_DATE=PAY_PERIOD_START_DATE-INTERVAL '1 days'*v_days\r\n"
					+ ", PAY_PERIOD_END_DATE=PAY_PERIOD_END_DATE-INTERVAL '1 days'*v_days\r\n"
					+ "where EMPLOYER_PAYROLL_INFO_ID in (\r\n"
					+ "	select epi.id from enrollment_setup es\r\n"
					+ "	join employer_organization eo on (es.employer_organization_id=eo.id)\r\n"
					+ "	join EMPLOYER_PAYROLL_INFO epi on (epi.EMPLOYER_ORG_EIN=eo.ein )\r\n"
					+ "	where ES.ENROLLMENT_SETUP_IDENTIFIER=v_setupId\r\n"
					+ ");\r\n"
					+ "\r\n"
					+ "for setup in (\r\n"
					+ "	select Enrollment_Setup_Identifier from enrollment_setup where Employer_Organization_Id in (\r\n"
					+ "		Select Employer_Organization_Id From Enrollment_Setup Where Enrollment_Setup_Identifier=v_setupId\r\n"
					+ "	)\r\n"
					+ "	and status not in (3,4)\r\n"
					+ ")\r\n"
					+ " \r\n"
					+ "loop\r\n"
					+ "	CALL Backdate_For_Testing(setup.Enrollment_Setup_Identifier, v_days);\r\n"
					+ "end loop;\r\n"
					+ "\r\n"
					+ " commit; \r\n"
					+ "end $$;";
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			DBUtils.executeProcedure(query);
			Thread.sleep(600000);
            driver.navigate().refresh();
			function.clickUsingJavascript(threedotLink, "three dot link");
			function.clickUsingJavascript(approvebenefitpackagebutton, "Approve benefit package link");
			function.clickUsingJavascript(yesbutton, "yes button");
			function.clickUsingJavascript(okbutton, "ok button");


		} catch (Exception e) {
			e.printStackTrace();

		}

	}



	public void addEEManually(int index,String xlsName,String sheetName,int emailIdIndexInSheet)
	{

		try {
			function.clickUsingJavascript(eemainMenuLink, "Employee Main menu Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName,sheetName);
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			int randomNumber=function.generateRandomNumber();
			Thread.sleep(3000);
			function.clickUsingJavascript(page.addEEPlusIcon, "Add Employee Plus Icon");

			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");
			String lastname="employee"+String.valueOf(randomNumber);
			function.enterData(page.firstNametxtbox, "uzio", "First Name");
			function.enterData(page.lastNametxtbox, lastname, "Last Name");
			Thread.sleep(3000);
			function.enterData(page.employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.malerb, "Male radio button");

			String eeid="uzio"+lastname+"@harakirimail.com";
			function.enterData(page.emailidtxtbox, eeid, "Employee email id");
			function.clickUsingJavascript(page.continuebtn, "Continue  button");
			function.enterData(page.eecodetxtbox, "EEID"+randomNumber, "Employee ID");
			Thread.sleep(3000);
			function.enterData(page.dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
			Thread.sleep(3000);
			function.scrollIntoElement(page.payfrequencyarrowLink, "");
			function.clickUsingJavascript(page.payfrequencyarrowLink, "Pay Frequency Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.biweeklypayfrequencyLink, "Bi-Weekly Pay frequency");


			function.clickUsingJavascript(page.employmentype1arrowlink, "Employement type arrow link");
			Thread.sleep(3000);
			function.clickUsingwait(page.fulltimelink, "Full time Link");


			function.clickUsingJavascript(page.paytpearrowlink, "Pay type arrow Link");

			function.clickUsingwait(page.salariedpaytypeLink, "Salaried Link");

			function.enterData(page.employeeannuualsalarytxtbox, map.get("Annual Salary").get(index), "Employee Salary");

			function.clickUsingJavascript(page.classarrowLink, "class arrow link");
			function.clickUsingwait(page.defaultvalue, "default selected");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.continuebtn, "Continue  button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.continuebtn, "Continue  button");
			Thread.sleep(5000);
			/*
			   function.clickUsingJavascript(page.adddependentbutton, "Add Dependent  button");
			   function.clickUsingJavascript(page.relationshiparrow, "Relationship member arrow");
			   function.clickUsingwait(page.childvaluedd, "Child selected from dropdown");
			   function.enterData(page.memeberfirstname, map.get("memberfirstname").get(index), "First name");
			   function.enterData(page.memberlastname, map.get("memberlastname").get(index), "Last name");
			   function.enterData(page.memeberdob, map.get("memberdob").get(index), "DOB");
			   function.clickUsingJavascript(page.membermalegender, "Male radio button");
			   function.clickUsingJavascript(page.addmemebrbutton, "Add  button");
			 */
			function.clickUsingJavascript(page.continuebtn, "Continue  button");
			Thread.sleep(5000);
			function.enterData(page.addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
			function.enterData(page.addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
			function.scrollIntoElement(page.ziptxtbox, "");
			function.enterData(page.citytxtbox, map.get("City").get(index), "City");
			Thread.sleep(3000);
			function.enterData(page.ziptxtbox, map.get("Zip Code").get(index), "Zip code");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.countyeearrowLink, "County arrow Link");
			Thread.sleep(5000);
			WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
			function.clickUsingwait(county, "county Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.statearrowLink, "State arrow Link");
			Thread.sleep(5000);
			WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
			function.clickUsingwait(state, "State Link");
			function.clickUsingJavascript(page.continuebtn, "Continue  button");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
			Thread.sleep(5000);
			function.clickUsingJavascript(eemainMenuLink, "Employee Main menu Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[text()='"+eeid.replace("@harakirimail.com", "").replace("uzio", "uzio ")+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(7000);
			function.clickUsingJavascript(page.sendRegistrationLink, "Send Registration Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.yesBtn, "Yes Button");
			Thread.sleep(3000);
			ExcelUtils.setExcelSingleCellValue("ProposalPayrollData", sheetName,index+1, emailIdIndexInSheet, eeid);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}













}

