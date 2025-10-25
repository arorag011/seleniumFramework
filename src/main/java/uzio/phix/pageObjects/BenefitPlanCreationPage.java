package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class BenefitPlanCreationPage extends BaseTestClass {




	@FindBy(xpath = "//a[starts-with(text(),'MEDICAL')]")
	public WebElement medicalLink;





	@FindBy(xpath = "//button[contains(text(),'Add Plan')]")
	public WebElement addPlanbutton;



	@FindBy(xpath = "//select[@id='categoryDropdown']/following-sibling::span/span[1]")
	public WebElement selectbenefitarrowLink;



	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Medical')]")
	public WebElement medicalddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Dental')]")
	public WebElement dentalddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Vision')]")
	public WebElement visionddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Critical Illness')]")
	public WebElement criticalillnessddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Accident Insurance')]")
	public WebElement accidentinsuranceddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Cancer Insurance')]")
	public WebElement cancerinsuranceddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Hospital Indemnity')]")
	public WebElement hosppitalindemnityddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Supplemental Medical')]")
	public WebElement supplimentalmedicalddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Gap Medical')]")
	public WebElement gapMedicalddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Telemedicine')]")
	public WebElement telemedicineddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Wellness')]")
	public WebElement wellnessddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Basic Life')]")
	public WebElement basiclifeddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Voluntary Life')]")
	public WebElement voluntaryddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Voluntary AD&D')]")
	public WebElement voluntaryADDddLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Employer-Paid Short Term Disability')]")
	public WebElement employerpaideshorttermdisabilityddLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Short Term Disability Buy-Up')]")
	public WebElement shorttemdisabilitybuyupddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Voluntary Short Term Disability')]")
	public WebElement voluntaryshorttermdisabilityddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Employer-Paid Long Term Disability')]")
	public WebElement employerpaidlongtermdisabilityddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Long Term Disability Buy-Up')]")
	public WebElement longTermDisabilitybuyupddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Voluntary Long Term Disability')]")
	public WebElement voluntarylongTermdisabilityddLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'State Disability Insurance')]")
	public WebElement statedisablityinsuranceLink;



	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Paid Family Leave')]")
	public WebElement paidFamilyLeaveLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Identity Protection')]")
	public WebElement identityProtectionLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Legal')]")
	public WebElement legalLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[starts-with(text(),'Pet Insurance')]")
	public WebElement petinsuranceLink;


	@FindBy(xpath = "//button[contains(text(),'Continue')]")
	public WebElement continuebutton;


	@FindBy(xpath = "//label[@for='planUploadTypeStrYes']")
	public WebElement selfplanyesrb;


	@FindBy(xpath = "//select[@name='carrierCode']/following-sibling::span/span[1]")
	public WebElement carrierddarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'UnitedHealthcare')]")
	public WebElement carrierNameLink;


	@FindBy(name="name")
	public WebElement planNametxtbox;

	@FindBy(xpath = "//select[@name='planType']/following-sibling::span/span[1]")
	public WebElement plantypeddarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'PPO')]")
	public WebElement plantypeNameLink;


	@FindBy(name="effectiveFrom")
	public WebElement planeffectivefromtxtbox;

	@FindBy(id="planExpirationDate")
	public WebElement planexpiratndatetxtbox;

	@FindBy(xpath = "(//hc-currency[@id='annual_contribution']/div/input)[1]")
	public WebElement annualmedicalindividualtxtbox;

	@FindBy(xpath = "(//hc-currency[@id='annual_contribution']/div/input)[2]")
	public WebElement annualmedicalfamilytxtbox;

	@FindBy(xpath = "(//hc-currency[@id='annual_contribution']/div/input)[3]")
	public WebElement annualmedicalindividualmaxtxtbox;

	@FindBy(xpath = "(//hc-currency[@id='annual_contribution']/div/input)[4]")
	public WebElement annualmedicalfamilymaxtxtbox;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[1]")
	public WebElement physicianvisitcopayddarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'No Charge')]")
	public WebElement physicianvisitcopayNameLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[2]")
	public WebElement physicianvisitcoinsuranceddarrowLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[3]")
	public WebElement specialvisitcopayddarrowLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[4]")
	public WebElement specialvisitcoinsuranceddarrowLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[5]")
	public WebElement hospitalinpatientcopayddarrowLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[6]")
	public WebElement hospitalinpatientcoinsuranceddarrowLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[13]")
	public WebElement tier1drugscopayddarrowLink;

	@FindBy(xpath = "(//select[contains(@name,'planCSRVariationTypes')]/following-sibling::span/span[1])[14]")
	public WebElement tier1drugscoinsuranceddarrowLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'$x')]")
	public WebElement dollorxddNameLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'$x Copay after deductible')]")
	public WebElement dollorxcopayafterdeductibleddNameLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'x% Coinsurance after deductible')]")
	public WebElement coinsuranceddNameLink;

	@FindBy(xpath = "//input[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[0].doubleValue_1']")
	public WebElement primarycarephysicianvaluetxtbox;

	@FindBy(xpath = "//input[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[2].doubleValue_1']")
	public WebElement specialvisitcopayvaluetxtbox;

	@FindBy(xpath = "//input[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[5].doubleValue_1']")
	public WebElement coinsuranceafterdeductiblevaluetxtbox;

	@FindBy(xpath = "//input[@name='planCSRVariationTypes[0].planBenefitCostSharingDatas[4].doubleValue_1']")
	public WebElement dentalcareadultcopaytxtbox;

	@FindBy(xpath = "//input[@value='Save & Add Rate']")
	public WebElement saveandaddratebutton;

	@FindBy(xpath = "(//select[contains(@name,'selectStrategy')]/following-sibling::span/span[1])")
	public WebElement selectstrategeyddarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Tiered')]")
	public WebElement tieredddNameLink;

	@FindBy(xpath = "//input[contains(@ng-click,'save')]")
	public WebElement saveinputbutton;

	@FindBy(xpath = "//button[contains(text(),'Help Me Choose')]")
	public WebElement helpmechoosebutton;

	@FindBy(xpath = "//h1[contains(text(),'Welcome to Nayya')]")
	public WebElement welcomeNayyaText;

	@FindBy(xpath = "//div[contains(text(),'Start')]")
	public WebElement startbutton;

	@FindBy(xpath = "//div[contains(text(),'Agree')]")
	public List<WebElement> agreebutton;


	@FindBy(xpath = "//div[contains(text(),'Next')]")
	public WebElement nextbutton;

	@FindBy(xpath = "//button[contains(text(),'Next')]")
	public WebElement nextbenefitbutton;


	@FindBy(xpath = "(//div[@id='meTobaccoUsageSelectWrapper']/div/div)[2]")
	public WebElement tobaccouseicon;

	@FindBy(xpath = "//div[contains(text(),'Yes')]")
	public WebElement yesddLink;

	@FindBy(id="spouse")
	public WebElement spousecb;

	@FindBy(id="children")
	public WebElement childrencb;


	@FindBy(id="dateOfBirth")
	public WebElement dateofbirthtxtbox;

	@FindBy(xpath = "(//div[@id='partnerDependentStatusSelectWrapper']/div/div)[2]")
	public WebElement dependenticon;

	@FindBy(xpath = "//div[contains(text(),'Depends on me for coverage')]")
	public WebElement dependsonmecverageLink;

	@FindBy(xpath = "(//div[@id='partnerEmploymentStatusSelectWrapper']/div/div)[2]")
	public WebElement employmentstatusicon;

	@FindBy(xpath = "//div[contains(text(),'Employed')]")
	public WebElement employedLink;

	@FindBy(xpath = "//label[@for='income-text-input']")
	public WebElement salarylabel;

	@FindBy(id="income-text-input")
	public WebElement annualsalarytxtbox;

	@FindBy(xpath = "(//div[@id='tobaccoUsageSelectWrapper']/div/div)[2]")
	public WebElement tobacoddicon;

	@FindBy(id="coverageNo")
	public WebElement coveragemedicalnorb;

	@FindBy(xpath = "(//div[@id='primaryCareVisitsSelectWrapper']/div/div)[2]")
	public WebElement primarycarevisiticon;

	@FindBy(xpath = "//div[contains(text(),'2')]")
	public WebElement primarycarevisitcountLink;

	@FindBy(xpath = "(//div[@id='specialistVisitsSelectWrapper']/div/div)[2]")
	public WebElement specialcarevisiticon;

	@FindBy(xpath = "//div[contains(text(),'3')]")
	public WebElement specialcarevisitLink;


	@FindBy(id="commutePublicTransport")
	public WebElement publictransportcb;

	@FindBy(xpath = "//input[@id='commutePublicTransport'][contains(@class,'checked')]")
     public List<WebElement> publictransportsizecb;
	
	@FindBy(xpath = "//input[@id='coverageNo'][contains(@class,'checked')]")
    public List<WebElement> coveragenosizecb;
	
	@FindBy(id="commuteCar")
	public WebElement cartransportcb;


	@FindBy(id="commuteWalk")
	public WebElement walkcb;


	@FindBy(id="yesAnswer")
	public WebElement yesanswercb;

	@FindBy(xpath = "//input[@id='yesAnswer'][contains(@class,'checked')]")
    public List<WebElement> yesanswersizecb;
	
	@FindBy(id="lifeEventsHomeTransaction")
	public WebElement buyingsellinghomecb;

	@FindBy(xpath = "//input[@id='lifeEventsHomeTransaction'][contains(@class,'checked')]")
    public List<WebElement>  buyingsellinghomesizecb;

	@FindBy(id="lifeEventsBaby")
	public WebElement havingbabycb;

	@FindBy(id="conditionHBP")
	public WebElement highbpcb;
	
	@FindBy(xpath = "//input[@id='conditionHBP'][contains(@class,'checked')]")
    public List<WebElement>  highbpsizecb;

	@FindBy(id="historyNo")
	public WebElement cancerhistoryrb;
	

	@FindBy(xpath = "//input[@id='historyNo'][contains(@class,'checked')]")
    public List<WebElement>  cancerhistoryrbsizecb;

	@FindBy(id="no")
	public WebElement prescriptionnorb;

	@FindBy(xpath = "//input[@id='no'][contains(@class,'checked')]")
    public List<WebElement>  prescriptionnosizerb;

	@FindBy(id="visionYes")
	public WebElement visionyesrb;
	
	@FindBy(xpath = "//input[@id='visionYes'][contains(@class,'checked')]")
    public List<WebElement>  visionyessizerb;

	@FindBy(xpath = "//input[@id='dentalCrowns'][contains(@class,'checked')]")
    public List<WebElement>  crownsizerb;
	
	@FindBy(id="dentalCleanings")
	public WebElement dentalcleaningcb;


	@FindBy(id="dentalFillings")
	public WebElement cavityfillingcb;


	@FindBy(id="dentalCrowns")
	public WebElement crownscb;

	@FindBy(xpath = "//input[@id='option2'][contains(@class,'checked')]")
    public List<WebElement>  lowerpremiumoptionsizerb;

	@FindBy(id="option2")
	public WebElement lowerpremiumoptionrb;


	@FindBy(xpath = "(//div[contains(@id,'rainyDaySavingsSelectWrapper')]/div/div)[2]")
	public WebElement rainydayfundicon;

	@FindBy(xpath = "//div[contains(text(),'I have savings')]")
	public WebElement rainydaysavingLink;


	@FindBy(xpath = "(//div[@id='rainyDayDurationSelectWrapper']/div/div)[2]")
	public WebElement rainydayfunddurationicon;

	@FindBy(xpath = "//div[contains(text(),'A few weeks')]")
	public WebElement rainydayfunddurationLink;

	@FindBy(xpath = "//div[contains(text(),'Continue Enrollment')]")
	public WebElement continueenrollmentLink;

	@FindBy(xpath = "(//button[contains(text(),'Select Coverage')])[1]")
	public WebElement selectcoveragebutton;

	@FindBy(xpath = "(//span[contains(text(),'Select Benefit')])[1]")
	public WebElement selectbenefitbutton;

	@FindBy(xpath = "//select[@id='plan']/following-sibling::span/span[1]")
	public WebElement voluntaryplanddlink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'$')]")
	public WebElement planvalueLink;

	@FindBy(xpath = "//select[@id='maritalstatus']/following-sibling::span/span[1]")
	public WebElement maritalstatuddlink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Married')]")
	public WebElement marriedLink;

	@FindBy(name="parkingContri_(0)_1")
	public WebElement parkingtxtbox;

	@FindBy(name="transitContri_(0)_1")
	public WebElement transittxtbox;


	@FindBy(xpath = "(//button[contains(text(),'Continue Enrollment')])[1]")
	public WebElement continueenrollment2Link;

	@FindBy(xpath = "//button[@ng-model='add.PRIMARY']")
	public WebElement addbeneficiaryButton;


	@FindBy(name="firstName")
	public WebElement firstnametxtbox;



	@FindBy(name="lastName")
	public WebElement lastnametxtbox;


	@FindBy(name="dateOfBirth")
	public WebElement childdateofbirthtxtbox;


	@FindBy(xpath = "//select[@id='relationship']/following-sibling::span/span[1]")
	public WebElement relationshipddLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Spouse')]")
	public WebElement spouseLink;


	@FindBy(xpath = "//label[@for='appliedFor']")
	public WebElement appliedforcb;


	@FindBy(xpath = "//input[contains(@name,'addressLine1')]")
	public WebElement addressline1txtbox;

	@FindBy(xpath = "//input[contains(@name,'zip')]")
	public WebElement ziptxtbox;


	@FindBy(name="percentage")
	public WebElement percentagetxtbox;

	@FindBy(xpath = "//label[@for='VOLUNTARYSTD']")
	public WebElement voluntrystdcb;

	@FindBy(xpath = "//label[@for='VOLUNTARYLTD']")
	public WebElement voluntryltdcb;


	@FindBy(xpath = "//label[@for='virtualSegment_BASICSTD_NON_FROZEN_SALARY']")
	public WebElement basicltdrb;

	@FindBy(xpath = "//label[@for='virtualSegment_STDBUYUP_NON_FROZEN_SALARY']")
	public WebElement stdbuyuprb;

	@FindBy(xpath = "//label[@for='virtualSegment_BASICLTD_NON_FROZEN_SALARY']")
	public WebElement erpaidltdrb;

	@FindBy(xpath = "//label[@for='virtualSegment_LTDBUYUP_NON_FROZEN_SALARY']")
	public WebElement ltdbuyuprb;

	@FindBy(xpath = "//label[@for='LEGAL']")
	public WebElement legalcb;

	@FindBy(xpath = "//label[@for='IDENTITYPROTECTION']")
	public WebElement identityprotectionplancb;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.IDENTITYPROTECTIONContribution.employeePercentage__1")
	public WebElement identityprotectionplantxtbox;


	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.IDENTITYPROTECTIONContribution.dependentPercentage__1")
	public WebElement identityprotectionplanchildtxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.LEGALContribution.employeePercentage__1")
	public WebElement legaltxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.LEGALContribution.dependentPercentage__1")
	public WebElement legalchildtxtbox;



	@FindBy(xpath = "(//input[@id='annual_contribution'])[1]")
	public WebElement comprenhsivevisionexamtxtbox;



	@FindBy(xpath = "//input[@name='benefitAmount3']")
	public WebElement stroketxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount4']")
	public WebElement heartattacktxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount5']")
	public WebElement organtransplanttxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount6']")
	public WebElement kidneyfailuretxtbox;


	@FindBy(xpath = "//input[@name='benefitAmount1']")
	public WebElement benefitofferedFracturestxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount2']")
	public WebElement benefitoffereddeathspousetxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount3']")
	public WebElement benefitoffereddeatheetxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount4']")
	public WebElement benefitoffereddeathchildtxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount5']")
	public WebElement benefitoffereddisembermenteetxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount6']")
	public WebElement benefitoffereddisemberementspousetxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount7']")
	public WebElement benefitoffereddisemberementchildtxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount8']")
	public WebElement benefitofferedhospitaladmissiontxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount9']")
	public WebElement benefitofferedhospitalconfinementtxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount10']")
	public WebElement benefitofferedicuadmissiontxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount11']")
	public WebElement benefitofferedicutxtbconfinementox;

	@FindBy(xpath = "//input[@name='benefitAmount12']")
	public WebElement benefitofferedemergencycaretxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount13']")
	public WebElement benefitofferednonemergencycaretxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount14']")
	public WebElement benefitofferedambulancetxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount15']")
	public WebElement benefitofferedBurnstxtbox;

	@FindBy(xpath = "//input[@name='benefitAmount16']")
	public WebElement benefitoffereddConcussiontxtbox;

	@FindBy(xpath = "//select[@name='isBeneficiaryMandatory']/following-sibling::span/span[1]")
	public WebElement beneficiaryddarrowLink;

	@FindBy(name="communityRateDTOs[0].individualPremium_1")
	public WebElement identityprotectneeonlytxtbox;

	@FindBy(name="communityRateDTOs[0].coupleAndMoreThanTwoDepPremium_1")
	public WebElement identityprotectnfamilytxtbox;
	@FindBy(xpath = "//select[@name='benefitBasis']/following-sibling::span[1]/span[1]")
	public WebElement planbasisbuyupoptionarrowLink;

	@FindBy(xpath = "//select[@name='linkedBuyUpPlan']/following-sibling::span[1]/span[1]")
	public WebElement linkedbuyupoptionarrowLink;

	@FindBy(id="aggregateMaxPercent_1")
	public WebElement aggregatemaxttxbox;

	@FindBy(name="aggregateMaxAmt_1")
	public WebElement aggregateweeklymaxttxbox; 

	@FindBy(name="existingAmount")
	public WebElement preexistingmonthtxtbox;



	@FindBy(xpath = "//select[@name='planAttributes.annualMaximumBenefitKey']/following-sibling::span/span[1]")
	public WebElement annualmaximumddarrowLink;


	@FindBy(name="planAttributes.annualMaximumBenefit_1")
	public WebElement annualmaxbenefittxtbox;


	
	@FindBy(xpath = "//a[contains(.,'Employees')][contains(.,'Manage')]")
	public WebElement manageEmployeeLink;
	
	
	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotEELink;
	
	@FindBy(xpath = "//button[contains(text(),'Reset Enrollments')]")
	public WebElement resetenrollmentLink;
	
	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void reachManagePlanPage(String ee)
	{
		ManagePlanPage managepage = PageFactory.initElements(driver, ManagePlanPage.class);

		try {

			NewERCreationPage page = PageFactory.initElements(driver, NewERCreationPage.class);
			function.clickUsingJavascript(managepage.clientsLink, "Client Link");
			ApplicationCommonFunction.waitForElement(5);
			driver.findElement(By.id("searchEmployers")).sendKeys(ee.replace("@mailinator.com", ""));
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			ApplicationCommonFunction.waitForElement(5);
			driver.findElement(By.xpath("//a[contains(.,'"+ee.replace("@mailinator.com", "")+"')]")).click();

			function.clickUsingJavascript(managepage.manageplansLink, "Manage Plans Link");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void createMedicalPlan(String date)
	{

		ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
		ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);

		String startDate=ApplicationCommonFunction.currentYearStartDate();
		String endDate=ApplicationCommonFunction.currentYearEndDate();

		try {
			function.clickUsingJavascript(medicalLink, "Medical Link");
			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "Add Plan drop down Link");
			function.clickUsingwait(medicalddLink, "Medical Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Medical Plan"+date, "Automation Medical Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(page.plantypearrowLink, "Plan Type Link");
			function.clickUsingwait(page.PPOLink, "PPO link");

			function.enterDataUsingwait(annualmedicalindividualtxtbox, "3600", "Annual Medical & Drug Deductible individual textbox");
			function.enterDataUsingwait(annualmedicalfamilytxtbox, "5", "Annual Medical & Drug Deductible family textbox");
			function.enterDataUsingwait(annualmedicalindividualmaxtxtbox, "6000", "Annual Medical & Drug Maximum Out of Pocket individual textbox");
			function.enterDataUsingwait(annualmedicalfamilymaxtxtbox, "12000", "Annual Medical & Drug Maximum Out of Pocket family textbox");


			function.clickUsingJavascript(page.primaryphysiciancarevisitarrowLink, "Primary Care Physician Visit arrow link");
			function.clickUsingwait(dollorxddNameLink, "$x link");
			function.enterDataUsingwait(primarycarephysicianvaluetxtbox, "30", "30");

			function.clickUsingJavascript(page.coInsuranceprimaryphysiciancarevisitarrowLink, "Primary Care Physician Visit Co_insurnce arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.specialistVisitCopayarrowLink, "Specialist Visit Co-Pay arrow link");
			function.clickUsingwait(dollorxddNameLink, "$x link");
			function.enterDataUsingwait(specialvisitcopayvaluetxtbox, "75", "75");

			function.clickUsingJavascript(page.coInsurancespecialistVisitCopayarrowLink, "Specialist Visit Co-Insurance arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.hospitalInpatientcopayLink, "Hospital Inpatient Co-Pay arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.hospitalInpatientcoInsuranceLink, "Hospital Inpatient Co-Insurance arrow link");
			function.clickUsingwait(coinsuranceddNameLink, "Hospital Inpatient Co-Insurance x% Coinsurance after deductible link");
			function.enterDataUsingwait(coinsuranceafterdeductiblevaluetxtbox, "20", "20");



			function.clickUsingJavascript(page.tier1drugscopayLink, "Tier 1 Drugs Co-Pay arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.tier1drugscoInsuranceLink, "Tier 1 Drugs Co-Insurance arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Medical Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);


		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void createDentalPlan(String date)
	{

		String startDate=ApplicationCommonFunction.currentYearStartDate();
		String endDate=ApplicationCommonFunction.currentYearEndDate();
		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);


			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "Add Plan Drop down Link");
			function.clickUsingwait(dentalddLink, "Dental Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");

			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Dental Plan"+date, "Automation Medical Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(page.plantypearrowLink, "Plan Type Link");
			function.clickUsingwait(page.PPOLink, "PPO link");

			function.enterDataUsingwait(annualmedicalindividualtxtbox, "300", "Annual Dental & Drug Deductible individual textbox");
			function.enterDataUsingwait(annualmedicalfamilytxtbox, "600", "Annual Dental & Drug Deductible family textbox");
			function.enterDataUsingwait(page.annualmedicalmaximumtxtindbox, "3500", "Annual Dental & Drug Maximum Out of Pocket individual textbox");
			function.enterDataUsingwait(page.annualmedicalmaximumfamilytxtbox, "5", "Annual Dental & Drug Maximum Out of Pocket family textbox");


			function.clickUsingJavascript(annualmaximumddarrowLink, "Annual Maximum");
			function.clickUsingwait(dollorxddNameLink, "$x link");
			function.enterDataUsingwait(annualmaxbenefittxtbox, "1000", "Annual Max Benefit textbox");



			function.clickUsingJavascript(page.primaryphysiciancarevisitarrowLink, "Primary Care Physician Visit arrow link");
			function.clickUsingwait(dollorxddNameLink, "$x link");
			function.enterDataUsingwait(primarycarephysicianvaluetxtbox, "15", "15");


			function.clickUsingJavascript(page.coInsuranceprimaryphysiciancarevisitarrowLink, "Primary Care Physician Visit Co_insurnce arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.specialistVisitCopayarrowLink, "Specialist Visit Co-Pay arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.coInsurancespecialistVisitCopayarrowLink, "Specialist Visit Co-Insurance arrow link");
			function.clickUsingwait(page.nochargeLink, "No Charge link");

			function.clickUsingJavascript(page.hospitalInpatientcopayLink, "Hospital Inpatient Co-Pay arrow link");
			function.clickUsingwait(dollorxcopayafterdeductibleddNameLink, "$x Copay after deductible link");
			function.enterDataUsingwait(dentalcareadultcopaytxtbox, "18", "18");


			function.clickUsingJavascript(page.hospitalInpatientcoInsuranceLink, "Hospital Inpatient Co-Insurance arrow link");
			function.clickUsingwait(coinsuranceddNameLink, "x% Coinsurance after deductible link");
			function.enterDataUsingwait(coinsuranceafterdeductiblevaluetxtbox, "20", "20");



			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Dental Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void createVisionPlan(String date)
	{

		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(visionddLink, "Vision Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");

			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Vision Plan"+date, "Automation Vision Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");
			function.enterDataUsingwait(comprenhsivevisionexamtxtbox, "10 copay", "10 copay");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);

			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.eettxbox, "100", "Employee textbox");
			function.enterDataUsingwait(page.familytxtbox, "100", "family textbox");
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Vision Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}




	public void createCriticalIllinessPlan(String date)
	{

		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(criticalillnessddLink, "Critical Illiness Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");



			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Critical Illness Plan"+date, "Automation Critical Illness Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(page.contributeyByarrowlink, "Contribution By arrow Link");
			WebElement employeeElement=driver.findElement(By.xpath("//li[contains(.,'Employee')]"));
			function.clickUsingwait(employeeElement, "Employee Link");
			function.clickUsingJavascript(saveinputbutton, "continue button");

			function.enterDataUsingwait(stroketxtbox, "30 copay", "30 copay");
			function.enterDataUsingwait(heartattacktxtbox, "100", "100");
			function.enterDataUsingwait(organtransplanttxtbox, "100", "100");
			function.enterDataUsingwait(kidneyfailuretxtbox, "100", "100");



			function.clickUsingJavascript(page.benefitbasisarrowLink, "Benefit Basis arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='employeeBenefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");

			function.enterDataUsingwait(page.coverageamountflatdollortxtbox, "50", "coverage amount flat dollor textbox");

			function.clickUsingJavascript(saveinputbutton, "continue button");


			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.ageBandedlink, "Age Banded link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(page.tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(page.yesbutton, "Yes button");


			function.clickUsingJavascript(page.rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(page.eeratelink, "Employee Link");

			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "rate applicable");
			function.enterDataUsingwait(page.ratetobacoopermonthapplicabletxtbox, "100", "rate applicable"); 
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Age band End");

			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Critical Illness Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void createAccidentInsurancePlan(String date)
	{

		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(accidentinsuranceddLink, "Accident Insurance Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");

			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Accident Insurance Plan"+date, "Automation Accident Insurance Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");


			function.clickUsingJavascript(page.contributeyByarrowlink, "Contribution By arrow Link");
			WebElement employeeElement=driver.findElement(By.xpath("//li[contains(.,'Employee')]"));
			function.clickUsingwait(employeeElement, "Employee Link");
			function.clickUsingJavascript(page.carrierapprovalarrowLink, "Carrier Approval arrow Link");
			WebElement yesLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(yesLink, "Yes Link");

			function.clickUsingJavascript(beneficiaryddarrowLink, "Beneficiary dropdown arrow Link");
			WebElement noLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(noLink, "NO Link");

			function.enterDataUsingwait(benefitofferedFracturestxtbox, "$75", "$75");
			function.enterDataUsingwait(benefitoffereddeathspousetxtbox, "$50", "$50");
			function.enterDataUsingwait(benefitoffereddeatheetxtbox, "$20000", "$20000");
			function.enterDataUsingwait(benefitoffereddeathchildtxtbox, "Up to $75", "Up to $75");


			function.enterDataUsingwait(benefitoffereddisembermenteetxtbox, "Up to $50", "Up to $50");
			function.enterDataUsingwait(benefitoffereddisemberementspousetxtbox, "Up to $20000", "Up to $20000");
			function.enterDataUsingwait(benefitoffereddisemberementchildtxtbox, "$2500", "$2500");
			function.enterDataUsingwait(benefitofferedhospitaladmissiontxtbox, "$700 Per day(up to 15days per accident)", "$700 Per day(up to 15days per accident)");


			function.enterDataUsingwait(benefitofferedhospitalconfinementtxtbox, "NA", "NA");
			function.enterDataUsingwait(benefitofferedicuadmissiontxtbox, "$1400 Per day(up to 15days per accident)", "$1400 Per day(up to 15days per accident)");
			function.enterDataUsingwait(benefitofferedicutxtbconfinementox, "$300", "$300");
			function.enterDataUsingwait(benefitofferedemergencycaretxtbox, "see benefit summary", "see benefit summary");


			function.enterDataUsingwait(benefitofferednonemergencycaretxtbox, "$900", "$900");
			function.enterDataUsingwait(benefitofferedambulancetxtbox, "Up to $20000", "Up to $20000");
			function.enterDataUsingwait(benefitofferedBurnstxtbox, "NA", "NA");
			function.enterDataUsingwait(benefitoffereddConcussiontxtbox, "Up to $8000", "Up to $8000");


			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);

			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");


			function.clickUsingJavascript(page.strategylink, "Strategy link");
			function.clickUsingJavascript(page.tieredLink, "Tiered link");

			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(page.eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(page.eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(page.accidentinsurancefamilytxtbox,"100", "family"); 


			function.clickUsingJavascript(page.plansavebutton, "Save button");


			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Accident Insurance Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void createCancerInsurancePlan(String date)
	{

		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(cancerinsuranceddLink, "Cancer Insurance Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");

			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Cancer Insurance Plan"+date, "Automation Cancer Insurance Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(page.contributeyByarrowlink, "Contribution By arrow Link");
			WebElement employeeElement=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Employee')]"));
			function.clickUsingwait(employeeElement, "Employee Link");
			function.clickUsingJavascript(page.carrierapprovalarrowLink, "Carrier Approval arrow Link");
			WebElement yesLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(yesLink, "Yes Link");
			function.enterDataUsingwait(preexistingmonthtxtbox, "4", "4");

			function.enterDataUsingwait(benefitofferedFracturestxtbox, "$700", "$700");
			function.enterDataUsingwait(benefitoffereddeathspousetxtbox, "$500", "$500");
			function.enterDataUsingwait(benefitoffereddeatheetxtbox, "$500", "$500");
			function.enterDataUsingwait(benefitoffereddeathchildtxtbox, "$500", "$500");


			function.enterDataUsingwait(benefitoffereddisembermenteetxtbox, "$200", "$200");
			function.enterDataUsingwait(benefitoffereddisemberementspousetxtbox, "$200", "$200");


			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.addrates, "add rates button ");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.strategylink, "Strategy link");
			function.clickUsingJavascript(page.tieredLink, "Tiered link");
			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(page.eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(page.eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(page.accidentinsurancefamilytxtbox,"100", "family"); 

			function.clickUsingJavascript(page.plansavebutton, "Save button");

			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Cancer Insurance Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void createHospitalIndemnityPlan(String date)
	{


		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(hosppitalindemnityddLink, "Hospital Indemnity  Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Hospital Indemnity Plan"+date, "Automation Hospital Indemnity Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");



			function.clickUsingJavascript(page.contributeyByarrowlink, "Contribution By arrow Link");
			WebElement employeeElement=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Employee')]"));
			function.clickUsingwait(employeeElement, "Employee Link");
			function.clickUsingJavascript(page.carrierapprovalarrowLink, "Carrier Approval arrow Link");
			WebElement yesLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(yesLink, "Yes Link");

			function.enterDataUsingwait(benefitofferedFracturestxtbox, "$500", "$500");
			function.enterDataUsingwait(benefitoffereddeathspousetxtbox, "$100 up to 365 days per year", "$100 up to 365 days per year");


			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			function.clickUsingJavascript(page.addrates, "add rates button ");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.strategylink, "Strategy link");
			function.clickUsingJavascript(page.tieredLink, "Tiered link");
			String currentdate= startDate;
			String futureDate=endDate;
			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");




			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "employee");
			function.enterDataUsingwait(page.eeandspousetxtbox, "100", "employee & spouse");
			function.enterDataUsingwait(page.eeandchildrentxtbox, "100", "employee And children");
			function.enterDataUsingwait(page.accidentinsurancefamilytxtbox,"100", "family"); 

			function.clickUsingJavascript(page.plansavebutton, "Save button");

			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Hospital Indemnity Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}







	}


	public void createBasicLifePlan(String date)
	{


		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(basiclifeddLink, "Basic Life Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Basic Life Plan"+date, "Automation Basic Life Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");
			function.clickUsingJavascript(beneficiaryddarrowLink, "Beneficiary dropdown arrow Link");
			WebElement noLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(noLink, "NO Link");
			function.clickUsingwait(saveinputbutton," Save button");


			function.clickUsingwait(page.basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");

			function.enterDataUsingwait(page.basiccoverageamountflatdollortxtbox, "5", "coverage amount flat dollor textbox");
			function.clickUsingwait(saveinputbutton," Save button");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

			String currentdate= startDate;
			String futureDate=endDate;

			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");



			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Rates Per Month");


			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Basic Life Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}



	}



	public void createVoluntaryLifePlan(String date)
	{


		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(voluntaryddLink, "Voluntary Life Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Voluntary Life Plan"+date, "Automation Voluntary Life Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(beneficiaryddarrowLink, "Beneficiary dropdown arrow Link");
			WebElement noLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(noLink, "NO Link");

			function.clickUsingJavascript(saveinputbutton, "save button");

			function.clickUsingJavascript(page.benefitbasisarrowLink, "Benefit Basis arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='employeeBenefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");


			function.enterDataUsingwait(page.coverageamountflatdollortxtbox, "50", "coverage amount flat dollor textbox");
			function.clickUsingJavascript(saveinputbutton, "save button");


			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

			String currentdate= startDate;
			String futureDate=endDate;

			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(page.tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(page.yesbutton, "Yes button");


			function.clickUsingJavascript(page.rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(page.eeratelink, "Employee Link");

			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(page.rateapplicablettxbox, "1", "Age band start");
			function.enterDataUsingwait(page.ratetobacoopermonthapplicabletxtbox, "1", "Age band End"); 
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "2", "Age band End");

			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Voluntary Life Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void createVoluntaryLifeandDPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();
			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(voluntaryADDddLink, "Voluntary Life AD&D Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Voluntary AD&D Plan"+date, "Automation Voluntary AD&D Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(beneficiaryddarrowLink, "Beneficiary dropdown arrow Link");
			WebElement noLink=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Yes')]"));
			function.clickUsingwait(noLink, "NO Link");

			function.clickUsingJavascript(saveinputbutton, "save button");


			function.clickUsingJavascript(page.benefitbasisarrowLink, "Benefit Basis arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='employeeBenefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");
			function.enterDataUsingwait(page.coverageamountflatdollortxtbox, "5", "coverage amount flat dollor textbox");

			function.clickUsingJavascript(saveinputbutton, "save button");
			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

			String currentdate= startDate;
			String futureDate=endDate;

			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");
			function.clickUsingJavascript(page.tobaccoarrowLink, "Tobacco Preference arrowm link");
			function.clickUsingJavascript(page.yesbutton, "Yes button");


			function.clickUsingJavascript(page.rateEEdd, "Employee Rate Dropdown");
			function.clickUsingwait(page.eeratelink, "Employee Link");

			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(page.ratetobacoopermonthapplicabletxtbox, "100", "Age band End"); 
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Age band End");

			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Voluntary AD&D Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void createemployerPaidSTDPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(employerpaideshorttermdisabilityddLink, "Employer Paid STD Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Employer-Paid Short Term Disability Plan"+date, "Automation Employer-Paid Short Term Disability Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");



			function.clickUsingJavascript(page.basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");



			function.enterDataUsingwait(page.benefitamounttxtbox, "5", "Benefit amount textbox");
			function.enterDataUsingwait(page.benefitperiodtxtbox, "12", "Benefit Period textbox");
			function.enterDataUsingwait(page.eliminationperiodtxtbox, "50", "Elimination Period textbox");




			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");



			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Rates Per Month");


			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Short Term Disability Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	public void createSTDbuyupPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(shorttemdisabilitybuyupddLink, " STD buy up Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Employer-Paid Short Term Disability Buy up Plan"+date, "Automation Employer-Paid Short Term Disability Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");
			function.clickUsingwait(saveinputbutton, "Save button");

			function.clickUsingJavascript(planbasisbuyupoptionarrowLink, "Plan Basis buy-up arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Flat $')]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");

			function.enterDataUsingwait(page.benefitamounttxtbox, "5", "Benefit amount textbox");
			function.enterDataUsingwait(page.benefitperiodtxtbox, "12", "Benefit Period textbox");
			function.enterDataUsingwait(page.eliminationperiodtxtbox, "50", "Elimination Period textbox");

			function.scrollIntoElement(linkedbuyupoptionarrowLink, "");
			function.clickUsingwait(linkedbuyupoptionarrowLink, " buy-up arrow Link");
			WebElement linkedbasisplan=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'Automation Nayya Employer-Paid Short Term Disability Plan')]"));
			function.clickUsingwait(linkedbasisplan, " Automation Nayya Employer-Paid Short Term Disability Plan Link");
			function.enterDataUsingwait(aggregatemaxttxbox, "70", "Aggregate Max (%)");
			function.enterDataUsingwait(aggregateweeklymaxttxbox, "50", "Aggregate Weekly Max ($)");
			function.clickUsingwait(saveinputbutton, "continue button");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");
			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");
			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(page.ratetobacoopermonthapplicabletxtbox, "100", "Tobacco Rate	"); 
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Non-Tobacco Rate");
			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Short Term Disability Buy up Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void createemployerPaidLTDPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(employerpaidlongtermdisabilityddLink, "Employer Paid LTD Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Employer-Paid Long Term Disability Plan"+date, "Automation Employer-Paid Long Term Disability Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");



			function.clickUsingJavascript(page.basicbenefitbasisarrowLink, "Benefit Basis arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@id='benefitBasis-menu']/li[contains(.,'Flat $')][not(contains(.,' with'))][not(contains(.,' ('))]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");



			function.enterDataUsingwait(page.benefitamounttxtbox, "5", "Benefit amount textbox");
			function.enterDataUsingwait(page.benefitperiodtxtbox, "12", "Benefit Period textbox");
			function.enterDataUsingwait(page.eliminationperiodtxtbox, "50", "Elimination Period textbox");




			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");

			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");



			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");

			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "Age band start");
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Rates Per Month");


			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Long Term Disability Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void createLTDbuyupPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);

			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();
			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(longTermDisabilitybuyupddLink, " LTD buy up Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Employer-Paid Long Term Disability Buy up Plan"+date, "Automation Employer-Paid Long Term Disability Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");
			function.clickUsingwait(saveinputbutton, "Save button");

			function.clickUsingJavascript(planbasisbuyupoptionarrowLink, "Plan Basis buy-up arrow Link");
			WebElement flatdollorElement=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(.,'Flat $')]"));
			function.clickUsingwait(flatdollorElement, "Flat$ Link");

			function.enterDataUsingwait(page.benefitamounttxtbox, "5", "Benefit amount textbox");
			function.enterDataUsingwait(page.benefitperiodtxtbox, "12", "Benefit Period textbox");
			function.enterDataUsingwait(page.eliminationperiodtxtbox, "50", "Elimination Period textbox");

			function.scrollIntoElement(linkedbuyupoptionarrowLink, "");
			function.clickUsingwait(linkedbuyupoptionarrowLink, " buy-up arrow Link");
			WebElement linkedbasisplan=driver.findElement(By.xpath("//ul[@aria-hidden='false']/li/div[contains(text(),'Automation Nayya Employer-Paid Long Term Disability Plan')]"));
			function.clickUsingwait(linkedbasisplan, " Automation Nayya Employer-Paid Short Term Disability Plan Link");
			function.enterDataUsingwait(aggregatemaxttxbox, "70", "Aggregate Max (%)");
			function.enterDataUsingwait(aggregateweeklymaxttxbox, "50", "Aggregate Weekly Max ($)");
			function.clickUsingwait(saveinputbutton, "continue button");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.clickUsingJavascript(page.entermanuallybutton, "Enter Manually Button");

			function.enterDataUsingwait(page.effectivefromtxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expirationdatetxtbox, futureDate, "Expired date textbox");
			function.enterDataUsingwait(page.agebandstarttxtbox, "18", "Age band start");
			function.enterDataUsingwait(page.agebandendtxtbox, "65", "Age band End");
			function.enterDataUsingwait(page.rateapplicablettxbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(page.ratetobacoopermonthapplicabletxtbox, "100", "Tobacco Rate	"); 
			function.enterDataUsingwait(page.nontobaccopermonthtxtbox, "100", "Non-Tobacco Rate");
			function.clickUsingJavascript(page.plansavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Employer-Paid Long Term Disability Buy up Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void createIdentityProtectionPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(identityProtectionLink, " Identity Protection Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Identity Protection Plan"+date, "Automation Identity Protection Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(identityprotectneeonlytxtbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(identityprotectnfamilytxtbox, "100", "Tobacco Rate	"); 
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Identity Protection Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void createLegalPlan(String date)
	{



		try {
			ManagePlanPage page = PageFactory.initElements(driver, ManagePlanPage.class);
			ProposalCreationAndApprovePage propPage = PageFactory.initElements(driver, ProposalCreationAndApprovePage.class);
			String startDate=ApplicationCommonFunction.currentYearStartDate();
			String endDate=ApplicationCommonFunction.currentYearEndDate();

			function.clickUsingJavascript(addPlanbutton, "Add Plan Button");
			function.clickUsingJavascript(selectbenefitarrowLink, "add Plan dropdown Link");
			function.clickUsingwait(legalLink, " Legal Plan Link");
			function.clickUsingJavascript(continuebutton, "continue button");


			function.clickUsingJavascript(propPage.plantyperb, " plan type yes radio button");
			function.clickUsingJavascript(propPage.carrierarrowlink, "Carrier arrow Link");
			function.clickUsingwait(carrierNameLink, "UnitedHealthcare Link");


			function.enterDataUsingwait(propPage.plannametxtbox, "Automation Nayya Legal Plan"+date, "Automation Nayya Legal Plan");
			function.enterDataUsingwait(page.effectivefromtxtbox, startDate, ""+startDate+" start Date");
			function.enterDataUsingwait(propPage.effectivetotxtbox, endDate, ""+endDate+" end Date");

			function.clickUsingJavascript(propPage.saveandaddratebutton, "save and add rate button");
			ApplicationCommonFunction.waitForElement(5);
			String currentdate= startDate;
			String futureDate=endDate;
			function.clickUsingJavascript(page.selectcategoryLink, "select category link");
			function.clickUsingwait(page.tieredlink, "Tiered link");
			function.clickUsingJavascript(page.addrates, "Add rates link");
			ApplicationCommonFunction.waitForElement(10);
			function.enterDataUsingwait(page.effectivedatetxtbox, currentdate, "Effective date textbox");
			function.enterDataUsingwait(page.expiredatetxtbox, futureDate, "Expired date textbox");

			function.enterDataUsingwait(identityprotectneeonlytxtbox, "100", "Rates Applicable Per ");
			function.enterDataUsingwait(identityprotectnfamilytxtbox, "100", "Tobacco Rate	"); 
			function.clickUsingJavascript(page.ratesavebutton, "Save button");
			function.clickUsingJavascript(page.backbutton, "Back button");
			function.clickUsingJavascript(page.customplanlink, "Select Plan Category arrow link");
			function.clickUsingwait(page.shelflink, "Shelf link");
			function.clickUsingJavascript(page.searchbyarrowlink, "search arrow link");
			function.clickUsingJavascript(page.plannamerb, "Plan radio");
			function.enterDataUsingwait(page.searchtxtbox, "Automation Nayya Legal Plan"+date, "search textbox");
			function.clickUsingJavascript(page.searchfilterbutton, "Search filter button");
			function.clickUsingJavascript(propPage.threedotLink, "Three dot button");
			function.clickUsingJavascript(propPage.activatebutton, "Activate button");
			function.clickUsingJavascript(propPage.yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void createProposalForNayya()
	{



		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NayyaProposalCreationTestData", "LoginData");
			Map<String, List<String>> proposaldatamap=ExcelUtils.getMultipleRowsFromExcel("NayyaProposalCreationTestData", "ProposalCreationData");
			ProposalNewERAndEECreationPage prop=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			function.clickUsingJavascript(prop.clientLink, "Client Link");
			ApplicationCommonFunction.waitForElement(5);

			String companyName=map.get("ER_Email").get(0).trim().replace("@mailinator.com", "");
			function.enterDataUsingwait(prop.searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(prop.searchemployersBtn, "Search Employer button");
			ApplicationCommonFunction.waitForElement(5);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+map.get("ER_Email").get(0).trim().replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(prop.createproposal, "Create Proposal");
			function.clickUsingJavascript(continuebutton, "Continue button");
			ApplicationCommonFunction.waitForElement(9);
			function.clickUsingJavascript(prop.skipandcontinuebutton, "Skip And Continue button");
			String date= ApplicationCommonFunction.getCurrentSystemDate();
			String currentplusoneweek=function.cuurrentDatePlusSevenDays();
			function.scrollIntoElement(prop.midnighttxtbox, "");
			function.enterDataUsingwait(prop.openenrollmentperiodtxtbox, date, "Current Day Date");
			function.enterDataUsingwait(prop.midnighttxtbox, currentplusoneweek, "Current Day Date");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.addidtionalallbenefitcb, "");
			function.clickUsingwait(prop.addidtionalallbenefitcb, "All checkbox");
			function.clickUsingwait(prop.pfmlcb, "Paid Family Leave checkbox");
			function.clickUsingwait(prop.dblcb, " checkbox");

			function.clickUsingwait(voluntrystdcb, "Voluntry STD checkbox");
			function.clickUsingwait(voluntryltdcb, " Voluntry LTD checkbox");

			function.clickUsingwait(prop.supplimentalmedicalcb, "Supplemental Medical checkbox");
			function.clickUsingwait(prop.gapmedicalcb, "Gap Medical checkbox");
			function.clickUsingwait(prop.telemedicinecb, " Telemedicine checkbox");
			function.clickUsingwait(prop.wellnesscb, " Wellness checkbox");
			function.scrollIntoElement(identityprotectionplancb, "");
			function.clickUsingwait(legalcb, " Legal checkbox");
			function.clickUsingwait(identityprotectionplancb, " Identity Protection checkbox");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.scrollIntoElement(prop.visiondependent2plantxtbox, "");
			function.enterDataUsingwait(prop.medicaldependent1plantxtbox, proposaldatamap.get("MedicalEEShare").get(0), "medical contribution");
			function.enterDataUsingwait(prop.medicaldependent1p2antxtbox, proposaldatamap.get("MedicalDependentShare").get(0), "medical contribution");
			function.enterDataUsingwait(prop.dentaldependent1plantxtbox, proposaldatamap.get("DentalEEShare").get(0), "Dental contribution");
			function.enterDataUsingwait(prop.dentaldependent2plantxtbox, proposaldatamap.get("DentalDependentShare").get(0), "Dental contribution");
			function.scrollIntoElement(prop.visiondependent2plantxtbox, "");
			function.enterDataUsingwait(prop.visiondependent1plantxtbox, proposaldatamap.get("VisionEEShare").get(0), "Vision contribution");
			function.enterDataUsingwait(prop.visiondependent2plantxtbox, proposaldatamap.get("VisionDependentShare").get(0), "Vision contribution");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.scrollIntoElement(prop.parkingLimittxtbox, "");
			function.enterDataUsingwait(prop.hraemployeeContributiontxtbox, proposaldatamap.get("HRAEE").get(0), "HRA employee Contribution");
			function.enterDataUsingwait(prop.hraemployeeSpouseContributiontxtbox,proposaldatamap.get("HRASpouse").get(0), "HRA employee Spouse Contribution");
			function.enterDataUsingwait(prop.hraemployeeDependentContributiontxtbox, proposaldatamap.get("HRAChildren").get(0), "HRA employee dependent Contribution");
			function.enterDataUsingwait(prop.hrafamilyContributiontxtbox, proposaldatamap.get("HRAFamily").get(0), "HRA family Contribution");
			function.enterDataUsingwait(prop.hsaemployeeContributiontxtbox, proposaldatamap.get("HSAEE").get(0), "HSA employee Contribution");
			function.enterDataUsingwait(prop.hsaemployeeSpouseContributiontxtbox, proposaldatamap.get("HSASpouse").get(0), "HSA employee Spouse Contribution");
			function.enterDataUsingwait(prop.hsaemployeeDependentContributiontxtbox, proposaldatamap.get("HSAChildren").get(0), "HSA employee Dependent Contribution");
			function.enterDataUsingwait(prop.hsafamilyContributiontxtbox, proposaldatamap.get("HSAFamily").get(0), "HSA Family Contribution");
			function.enterDataUsingwait(prop.fsaemployeeContributiontxtbox, proposaldatamap.get("FSA").get(0), "fsa employee Contribution");
			function.enterDataUsingwait(prop.lpfsaemployeeContributiontxtbox, proposaldatamap.get("LPFSA").get(0), "lpfs employee Contribution");
			function.enterDataUsingwait(prop.dcfaemployeeContributiontxtbox, proposaldatamap.get("DCAP").get(0), "dcfa employee Contribution");
			ApplicationCommonFunction.waitForElement(5);
			function.enterData(prop.transitLimittxtbox, proposaldatamap.get("Transit").get(0), "Transit Limit");
			function.enterData(prop.parkingLimittxtbox, proposaldatamap.get("Parking").get(0), "parking Limit");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);





			function.enterData(identityprotectionplantxtbox, proposaldatamap.get("Identity Protection").get(0), "Identity Protection");
			function.enterData(identityprotectionplanchildtxtbox, proposaldatamap.get("Identity Protection").get(0), "Identity Protection");
			function.enterData(legaltxtbox, proposaldatamap.get("Legal").get(0), "Legal");
			function.enterData(legalchildtxtbox, proposaldatamap.get("Legal").get(0), "Legal");

			function.clickUsingJavascript(prop.nextbutton, "Next button");

			ApplicationCommonFunction.waitForElement(5);

			function.scrollIntoElement(prop.salarychangesupplementaddrb, "");
			function.clickUsingJavascript(prop.salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(prop.salarychangesupplementliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(prop.salarychangesupplementaddrb, "1st of the month following salary change radio button");




			function.clickUsingJavascript(basicltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(stdbuyuprb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(erpaidltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(ltdbuyuprb, "1st of the month following salary change radio button");




			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.gotitbutton, "Got it button");

			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationmedicalplanheader, "Automation Medical Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationdentalplanheader, "Automation Dental Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationvisionplanheader, "Automation Vision Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationhospitalindemnityplanheader, "Automation Hospital Indemnity");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationbasiclifeplanheader, "Automation Voluntary Life");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationaddedVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(prop.auomationaddedvoluntaryadplanheader, "Automation Voluntary AD&D");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");


			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.glassiconlink, "glass icon");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(prop.searchbox, "");
			function.enterAndPressEnterUsingAction(prop.searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(prop.addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(prop.nextbutton, "Next button");

			function.clickUsingJavascript(prop.finalizebutton, "Finalize button");
			function.clickUsingJavascript(prop.sharewithemployerbutton, "Share with employer button");

			WebElement notifyelement=driver.findElement(By.xpath("//p/span[contains(text(),'"+map.get("ER_Email").get(0).trim().replace("@mailinator.com", "")+"')]"));
			function.isElementPresent(notifyelement, "Verified ER company name");
			function.isElementPresent(notifyelement, "Notify Client text");

			function.clickUsingJavascript(prop.notifyemployerbutton, "Notify employer button");
			function.clickUsingJavascript(prop.notifyclienttxt, "Notify Client Text");
			function.clickUsingJavascript(prop.notifyemployerbutton, "Notify employer button");
			getScreenshot("2");
			function.isElementPresent(prop.congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(prop.sharedmessagetxt, "Your package has now been shared with your client! text");


			function.clickUsingJavascript(prop.clientmainmenulink, "Clients main menu link");

			int size=driver.findElements(By.xpath(" //tr[td[contains(.,'Sent For Approval')]]/td[contains(.,'"+date+"')]")).size();
			if(size==1 || size==2)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Sent For Approval and proposal creation and start date ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify Sent For Approval and proposal creation and start date ", ExtentColor.RED));

			}

			getScreenshot("1");

		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}


	}

	public void verifyProposalbyERLogin()
	{

		try {
			ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);

			function.clickUsingJavascript(page.viewproposalLink, "View Proposal link");
			function.isElementPresent(page.auomationfinalmedicalplanheader, "Automation Medical Plan");
			function.isElementPresent(page.auomationfinaldentalplanheader, "Automation Dental Plan");
			function.isElementPresent(page.auomationfinalvisionplanheader, "Automation Vision Plan");

			function.isElementPresent(page.auomationfinalcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.isElementPresent(page.auomationfinalaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.isElementPresent(page.auomationfinalcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.isElementPresent(page.auomationfinalhospitalindemnityplanheader, "Automation Hospital Indemnity");

			function.isElementPresent(page.auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(page.auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(page.auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			function.scrollIntoElement(page.acceptproposalbutton, "");	
			function.clickUsingJavascript(page.acceptproposalbutton, "Accept Proposal button");
			function.clickUsingJavascript(continuebutton, "Continue button");

			function.isElementPresent(page.auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(page.auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(page.auomationvoluntaryadplanheader, "Automation Voluntary AD&D");

			function.clickUsingJavascript(page.sharewithemployeebutton, "Share with employee button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(page.gotitbutton, "Got it button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(page.notifyemployeebutton, "Notify employees  button");
			function.clickUsingJavascript(page.notifyemployeebutton, "Notify employees  button");
			function.isElementPresent(page.congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(page.sharedEEmessagetxt, "You have successfully created the benefits package. text");


		} catch (Exception e) {
			e.printStackTrace();
		} 

	}



	public void submitNayyaProposalbyEELogin()
	{

		try {


            
			ApplicationCommonFunction.waitForElement(120);
			ProposalNewERAndEECreationPage page = PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);


			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NayyaProposalCreationTestData", "LoginData");
			Map<String, List<String>> mapproposal=ExcelUtils.getMultipleRowsFromExcel("NayyaProposalCreationTestData", "ProposalCreationData");

			function.clickUsingJavascript(page.mybenefitlink, "My Benefits Link");
			function.clickUsingJavascript(continuebutton, "Continue button");

			function.clickUsingJavascript(page.norb, "No radio button for Tobacco ");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(helpmechoosebutton, "Continue button");
			ApplicationCommonFunction.waitForElement(30);
			//function.isElementPresent(welcomeNayyaText, "Welcome to Nayya");
			List<WebElement> iframe=driver.findElements(By.xpath("//iframe"));
			driver.switchTo().frame(iframe.get(0));
			//function.isElementPresent(welcomeNayyaText, "Welcome to Nayya");
			function.clickUsingJavascript(startbutton, "Start button");
			if(agreebutton.size()>0)
			{
				function.clickUsingJavascript(agreebutton.get(0), "agree button");
			}
			function.scrollIntoElement(tobaccouseicon, "");
			function.clickUsingwait(tobaccouseicon, "Tobacco use button");
			function.clickUsingwait(yesddLink, "Yes Link");

			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingwait(spousecb, "Spouse cb");
			function.scrollIntoElement(childrencb, "");

			function.clickUsingwait(childrencb, "children cb");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.enterDataUsingwait(dateofbirthtxtbox, map.get("Date of Birth").get(0), map.get("Date of Birth").get(0));
			function.scrollIntoElement(dependenticon, "");
			function.clickUsingwait(dependenticon, "Dependent Icon");
			function.clickUsingJavascript(dependsonmecverageLink, "Depends on me for coverage Link");

			function.scrollIntoElement(employmentstatusicon, "");
			function.clickUsingwait(employmentstatusicon, "Employment status Icon");
			function.clickUsingJavascript(employedLink, "Employed Link");

			function.clickUsingwait(salarylabel, "Salary Label");

			function.enterDataUsingwait(annualsalarytxtbox, map.get("Annual Salary").get(0), map.get("Annual Salary").get(0));

			function.scrollIntoElement(tobacoddicon, "");
			function.clickUsingwait(tobacoddicon, "Tobacco Icon");
			function.clickUsingJavascript(yesddLink, "Yes Link");
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);

			if(coveragenosizecb.size()==0)
			{
			function.clickUsingwait(coveragemedicalnorb, "coverage medical no radio button");
			}
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);


			function.scrollIntoElement(primarycarevisiticon, "");
			function.clickUsingwait(primarycarevisiticon, "Primary care visit Icon");
			function.clickUsingwait(primarycarevisitcountLink, "Primary care visit count Link");

			function.scrollIntoElement(specialcarevisiticon, "");
			function.clickUsingwait(specialcarevisiticon, "Special care visit  Icon");
			function.clickUsingwait(specialcarevisitLink, "Special care visit Link");
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.scrollIntoElement(publictransportcb, "");
			if(publictransportsizecb.size()==0)
			{
			function.clickUsingwait(publictransportcb, "public transport checkbox");
			function.clickUsingwait(cartransportcb, "car Transport checkbox");
			function.clickUsingwait(walkcb, "Walk checkbox");
			}
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);

             if(yesanswersizecb.size()==0)
             {
			function.clickUsingwait(yesanswercb, "Yes checkbox");
             }
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);

			 if(buyingsellinghomesizecb.size()==0)
             {
			function.scrollIntoElement(buyingsellinghomecb, "");
			function.clickUsingwait(buyingsellinghomecb, "Buying and selling home checkbox");
			function.clickUsingwait(havingbabycb, "Having Baby checkbox");
             }
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);

			 if(highbpsizecb.size()==0)
             {
			function.scrollIntoElement(highbpcb, "");
			function.clickUsingwait(highbpcb, "High BP checkbox");
             }
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			if(cancerhistoryrbsizecb.size()==0)
            {
			function.scrollIntoElement(cancerhistoryrb, "");
			function.clickUsingwait(cancerhistoryrb, "Cancer History Radio button");
            }
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			if(prescriptionnosizerb.size()==0)
			{
			function.clickUsingwait(prescriptionnorb, "no Radio button");
			}
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			
			if(visionyessizerb.size()==0)
			{
			function.clickUsingwait(visionyesrb, "Yes Radio button");
			}
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			if(crownsizerb.size()==0)
			{
			function.scrollIntoElement(crownscb, "");
			function.clickUsingwait(dentalcleaningcb, "dental filling checkbox");
			function.clickUsingwait(cavityfillingcb, "cavity filling checkbox");
			function.clickUsingwait(crownscb, "crown checkbox");
			}
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			
			if(lowerpremiumoptionsizerb.size()==0)
			{
			function.scrollIntoElement(lowerpremiumoptionrb, "");
			function.clickUsingwait(lowerpremiumoptionrb, "Lower premium radio button");
			}
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(10);

			function.scrollIntoElement(rainydayfundicon, "");
			function.clickUsingJavascript(rainydayfundicon, "Rainy Day fund  Icon");
			function.clickUsingwait(rainydaysavingLink, "I have savings Link");

			function.scrollIntoElement(rainydayfunddurationicon, "");
			function.clickUsingwait(rainydayfunddurationicon, "Rainy Day fund  duration  Icon");
			function.clickUsingwait(rainydayfunddurationLink, "A few weeks Link");

			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(nextbutton, "Next button");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(continueenrollmentLink, "continue enrollment button");
			driver.switchTo().defaultContent();
			function.clickUsingJavascript(selectcoveragebutton, "Select coverage button");
			function.clickUsingJavascript(selectbenefitbutton, "Select benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select benefit button");
			function.clickUsingJavascript(continuebutton, "continue button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.clickUsingJavascript(voluntaryplanddlink, "Voluntary Plan Link");
			function.clickUsingwait(planvalueLink, "Plan Value link");
			function.clickUsingJavascript(selectbenefitbutton, "select benefit button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.enterDataUsingwait(parkingtxtbox, mapproposal.get("Parking").get(0), mapproposal.get("Parking").get(0));
			function.enterDataUsingwait(transittxtbox, mapproposal.get("Transit").get(0), mapproposal.get("Transit").get(0));
			function.clickUsingJavascript(selectbenefitbutton, "Select benefit button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.clickUsingJavascript(nextbenefitbutton, "Next button");
			function.clickUsingJavascript(continuebutton, "continue button");
			function.clickUsingJavascript(continueenrollment2Link, "continue enrollment button");
			function.clickUsingJavascript(continuebutton, "continue button");

			function.clickUsingJavascript(maritalstatuddlink, "Marital status button");
			function.clickUsingwait(marriedLink, "Married Link");
			function.clickUsingJavascript(continuebutton, "continue button");
			function.clickUsingJavascript(continuebutton, "continue button");
			function.clickUsingJavascript(continuebutton, "continue button");
			function.clickUsingJavascript(continuebutton, "continue button");

			function.clickUsingwait(addbeneficiaryButton, "Add Beneficiary button");
			function.enterDataUsingwait(firstnametxtbox, map.get("memberfirstname").get(0), map.get("memberfirstname").get(0));
			function.enterDataUsingwait(lastnametxtbox, map.get("memberlastname").get(0), map.get("memberlastname").get(0));
			function.enterDataUsingwait(childdateofbirthtxtbox, map.get("memberdob").get(0), map.get("memberdob").get(0));
			function.clickUsingJavascript(relationshipddLink, "Realtionship arrow Link");
			function.clickUsingwait(spouseLink, "Spouse ");
			function.clickUsingwait(appliedforcb, "Applied for checkbox ");
			function.enterDataUsingwait(percentagetxtbox,map.get("percentage").get(0), map.get("percentage").get(0));
			function.enterDataUsingwait(addressline1txtbox, map.get("Address Line1").get(0), map.get("Address Line1").get(0));
			function.enterDataUsingwait(ziptxtbox, map.get("Address Line1").get(0), map.get("Zip Code").get(0));


		} catch (Exception e) {
			getScreenshot("1");
			e.printStackTrace();
		}


	}


	
	public void resetEnrollment(String erEmaild)
	{
		
		try {
			ApplicationCommonFunction.waitForElement(7);
			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			function.clickUsingJavascript(page.clientsLink, "Client Link");
			ApplicationCommonFunction.waitForElement(7);
			function.enterDataUsingwait(page.searchemployers_txtbox, erEmaild.replace("@mailinator.com", ""), "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			ApplicationCommonFunction.waitForElement(3);
			WebElement searchedCompanyLink=driver.findElement(By.xpath("//a[contains(.,'"+erEmaild.replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(searchedCompanyLink, "erEmaild ER Link");
			function.clickUsingJavascript(manageEmployeeLink, "Manage EE Link");
			ApplicationCommonFunction.waitForElement(3);
			function.clickUsingJavascript(threedotEELink, "Three dot for EE Link");
			function.clickUsingJavascript(resetenrollmentLink, "Reset EE enrollment Link");
			function.clickUsingJavascript(yesbutton, "Yes button");
			ApplicationCommonFunction.waitForElement(5);
			getScreenshot("resetEnrollment");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
		
	}


}

