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
import uzio.phix.utilities.ExcelUtils;


public class ManagePlanPage extends BaseTestClass {

	@FindBy(xpath = "//a[contains(@href,'clients')]")
	public WebElement clientsLink;

	@FindBy(xpath = "//a[contains(text(),'SHORT TERM DISABILITY BUY-UP')]")
	public WebElement stdbuyuplplanLink;

	@FindBy(xpath = "//a[contains(text(),'LONG TERM DISABILITY BUY-UP')]")
	public WebElement ltdbuyuplplanLink;


	@FindBy(xpath = "//a[contains(text(),'IDENTITY PROTECTION')]")
	public WebElement identityProtectionplanLink;

	@FindBy(xpath = "//a[contains(text(),'LEGAL')]")
	public WebElement legalplanLink;


	@FindBy(xpath ="//a[contains(.,'Manage Plans')]")
	public WebElement manageplansLink;

	@FindBy(xpath ="//a[contains(.,'Classes')]")
	public WebElement manageclassLink;

	@FindBy(xpath = "//a[contains(.,'MEDICAL')]")
	public WebElement medicalplanLink;

	@FindBy(xpath = "//a[contains(.,'DENTAL')]")
	public WebElement dentalplanLink;

	@FindBy(xpath = "//a[contains(.,'VISION')]")
	public WebElement visionplanLink;

	@FindBy(xpath = "//a[contains(.,'CRITICAL ILLNESS')]")
	public WebElement criticalillnessLink;

	@FindBy(xpath = "//a[contains(.,'ACCIDENT INSURANCE')]")
	public WebElement accidentinsuranceLink;


	@FindBy(xpath = "//a[contains(.,'CANCER INSURANCE')]")
	public WebElement cancerinsuranceLink;

	@FindBy(xpath = "//a[contains(.,'HOSPITAL INDEMNITY')]")
	public WebElement hospitalIndemnityLink;

	@FindBy(xpath = "//a[contains(.,'BASIC LIFE')]")
	public WebElement basiclifeLink;

	@FindBy(xpath = "//a[contains(.,'VOLUNTARY LIFE')]")
	public WebElement voluntarylifeLink;

	@FindBy(xpath = "//a[contains(.,'VOLUNTARY AD&D')]")
	public WebElement voluntaryADDLink;


	@FindBy(xpath = "//a[contains(.,'EMPLOYER-PAID SHORT TERM DISABILITY')]")
	public WebElement employerpaidshorttermLink;

	@FindBy(xpath = "//a[contains(.,'EMPLOYER-PAID LONG TERM DISABILITY')]")
	public WebElement employerpaidlongtermLink;


	@FindBy(xpath = "//a[contains(.,'VOLUNTARY LONG TERM DISABILITY')]")
	public WebElement voluntarylongtermLink;


	@FindBy(xpath = "//a[contains(.,'VOLUNTARY SHORT TERM DISABILITY')]")
	public WebElement voluntaryshorttermLink;


	@FindBy(xpath = "//span[@id='selectIssuer-button']/span[1]")
	public WebElement customplanlink;

	@FindBy(xpath = "//li[contains(.,'Shelf')]")
	public WebElement shelflink;

	@FindBy(xpath = "//span[contains(.,'Search by')]/following-sibling::span")
	public WebElement searchbyarrowlink;

	@FindBy(xpath = "//label[input[@id='filter1']]")
	public WebElement plannamerb;

	@FindBy(name="search")
	public WebElement searchtxtbox;


	@FindBy(xpath = "//button[span[contains(@class,'glyphicon glyphicon-search')]]")
	public WebElement searchfilterbutton;

	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotlink;

	@FindBy(xpath = "//a[contains(.,'Manage Rates')]")
	public WebElement managerateslink;


	@FindBy(xpath = "//span[@id='selectStrategy-button']/span[1]")
	public WebElement selectcategoryLink;


	@FindBy(xpath = "//li[contains(.,'Tiered')][not(contains(.,'Age'))]")
	public WebElement tieredlink;

	@FindBy(xpath = "//li[contains(.,'Age Banded')][not(contains(.,'Tiered'))]")
	public WebElement ageBandedlink;



	@FindBy(xpath = "//li[contains(.,'Tiered')][(contains(.,'Age'))]")
	public WebElement agetieredbandedlink;

	@FindBy(xpath = "//a[contains(.,'Add Rates')]")
	public WebElement addrates;


	@FindBy(xpath = "//input[@id='effectiveDate']")
	public WebElement effectivedatetxtbox;


	@FindBy(name = "communityRateDTOs[0].expirationDate")
	public WebElement expiredatetxtbox;


	@FindBy(name="communityRateDTOs[0].individualPremium_1")
	public WebElement eettxbox;


	@FindBy(name="communityRateDTOs[0].coupleAndMoreThanTwoDepPremium_1")
	public WebElement familytxtbox;

	@FindBy(xpath = "//input[contains(@value,'Save')]")
	public WebElement plansavebutton;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement ratesavebutton;


	@FindAll({

		@FindBy(xpath = "//input[@value='Save']"),
		@FindBy(xpath = "//button[contains(.,'Save')]")

	})

	public WebElement savebutton;

	@FindBy(xpath = "//button[contains(.,'Back')]")
	public WebElement backbutton;


	@FindBy(xpath = "//li[starts-with(.,'Age Banded')]")
	public WebElement agebandedLink;


	@FindBy(xpath = "//button[contains(.,'Enter Manually')]")
	public WebElement entermanuallybutton;


	@FindBy(name="effectiveFrom")
	public WebElement effectivefromtxtbox;


	@FindBy(name="effectiveTo")
	public WebElement expirationdatetxtbox;

	@FindBy(xpath = "//select[@name='tobacco']/following-sibling::span/span[1]")
	public WebElement tobaccoarrowLink;


	@FindBy(xpath = "//li[contains(.,'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//select[@name='ratesFor_0']/following-sibling::span/span[1]")
	public WebElement rateEEdd;


	@FindBy(xpath = "//div[contains(text(),'Employee')]")
	public WebElement eeratelink;

	@FindBy(name="ageBandFrom_0")
	public WebElement agebandstarttxtbox;

	@FindBy(name="ageBandTo_0")
	public WebElement agebandendtxtbox;


	@FindBy(name="rateApplicable_0_1")
	public WebElement rateapplicablettxbox;


	@FindBy(name="ratePerMonthTabbaccoRate_0_1")
	public WebElement ratetobacoopermonthapplicabletxtbox;

	@FindBy(name="ratePerMonthNonTabbaccoRate_0_1")
	public WebElement nontobaccopermonthtxtbox;


	@FindBy(name="ratePerMonthNonTabbaccoRate_1_1")
	public WebElement eeandspousetxtbox;

	@FindBy(name="ratePerMonthNonTabbaccoRate_2_1")
	public WebElement eeandchildrentxtbox;

	@FindBy(name="ratePerMonthNonTabbaccoRate_3_1")
	public WebElement accidentinsurancefamilytxtbox;

	@FindBy(xpath = "//select[@name='strategy']/following-sibling::span/span[1]")
	public WebElement strategylink;

	@FindBy(xpath = "//li[contains(.,'Tiered')][not(contains(.,'Age'))]")
	public WebElement tieredLink;


	@FindBy(xpath = "//button[contains(.,'Create New Class')]")
	public WebElement createnewclassesbutton;

	@FindBy(xpath = "//input[@id='SegmentNameEE']")
	public WebElement nameclassttxbox;

	@FindBy(xpath = "//label[@for='Department']")
	public WebElement departmentcb;

	@FindBy(xpath = "//select[@name='departmentCriterias']/following-sibling::div/button/span/following-sibling::div")
	public WebElement departmentarrowlink;

	@FindBy(xpath = "//label[input[@name='selectItemdepartmentCriterias']]")
	public WebElement departmentdropdowncb;

	@FindBy(xpath = "//button[contains(.,'Create Class')]")
	public WebElement createclassbutton;

	@FindBy(xpath = "//select[@name='contributionBy']/following-sibling::span/span[1]")
	public WebElement contributeyByarrowlink;

	@FindBy(xpath = "//select[@name='approvalRequired']/following-sibling::span/span[1]")
	public WebElement carrierapprovalarrowLink;

	@FindBy(xpath = "//select[@name='planType']/following-sibling::span/span[1]")
	public WebElement plantypearrowLink;


	@FindBy(xpath = "//li[contains(.,'PPO')]")
	public WebElement PPOLink;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[6].doubleValue_1")
	public WebElement annualmedicalindividualtxtbox;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[7].grpDoubleValue_1")
	public WebElement annualmedicalfamilytxtbox;


	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[0].doubleValue_1")
	public WebElement annualmedicalmaximumtxtindbox;

	@FindBy(name="planCSRVariationTypes[0].planCostSharingDatas[1].grpDoubleValue_1")
	public WebElement annualmedicalmaximumfamilytxtbox;



	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[0].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement primaryphysiciancarevisitarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(.,'No Charge')][not(contains(.,'after'))]")
	public WebElement nochargeLink;

	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[1].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement coInsuranceprimaryphysiciancarevisitarrowLink;


	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[2].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement specialistVisitCopayarrowLink;

	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[3].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement coInsurancespecialistVisitCopayarrowLink;



	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[4].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement hospitalInpatientcopayLink;


	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[5].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement hospitalInpatientcoInsuranceLink;



	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[12].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement tier1drugscopayLink;


	@FindBy(xpath = "//select[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[13].stringValue']/following-sibling::span[1]/span[1]")
	public WebElement tier1drugscoInsuranceLink;

	@FindBy(xpath = "//select[@name='planAttributes.annualMaximumBenefitKey']/following-sibling::span/span[1]")
	public WebElement annualMaximumBenefitarrowLink;


	@FindBy(name="planAttributes.annualMaximumBenefit_1")
	public WebElement dolloramounttxtbox;	


	@FindBy(xpath = "//ul[@aria-hidden='false']/li[contains(text(),'$x')]")
	public WebElement dollorlink;

	@FindBy(xpath = "//select[@id='employeeBenefitBasis']/following-sibling::span[1]/span[1]")
	public WebElement benefitbasisarrowLink;

	@FindBy(xpath = "//select[@id='benefitBasis']/following-sibling::span[1]/span[1]")
	public WebElement basicbenefitbasisarrowLink;

	@FindBy(name="employeeMinimumCoverageAmountLevelFlatDollar_1")
	public WebElement coverageamountflatdollortxtbox;

	@FindBy(name="employeeguaranteedIssue_1")
	public WebElement guarnteeissuetxtbox;

	@FindBy(name="minimumCoverageAmountLevelFlatDollar_1")
	public WebElement basiccoverageamountflatdollortxtbox;

	@FindBy(name="employeeMinimumCoverageAmountLevelFlatDollar_1")
	public WebElement eebasiccoverageamountflatdollortxtbox;

	@FindBy(name="guaranteeIssue_1")
	public WebElement basicguarnteeissuetxtbox;

	@FindBy(name="employeeAgeFrom_0")
	public WebElement agefromtxtbox;


	@FindBy(name="employeeAgeTo_0")
	public WebElement agetotxtbox;


	@FindBy(name="employeeFactor_0_1")
	public WebElement employeefactortxtbox;

	@FindBy(name="benefit_1")
	public WebElement benefitamounttxtbox;

	@FindBy(name="benefitPeriod")
	public WebElement benefitperiodtxtbox;


	@FindBy(name="eliminationPeriod")
	public WebElement eliminationperiodtxtbox;


	@FindBy(xpath = "//select[@name='buyupoption']/following-sibling::span[1]/span[1]")
	public WebElement buyoptionarrowLink;


	@FindBy(xpath = "//li[contains(.,'Yes')]")
	public WebElement buyoptionYesLink;
	ApplicationCommonFunction function=new ApplicationCommonFunction();



	public void accidentinsurancePlan(String planName)
	{



		try {


			function.clickUsingJavascript(customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(shelflink, "Shelf link");
			function.clickUsingJavascript(searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(plannamerb, "Plan radio");
			function.enterDataUsingwait(searchtxtbox, planName, "search textbox");
			function.clickUsingJavascript(searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(threedotlink, "three dot link");
			function.clickUsingJavascript(managerateslink, "Manage Rate link");
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
			String futureDate=map.get("endDate").get(0);
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


			function.clickUsingJavascript(strategylink, "Strategy link");
			function.clickUsingJavascript(tieredLink, "Tiered link");

			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

			function.clickUsingJavascript(plansavebutton, "Save button");


			WebElement element= driver.findElement(By.xpath("//tr[td[contains(.,'"+currentdate+"')]][td[contains(.,'"+futureDate+"')]][td[contains(.,'Tiered')]]"));
			function.isElementPresent(element, "Accident Insurance");


			function.isElementPresent(threedotlink, "three dot link");	




		} catch (Exception e) {
			e.printStackTrace();
		}
	}













	public void createClass(String er)
	{


		try {
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			function.clickUsingJavascript(clientsLink, "Client Link");
			function.enterDataUsingwait(page.searchemployers_txtbox, er.replace("employer", "").replace("@mailinator.com", ""), "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			ApplicationCommonFunction.waitForElement(3);
			driver.findElement(By.xpath("//a[contains(.,'"+er.replace("employer", "").replace("@mailinator.com", "")+"')]")).click();
			function.clickUsingJavascript(manageclassLink, "Manage Classes Link");
			function.clickUsingJavascript(createnewclassesbutton, "create new class button ");
			ApplicationCommonFunction.waitForElement(7);
			function.enterDataUsingwait(nameclassttxbox, "Class A", "Class A");
			function.clickUsingJavascript(departmentcb, "Department checkbox ");
			function.clickUsingJavascript(departmentarrowlink, "Department arrow link");
			function.clickUsingJavascript(departmentdropdowncb, "Department");
			ApplicationCommonFunction.waitForElement(7);
			function.clickUsingJavascript(createclassbutton, "Create class button");			  
			ApplicationCommonFunction.waitForElement(7);


		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void managePlanLink(String ee)
	{


		try {
			NewERCreationPage page = PageFactory.initElements(driver, NewERCreationPage.class);
			function.clickUsingJavascript(clientsLink, "Client Link");
			function.enterOnlyData(page.searchemployers_txtbox, ee.replace("employer", "").replace("@mailinator.com", ""), "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			ApplicationCommonFunction.waitForElement(7);
			driver.findElement(By.xpath("//a[contains(.,'"+ee.replace("employer", "").replace("@mailinator.com", "")+"')]")).click();
			function.clickUsingJavascript(manageplansLink, "Manage Plans Link");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void managePlanScenario(String ee,String planName)
	{

		try {
			NewERCreationPage page = PageFactory.initElements(driver, NewERCreationPage.class);
			function.clickUsingJavascript(clientsLink, "Client Link");
			ApplicationCommonFunction.waitForElement(5);
			driver.findElement(By.id("searchEmployers")).sendKeys(ee.replace("employer", "").replace("@mailinator.com", ""));
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			ApplicationCommonFunction.waitForElement(5);
			driver.findElement(By.xpath("//a[contains(.,'"+ee.replace("employer", "").replace("@mailinator.com", "")+"')]")).click();

			function.clickUsingJavascript(manageplansLink, "Manage Plans Link");

			manageRate("Automation Medical");
			function.clickUsingJavascript(dentalplanLink, "Dental Plan Link");
			manageRate("Automation Dental");
			function.clickUsingJavascript(visionplanLink, "Vision Plan Link");
			manageRate("Automation Vision");


			function.clickUsingJavascript(criticalillnessLink, "Critical Illness Plan Link");
			manageRateForCriticalIllness("Automation Critical");

			function.clickUsingJavascript(accidentinsuranceLink, "Accident insurance Plan Link");
			accidentinsurancePlan("Automation Accident");

			function.clickUsingJavascript(cancerinsuranceLink, "Cancer Insurance Link");
			accidentinsurancePlan("Automation Cancer");

			function.clickUsingJavascript(hospitalIndemnityLink, "Hospital Indemnity Link");
			accidentinsurancePlan("Automation Hospital");

			function.clickUsingJavascript(basiclifeLink, "Basic Life AD&D link");

			manageRateForBasicLife("Automation Basic");

			function.clickUsingJavascript(voluntarylifeLink, "Voluntary Life link");
			manageRateForCriticalIllness("Automation Voluntary");

			function.clickUsingJavascript(voluntaryADDLink, "Voluntary AD&D link");
			manageRateForCriticalIllness("Automation Voluntary");


			function.clickUsingJavascript(employerpaidshorttermLink, "Employer-Paid Short Term Disability (BASICSTD) link");
			manageRateForBasicLife("Automation Employer");

			function.clickUsingJavascript(voluntaryshorttermLink, "Voluntary Short Term Disability (VOLUNTARYSTD) link");
			manageRateForVoluntaryShortTermDisability("Automation Voluntary");

			function.clickUsingJavascript(employerpaidlongtermLink, "Employer-Paid Long Term Disability (BASICLTD) link");

			manageRateForBasicLife("Automation Employer");
			function.clickUsingJavascript(voluntarylongtermLink, "Voluntary Long Term Disability (VOLUNTARYLTD) link");
			manageRateForVoluntaryShortTermDisability("Automation Voluntary");




		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	public void managePlanAndAddRates(String ee,String planName)
	{

		try {
			NewERCreationPage page = PageFactory.initElements(driver, NewERCreationPage.class);
			function.clickUsingJavascript(clientsLink, "Client Link");
			driver.findElement(By.id("searchEmployers")).sendKeys(ee);
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			driver.findElement(By.xpath("//a[contains(.,'"+ee+"')]")).click();
			function.clickUsingJavascript(manageplansLink, "Manage Plans Link");
			manageRate(planName);
			function.clickUsingJavascript(dentalplanLink, "Dental Plan Link");
			manageRate(planName);
			function.clickUsingJavascript(visionplanLink, "Vision Plan Link");
			manageRate(planName);


			function.clickUsingJavascript(criticalillnessLink, "Critical Illness Plan Link");
			manageRateForCriticalIllness(planName);

			function.clickUsingJavascript(accidentinsuranceLink, "Accident insurance Plan Link");
			accidentinsurancePlan(planName);

			function.clickUsingJavascript(cancerinsuranceLink, "Cancer Insurance Link");
			accidentinsurancePlan(planName);

			function.clickUsingJavascript(hospitalIndemnityLink, "Hospital Indemnity Link");
			accidentinsurancePlan(planName);

			function.clickUsingJavascript(basiclifeLink, "Basic Life AD&D link");

			manageRateForBasicLife(planName);

			function.clickUsingJavascript(voluntarylifeLink, "Voluntary Life link");
			manageRateForCriticalIllness(planName);

			function.clickUsingJavascript(voluntaryADDLink, "Voluntary AD&D link");
			manageRateForCriticalIllness(planName);


			function.clickUsingJavascript(employerpaidshorttermLink, "Employer-Paid Short Term Disability (BASICSTD) link");
			manageRateForBasicLife(planName);

			function.clickUsingJavascript(voluntaryshorttermLink, "Voluntary Short Term Disability (VOLUNTARYSTD) link");
			manageRateForVoluntaryShortTermDisability(planName);

			function.clickUsingJavascript(employerpaidlongtermLink, "Employer-Paid Long Term Disability (BASICLTD) link");

			manageRateForBasicLife(planName);
			function.clickUsingJavascript(voluntarylongtermLink, "Voluntary Long Term Disability (VOLUNTARYLTD) link");
			manageRateForVoluntaryShortTermDisability(planName);




		} catch (Exception e) {
			e.printStackTrace();
		}



	}








	public void manageRate(String planName) {
		try {
			function.clickUsingJavascript(customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(shelflink, "Shelf link");
			function.clickUsingJavascript(searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(plannamerb, "Plan radio");
			function.enterDataUsingwait(searchtxtbox, planName, "search textbox");
			function.clickUsingJavascript(searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(threedotlink, "three dot link");
			function.clickUsingJavascript(managerateslink, "Manage Rate link");
			function.clickUsingJavascript(selectcategoryLink, "select category link");
			function.clickUsingwait(tieredlink, "Tiered link");
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
			String futureDate=map.get("endDate").get(0);
			function.enterDataUsingwait(effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(ratesavebutton, "Save button");
			int size= driver.findElements(By.xpath("//p[contains(.,'$100.00')]")).size();

			if(size==2)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated added Plan data  ", ExtentColor.GREEN));

			}

			else
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Not able To add Plan Data ", ExtentColor.GREEN));

			}

			function.isElementPresent(threedotlink, "three dot link");
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}


	public void manageRateForCriticalIllness(String planName) {
		try {
			function.clickUsingJavascript(customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(shelflink, "Shelf link");
			function.clickUsingJavascript(searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(plannamerb, "Plan radio");
			function.enterDataUsingwait(searchtxtbox, planName, "search textbox");
			function.clickUsingJavascript(searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(threedotlink, "three dot link");
			function.clickUsingJavascript(managerateslink, "Manage Rate link");
			function.clickUsingJavascript(selectcategoryLink, "select category link");
			function.clickUsingwait(agebandedLink, "Age Banded link");
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
			String futureDate=map.get("endDate").get(0);
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(yesbutton, "Yes button");


			function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(eeratelink, "Employee Link");

			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

			function.clickUsingJavascript(plansavebutton, "Save button");
			WebElement element= driver.findElement(By.xpath("//tr[td[contains(.,'"+currentdate+"')]][td[contains(.,'"+futureDate+"')]][td[contains(.,'Yes')]]"));
			function.isElementPresent(element, "Rate Plan Data Added");


			function.isElementPresent(threedotlink, "three dot link");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void manageRateForBasicLife(String planName) {
		try {
			function.clickUsingJavascript(customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(shelflink, "Shelf link");
			function.clickUsingJavascript(searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(plannamerb, "Plan radio");
			function.enterDataUsingwait(searchtxtbox, planName, "search textbox");
			function.clickUsingJavascript(searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(threedotlink, "three dot link");
			function.clickUsingJavascript(managerateslink, "Manage Rate link");
			//function.clickUsingJavascript(selectcategoryLink, "select category link");
			// function.clickUsingwait(agebandedLink, "Age Banded link");
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
			String futureDate=map.get("endDate").get(0);
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");
			function.clickUsingJavascript(plansavebutton, "Save button");
			ApplicationCommonFunction.waitForElement(2);
			WebElement element= driver.findElement(By.xpath("//tr[td[contains(.,'"+currentdate+"')]][td[contains(.,'"+futureDate+"')]]"));
			function.isElementPresent(element, "Rate added for Plan");
			function.isElementPresent(threedotlink, "three dot link");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void manageRateForVoluntaryShortTermDisability(String planName) {
		try {
			function.clickUsingJavascript(customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(shelflink, "Shelf link");
			function.clickUsingJavascript(searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(plannamerb, "Plan radio");
			function.enterDataUsingwait(searchtxtbox, planName, "search textbox");
			function.clickUsingJavascript(searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(threedotlink, "three dot link");
			function.clickUsingJavascript(managerateslink, "Manage Rate link");
			function.clickUsingJavascript(selectcategoryLink, "select category link");
			function.clickUsingwait(agebandedLink, "Age Banded link");
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			String currentdate= ApplicationCommonFunction.getCurrentSystemDate();
			String futureDate=map.get("endDate").get(0);
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(yesbutton, "Yes button");

			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

			function.clickUsingJavascript(plansavebutton, "Save button");
			WebElement element= driver.findElement(By.xpath("//tr[td[contains(.,'"+currentdate+"')]][td[contains(.,'"+futureDate+"')]][td[contains(.,'Yes')]]"));
			function.isElementPresent(element, "Rate Data Added");


			function.isElementPresent(threedotlink, "three dot link");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}





	public void createMedicalPlanAndAddRates()
	{


		try {


			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(medicalplanLink, "Medical link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Medical", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(page.ratesavebutton, "Save button");
				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Medical Plan", "Automation Medical Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");

				function.clickUsingJavascript(plantypearrowLink, "Plan Type Link");
				function.clickUsingwait(PPOLink, "PPO link");

				function.enterDataUsingwait(annualmedicalindividualtxtbox, "7", "Annual Medical & Drug Deductible individual textbox");
				function.enterDataUsingwait(annualmedicalfamilytxtbox, "100", "Annual Medical & Drug Deductible family textbox");
				function.enterDataUsingwait(annualmedicalmaximumtxtindbox, "7", "Annual Medical & Drug Maximum Out of Pocket individual textbox");
				function.enterDataUsingwait(annualmedicalmaximumfamilytxtbox, "100", "Annual Medical & Drug Maximum Out of Pocket family textbox");


				function.clickUsingJavascript(primaryphysiciancarevisitarrowLink, "Primary Care Physician Visit arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(coInsuranceprimaryphysiciancarevisitarrowLink, "Primary Care Physician Visit Co_insurnce arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(specialistVisitCopayarrowLink, "Specialist Visit Co-Pay arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(coInsurancespecialistVisitCopayarrowLink, "Specialist Visit Co-Insurance arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(hospitalInpatientcopayLink, "Hospital Inpatient Co-Pay arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(hospitalInpatientcoInsuranceLink, "Hospital Inpatient Co-Insurance arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(tier1drugscopayLink, "Tier 1 Drugs Co-Pay arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(tier1drugscoInsuranceLink, "Tier 1 Drugs Co-Insurance arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(ratesavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");


			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void createDentalPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(dentalplanLink, "Dental link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Dental", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Dental')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(page.ratesavebutton, "Save button");
				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Dental Plan", "Automation Dental Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");

				function.clickUsingJavascript(plantypearrowLink, "Plan Type Link");
				function.clickUsingwait(PPOLink, "PPO link");

				function.enterDataUsingwait(annualmedicalmaximumtxtindbox, "7", "Annual Dental & Drug Maximum  individual textbox");
				function.enterDataUsingwait(annualmedicalmaximumfamilytxtbox, "100", "Annual Dental & Drug Maximum  family textbox");



				function.clickUsingJavascript(annualMaximumBenefitarrowLink, "Annual Maximum Benefit Link");
				function.clickUsingwait(dollorlink, "$x link");

				function.enterDataUsingwait(dolloramounttxtbox, "7", "dollor amount for Annual Maximum Benefit textbox");


				function.clickUsingJavascript(primaryphysiciancarevisitarrowLink, "Primary Care Physician Visit arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(coInsuranceprimaryphysiciancarevisitarrowLink, "Primary Care Physician Visit Co_insurnce arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(specialistVisitCopayarrowLink, "Specialist Visit Co-Pay arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(coInsurancespecialistVisitCopayarrowLink, "Specialist Visit Co-Insurance arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(hospitalInpatientcopayLink, "Hospital Inpatient Co-Pay arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");

				function.clickUsingJavascript(hospitalInpatientcoInsuranceLink, "Hospital Inpatient Co-Insurance arrow link");
				function.clickUsingwait(nochargeLink, "No Charge link");


				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(ratesavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");


			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	public void createVisionPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(visionplanLink, "Vision link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Vision", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Vision')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(page.ratesavebutton, "Save button");
				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Vision Plan", "Automation Vision Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");




				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(page.tieredlink, "Tiered link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivedatetxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expiredatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(eettxbox, "100", "Employee textbox");
				function.enterDataUsingwait(familytxtbox, "100", "family textbox");
				function.clickUsingJavascript(ratesavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");


			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	public void createCriticalIllinessPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(criticalillnessLink, "Critical Illness link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Critical", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Critical')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");
				ApplicationCommonFunction.waitForElement(3);
				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(ageBandedlink, "Age Banded link");


				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
				ApplicationCommonFunction.waitForElement(10);
				WebElement eearrowlink=driver.findElement(By.xpath("//select[@name='ratesFor_0']/following-sibling::span/span[1]"));
				function.clickUsingJavascript(eearrowlink, "");

				WebElement employeeLink=driver.findElement(By.xpath("//li/div[contains(text(),'Employee')]"));
				function.clickUsingwait(employeeLink, "");


				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
				function.clickUsingwait(eeratelink, "Employee Link");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(page.plansavebutton, "Save button");
				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Critical Illness Plan", "Automation Critical Illness Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");

				function.clickUsingJavascript(contributeyByarrowlink, "Contribution By arrow Link");
				WebElement employeeElement=driver.findElement(By.xpath("//li[contains(.,'Employee')]"));
				function.clickUsingwait(employeeElement, "Employee Link");
				function.clickUsingJavascript(carrierapprovalarrowLink, "Carrier Approval arrow Link");
				WebElement yesLink=driver.findElement(By.xpath("//li[contains(.,'Yes')]"));
				function.clickUsingwait(yesLink, "Yes Link");
				function.clickUsingJavascript(benefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='employeeBenefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");

				function.enterDataUsingwait(coverageamountflatdollortxtbox, "50", "coverage amount flat dollor textbox");
				function.enterDataUsingwait(guarnteeissuetxtbox, "7", "gaurnteed issue textbox");






				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				function.clickUsingJavascript(page.selectcategoryLink, "select category link");
				function.clickUsingwait(ageBandedlink, "Age Banded link");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
				function.clickUsingwait(eeratelink, "Employee Link");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "rate applicable");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "rate applicable"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void createAccidentInsurancePlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(accidentinsuranceLink, "Accident Insurance link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Accident Insurance", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Accident Insurance')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(7);
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


				function.clickUsingJavascript(strategylink, "Strategy link");
				function.clickUsingJavascript(tieredLink, "Tiered link");

				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
				function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
				function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
				function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 


				function.clickUsingJavascript(page.plansavebutton, "Save button");



				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Accident Insurance Plan", "Automation Accident Insurance Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(contributeyByarrowlink, "Contribution By arrow Link");
				WebElement employeeElement=driver.findElement(By.xpath("//li[contains(.,'Employee')]"));
				function.clickUsingwait(employeeElement, "Employee Link");
				function.clickUsingJavascript(carrierapprovalarrowLink, "Carrier Approval arrow Link");
				WebElement yesLink=driver.findElement(By.xpath("//li[contains(.,'Yes')]"));
				function.clickUsingwait(yesLink, "Yes Link");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


				function.clickUsingJavascript(strategylink, "Strategy link");
				function.clickUsingJavascript(tieredLink, "Tiered link");

				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
				function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
				function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
				function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 


				function.clickUsingJavascript(plansavebutton, "Save button");


				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	public void createCancerInsurancePlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(cancerinsuranceLink, "Cancer Insurance link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Cancer Insurance", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Cancer Insurance')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(page.addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


				function.clickUsingJavascript(strategylink, "Strategy link");
				function.clickUsingJavascript(tieredLink, "Tiered link");

				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
				function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
				function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
				function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

				function.clickUsingJavascript(page.plansavebutton, "Save button");



				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Cancer Insurance Plan", "Automation Cancer Insurance Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(contributeyByarrowlink, "Contribution By arrow Link");
				WebElement employeeElement=driver.findElement(By.xpath("//li[contains(.,'Employee')]"));
				function.clickUsingwait(employeeElement, "Employee Link");
				function.clickUsingJavascript(carrierapprovalarrowLink, "Carrier Approval arrow Link");
				WebElement yesLink=driver.findElement(By.xpath("//li[contains(.,'Yes')]"));
				function.clickUsingwait(yesLink, "Yes Link");


				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");


				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(addrates, "add rates button ");
				ApplicationCommonFunction.waitForElement(5);



				function.clickUsingJavascript(strategylink, "Strategy link");
				function.clickUsingJavascript(tieredLink, "Tiered link");
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");

				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
				function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
				function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
				function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

				function.clickUsingJavascript(plansavebutton, "Save button");

				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	public void createHospitalIndemnityPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(hospitalIndemnityLink, "Hospital Indemnity link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Hospital Indemnity", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Hospital Indemnity')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(page.addrates, "Add rates link");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				ApplicationCommonFunction.waitForElement(5);
				function.enterData(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


				function.clickUsingJavascript(strategylink, "Strategy link");
				function.clickUsingJavascript(tieredLink, "Tiered link");

				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
				function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
				function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
				function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

				function.clickUsingJavascript(page.plansavebutton, "Save button");



				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Hospital Indemnity Plan", "Automation Hospital Indemnity Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(contributeyByarrowlink, "Contribution By arrow Link");
				WebElement employeeElement=driver.findElement(By.xpath("//li[contains(.,'Employee')]"));
				function.clickUsingwait(employeeElement, "Employee Link");
				function.clickUsingJavascript(carrierapprovalarrowLink, "Carrier Approval arrow Link");
				WebElement yesLink=driver.findElement(By.xpath("//li[contains(.,'Yes')]"));
				function.clickUsingwait(yesLink, "Yes Link");




				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				function.clickUsingJavascript(addrates, "add rates button ");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(strategylink, "Strategy link");
				function.clickUsingJavascript(tieredLink, "Tiered link");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");




				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
				function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
				function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
				function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

				function.clickUsingJavascript(plansavebutton, "Save button");

				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void createBasicLifePlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(basiclifeLink, "Basic Life link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Basic Life", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Basic Life')]")).size();

			if(size>=1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Rates Applicable Per ");
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");


				function.clickUsingJavascript(page.plansavebutton, "Save button");



				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Basic Life Plan", "Automation Basic Life Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingwait(basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");

				function.enterDataUsingwait(basiccoverageamountflatdollortxtbox, "50", "coverage amount flat dollor textbox");
				function.enterDataUsingwait(basicguarnteeissuetxtbox, "7", "gaurnteed issue textbox");




				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");


				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Rates Applicable Per ");
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");


				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void createVoluntaryLifePlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(voluntarylifeLink, "Voluntary Life link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Voluntary Life", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Voluntary Life')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
				ApplicationCommonFunction.waitForElement(7);

				WebElement eearrowlink=driver.findElement(By.xpath("//select[@name='ratesFor_0']/following-sibling::span/span[1]"));
				function.clickUsingJavascript(eearrowlink, "");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				WebElement employeeLink=driver.findElement(By.xpath("//li/div[contains(text(),'Employee')]"));
				function.clickUsingwait(employeeLink, "");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
				function.clickUsingwait(eeratelink, "Employee Link");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "1", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "1", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "2", "Age band End");

				function.clickUsingJavascript(page.plansavebutton, "Save button");

				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Voluntary Life Plan", "Automation Voluntary Life Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(benefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='employeeBenefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");


				function.enterDataUsingwait(coverageamountflatdollortxtbox, "50", "coverage amount flat dollor textbox");
				function.enterDataUsingwait(guarnteeissuetxtbox, "7", "gaurnteed issue textbox");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
				function.clickUsingwait(eeratelink, "Employee Link");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "1", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "1", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "2", "Age band End");

				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void createVoluntaryADandDPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(voluntaryADDLink, "Voluntary Life link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Voluntary AD&D", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Voluntary AD&D')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
				ApplicationCommonFunction.waitForElement(7);
				WebElement eearrowlink=driver.findElement(By.xpath("//select[@name='ratesFor_0']/following-sibling::span/span[1]"));
				function.clickUsingJavascript(eearrowlink, "");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				WebElement employeeLink=driver.findElement(By.xpath("//li/div[contains(text(),'Employee')]"));
				function.clickUsingwait(employeeLink, "");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
				function.clickUsingwait(eeratelink, "Employee Link");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(page.plansavebutton, "Save button");


				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Voluntary AD&D Plan", "Automation Voluntary AD&D Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(benefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='employeeBenefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");

				function.enterDataUsingwait(coverageamountflatdollortxtbox, "50", "coverage amount flat dollor textbox");
				function.enterDataUsingwait(guarnteeissuetxtbox, "7", "gaurnteed issue textbox");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");


				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
				function.clickUsingwait(eeratelink, "Employee Link");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void createSTDPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(employerpaidshorttermLink, "Employer-Paid Short Term Disability  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Employer-Paid Short Term Disability", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Employer-Paid Short Term Disability')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");

				function.clickUsingJavascript(page.plansavebutton, "Save button");


				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Employer-Paid Short Term Disability Plan", "Automation Employer-Paid Short Term Disability Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");



				function.enterDataUsingwait(benefitamounttxtbox, "100", "Benefit amount textbox");
				function.enterDataUsingwait(benefitperiodtxtbox, "12", "Benefit Period textbox");
				function.enterDataUsingwait(eliminationperiodtxtbox, "50", "Elimination Period textbox");


				function.clickUsingJavascript(buyoptionarrowLink, "Benefit Basis arrow Link");
				function.clickUsingwait(buyoptionYesLink, "Benefit Basis arrow Link");

				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(addrates, "Add rates link");	
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");


				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}




	public void createVoluntarySTDPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(voluntaryshorttermLink, "Voluntary Short Term Disability (STD)  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Voluntary Short Term Disability", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Voluntary Short Term Disability')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");


				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");
				function.clickUsingJavascript(page.plansavebutton, "Save button");

				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Voluntary Short Term Disability Plan", "Automation Voluntary Short Term Disability Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");



				function.enterDataUsingwait(benefitamounttxtbox, "100", "Benefit amount textbox");
				function.enterDataUsingwait(benefitperiodtxtbox, "12", "Benefit Period textbox");
				function.enterDataUsingwait(eliminationperiodtxtbox, "50", "Elimination Period textbox");


				function.clickUsingJavascript(buyoptionarrowLink, "Benefit Basis arrow Link");
				function.clickUsingwait(buyoptionYesLink, "Benefit Basis arrow Link");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");


				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");




				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void createEmployerPaidLongTermDisabilityPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(employerpaidlongtermLink, "Employer-Paid Long Term Disability  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Employer-Paid Long Term Disability", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Employer-Paid Long Term Disability')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(page.plansavebutton, "Save button");


				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Employer-Paid Long Term Disability Plan", "Automation Employer-Paid Long Term Disability Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");



				function.enterDataUsingwait(benefitamounttxtbox, "100", "Benefit amount textbox");
				function.enterDataUsingwait(benefitperiodtxtbox, "12", "Benefit Period textbox");
				function.enterDataUsingwait(eliminationperiodtxtbox, "50", "Elimination Period textbox");


				function.clickUsingJavascript(buyoptionarrowLink, "Benefit Basis arrow Link");
				function.clickUsingwait(buyoptionYesLink, "Benefit Basis arrow Link");


				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}




	public void createVoluntaryLongTermDisabilityPlanAndAddRates()
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(voluntarylongtermLink, "Voluntary Long Term Disability  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Voluntary Long Term Disability", "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			int size=  driver.findElements(By.xpath("//td[contains(.,'Automation')][contains(.,'Voluntary Long Term Disability')]")).size();

			if(size==1)
			{

				System.out.println("Already Plan is Present So no Need to create it");
				function.clickUsingJavascript(propPage.threedotLink, "select category link");
				function.clickUsingJavascript(page.managerateslink, "manage Rates link");

				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);
				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");
				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

				function.clickUsingJavascript(page.plansavebutton, "Save button");

				function.clickUsingJavascript(propPage.backbutton, "Back button");


			}

			else
			{

				function.clickUsingJavascript(propPage.addplanbutton, "add plan button");
				function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
				function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
				function.clickUsingwait(propPage.discoveryLink, "Discovery Link");


				function.enterDataUsingwait(propPage.plannametxtbox, "Automation Voluntary Long Term Disability Plan", "Automation Voluntary Long Term Disability Plan");
				function.enterDataUsingwait(effectivefromtxtbox, "01/01/2021", "01/01/2021 start Date");
				function.enterDataUsingwait(propPage.effectivetotxtbox, "01/01/2029", "01/01/2029 end date");



				function.clickUsingJavascript(basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
				WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
				function.clickUsingwait(flatdollorElement, "Flat$ Link");



				function.enterDataUsingwait(benefitamounttxtbox, "100", "Benefit amount textbox");
				function.enterDataUsingwait(benefitperiodtxtbox, "12", "Benefit Period textbox");
				function.enterDataUsingwait(eliminationperiodtxtbox, "50", "Elimination Period textbox");


				function.clickUsingJavascript(buyoptionarrowLink, "Benefit Basis arrow Link");
				function.clickUsingwait(buyoptionYesLink, "Benefit Basis arrow Link");

				Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

				function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
				String currentdate= map.get("startDate").get(0);
				String futureDate=map.get("endDate").get(0);
				function.clickUsingJavascript(addrates, "Add rates link");
				ApplicationCommonFunction.waitForElement(5);

				function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

				function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
				function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
				function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
				function.clickUsingJavascript(yesbutton, "Yes button");

				function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
				function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

				function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
				function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
				function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");
				function.clickUsingJavascript(plansavebutton, "Save button");
				function.clickUsingJavascript(backbutton, "Back button");
				function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
				function.clickUsingwait(page.shelflink, "Shelf link");
				function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
				function.clickUsingJavascript(page.plannamerb, "Plan radio");
				function.enterDataUsingwait(page.searchtxtbox, "Automation", "search textbox");
				function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
				function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
				function.clickUsingJavascript(propPage.activatebutton, "Activate button");
				function.clickUsingJavascript(propPage.yesbutton, "Yes button");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}




	public void addRatesforNayyaMedicalPlan(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(medicalplanLink, "Medical link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Medical Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");



			System.out.println("Already Plan is Present So no Need to create it");
			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(propPage.backbutton, "Back button");


		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	public void addNayyaDentalPlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(dentalplanLink, "Dental link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Dental Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(propPage.backbutton, "Back button");




		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void addNayyaVisionPlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(visionplanLink, "Vision link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Vision Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			System.out.println("Already Plan is Present So no Need to create it");
			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(propPage.backbutton, "Back button");




		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void addNayyaCriticalIllinessPlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(criticalillnessLink, "Critical Illness link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Critical Illness Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");
			ApplicationCommonFunction.waitForElement(3);
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(ageBandedlink, "Age Banded link");


			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			ApplicationCommonFunction.waitForElement(10);
			WebElement eearrowlink=driver.findElement(By.xpath("//select[@name='ratesFor_0']/following-sibling::span/span[1]"));
			function.clickUsingJavascript(eearrowlink, "");

			WebElement employeeLink=driver.findElement(By.xpath("//li/div[contains(text(),'Employee')]"));
			function.clickUsingwait(employeeLink, "");


			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(yesbutton, "Yes button");


			function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(eeratelink, "Employee Link");

			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(propPage.backbutton, "Back button");



		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	public void addNayyaAccidentInsurancePlanRates(String date)
	{


		try {

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(accidentinsuranceLink, "Accident Insurance link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Accident Insurance Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(7);
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


			function.clickUsingJavascript(strategylink, "Strategy link");
			function.clickUsingJavascript(tieredLink, "Tiered link");

			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 


			function.clickUsingJavascript(page.plansavebutton, "Save button");



			function.clickUsingJavascript(propPage.backbutton, "Back button");



		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	public void addNayyaCancerInsurancePlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(cancerinsuranceLink, "Cancer Insurance link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Cancer Insurance Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


			function.clickUsingJavascript(strategylink, "Strategy link");
			function.clickUsingJavascript(tieredLink, "Tiered link");

			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

			function.clickUsingJavascript(page.plansavebutton, "Save button");



			function.clickUsingJavascript(propPage.backbutton, "Back button");




		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void addNayyaHospitalIndemnityRates(String date)
	{


		try {

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(hospitalIndemnityLink, "Hospital Indemnity link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Hospital Indemnity Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(page.addrates, "Add rates link");

			String currentdate= startDate;
			String futureDate=endDate;
			ApplicationCommonFunction.waitForElement(5);
			function.enterData(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");


			function.clickUsingJavascript(strategylink, "Strategy link");
			function.clickUsingJavascript(tieredLink, "Tiered link");

			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(accidentinsurancefamilytxtbox,"100", "family"); 

			function.clickUsingJavascript(page.plansavebutton, "Save button");



			function.clickUsingJavascript(propPage.backbutton, "Back button");



		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void addNayyaBasicLifePlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(basiclifeLink, "Basic Life link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Basic Life Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");


			function.clickUsingJavascript(page.plansavebutton, "Save button");



			function.clickUsingJavascript(propPage.backbutton, "Back button");




		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void addNayyaVoluntaryLifePlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(voluntarylifeLink, "Voluntary Life link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Voluntary Life Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			ApplicationCommonFunction.waitForElement(7);

			WebElement eearrowlink=driver.findElement(By.xpath("//select[@name='ratesFor_0']/following-sibling::span/span[1]"));
			function.clickUsingJavascript(eearrowlink, "");

			WebElement employeeLink=driver.findElement(By.xpath("//li/div[contains(text(),'Employee')]"));
			function.clickUsingwait(employeeLink, "");
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(yesbutton, "Yes button");


			function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(eeratelink, "Employee Link");

			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "1", "Age band start");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "1", "Age band End"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "2", "Age band End");

			function.clickUsingJavascript(page.plansavebutton, "Save button");

			function.clickUsingJavascript(propPage.backbutton, "Back button");




		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void addNayyaVoluntaryADandDPlanRates(String date)
	{


		try {
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(voluntaryADDLink, "Voluntary Life link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Voluntary AD&D Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");
			ApplicationCommonFunction.waitForElement(7);
			WebElement eearrowlink=driver.findElement(By.xpath("//select[@name='ratesFor_0']/following-sibling::span/span[1]"));
			function.clickUsingJavascript(eearrowlink, "");

			WebElement employeeLink=driver.findElement(By.xpath("//li/div[contains(text(),'Employee')]"));
			function.clickUsingwait(employeeLink, "");
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(yesbutton, "Yes button");


			function.clickUsingJavascript(rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(eeratelink, "Employee Link");

			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");

			function.clickUsingJavascript(page.plansavebutton, "Save button");


			function.clickUsingJavascript(propPage.backbutton, "Back button");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}





	public void addNayyaemployerPaidSTDPlanRates(String date)
	{


		try {

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(employerpaidshorttermLink, "Employer-Paid Short Term Disability  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Short Term Disability Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

			String currentdate= startDate;
			String futureDate=endDate;

			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Rates Per Month");

			function.clickUsingJavascript(page.plansavebutton, "Save button");


			function.clickUsingJavascript(propPage.backbutton, "Back button");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void addNayyaSTDBuyupPlanRates(String date)
	{



		try {
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			String currentdate= startDate;
			String futureDate=endDate;
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(stdbuyuplplanLink, "STD Buy up  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Short Term Disability Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");
			function.enterDataUsingwait(rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Tobacco Rate	"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Non-Tobacco Rate");
			function.clickUsingJavascript(plansavebutton, "Save button");
			function.clickUsingJavascript(backbutton, "Back button");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void addNayyaEmployerPaidLTDPlanRates(String date)
	{


		try {



			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(employerpaidlongtermLink, "Employer-Paid Long Term Disability  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Long Term Disability Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");

			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

			String currentdate= startDate;
			String futureDate=endDate;

			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");



			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Age band End");
			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(propPage.backbutton, "Back button");




		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void addNayyaLTDBuyupPlanRates(String date)
	{


		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(ltdbuyuplplanLink, "LTD buy up plan  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Long Term Disability Buy up Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");


			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(expirationdatetxtbox, futureDate, "Expired date textbox");
			function.enterDataUsingwait(agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(agebandendtxtbox, "65", "Age band End");
			function.enterDataUsingwait(rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(ratetobacoopermonthapplicabletxtbox, "100", "Tobacco Rate	"); 
			function.enterDataUsingwait(nontobaccopermonthtxtbox, "100", "Non-Tobacco Rate");
			function.clickUsingJavascript(plansavebutton, "Save button");
			function.clickUsingJavascript(backbutton, "Back button");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void addNayyaIdentityProtectionPlanRates(String date)
	{

		try {
			BenefitPlanCreationPage benefitpage = PageFactory.initElements(driver, BenefitPlanCreationPage.class);

			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(identityProtectionplanLink, "Idenity Protection Plan  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Identity Protection Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");


			String currentdate= startDate;
			String futureDate=endDate;

			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(benefitpage.identityprotectneeonlytxtbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(benefitpage.identityprotectnfamilytxtbox, "100", "Tobacco Rate	"); 
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");

		} catch (Exception e) {
			e.printStackTrace();

		}


	}


	public void addNayyaLegalPlanRates(String date)
	{

		try {
			BenefitPlanCreationPage benefitpage = PageFactory.initElements(driver, BenefitPlanCreationPage.class);

			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();


			function.clickUsingJavascript(legalplanLink, "Legal Plan  link");

			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Legal Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");

			function.clickUsingJavascript(propPage.threedotLink, "select category link");
			function.clickUsingJavascript(page.managerateslink, "manage Rates link");


			String currentdate= startDate;
			String futureDate=endDate;

			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(benefitpage.identityprotectneeonlytxtbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(benefitpage.identityprotectnfamilytxtbox, "100", "Tobacco Rate	"); 
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");

		} catch (Exception e) {
			e.printStackTrace();

		}


	}


}

