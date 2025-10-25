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
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class ProposalNewERAndEECreationPage extends BaseTestClass {
	public static String employerName="";
	
	@FindBy(xpath = "//span[contains(.,'Upload Logo')]")
	public WebElement uploadlogoimg;
	
	@FindBy(id="upload-logo")
	public WebElement logoimage;
	
	@FindBy(id="create_account")
	public WebElement continueBtn;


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
	public WebElement createcontinueBtn;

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

	@FindBy(xpath ="(//input[@type='password'])[1]")
	public WebElement newuserpassword_txtbox;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	public WebElement confirmpass_txtbox;

	@FindBy(xpath = "//label//input[@type='checkbox']/../..")
	public WebElement accept_cb;

	@FindBy(xpath = "//button[@type='submit']")
	public WebElement registeremployer_button;

	@FindBy(xpath = "//input[@value='Register as Employee']")
	public WebElement registeremployee_button;

	@FindBy(xpath = "//input[@value='Register as Broker']")
	public WebElement registerBroker_button;

	@FindBy(xpath = "//button[contains(.,'Department')]")
	public WebElement addnewdeptbtn;

	@FindBy(xpath = "//select[@id='segment']/following-sibling::span/span[1]")
	public WebElement classarrowLink;

	@FindBy(xpath = "//li[contains(.,'Class A')]")
	public WebElement classvalue;

	@FindBy(xpath = "//li[contains(.,'Default')]")
	public WebElement defaultvalue;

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

	@FindBy(xpath = "//input[@id='dobSpouse']")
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
	public WebElement countyeearrowLink;

	@FindBy(xpath = "//select[@name='employee.contactDetails.address.state']/following-sibling::span/span[1]")
	public WebElement statearrowLink;


	@FindBy(xpath = "//button[contains(.,'Save Employee')]")
	public WebElement saveEmployeeandSendEmailButton;

	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelbutton;



	@FindBy(name="employee.ssn_1")
	public WebElement ssn1txtbox;

	@FindBy(name="employee.ssn_2")
	public WebElement ssn2txtbox;

	@FindBy(name="employee.ssn_3")
	public WebElement ssn3txtbox;

	@FindBy(id="inbox-name")
	public WebElement emailinputbox;

	@FindBy(id="getinbox")
	public WebElement emailsearchLink;

	@FindBy(xpath ="(//div[contains(text(),'Register on Uzio!')])[1]")
	public WebElement registererLink;

	@FindBy(xpath ="(//a[contains(.,'Register Now') or contains(.,'REGISTER NOW')])[1]")
	public WebElement registernowLink;

	@FindBy(xpath="//input[@value='Submit']")
	public WebElement submitbtn;

	@FindBy(name="password")
	public WebElement passwordtxtbox;

	@FindBy(name="confirmPassword")
	public WebElement confirmpasswordtxtbox;


	@FindBy(xpath = "//button[contains(.,'Add dependent')]")
	public WebElement adddependentbutton;

	@FindBy(xpath = "//select[@name='member_relation']/following-sibling::span/span[1]")
	public WebElement relationshiparrow;


	@FindBy(xpath = "//li[contains(.,'Child')]")
	public WebElement childvaluedd;

	@FindBy(id="member_firstname")
	public WebElement memeberfirstname;

	@FindBy(name="member_LastName")
	public WebElement memberlastname;


	@FindBy(xpath="//input[@name='member_dob']")
	public WebElement memeberdob;

	@FindBy(xpath = "(//label[input[@name='member_gender']])[1]")
	public WebElement membermalegender;


	@FindBy(xpath = "(//button[contains(.,'Add')])[1]")
	public WebElement addmemebrbutton;





	@FindBy(xpath = "//a[contains(.,'Proposal')][contains(.,'Create')]")
	public WebElement createproposal;

	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continuebutton;

	@FindBy(xpath = "//button[contains(.,'Skip & Continue')]")
	public WebElement skipandcontinuebutton;

	@FindBy(name="enrollmentSetupSettings.defaultEnrollmentPeriodDetail.fromDate")
	public WebElement openenrollmentperiodtxtbox;

	@FindBy(name="enrollmentSetupSettings.defaultEnrollmentPeriodDetail.toDate")
	public WebElement midnighttxtbox;

	@FindBy(xpath = "//button[contains(.,'Next')]")
	public WebElement nextbutton;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.medicalContribution.employeePercentage__1")
	public WebElement medicaldependent1plantxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.medicalContribution.dependentPercentage__1")
	public WebElement medicaldependent1p2antxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.dentalContribution.employeePercentage__1")
	public WebElement dentaldependent1plantxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.dentalContribution.dependentPercentage__1")
	public WebElement dentaldependent2plantxtbox;


	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.visionContribution.employeePercentage__1")
	public WebElement visiondependent1plantxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.visionContribution.dependentPercentage__1")
	public WebElement visiondependent2plantxtbox;



	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hracontribution.employeeContribution_1")
	public WebElement hraemployeeContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hracontribution.employeeSpouseContribution_1")
	public WebElement hraemployeeSpouseContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hracontribution.employeeDependentContribution_1")
	public WebElement hraemployeeDependentContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hracontribution.familyContribution_1")
	public WebElement hrafamilyContributiontxtbox;





	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hsacontribution.employeeContribution_1")
	public WebElement hsaemployeeContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hsacontribution.employeeSpouseContribution_1")
	public WebElement hsaemployeeSpouseContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hsacontribution.employeeDependentContribution_1")
	public WebElement hsaemployeeDependentContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.hsacontribution.familyContribution_1")
	public WebElement hsafamilyContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.fsacontribution.employeeContribution_1")
	public WebElement fsaemployeeContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.lpfsacontribution.employeeContribution_1")
	public WebElement lpfsaemployeeContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.dcfsacontribution.employeeContribution_1")
	public WebElement dcfaemployeeContributiontxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.commuterContribution.transitLimit_1")
	public WebElement transitLimittxtbox;

	@FindBy(name="enrollmentSetupWrapper.virtualSegment.commuterContribution.parkingLimit_1")
	public WebElement parkingLimittxtbox;

	@FindBy(name="parkingContri_(0)_1")
	public WebElement parkingtxtbox;


	@FindBy(xpath = "//label[@for='virtualSegment_BASICLIFE_NON_FROZEN_SALARY']")
	public WebElement salarychangebasicliferb;

	@FindBy(xpath = "//label[@for='virtualSegment_SUPPLEMENTALLIFE_NON_FROZEN_SALARY']")
	public WebElement salarychangesupplementliferb;

	@FindBy(xpath = "//label[@for='virtualSegment_SUPPLEMENTALADD_NON_FROZEN_SALARY']")
	public WebElement salarychangesupplementaddrb;

	@FindBy(xpath = "//label[@for='virtualSegment_BASICSTD_NON_FROZEN_SALARY']")
	public WebElement salarychangebasicstdrb;

	@FindBy(xpath = "//label[@for='virtualSegment_VOLUNTARYSTD_NON_FROZEN_SALARY']")
	public WebElement salarychangevoluntarystdrb;

	@FindBy(xpath = "//label[@for='virtualSegment_BASICLTD_NON_FROZEN_SALARY']")
	public WebElement salarychangebasicltdrb;

	@FindBy(xpath = "//label[@for='virtualSegment_VOLUNTARYLTD_NON_FROZEN_SALARY']")
	public WebElement salarychangevoluntaryltdrb;

	@FindBy(xpath = "//button[contains(.,'Got It')]")
	public WebElement gotitbutton;

	@FindBy(xpath = "//button[@class='btn-link vertical-top ng-scope']/span[1]")
	public WebElement glassiconlink;

	@FindBy(id="search")
	public WebElement searchbox;

	@FindBy(xpath = "//h3[contains(.,'Automation Medical Plan')]")
	public WebElement auomationmedicalplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Dental Plan')]")
	public WebElement auomationdentalplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Vision Plan')]")
	public WebElement auomationvisionplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Critical Illness Plan')]")
	public WebElement auomationcriticalillnessplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Accident Insurance')]")
	public WebElement auomationaccidentinsuranceplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Cancer Insurance')]")
	public WebElement auomationcancerinsuranceplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Hospital Indemnity')]")
	public WebElement auomationhospitalindemnityplanheader;


	@FindBy(xpath = "//h3[contains(.,'Automation Basic Life')]")
	public WebElement auomationbasiclifeplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Voluntary Life')]")
	public WebElement auomationaddedVoluntaryLifeplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Voluntary AD&D')]")
	public WebElement auomationaddedvoluntaryadplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Employer-Paid Long Term Disability')]")
	public WebElement auomationaddedemployerpaidlongtermdisabilityplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Employer-Paid Short Term Disability')]")
	public WebElement auomationaddedemployerpaidshorttermdisabilityplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Voluntary Long Term Disability')]")
	public WebElement auomationaddedvoluntarylongtermdisabilityplanheader;

	@FindBy(xpath = "//h3[contains(.,'Automation Voluntary Short Term Disability')]")
	public WebElement auomationaddedvoluntarysorttermdisabilityplanheader;



	@FindBy(xpath = "//h4[contains(.,'Automation Medical Plan')]")
	public WebElement auomationfinalmedicalplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Dental Plan')]")
	public WebElement auomationfinaldentalplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Vision Plan')]")
	public WebElement auomationfinalvisionplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Critical Illness Plan')]")
	public WebElement auomationfinalcriticalillnessplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Accident Insurance')]")
	public WebElement auomationfinalaccidentinsuranceplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Cancer Insurance')]")
	public WebElement auomationfinalcancerinsuranceplanheader;


	@FindBy(xpath = "//h4[contains(.,'Automation Hospital Indemnity')]")
	public WebElement auomationfinalhospitalindemnityplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Basic Life')]")
	public WebElement auomationfinalbasiclifeLifeplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Voluntary Life')]")
	public WebElement auomationVoluntaryLifeplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Voluntary AD&D')]")
	public WebElement auomationvoluntaryadplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Employer-Paid Short Term Disability')]")
	public WebElement auomationemployerpaidshorttermdisabilityplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Voluntary Short Term Disability')]")
	public WebElement auomationemployerpaidvoluntryshorttermdisabilityplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Employer-Paid Long Term Disability')]")
	public WebElement auomationemployerpaidlongtermdisabilityplanheader;

	@FindBy(xpath = "//h4[contains(.,'Automation Voluntary Long Term Disability')]")
	public WebElement auomationvoluntarylongtermdisabilityplanheader;

	@FindBy(xpath = "//button[contains(.,'Finalize')]")
	public WebElement finalizebutton;


	@FindBy(xpath = "//button[contains(.,'Share with employer')]")
	public WebElement sharewithemployerbutton;

	@FindBy(xpath = "(//button[contains(.,'Notify Employer')])[1]")
	public WebElement notifyemployerbutton;

	@FindBy(xpath = "(//button[contains(.,'Add To Cart')])[1]")
	public WebElement addtocartbutton;

	@FindBy(xpath = "(//button[contains(.,'Add to Cart')])")
	public WebElement addtocart2button;
	
	@FindBy(xpath = "(//button[contains(.,'Update in Cart')])")
	public WebElement updatecartbutton;
	@FindBy(xpath = "//h2[contains(.,'Congratulations!')]")
	public WebElement congratemessagetxt;

	@FindBy(xpath = "//h4[contains(.,'Your package has now been shared with your client')]")
	public WebElement sharedmessagetxt;

	@FindBy(xpath = "//h4[contains(.,'You have successfully created the benefits package.')]")
	public WebElement sharedEEmessagetxt;

	@FindBy(xpath ="//h2[contains(text(),'Notify Client')]" )
	public WebElement notifyclienttxt;
	@FindBy(xpath = "//li/span[contains(.,'Client:')]")
	public WebElement clientmainmenulink;

	@FindBy(xpath = "//a[contains(.,'View Proposal')]")
	public WebElement viewproposalLink;

	@FindBy(xpath = "//button[contains(.,'Accept Proposal')]")
	public WebElement acceptproposalbutton;


	@FindBy(xpath = "//button[contains(.,'Share with Employees')]")
	public WebElement sharewithemployeebutton;

	@FindBy(xpath = "(//button[contains(.,'Notify Employees')])[1]")
	public WebElement notifyemployeebutton;

	@FindBy(xpath = "//textarea[@id='customMessage']")
	public WebElement custommessagetextare;

	@FindBy(xpath = "//a[span[contains(.,'Benefits')]]")
	public WebElement mybenefitlink;

	@FindBy(xpath = "//input[@id='lastName']")
	public WebElement lastnametxtbox;

	@FindBy(xpath = "//input[@name='firstName']")
	public WebElement firstnametxtbox;

	@FindBy(xpath = "//label[@for='No']")
	public WebElement norb;

	@FindBy(xpath = "//label[input[@value='false']]")
	public WebElement tobacoouserrb;

	@FindBy(xpath = "//button[contains(.,'Select Benefit')]")
	public WebElement selectbenefitbutton;

	@FindBy(xpath = "//select[@name='mySelf_0']/following-sibling::span/span[1]")
	public WebElement criticalillnessplandd;

	@FindBy(xpath = "//select[@name='mySelf']/following-sibling::span/span[1]")
	public WebElement voluntarylifeplandd;

	@FindBy(xpath = "//li[contains(.,'Select One')]/following-sibling::li")
	public WebElement selectddvalue;

	@FindBy(xpath = "//button[contains(.,'Decline voluntary coverage')]")
	public WebElement declinebutton;

	@FindBy(xpath = "//button[contains(.,'Yes, I want to decline')]")
	public WebElement declineyesbutton;

	@FindBy(xpath = "//button[contains(.,'Continue Enrollment')]")
	public WebElement continueenrollmentbutton;

	@FindBy(xpath = "//input[@name='transitContri_(0)_1']")
	public WebElement transittxtbox;

	@FindBy(name="email")
	public WebElement emailtxtbox;

	@FindBy(xpath = "//button[contains(.,'Save & Continue')]")
	public WebElement saveandcontinuebutton;

	@FindBy(xpath = "//button[contains(.,'Application')]")
	public WebElement submitbutton;


	@FindBy(xpath = "//select[@id='maritalstatus']/following-sibling::span/span[1]")
	public WebElement maritalstatusdd;

	@FindBy(xpath = "//li[contains(.,'Married')]")
	public WebElement maridvalue;

	@FindBy(id="employeeSSN_1")
	public WebElement erssn1txtbox;

	@FindBy(id="employeeSSN_2")
	public WebElement erssn2txtbox;

	@FindBy(id="employeeSSN_3")
	public WebElement erssn3txtbox;

	@FindBy(id="employeeSSN0_1")
	public WebElement eessn1txtbox;

	@FindBy(id="employeeSSN0_2")
	public WebElement eessn2txtbox;

	@FindBy(id="employeeSSN0_3")
	public WebElement eessn3txtbox;

	@FindBy(xpath = "//div[@signature-data='page.signatureData']")
	public WebElement signaturedatalink;

	@FindBy(xpath = "//h2[contains(.,'Electronic Form Consent')]")
	public WebElement electronicconsenttxt;

	@FindBy(xpath = "//button[contains(.,'Accept')]")
	public WebElement acceptbtn;

	@FindBy(xpath = "//h4[contains(.,'made your healthcare coverage decisions for the coming year.')]")
	public WebElement eesubmitcongratestxt;

	@FindBy(xpath = "//div/a[contains(text(),'Specialty Benefits')]")
	public WebElement specialtybenefitsbutton;

	@FindBy(xpath = " //a[contains(.,'Go To My Benefits')]")
	public WebElement gotomybenefitsbutton;


	@FindBy(xpath = "//button[span[@class='icon-add-blue']]")
	public WebElement addplusbutton;

	@FindBy(xpath = "//label[@for='PRIMARYtrust']")
	public WebElement trustrb;

	@FindBy(name="firstName")
	public WebElement trustfirstnametxtbox;

	@FindBy(id="lastName")
	public WebElement trustlastnametxtbox;

	@FindBy(id="trustName")
	public WebElement trustnametxtbox;

	@FindBy(id="dateOfBirth")
	public WebElement dateofbirthtxtbox;

	@FindBy(name="percentage")
	public WebElement percentagetxtbox;

	@FindBy(xpath = "//button[contains(.,'Add')]")
	public WebElement addbutton;


	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.voluntaryStd.VOLUNTARYSTDContribution.employeePercentage__1")
	public WebElement employeevoluntrycontrtxtbox;

	@FindBy(name="workflowDTO.benefitSetupDetailsWraper.enrollmentSetupWrapper.virtualSegment.voluntaryLtd.VOLUNTARYLTDContribution.employeePercentage__1")
	public WebElement childvoluntrycontrtxtbox;



	@FindBy(name="Class A_EMPLOYEE_CONTRIBUTIONdollar_1")
	public WebElement eeHRAtxtbox;

	@FindBy(name="Class A_EMPLOYEE_SPOUSE_CONTRIBUTIONdollar_1")
	public WebElement eeandspouseHRAtxtbox;

	@FindBy(name="Class A_EMPLOYEE_DEPENDENT_CONTRIBUTIONdollar_1")
	public WebElement eeandchildrenHRAtxtbox;

	@FindBy(name="Class A_EMPLOYEE_FAMILY_CONTRIBUTIONdollar_1")
	public WebElement eeandfamilyHRAtxtbox;

	@FindBy(xpath = "//label[@for='planAddedToThisSegment_1']")
	public WebElement defaultclasscb;

	@FindBy(name="annual_contribution0_1")
	public WebElement LPFSAtxtbox;

	@FindBy(id="physicianName")
	public WebElement physcianfirstnametxtbox;

	@FindBy(name="SELFphysicianIdentifier0")
	public WebElement physcianlastnametxtbox;

	@FindBy(id="physicianName")
	public WebElement dentistnametxtbox;

	@FindBy(id="physicianIdentifier")
	public WebElement dentistidentifertxtbox;

	@FindBy(xpath = "//a[contains(.,'Employees')]")
	public WebElement manageemployeeLink;

	@FindBy(xpath = "//a[contains(@href,'#/workflow/employee')]")
	public WebElement eeLink;

	@FindBy(xpath = "//button[contains(.,'Action')]")
	public WebElement actionsbutton;

	@FindBy(xpath = "//button[contains(.,'Back Office')]")
	public WebElement backofficebutton;

	@FindBy(xpath = "//button[contains(.,'Approve/Reject Coverage')]")
	public WebElement approvepackagebutton;

	@FindBy(xpath = "//button[contains(text(),'Send')][@log-action='Send']")
	public WebElement sendbutton;

	@FindBy(xpath = "//select[@name='criticalMember0']/following-sibling::span/span[1]")
	public WebElement criticalmemberzeroarrowLink;

	@FindBy(xpath = "//select[@name='accidental0']/following-sibling::span/span[1]")
	public WebElement accidentarrowLink;

	@FindBy(xpath = "//select[@name='cancer0']/following-sibling::span/span[1]")
	public WebElement cancerinsurancearrowLink;

	@FindBy(xpath = "//select[@name='hospital0']/following-sibling::span/span[1]")
	public WebElement hospitalindemnityzeroarrowLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'APPROVED')]")
	public WebElement approvedlink;

	@FindBy(xpath = "//input[contains(@value,'Save')]")
	public WebElement savebackofficebutton;

	@FindBy(xpath = "//div/label[input[@id='FSA']]")
	public WebElement fsacb;

	@FindBy(name = "annual_contribution0_1")
	public WebElement hsacontrbutiontxtbox;
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	int randomNumber=0;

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



	public void setUpER()
	{

		try {
			//function.clickUsingJavascript(savebtn, "Save and continue button");
			//Thread.sleep(3000);
			//function.clickUsingJavascript(confirmBtn, "confirm Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(skiptourBtn, "Skip tour button");
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void newEmployerCreation(String sheetname,String xlsName,int number,String sheetName, int cellNumber)
	{

		try {
			NewERCreationPage page=PageFactory.initElements(driver, NewERCreationPage.class);
			Thread.sleep(10000);
			
			function.clickUsingwait(adderBtn, "Add Employer Button");
			function.clickUsingwait(enterManuallyBtn, "Add Employer Button");
			Thread.sleep(9000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, sheetname);
			String companyName="uzio"+number;
			function.enterDataUsingwait(page.companyName_txtbox, companyName, "Company Name");
			function.enterDataUsingwait(page.numberoffulltimeEmployee_txtbox,  map.get("Number of Full Time Employees").get(0).toString(), "Number Of full time Employee");
			function.moveToElement(page.zipcode_txtbox, "");
			function.enterDataUsingwait(page.addressline1_txtbox,  map.get("Address Line 1").get(0).toString(), "Address Line 1");
			function.enterDataUsingwait(page.addressline2_txtbox,  map.get("Address Line 2").get(0).toString(), "Address Line 2");
			function.enterDataUsingwait(page.zipcode_txtbox,  map.get("Zip Code").get(0).toString(), "Zip Code");
			function.enterDataUsingwait(page.city_txtbox,  map.get("City").get(0).toString(), "City");
			function.enterDataUsingwait(page.firstName_txtbox, "uzio", "First Name");
			String emailid="uzioemployer"+number+"@mailinator.com";
			String lastName="employer"+number;
			function.enterDataUsingwait(page.lastName_txtbox,  lastName, "Last Name");
			function.enterDataUsingwait(page.emailId_txtbox,  emailid, "Email ID");
			function.enterAndPressEnterUsingAction(page.employerSic_txtbox,  map.get("SIC").get(0).toString(), "Standard Industry Classification");
			if(!(map.get("County").get(0).toString().equals("NA"))) 
			{
				function.scrollIntoElement(page.countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(page.countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				driver.findElement(By.xpath("//div[contains(text(),'"+map.get("County").get(0).toString()+"')]")).click();
			}
			else
			{

				function.scrollIntoElement(page.countyarrowLink, "");
				Thread.sleep(7000);
				function.clickUsingJavascript(page.countyarrowLink, "click on county arrow Link");
				Thread.sleep(7000);
				WebElement countyfirstLink=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li/div)[2]"));
				function.clickUsingwait(countyfirstLink, "");
			}
			
			List<WebElement> clienttypetaxdd=driver.findElements(By.xpath("//select[@name='taxFilingClientType']/following-sibling::span/span[1]"));
			if(clienttypetaxdd.size()>0)
			{

				function.clickUsingJavascript(clienttypetaxdd.get(0),"");
				WebElement taxddLink=driver.findElement(By.xpath("//div[contains(text(),'ASO')]"));
				function.clickUsingwait(taxddLink, "Tax type ASO Link");
			}
			function.scrollIntoElement(uploadlogoimg, "");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\uziologo.png";
			logoimage.sendKeys(path);
			function.clickUsingJavascript(page.savebtn, "Save  Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.okBtn, "ok Button");

			
			//for department
			function.clickUsingJavascript(page.addnewdeptbtn, "Add New Department Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(page.adddeptbtn, "Add  Department Button");

			function.enterDataUsingwait(page.deptname_txtbox, "Department" , "Department");
			function.clickUsingJavascript(page.savebtn, "Save Button");
			Thread.sleep(2000);



			//for job title

			function.clickUsingJavascript(page.addnewjobtitlebtn, "Add New Job Title Button");
			Thread.sleep(2000);
			function.clickUsingJavascript(page.addjobtitlesbtn, "Add JOb Titles Button");

			function.enterDataUsingwait(page.jobname_txtbox, "Job Title" , "Job title");
			function.clickUsingJavascript(page.savebtn, "Save Button");

			Thread.sleep(2000);
			function.clickUsingJavascript(page.workLocationsLink, "Work Location Link");

			

			function.clickUsingJavascript(page.clientLink, "Client Link");
			Thread.sleep(10000);
			function.enterDataUsingwait(page.searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			Thread.sleep(8000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			function.clickUsingJavascript(page.giveAccessEmployerLink, "Give Access Employer Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(page.yesBtn, "Yes Button");
			Thread.sleep(5000);
			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.giveAccessEmployeeLink, "Give Access Employees Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.yesBtn, "Yes Button");
			Thread.sleep(9000);
			function.clickUsingJavascript(page.sendbutton, "send Button");
			Thread.sleep(9000);
			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(15000);
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a/span[text()='"+companyName+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");


			function.clickUsingJavascript(page.sendRegistrationLink, "Send Registration Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.yesBtn, "Yes Button");
			ExcelUtils.setExcelSingleCellValue("ProposalCreationTestData", sheetName,1, cellNumber, emailid);
			ExcelUtils.setExcelSingleCellValue("ProductionHireOnBoarding", sheetName,1, cellNumber, emailid);
			ExcelUtils.setExcelSingleCellValue("MidYearCreationTestData", sheetName,1, cellNumber, emailid);

			Thread.sleep(5000);

		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}

	
	public void updateERDetailsTestData(String xlsName,String sheetName,int rownumber,int cellNumber,String emailid)
	{
		 emailid="uzioemployer"+emailid+"@mailinator.com";
		ExcelUtils.setExcelSingleCellValue(xlsName, sheetName,rownumber, cellNumber, emailid);

	}
	
	public void updateEEDetailsTestData(String xlsName,String sheetName,int rownumber,int cellNumber,String emailid)
	{
		 emailid="uzioemployee"+randomNumber+"@mailinator.com";
		
		ExcelUtils.setExcelSingleCellValue(xlsName, sheetName,rownumber, cellNumber, emailid);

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
			Thread.sleep(9000);
		} catch (Exception e) {
			e.printStackTrace(); 
		}
	}



	public void clickOnClientLink()
	{

		try {
			Thread.sleep(5000);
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
			Thread.sleep(5000);
			function.clickUsingJavascript(eemainMenuLink, "employee main menu link");
			Thread.sleep(3000);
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
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//tr/td/a/span[text()='"+companyName+"']")).click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void createEEManually(int index,String xlsName,String sheetName,int emailIdIndexInSheet)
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
			function.clickUsingwait(employeedobtxtbox, "");
			function.enterOnlyData(employeedobtxtbox, map.get("Date of Birth").get(index), "DOB");
			Thread.sleep(3000);
			function.clickUsingJavascript(malerb, "Male radio button");

			String eeid="uzio"+lastname+"@mailinator.com";
			function.enterData(emailidtxtbox, eeid, "Employee email id");
			function.clickUsingJavascript(continuebtn, "Continue  button");
			function.enterOnlyData(eecodetxtbox, "EEID"+randomNumber, "Employee ID");
			dohtxtbox.click();
			Thread.sleep(7000);
			dohtxtbox.sendKeys(map.get("Date Of Hire").get(index));
			//function.enterData(dohtxtbox, map.get("Date Of Hire").get(index), "Date Of Hire");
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
			function.clickUsingJavascript(classarrowLink, "class arrow link");
			function.clickUsingwait(classvalue, "Class A selected");
			Thread.sleep(3000);
			function.clickUsingJavascript(continuebtn, "Continue  button");
			Thread.sleep(9000);
			function.clickUsingJavascript(adddependentbutton, "Add Dependent  button");
			function.clickUsingJavascript(relationshiparrow, "Relationship member arrow");
			function.clickUsingwait(childvaluedd, "Child selected from dropdown");
			function.enterData(memeberfirstname, map.get("memberfirstname").get(index), "First name");
			function.enterData(memberlastname, map.get("memberlastname").get(index), "Last name");
			Thread.sleep(3000);
			function.clickUsingwait(memeberdob, "");
			Thread.sleep(7000);
			memeberdob.sendKeys(map.get("memberdob").get(index));
			function.clickUsingJavascript(membermalegender, "Male radio button");
			function.clickUsingJavascript(addmemebrbutton, "Add  button");

			function.clickUsingJavascript(continuebtn, "Continue  button");
			Thread.sleep(5000);
			function.enterData(addressline1txtbox, map.get("Address Line1").get(index), "Address Line1 ");
			function.enterData(addressline2txtbox, map.get("Address Line2").get(index), "Address Line2 ");
			function.scrollIntoElement(ziptxtbox, "");
			function.enterData(citytxtbox, map.get("City").get(index), "City");
			Thread.sleep(3000);
			function.enterDataUsingwait(ziptxtbox, map.get("Zip Code").get(index), "Zip code");
			Thread.sleep(7000);
			function.clickUsingJavascript(countyeearrowLink, "County arrow Link");
			Thread.sleep(7000);
			WebElement county=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("County").get(index)+"')])[1]"));
			function.clickUsingwait(county, "county Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(statearrowLink, "State arrow Link");
			Thread.sleep(5000);
			WebElement state=driver.findElement(By.xpath("(//ul[@aria-hidden='false']/li[contains(.,'"+map.get("State").get(index)+"')])[1]"));
			function.clickUsingwait(state, "State Link");
			// function.clickUsingJavascript(continuebtn, "Continue  button");
			function.clickUsingJavascript(saveEmployeeandSendEmailButton, "saveEmployeeandSendEmail Button");
			Thread.sleep(5000);
			function.clickUsingJavascript(eemainMenuLink, "Employee main menu link");
			Thread.sleep(5000);
			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[text()='"+eeid.replace("@mailinator.com", "").replace("uzio", "uzio ")+"']]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(7000);
			function.clickUsingJavascript(sendRegistrationLink, "Send Registration Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(3000);
			ExcelUtils.setExcelSingleCellValue("ProposalCreationTestData", sheetName,index+1, emailIdIndexInSheet, eeid);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void addEEByCensus()
	{

		try {
			randomNumber=function.generateRandomNumber();
			String lastname="employee"+String.valueOf(randomNumber);
			String emailid="uzioemployee"+randomNumber+"@mailinator.com";
			String eeId="EEID"+randomNumber;
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\ProposalProductionEEECensus.xlsm";
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employee Details",4, 4, lastname);
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employee Details",4, 34, emailid);
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employee Details",4, 10, eeId);
			ExcelUtils.setExcelSingleCellValue("ProposalCreationTestData", "LoginData",1, 1, emailid);
			ExcelUtils.setExcelSingleCellValue("MidYearCreationTestData", "LoginData",1, 1, emailid);
			ExcelUtils.setExcelSingleCellValue("NayyaProposalCreationTestData", "LoginData",1, 1, emailid);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void sendRegistrationForEE()
	{
		String emailid="uzioemployee"+randomNumber+"@mailinator.com";
		try {
			function.clickUsingJavascript(eemainMenuLink, "Employee main menu link");
			Thread.sleep(5000);

			function.clickUsingJavascript(driver.findElement(By.xpath("//tr/td[a[contains(text(),'"+emailid.replace("uzio", "").replace("@mailinator.com", "")+"')]]/following-sibling::td//button[@class='hc-three-dots']")), "Three Dot Button");
			Thread.sleep(7000);
			function.clickUsingJavascript(sendRegistrationLink, "Send Registration Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(3000);
			getScreenshot("HireonBoarding");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void loginmailinatorEmailandcheckLinks(String email)
	{

		try {

			Thread.sleep(60000);
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			driver.get("https://www.mailinator.com/");
			String password="Testing@123";
			function.enterDataUsingwait(page.searchtxtbox, email.trim(), ""+email+" entered");
			function.clickUsingJavascript(page.gobutton, "Go Button");
			function.clickUsingJavascript(page.teamuzioLink, "Team uzio link");
			Thread.sleep(7000);
			getScreenshot("registerNewEmployerCreation");
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			Thread.sleep(7000);
			CPProductionSanityPage cppage = PageFactory.initElements(driver, CPProductionSanityPage.class);
			cppage.ValidateEmailloginPageAndTermAndPrivacyLink();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			Thread.sleep(7000);
			WebElement registernow=driver.findElement(By.xpath("//a[contains(.,'Register Now')]"));
			function.clickUsingJavascript(registernow, "Register Now  link");
			function.moveToNewWindow();
			Thread.sleep(3000);
			function.enterData(newuserpassword_txtbox, password, "Password");
			function.enterData(confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			function.clickUsingAction(registeremployer_button, "Register as Employer");
			Thread.sleep(7000);



		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void loginmailinatorEmailAndChangePassword(String email)
	{

		try {

			Thread.sleep(120000);
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			driver.get("https://www.mailinator.com/");
			String password="Testing@123";
			function.enterDataUsingwait(page.searchtxtbox, email.trim(), ""+email+" entered");
			function.clickUsingJavascript(page.gobutton, "Go Button");
			driver.navigate().refresh();
			Thread.sleep(7000);
			function.clickUsingJavascript(page.teamuzioLink, "Team uzio link");
			Thread.sleep(7000);
			getScreenshot("registerNewEmployerCreation");
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			Thread.sleep(3000);
			WebElement registernow=driver.findElement(By.xpath("//a[contains(.,'Register Now')]"));
			function.clickUsingJavascript(registernow, "Register Now  link");
			function.moveToNewWindow();
			function.enterData(newuserpassword_txtbox, password, "Password");
			function.enterData(confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			function.clickUsingAction(registeremployer_button, "Register as Employer");
			Thread.sleep(7000);



		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//label[@for='safeguard']")
	public WebElement addidtionalallbenefitcb;
	
	@FindBy(xpath = "//label[input[@id='PFML']]")
	public WebElement pfmlcb;
	
	@FindBy(xpath = "//label[input[@id='DBL']]")
	public WebElement dblcb;
	
	@FindBy(xpath = "//label[input[@id='LTDBUYUP']]")
	public WebElement ltdbuyupcb;
	
	@FindBy(xpath = "//label[input[@id='BASICLTD']]")
	public WebElement employerpaideltdcb;
	
	@FindBy(xpath = "//label[input[@id='BASICSTD']]")
	public WebElement employerpaidestdcb;
	
	@FindBy(xpath = "//label[@for='STDBUYUP']")
	public WebElement stdbuyupcb;
	
	@FindBy(xpath = "//label[@for='SUPPLEMENTALMEDICAL']")
	public WebElement supplimentalmedicalcb;
	
	
	@FindBy(xpath = "//label[@for='GAPMEDICAL']")
	public WebElement gapmedicalcb;
	
	
	@FindBy(xpath = "//label[@for='TELEMEDICINE']")
	public WebElement telemedicinecb;
	
	@FindBy(xpath = "//label[@for='WELLNESS']")
	public WebElement wellnesscb;
	
	
	
	
	
	
	
	


	public void createProposal()
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "LoginData");
			Map<String, List<String>> proposaldatamap=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "ProposalCreationData");

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);

			String companyName=map.get("ER_Email").get(0).trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(5000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+map.get("ER_Email").get(0).trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(createproposal, "Create Proposal");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(skipandcontinuebutton, "Skip And Continue button");
			String date= ApplicationCommonFunction.getCurrentSystemDate();
			String currentplusoneweek=function.cuurrentDatePlusSevenDays();
			function.scrollIntoElement(midnighttxtbox, "");
			function.enterDataUsingwait(openenrollmentperiodtxtbox, date, "Current Day Date");
			function.enterDataUsingwait(midnighttxtbox, currentplusoneweek, "Current Day Date");
			Thread.sleep(7000);
			function.scrollIntoElement(addidtionalallbenefitcb, "");
			function.clickUsingwait(addidtionalallbenefitcb, "All checkbox");
			function.clickUsingwait(pfmlcb, "Paid Family Leave checkbox");
			function.clickUsingwait(dblcb, " checkbox");
			function.clickUsingwait(ltdbuyupcb, "LTD Buy-Up checkbox");
			
			function.clickUsingwait(employerpaideltdcb, "Employer-paid LTD checkbox");
			function.clickUsingwait(employerpaidestdcb, "Employer-paid STD checkbox");
			function.clickUsingwait(stdbuyupcb, " STD Buy-Up checkbox");
			function.clickUsingwait(supplimentalmedicalcb, "Supplemental Medical checkbox");
			function.clickUsingwait(gapmedicalcb, "Gap Medical checkbox");
			
			function.clickUsingwait(telemedicinecb, " Telemedicine checkbox");
			function.clickUsingwait(wellnesscb, " Wellness checkbox");
			
			
			
			
			
			
			
			
			
			
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(medicaldependent1plantxtbox, proposaldatamap.get("MedicalEEShare").get(0), "medical contribution");
			function.enterDataUsingwait(medicaldependent1p2antxtbox, proposaldatamap.get("MedicalDependentShare").get(0), "medical contribution");
			function.enterDataUsingwait(dentaldependent1plantxtbox, proposaldatamap.get("DentalEEShare").get(0), "Dental contribution");
			function.enterDataUsingwait(dentaldependent2plantxtbox, proposaldatamap.get("DentalDependentShare").get(0), "Dental contribution");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(visiondependent1plantxtbox, proposaldatamap.get("VisionEEShare").get(0), "Vision contribution");
			function.enterDataUsingwait(visiondependent2plantxtbox, proposaldatamap.get("VisionDependentShare").get(0), "Vision contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(parkingLimittxtbox, "");

			function.enterDataUsingwait(hraemployeeContributiontxtbox, proposaldatamap.get("HRAEE").get(0), "HRA employee Contribution");
			function.enterDataUsingwait(hraemployeeSpouseContributiontxtbox,proposaldatamap.get("HRASpouse").get(0), "HRA employee Spouse Contribution");
			function.enterDataUsingwait(hraemployeeDependentContributiontxtbox, proposaldatamap.get("HRAChildren").get(0), "HRA employee dependent Contribution");
			function.enterDataUsingwait(hrafamilyContributiontxtbox, proposaldatamap.get("HRAFamily").get(0), "HRA family Contribution");


			function.enterDataUsingwait(hsaemployeeContributiontxtbox, proposaldatamap.get("HSAEE").get(0), "HSA employee Contribution");
			function.enterDataUsingwait(hsaemployeeSpouseContributiontxtbox, proposaldatamap.get("HSASpouse").get(0), "HSA employee Spouse Contribution");
			function.enterDataUsingwait(hsaemployeeDependentContributiontxtbox, proposaldatamap.get("HSAChildren").get(0), "HSA employee Dependent Contribution");
			function.enterDataUsingwait(hsafamilyContributiontxtbox, proposaldatamap.get("HSAFamily").get(0), "HSA Family Contribution");


			function.enterDataUsingwait(fsaemployeeContributiontxtbox, proposaldatamap.get("FSA").get(0), "fsa employee Contribution");
			function.enterDataUsingwait(lpfsaemployeeContributiontxtbox, proposaldatamap.get("LPFSA").get(0), "lpfs employee Contribution");
			function.enterDataUsingwait(dcfaemployeeContributiontxtbox, proposaldatamap.get("DCAP").get(0), "dcfa employee Contribution");
			Thread.sleep(5000);
			function.enterData(transitLimittxtbox, proposaldatamap.get("Transit").get(0), "Transit Limit");
			function.enterData(parkingLimittxtbox, proposaldatamap.get("Parking").get(0), "parking Limit");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.scrollIntoElement(childvoluntrycontrtxtbox, "");


			function.enterDataUsingwait(employeevoluntrycontrtxtbox, "100", "Voluntary STD contribution ");
			function.enterDataUsingwait(childvoluntrycontrtxtbox, "100", "Voluntary STD contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);

			function.scrollIntoElement(salarychangevoluntaryltdrb, "");


			function.clickUsingJavascript(salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementaddrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicstdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntarystdrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntaryltdrb, "1st of the month following salary change radio button");

			function.clickUsingJavascript(nextbutton, "Next button");
			function.clickUsingJavascript(gotitbutton, "Got it button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationmedicalplanheader, "Automation Medical Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationdentalplanheader, "Automation Dental Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationvisionplanheader, "Automation Vision Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationhospitalindemnityplanheader, "Automation Hospital Indemnity");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationbasiclifeplanheader, "Automation Voluntary Life");
			Thread.sleep(3000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaddedVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaddedvoluntaryadplanheader, "Automation Voluntary AD&D");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(3000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedvoluntarysorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

/*
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaddedemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaddedvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");



			function.scrollIntoElement(auomationemployerpaidlongtermdisabilityplanheader, "");			  
			function.isElementPresent(auomationfinalmedicalplanheader, "Automation Medical Plan");
			function.isElementPresent(auomationfinaldentalplanheader, "Automation Dental Plan");
			function.isElementPresent(auomationfinalvisionplanheader, "Automation Vision Plan");

			function.isElementPresent(auomationfinalcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.isElementPresent(auomationfinalaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.isElementPresent(auomationfinalcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.isElementPresent(auomationfinalhospitalindemnityplanheader, "Automation Hospital Indemnity");

			function.isElementPresent(auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			function.isElementPresent(auomationemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.isElementPresent(auomationemployerpaidvoluntryshorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			function.isElementPresent(auomationemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.isElementPresent(auomationvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");
*/
			function.clickUsingJavascript(finalizebutton, "Finalize button");
			function.clickUsingJavascript(sharewithemployerbutton, "Share with employer button");
			WebElement notifyelement=driver.findElement(By.xpath("//p/span[contains(text(),'"+map.get("ER_Email").get(0).trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.isElementPresent(notifyelement, "Verified ER company name");
			function.isElementPresent(notifyelement, "Notify Client text");

			function.clickUsingJavascript(notifyemployerbutton, "Notify employer button");
			function.clickUsingJavascript(notifyclienttxt, "Notify Client Text");
			function.clickUsingJavascript(notifyemployerbutton, "Notify employer button");

			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(sharedmessagetxt, "Your package has now been shared with your client! text");


			function.clickUsingJavascript(clientmainmenulink, "Clients main menu link");

			int size= driver.findElements(By.xpath(" //tr[td[contains(.,'Sent For Approval')]]/td[contains(.,'"+date+"')]")).size();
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

			function.clickUsingJavascript(viewproposalLink, "View Proposal link");
			//function.scrollIntoElement(auomationemployerpaidlongtermdisabilityplanheader, "");			  
			function.isElementPresent(auomationfinalmedicalplanheader, "Automation Medical Plan");
			function.isElementPresent(auomationfinaldentalplanheader, "Automation Dental Plan");
			function.isElementPresent(auomationfinalvisionplanheader, "Automation Vision Plan");

			function.isElementPresent(auomationfinalcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.isElementPresent(auomationfinalaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.isElementPresent(auomationfinalcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.isElementPresent(auomationfinalhospitalindemnityplanheader, "Automation Hospital Indemnity");

			function.isElementPresent(auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			//function.isElementPresent(auomationemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.isElementPresent(auomationemployerpaidvoluntryshorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			//function.isElementPresent(auomationemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.isElementPresent(auomationvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");


			function.scrollIntoElement(acceptproposalbutton, "");	
			function.clickUsingJavascript(acceptproposalbutton, "Accept Proposal button");
			function.clickUsingJavascript(continuebutton, "Continue button");

			function.isElementPresent(auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			//function.isElementPresent(auomationemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.isElementPresent(auomationemployerpaidvoluntryshorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			//function.isElementPresent(auomationemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.isElementPresent(auomationvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");

			function.clickUsingJavascript(sharewithemployeebutton, "Share with employee button");
			Thread.sleep(3000);
			function.clickUsingJavascript(gotitbutton, "Got it button");
			Thread.sleep(3000);

			// function.enterDataUsingwait(custommessagetextare, "This is Autoamted Proposal Message", "Custom message entered");
			function.clickUsingJavascript(notifyemployeebutton, "Notify employees  button");
			function.clickUsingJavascript(notifyemployeebutton, "Notify employees  button");
			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(sharedEEmessagetxt, "You have successfully created the benefits package. text");


		} catch (Exception e) {
			e.printStackTrace();
		} 

	}

	@FindBy(name="addressLine1")
	public WebElement addressline1EEtxtbox;

	public void verifyProposalbyEE()
	{


		try {


			Thread.sleep(120000);


			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "LoginData");

			function.clickUsingJavascript(mybenefitlink, "My Benefits Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			//function.enterData(addressline1EEtxtbox, "test1", "test1");
			/*
			String erfirstname=firstnametxtbox.getAttribute("value");
			String erLastName=lastnametxtbox.getAttribute("value");
			String expectederlastname=map.get("EE_Email").get(0).trim().replace("uzio", "").replace("@mailinator.com", "");

			if(erfirstname.equals("uzio") && erLastName.equals(expectederlastname))
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified ER first name And Last Name ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify ER first name And Last Name  ", ExtentColor.RED));

			}
			*/
			function.clickUsingJavascript(norb, "No radio button for Tobacco ");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(tobacoouserrb, "No radio button for Tobacco ");
			function.clickUsingJavascript(continuebutton, "Continue button");
			//WebElement chooseplanformself=driver.findElement(By.xpath("//button[@ng-click='navigateToPlanListing()']"));
			function.clickUsingJavascript(nextbutton, "");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");

			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(3000);
			function.clickUsingJavascript(criticalillnessplandd, "Automation Critical illness plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(3000);
			function.scrollIntoElement(voluntarylifeplandd, "");
			function.clickUsingJavascript(voluntarylifeplandd, "Automation Voluntary Life plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(yesbtn, "Yes button");
			Thread.sleep(3000);
			function.scrollIntoElement(voluntarylifeplandd, "");
			function.clickUsingJavascript(voluntarylifeplandd, "Automation Voluntary AD&D plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			//function.clickUsingJavascript(declinebutton, "Decline voluntary coverage button");
			// function.clickUsingJavascript(declineyesbutton, "Yes, I want to decline");
			function.scrollIntoElement(transittxtbox, "");
			function.enterDataUsingwait(transittxtbox, "10", "Enter data for Transit");			  
			function.enterDataUsingwait(parkingtxtbox, "10", "Enter data for Parking");	
			function.scrollIntoElement(selectbenefitbutton, "");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.isElementPresent(auomationfinalmedicalplanheader, "Automation Medical Plan");
			function.isElementPresent(auomationfinaldentalplanheader, "Automation Dental Plan");
			function.isElementPresent(auomationfinalvisionplanheader, "Automation Vision Plan");

			function.isElementPresent(auomationfinalcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.isElementPresent(auomationfinalaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.isElementPresent(auomationfinalcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.isElementPresent(auomationfinalhospitalindemnityplanheader, "Automation Hospital Indemnity");

			function.isElementPresent(auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			//function.isElementPresent(auomationemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			//function.isElementPresent(auomationemployerpaidvoluntryshorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			//function.isElementPresent(auomationemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			//function.isElementPresent(auomationvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");

			function.clickUsingJavascript(continueenrollmentbutton, "Continue Enrollment button");
			function.clickUsingJavascript(continuebutton, "Continue button");

			Thread.sleep(7000);
			String eefirstname=firstnametxtbox.getAttribute("value");
			String eeLastName=lastnametxtbox.getAttribute("value");
			String expectedeelastname=map.get("EE_Email").get(0).trim().replace("uzio", "").replace("@mailinator.com", "");
			String email=emailtxtbox.getAttribute("value");
			String expectedemail=map.get("EE_Email").get(0).trim();

			if(eefirstname.equals("uzio") && eeLastName.equals(expectedeelastname) && email.equals(expectedemail))
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified EE first name And Last Name And Email ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify EE first name And Last Name And Email ", ExtentColor.RED));

			}

			function.clickUsingJavascript(maritalstatusdd, "click on marital status dropdown arrow");
			function.clickUsingwait(maridvalue, "click on Married Value");

			int number=function.generateRandomNumber();
			if(!(String.valueOf(number).length()==4))
			{

				String updatedvalue= String.valueOf(number)+1;
				number=Integer.parseInt(updatedvalue);

			}

			function.scrollIntoElement(erssn3txtbox, "");
			function.enterDataUsingwait(erssn1txtbox, "111", "Enter SSN1 txtbox");
			function.enterDataUsingwait(erssn2txtbox, "22", "Enter SSN1 txtbox");
			function.enterDataUsingwait(erssn3txtbox, String.valueOf(number), "Enter SSN1 txtbox");
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");

			function.scrollIntoElement(eessn3txtbox, "");
			function.enterDataUsingwait(eessn1txtbox, "111", "Enter SSN1 txtbox");
			function.enterDataUsingwait(eessn2txtbox, "22", "Enter SSN1 txtbox");
			function.enterDataUsingwait(eessn3txtbox, String.valueOf(number), "Enter SSN1 txtbox");
			function.scrollIntoElement(saveandcontinuebutton, "");
			Thread.sleep(7000);
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.scrollIntoElement(saveandcontinuebutton, "");
			Thread.sleep(9000);
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(9000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(9000);
			function.scrollIntoElement(saveandcontinuebutton, "");

			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(9000);


			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");


			Thread.sleep(7000);
			/*
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			 */

			function.moveToElement(saveandcontinuebutton, "");
			function.signatureUsingActions(signaturedatalink);
			//Actions ac=new Actions(driver);
			//ac.moveToElement(signaturedatalink).sendKeys(Keys.ENTER).click(signaturedatalink).build().perform();
			Thread.sleep(5000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			int yessize=driver.findElements(By.xpath("//button[contains(.,'Yes')]")).size();
			if(yessize>0)
			{
				function.clickUsingJavascript(yesBtn, "Yes Button");
			}

			int savesize=driver.findElements(By.xpath("//button[contains(.,'Save & Continue')]")).size();
			if(savesize>0)
			{
				function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			}

			function.moveToElement(submitbutton, "");
			function.signatureUsingActions(signaturedatalink);
			//Actions ac1=new Actions(driver);
			//ac1.moveToElement(signaturedatalink).sendKeys(Keys.ENTER).click(signaturedatalink).build().perform();
			function.clickUsingJavascript(submitbutton, "Submit Application");

			//function.isElementPresent(electronicconsenttxt, "Electronic Form Consent");

			int sizeacceptbutton=driver.findElements(By.xpath("//button[contains(.,'Accept')]")).size();
			if(sizeacceptbutton>0)
			{
				function.clickUsingJavascript(acceptbtn, "Accept button");
			}
			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(eesubmitcongratestxt, "That's it. You've made your healthcare coverage decisions for the coming year.");

			//function.isElementPresent(specialtybenefitsbutton, "Specialty Benefit button");
			function.isElementPresent(gotomybenefitsbutton, "Go To My Benefits button");


		} catch (Exception e) {
			getScreenshot("EEproposalSubmission");
			e.printStackTrace();
		}
	}


	public void validatesentforApprovalStatus()
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "LoginData");

			function.clickUsingJavascript(clientLink, "Client Link");
			String companyName=map.get("ER_Email").get(0).trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(5000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+companyName+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			int size= driver.findElements(By.xpath(" //tr[td[contains(.,'Sent For Approval')]]/td[contains(.,'"+date+"')]")).size();
			if(size==1)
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

	public void validatePublishedStatus()
	{

		try {
			Thread.sleep(260000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationTestData", "LoginData");

			function.clickUsingJavascript(clientLink, "Client Link");
			String companyName=map.get("ER_Email").get(0).trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(5000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+companyName+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			int size= driver.findElements(By.xpath(" //tr[td[contains(.,'Published')]]/td[contains(.,'"+date+"')]")).size();
			if(size==1)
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

	public void createProposalWithAllCategorywithZeroAmount(String Environment,String subsheet)
	{





		try {
			Map<String, List<String>> proposaldatamap=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData", subsheet);

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			String eeName=Reusables.DevPropReader("EmployerUserName", Environment);
			String companyName=eeName.trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+eeName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(createproposal, "Create Proposal");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(skipandcontinuebutton, "Skip And Continue button");
			String date= ApplicationCommonFunction.getCurrentSystemDate();
			String currentplusoneweek=function.cuurrentDatePlusSevenDays();
			function.scrollIntoElement(midnighttxtbox, "");
			Thread.sleep(7000);
			function.enterDataUsingwait(openenrollmentperiodtxtbox, date, "Current Day Date");
			function.enterDataUsingwait(midnighttxtbox, currentplusoneweek, "Current Day Date");
			
			function.scrollIntoElement(addidtionalallbenefitcb, "");
			function.clickUsingwait(addidtionalallbenefitcb, "All checkbox");
			function.clickUsingwait(pfmlcb, "Paid Family Leave checkbox");
			function.clickUsingwait(dblcb, " checkbox");
			function.clickUsingwait(ltdbuyupcb, "LTD Buy-Up checkbox");
			
			function.clickUsingwait(employerpaideltdcb, "Employer-paid LTD checkbox");
			function.clickUsingwait(employerpaidestdcb, "Employer-paid STD checkbox");
			function.clickUsingwait(stdbuyupcb, " STD Buy-Up checkbox");
			function.clickUsingwait(supplimentalmedicalcb, "Supplemental Medical checkbox");
			function.clickUsingwait(gapmedicalcb, "Gap Medical checkbox");
			
			function.clickUsingwait(telemedicinecb, " Telemedicine checkbox");
			function.clickUsingwait(wellnesscb, " Wellness checkbox");
			
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(medicaldependent1plantxtbox, proposaldatamap.get("MedicalEEShare").get(0), "medical contribution");
			function.enterDataUsingwait(medicaldependent1p2antxtbox, proposaldatamap.get("MedicalDependentShare").get(0), "medical contribution");
			function.enterDataUsingwait(dentaldependent1plantxtbox, proposaldatamap.get("DentalEEShare").get(0), "Dental contribution");
			function.enterDataUsingwait(dentaldependent2plantxtbox, proposaldatamap.get("DentalDependentShare").get(0), "Dental contribution");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(visiondependent1plantxtbox, proposaldatamap.get("VisionEEShare").get(0), "Vision contribution");
			function.enterDataUsingwait(visiondependent2plantxtbox, proposaldatamap.get("VisionDependentShare").get(0), "Vision contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(parkingLimittxtbox, "");
			Thread.sleep(5000);
			function.enterDataUsingwait(hraemployeeContributiontxtbox, proposaldatamap.get("HRAEE").get(0), "HRA employee Contribution");
			function.enterDataUsingwait(hraemployeeSpouseContributiontxtbox,proposaldatamap.get("HRASpouse").get(0), "HRA employee Spouse Contribution");
			function.enterDataUsingwait(hraemployeeDependentContributiontxtbox, proposaldatamap.get("HRAChildren").get(0), "HRA employee dependent Contribution");
			function.enterDataUsingwait(hrafamilyContributiontxtbox, proposaldatamap.get("HRAFamily").get(0), "HRA family Contribution");
			Thread.sleep(5000);

			function.enterDataUsingwait(hsaemployeeContributiontxtbox, proposaldatamap.get("HSAEE").get(0), "HSA employee Contribution");
			function.enterDataUsingwait(hsaemployeeSpouseContributiontxtbox, proposaldatamap.get("HSASpouse").get(0), "HSA employee Spouse Contribution");
			function.enterDataUsingwait(hsaemployeeDependentContributiontxtbox, proposaldatamap.get("HSAChildren").get(0), "HSA employee Dependent Contribution");
			function.enterDataUsingwait(hsafamilyContributiontxtbox, proposaldatamap.get("HSAFamily").get(0), "HSA Family Contribution");
			Thread.sleep(5000);


			function.enterDataUsingwait(fsaemployeeContributiontxtbox, proposaldatamap.get("FSA").get(0), "fsa employee Contribution");
			function.enterDataUsingwait(lpfsaemployeeContributiontxtbox, proposaldatamap.get("LPFSA").get(0), "lpfs employee Contribution");
			function.enterDataUsingwait(dcfaemployeeContributiontxtbox, proposaldatamap.get("DCAP").get(0), "dcfa employee Contribution");
			Thread.sleep(7000);
			function.enterOnlyData(transitLimittxtbox, proposaldatamap.get("Transit").get(0), "Transit Limit");
			function.enterOnlyData(parkingLimittxtbox, proposaldatamap.get("Parking").get(0), "parking Limit");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(childvoluntrycontrtxtbox, "");


			function.enterDataUsingwait(employeevoluntrycontrtxtbox, "0", "Voluntary STD contribution ");
			function.enterDataUsingwait(childvoluntrycontrtxtbox, "0", "Voluntary STD contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(salarychangevoluntaryltdrb, "");

			Thread.sleep(5000);

			function.clickUsingJavascript(salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementaddrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicstdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntarystdrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntaryltdrb, "1st of the month following salary change radio button");
            function.clickUsingJavascript(nextbutton, "Next button");
			function.clickUsingJavascript(gotitbutton, "Got it button");
			Thread.sleep(9000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationmedicalplanheader, "Automation Medical Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationdentalplanheader, "Automation Dental Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationvisionplanheader, "Automation Vision Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationhospitalindemnityplanheader, "Automation Hospital Indemnity");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			Thread.sleep(10000);
			function.scrollIntoElement(eeHRAtxtbox, "");
			function.enterDataUsingwait(eeHRAtxtbox, "100", "HRA data for Employee");
			function.enterDataUsingwait(eeandchildrenHRAtxtbox, "100", "HRA data for  Employee and children");
			function.enterDataUsingwait(eeandspouseHRAtxtbox, "100", "HRA data for Employee and spouse");
			function.enterDataUsingwait(eeandfamilyHRAtxtbox, "100", "HRA data for Employee and family");
			function.clickUsingJavascript(defaultclasscb, "uncheck default class");
			Thread.sleep(5000);
			function.clickUsingJavascript(addtocart2button, "Add To Cart button");
			Thread.sleep(9000);
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.scrollIntoElement(addtocartbutton, "");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.scrollIntoElement(addtocartbutton, "");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.scrollIntoElement(addtocartbutton, "");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			int cartsize=driver.findElements(By.xpath("(//button[contains(.,'Add To Cart')])[1]")).size();
			if(cartsize>0)
			{
				function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			}

			function.clickUsingJavascript(nextbutton, "Next button");

			/*
			 * if(cartsize>0) { function.clickUsingJavascript(addtocartbutton,
			 * "Add To Cart button"); } function.clickUsingJavascript(nextbutton,
			 * "Next button");
			 */
			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			Thread.sleep(7000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			Thread.sleep(7000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(3000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
/*
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			Thread.sleep(9000);

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
*/
			Thread.sleep(9000);



			function.clickUsingJavascript(finalizebutton, "Finalize button");
			function.clickUsingJavascript(sharewithemployerbutton, "Share with employer button");
			Thread.sleep(5000);
			function.clickUsingJavascript(notifyemployerbutton, "Notify employer button");
			Thread.sleep(5000);
			function.clickUsingJavascript(notifyclienttxt, "Notify Client Text");
			function.clickUsingJavascript(notifyemployerbutton, "Notify employer button");

			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(sharedmessagetxt, "Your package has now been shared with your client! text");


			function.clickUsingJavascript(clientmainmenulink, "Clients main menu link");

			int size= driver.findElements(By.xpath(" //tr[td[contains(.,'Sent For Approval')]]/td[contains(.,'"+date+"')]")).size();
			if(size==1 || size==2 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Sent For Approval and proposal creation and start date ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify Sent For Approval and proposal creation and start date ", ExtentColor.RED));

			}


		} catch (Exception e) {
			e.printStackTrace();
		}




	}

	public void createProposalWithAllCategory(String Environment,String subsheet)
	{





		try {
			Map<String, List<String>> proposaldatamap=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData", subsheet);

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			String eeName=Reusables.DevPropReader("EmployerUserName", Environment);
			String companyName=eeName.trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(9000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+eeName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(createproposal, "Create Proposal");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(skipandcontinuebutton, "Skip And Continue button");
			String date= ApplicationCommonFunction.getCurrentSystemDate();
			String currentplusoneweek=function.cuurrentDatePlusSevenDays();
			function.scrollIntoElement(midnighttxtbox, "");
			function.enterDataUsingwait(openenrollmentperiodtxtbox, date, "Current Day Date");
			function.enterDataUsingwait(midnighttxtbox, currentplusoneweek, "Current Day Date");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(medicaldependent1plantxtbox, proposaldatamap.get("MedicalEEShare").get(0), "medical contribution");
			function.enterDataUsingwait(medicaldependent1p2antxtbox, proposaldatamap.get("MedicalDependentShare").get(0), "medical contribution");
			function.enterDataUsingwait(dentaldependent1plantxtbox, proposaldatamap.get("DentalEEShare").get(0), "Dental contribution");
			function.enterDataUsingwait(dentaldependent2plantxtbox, proposaldatamap.get("DentalDependentShare").get(0), "Dental contribution");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(visiondependent1plantxtbox, proposaldatamap.get("VisionEEShare").get(0), "Vision contribution");
			function.enterDataUsingwait(visiondependent2plantxtbox, proposaldatamap.get("VisionDependentShare").get(0), "Vision contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(parkingLimittxtbox, "");

			function.enterDataUsingwait(hraemployeeContributiontxtbox, proposaldatamap.get("HRAEE").get(0), "HRA employee Contribution");
			function.enterDataUsingwait(hraemployeeSpouseContributiontxtbox,proposaldatamap.get("HRASpouse").get(0), "HRA employee Spouse Contribution");
			function.enterDataUsingwait(hraemployeeDependentContributiontxtbox, proposaldatamap.get("HRAChildren").get(0), "HRA employee dependent Contribution");
			function.enterDataUsingwait(hrafamilyContributiontxtbox, proposaldatamap.get("HRAFamily").get(0), "HRA family Contribution");


			function.enterDataUsingwait(hsaemployeeContributiontxtbox, proposaldatamap.get("HSAEE").get(0), "HSA employee Contribution");
			function.enterDataUsingwait(hsaemployeeSpouseContributiontxtbox, proposaldatamap.get("HSASpouse").get(0), "HSA employee Spouse Contribution");
			function.enterDataUsingwait(hsaemployeeDependentContributiontxtbox, proposaldatamap.get("HSAChildren").get(0), "HSA employee Dependent Contribution");
			function.enterDataUsingwait(hsafamilyContributiontxtbox, proposaldatamap.get("HSAFamily").get(0), "HSA Family Contribution");



			function.enterDataUsingwait(fsaemployeeContributiontxtbox, proposaldatamap.get("FSA").get(0), "fsa employee Contribution");
			function.enterDataUsingwait(lpfsaemployeeContributiontxtbox, proposaldatamap.get("LPFSA").get(0), "lpfs employee Contribution");
			function.enterDataUsingwait(dcfaemployeeContributiontxtbox, proposaldatamap.get("DCAP").get(0), "dcfa employee Contribution");
			function.enterDataUsingwait(transitLimittxtbox, proposaldatamap.get("Transit").get(0), "Transit Limit");
			function.enterDataUsingwait(parkingLimittxtbox, proposaldatamap.get("Parking").get(0), "parking Limit");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(childvoluntrycontrtxtbox, "");


			function.enterDataUsingwait(employeevoluntrycontrtxtbox, "100", "Voluntary STD contribution ");
			function.enterDataUsingwait(childvoluntrycontrtxtbox, "100", "Voluntary STD contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(salarychangevoluntaryltdrb, "");


			function.clickUsingJavascript(salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementaddrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangebasicstdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntarystdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangebasicltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntaryltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.clickUsingJavascript(gotitbutton, "Got it button");
			Thread.sleep(9000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationmedicalplanheader, "Automation Medical Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationdentalplanheader, "Automation Dental Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationvisionplanheader, "Automation Vision Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationhospitalindemnityplanheader, "Automation Hospital Indemnity");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			Thread.sleep(5000);


			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationbasiclifeplanheader, "Automation Voluntary Life");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedvoluntaryadplanheader, "Automation Voluntary AD&D");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(3000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedvoluntarysorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			//function.isElementPresent(auomationaddedvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(finalizebutton, "Finalize button");
			function.clickUsingJavascript(sharewithemployerbutton, "Share with employer button");

			function.clickUsingJavascript(notifyemployerbutton, "Notify employer button");
			function.clickUsingJavascript(notifyclienttxt, "Notify Client Text");
			function.clickUsingJavascript(notifyemployerbutton, "Notify employer button");

			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");


		} catch (Exception e) {
			e.printStackTrace();
		}




	}



	public void submitProposalbyEE(String username)
	{


		try {


			Thread.sleep(360000);
			driver.navigate().refresh();
			function.clickUsingJavascript(mybenefitlink, "My Benefits Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			String erfirstname=firstnametxtbox.getAttribute("value");
			String erLastName=lastnametxtbox.getAttribute("value");
			String expectederlastname=username.trim().replace("uzio", "").replace("@mailinator.com", "");

			if(erfirstname.equals("uzio") && erLastName.equals(expectederlastname))
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified ER first name And Last Name ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify ER first name And Last Name  ", ExtentColor.RED));

			}
			function.clickUsingJavascript(norb, "No radio button for Tobacco ");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(3000);
			function.clickUsingJavascript(criticalillnessplandd, "Automation Critical illness plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			WebElement hsaelement=driver.findElement(By.name("annual_contribution0_1"));
			function.scrollIntoElement(hsaelement, "");
			function.enterDataUsingwait(hsaelement, "1000", "FSA");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.scrollIntoElement(LPFSAtxtbox, "");
			function.enterDataUsingwait(LPFSAtxtbox, "1", "LPFSA");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(9000);
			WebElement element=driver.findElement(By.name("annual_contribution0_1"));
			function.scrollIntoElement(element, "");
			function.enterDataUsingwait(element, "1", "DCPA");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(3000);
			function.scrollIntoElement(voluntarylifeplandd, "");
			function.clickUsingJavascript(voluntarylifeplandd, "Automation Voluntary Life plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(3000);
			function.scrollIntoElement(voluntarylifeplandd, "");
			function.clickUsingJavascript(voluntarylifeplandd, "Automation Voluntary AD&D plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.scrollIntoElement(transittxtbox, "");
			function.enterDataUsingwait(transittxtbox, "100", "Enter data for Transit");			  
			function.enterDataUsingwait(parkingtxtbox, "100", "Enter data for Parking");	
			function.scrollIntoElement(selectbenefitbutton, "");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(7000);
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.isElementPresent(auomationfinalmedicalplanheader, "Automation Medical Plan");
			function.isElementPresent(auomationfinaldentalplanheader, "Automation Dental Plan");
			function.isElementPresent(auomationfinalvisionplanheader, "Automation Vision Plan");

			function.isElementPresent(auomationfinalcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.isElementPresent(auomationfinalaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.isElementPresent(auomationfinalcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.isElementPresent(auomationfinalhospitalindemnityplanheader, "Automation Hospital Indemnity");

			function.isElementPresent(auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			//function.isElementPresent(auomationemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.isElementPresent(auomationemployerpaidvoluntryshorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			//function.isElementPresent(auomationemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.isElementPresent(auomationvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");
			function.clickUsingJavascript(continueenrollmentbutton, "Continue Enrollment button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(maritalstatusdd, "click on marital status dropdown arrow");
			function.clickUsingwait(maridvalue, "click on Married Value");

			int number=function.generateRandomNumber();
			if(!(String.valueOf(number).length()==4))
			{
				String updatedvalue= String.valueOf(number)+1;
				number=Integer.parseInt(updatedvalue);

			}
			function.scrollIntoElement(erssn3txtbox, "");
			function.enterDataUsingwait(erssn1txtbox, "111", "Enter SSN1 txtbox");
			function.enterDataUsingwait(erssn2txtbox, "22", "Enter SSN1 txtbox");
			function.enterDataUsingwait(erssn3txtbox, String.valueOf(number), "Enter SSN1 txtbox");
			function.scrollIntoElement(saveandcontinuebutton, "");

			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");

			function.enterDataUsingwait(physcianfirstnametxtbox, "First Name", "First Name");
			function.enterDataUsingwait(physcianlastnametxtbox, "Last Name", "Last Name");
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);
			function.enterDataUsingwait(dentistnametxtbox, "First Dentist Name", "First Dentist Name");
			function.enterDataUsingwait(dentistidentifertxtbox, "Last Dentist Name", "Last Dentist Name");
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);

			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);

			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);


			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(9000);
			function.scrollIntoElement(saveandcontinuebutton, "");

			Actions ac=new Actions(driver);
			ac.moveToElement(signaturedatalink).sendKeys(Keys.ENTER).click(signaturedatalink).build().perform();
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(9000);
			function.scrollIntoElement(submitbutton, "");

			Actions ac1=new Actions(driver);
			ac1.moveToElement(signaturedatalink).sendKeys(Keys.ENTER).click(signaturedatalink).build().perform();
			function.clickUsingJavascript(submitbutton, "Submit Application");

			function.isElementPresent(electronicconsenttxt, "Electronic Form Consent");
			function.clickUsingJavascript(acceptbtn, "Accept button");

			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(eesubmitcongratestxt, "That's it. You've made your healthcare coverage decisions for the coming year.");



		} catch (Exception e) {
			getScreenshot("EEproposalSubmission");
			e.printStackTrace();
		}
	}


	public void submitProposalZeroDatabyEE(String username)
	{


		try {


			Thread.sleep(180000);

			function.clickUsingJavascript(mybenefitlink, "My Benefits Link");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			String erfirstname=firstnametxtbox.getAttribute("value");
			String erLastName=lastnametxtbox.getAttribute("value");
			String expectederlastname=username.trim().replace("uzio", "").replace("@mailinator.com", "");

			if(erfirstname.equals("uzio") && erLastName.equals(expectederlastname))
			{

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified ER first name And Last Name ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable To Verify ER first name And Last Name  ", ExtentColor.RED));

			}
			function.clickUsingJavascript(norb, "No radio button for Tobacco ");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(3000);
			function.clickUsingJavascript(criticalillnessplandd, "Automation Critical illness plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.enterDataUsingwait(hsacontrbutiontxtbox, "900", "HSA amount");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(9000);
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(3000);
			function.scrollIntoElement(voluntarylifeplandd, "");
			function.clickUsingJavascript(voluntarylifeplandd, "Automation Voluntary Life plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(3000);
			function.scrollIntoElement(voluntarylifeplandd, "");
			function.clickUsingJavascript(voluntarylifeplandd, "Automation Voluntary AD&D plan dropdown");
			function.clickUsingwait(selectddvalue, "first value from dropdown selected");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			function.scrollIntoElement(transittxtbox, "");
			function.enterDataUsingwait(transittxtbox, "50", "Enter data for Transit");			  
			function.enterDataUsingwait(parkingtxtbox, "50", "Enter data for Parking");	
			function.scrollIntoElement(selectbenefitbutton, "");
			function.clickUsingJavascript(selectbenefitbutton, "Select Benefit button");
			Thread.sleep(7000);
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.isElementPresent(auomationfinalmedicalplanheader, "Automation Medical Plan");
			function.isElementPresent(auomationfinaldentalplanheader, "Automation Dental Plan");
			function.isElementPresent(auomationfinalvisionplanheader, "Automation Vision Plan");

			function.isElementPresent(auomationfinalcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.isElementPresent(auomationfinalaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.isElementPresent(auomationfinalcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.isElementPresent(auomationfinalhospitalindemnityplanheader, "Automation Hospital Indemnity");

			function.isElementPresent(auomationfinalbasiclifeLifeplanheader, "Automation Basic Life");
			function.isElementPresent(auomationVoluntaryLifeplanheader, "Automation Voluntary Life");
			function.isElementPresent(auomationvoluntaryadplanheader, "Automation Voluntary AD&D");
			function.isElementPresent(auomationemployerpaidshorttermdisabilityplanheader, "Automation Employer-Paid Short Term Disability");
			function.isElementPresent(auomationemployerpaidvoluntryshorttermdisabilityplanheader, "Automation Voluntary Short Term Disability");
			function.isElementPresent(auomationemployerpaidlongtermdisabilityplanheader, "Automation Employer-Paid Long Term Disability");
			function.isElementPresent(auomationvoluntarylongtermdisabilityplanheader, "Automation Voluntary Long Term Disability");
			function.clickUsingJavascript(continueenrollmentbutton, "Continue Enrollment button");
			function.clickUsingJavascript(continuebutton, "Continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(maritalstatusdd, "click on marital status dropdown arrow");
			function.clickUsingwait(maridvalue, "click on Married Value");

			int number=function.generateRandomNumber();
			if(!(String.valueOf(number).length()==4))
			{
				String updatedvalue= String.valueOf(number)+1;
				number=Integer.parseInt(updatedvalue);

			}
			function.scrollIntoElement(erssn3txtbox, "");
			function.enterDataUsingwait(erssn1txtbox, "111", "Enter SSN1 txtbox");
			function.enterDataUsingwait(erssn2txtbox, "22", "Enter SSN1 txtbox");
			function.enterDataUsingwait(erssn3txtbox, String.valueOf(number), "Enter SSN1 txtbox");
			function.scrollIntoElement(saveandcontinuebutton, "");

			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");

			function.enterDataUsingwait(physcianfirstnametxtbox, "First Name", "First Name");
			function.enterDataUsingwait(physcianlastnametxtbox, "Last Name", "Last Name");
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);
			function.enterDataUsingwait(dentistnametxtbox, "First Dentist Name", "First Dentist Name");
			function.enterDataUsingwait(dentistidentifertxtbox, "Last Dentist Name", "Last Dentist Name");
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);

			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);

			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);


			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(7000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesBtn, "Yes Button");
			Thread.sleep(9000);
			function.scrollIntoElement(saveandcontinuebutton, "");

			Actions ac=new Actions(driver);
			ac.moveToElement(signaturedatalink).sendKeys(Keys.ENTER).click(signaturedatalink).build().perform();
			function.clickUsingwait(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(9000);
			function.scrollIntoElement(submitbutton, "");

			Actions ac1=new Actions(driver);
			ac1.moveToElement(signaturedatalink).sendKeys(Keys.ENTER).click(signaturedatalink).build().perform();
			function.clickUsingJavascript(submitbutton, "Submit Application");

			function.isElementPresent(electronicconsenttxt, "Electronic Form Consent");
			function.clickUsingJavascript(acceptbtn, "Accept button");

			function.isElementPresent(congratemessagetxt, "Verified Congratulations! text");
			function.isElementPresent(eesubmitcongratestxt, "That's it. You've made your healthcare coverage decisions for the coming year.");



		} catch (Exception e) {
			getScreenshot("EEproposalSubmission");
			e.printStackTrace();
		}
	}


	public void submitdataByBackOffice()
	{


		try {




			function.clickUsingJavascript(manageemployeeLink, "Manage Employees Link");
			function.clickUsingJavascript(eeLink, "EE Link");
			function.clickUsingJavascript(actionsbutton, "Actions button");

			function.clickUsingJavascript(backofficebutton, "Back office button");
			function.clickUsingJavascript(approvepackagebutton, "approve package button");

			function.clickUsingJavascript(criticalmemberzeroarrowLink, "Critical Illness arrow Link");
			function.clickUsingwait(approvedlink, "approve Link");


			function.clickUsingJavascript(accidentarrowLink, "Accident Insurance arrow Link");
			function.clickUsingwait(approvedlink, "approve Link");


			function.clickUsingJavascript(cancerinsurancearrowLink, "Cancer Insurance arrow Link");
			function.clickUsingwait(approvedlink, "approve Link");

			function.clickUsingJavascript(hospitalindemnityzeroarrowLink, "Hospital Indemnity arrow Link");
			function.clickUsingwait(approvedlink, "approve Link");

			function.clickUsingwait(savebackofficebutton, "Save buuton");


		} catch (Exception e) {
			e.printStackTrace();
		}



	}
	public void validationMidYear(String Environment)
	{





		try {

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			String eeName=Reusables.DevPropReader("EmployerUserName", Environment);
			String companyName=eeName.trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+eeName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			MidYearEnrollmentPage midyearpage=PageFactory.initElements(driver, MidYearEnrollmentPage.class);
			midyearpage.midyearenrollmentContinuePage();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	public void validationMidYearForProd(String Environment)
	{





		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("MidYearCreationTestData","LoginData");

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			String eeName=map.get("ER_Email").get(0);
			String companyName=eeName.trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+eeName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			MidYearEnrollmentPage midyearpage=PageFactory.initElements(driver, MidYearEnrollmentPage.class);
			midyearpage.midyearenrollmentContinuePage();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void createProposalForMidYear(String Environment,String subsheet)
	{





		try {
			Map<String, List<String>> proposaldatamap=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData", subsheet);

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			String eeName=Reusables.DevPropReader("EmployerUserName", Environment);
			String companyName=eeName.trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+eeName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			MidYearEnrollmentPage midyearpage=PageFactory.initElements(driver, MidYearEnrollmentPage.class);

			midyearpage.midyearenrollment();
			Thread.sleep(5000);
			function.clickUsingJavascript(fsacb, "un check box for FSA");
			Thread.sleep(5000);
			function.scrollIntoElement(addidtionalallbenefitcb, "");
			function.clickUsingwait(addidtionalallbenefitcb, "All checkbox");
			function.clickUsingwait(pfmlcb, "Paid Family Leave checkbox");
			function.clickUsingwait(dblcb, " checkbox");
			function.clickUsingwait(ltdbuyupcb, "LTD Buy-Up checkbox");
			
			function.clickUsingwait(employerpaideltdcb, "Employer-paid LTD checkbox");
			function.clickUsingwait(employerpaidestdcb, "Employer-paid STD checkbox");
			function.clickUsingwait(stdbuyupcb, " STD Buy-Up checkbox");
			function.clickUsingwait(supplimentalmedicalcb, "Supplemental Medical checkbox");
			function.clickUsingwait(gapmedicalcb, "Gap Medical checkbox");
			
			function.clickUsingwait(telemedicinecb, " Telemedicine checkbox");
			function.clickUsingwait(wellnesscb, " Wellness checkbox");
			
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(9000);
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(9000);

			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(medicaldependent1plantxtbox, proposaldatamap.get("MedicalEEShare").get(0), "medical contribution");
			function.enterDataUsingwait(medicaldependent1p2antxtbox, proposaldatamap.get("MedicalDependentShare").get(0), "medical contribution");
			function.enterDataUsingwait(dentaldependent1plantxtbox, proposaldatamap.get("DentalEEShare").get(0), "Dental contribution");
			function.enterDataUsingwait(dentaldependent2plantxtbox, proposaldatamap.get("DentalDependentShare").get(0), "Dental contribution");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(visiondependent1plantxtbox, proposaldatamap.get("VisionEEShare").get(0), "Vision contribution");
			function.enterDataUsingwait(visiondependent2plantxtbox, proposaldatamap.get("VisionDependentShare").get(0), "Vision contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(parkingLimittxtbox, "");
			Thread.sleep(7000);
			function.enterDataUsingwait(hraemployeeContributiontxtbox, proposaldatamap.get("HRAEE").get(0), "HRA employee Contribution");
			function.enterDataUsingwait(hraemployeeSpouseContributiontxtbox,proposaldatamap.get("HRASpouse").get(0), "HRA employee Spouse Contribution");
			function.enterDataUsingwait(hraemployeeDependentContributiontxtbox, proposaldatamap.get("HRAChildren").get(0), "HRA employee dependent Contribution");
			function.enterDataUsingwait(hrafamilyContributiontxtbox, proposaldatamap.get("HRAFamily").get(0), "HRA family Contribution");


			function.enterDataUsingwait(hsaemployeeContributiontxtbox, proposaldatamap.get("HSAEE").get(0), "HSA employee Contribution");
			function.enterDataUsingwait(hsaemployeeSpouseContributiontxtbox, proposaldatamap.get("HSASpouse").get(0), "HSA employee Spouse Contribution");
			function.enterDataUsingwait(hsaemployeeDependentContributiontxtbox, proposaldatamap.get("HSAChildren").get(0), "HSA employee Dependent Contribution");
			function.enterDataUsingwait(hsafamilyContributiontxtbox, proposaldatamap.get("HSAFamily").get(0), "HSA Family Contribution");



			//function.enterDataUsingwait(fsaemployeeContributiontxtbox, proposaldatamap.get("FSA").get(0), "fsa employee Contribution");
			function.enterDataUsingwait(lpfsaemployeeContributiontxtbox, "2600", "lpfs employee Contribution");
			function.enterDataUsingwait(dcfaemployeeContributiontxtbox, "2600", "dcfa employee Contribution");
			Thread.sleep(5000);
			function.enterDataUsingwait(transitLimittxtbox, "0", "Transit Limit");
			function.enterDataUsingwait(parkingLimittxtbox, "0", "parking Limit");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(10000);
			function.enterOnlyData(employeevoluntrycontrtxtbox, "0", "Voluntary STD contribution ");
			Thread.sleep(7000);
			function.scrollIntoElement(childvoluntrycontrtxtbox, "");
			function.enterDataUsingwait(childvoluntrycontrtxtbox, "0", "Voluntary STD contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(salarychangevoluntaryltdrb, "");


			function.clickUsingJavascript(salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementaddrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicstdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntarystdrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntaryltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.clickUsingJavascript(gotitbutton, "Got it button");
			Thread.sleep(9000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationmedicalplanheader, "Automation Medical Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationdentalplanheader, "Automation Dental Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationvisionplanheader, "Automation Vision Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			ApplicationCommonFunction.waitForElement(5);
			function.isElementPresent(auomationhospitalindemnityplanheader, "Automation Hospital Indemnity");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			Thread.sleep(10000);
			function.scrollIntoElement(eeHRAtxtbox, "");
			function.enterDataUsingwait(eeHRAtxtbox, "100", "HRA data for Employee");
			function.enterDataUsingwait(eeandchildrenHRAtxtbox, "100", "HRA data for  Employee and children");
			function.enterDataUsingwait(eeandspouseHRAtxtbox, "100", "HRA data for Employee and spouse");
			function.enterDataUsingwait(eeandfamilyHRAtxtbox, "100", "HRA data for Employee and family");
			function.clickUsingJavascript(defaultclasscb, "uncheck default class");
			Thread.sleep(5000);
			function.clickUsingJavascript(addtocart2button, "Add To Cart button");
			Thread.sleep(5000);
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(3000);
			/*
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

		
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
*/

			Thread.sleep(9000);
			function.clickUsingJavascript(finalizebutton, "Finalize button");
			function.clickUsingwait(yesbtn, "Yes button");
			Thread.sleep(600000);
			driver.navigate().refresh();


		} catch (Exception e) {
			e.printStackTrace();
		}




	}


	public void createProposalForMidYearForProd(String Environment,String subsheet)
	{





		try {
			Map<String, List<String>> proposaldatamap=ExcelUtils.getMultipleRowsFromExcel("ProposalCreationWithAllCategoryTestData", subsheet);

			function.clickUsingJavascript(clientLink, "Client Link");
			Thread.sleep(5000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("MidYearCreationTestData","LoginData");

			String eeName=map.get("ER_Email").get(0);
			String companyName=eeName.trim().replace("employer", "").replace("@mailinator.com", "");
			function.enterDataUsingwait(searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(searchemployersBtn, "Search Employer button");
			Thread.sleep(7000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+eeName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			MidYearEnrollmentPage midyearpage=PageFactory.initElements(driver, MidYearEnrollmentPage.class);

			midyearpage.midyearenrollment();
			Thread.sleep(5000);
			function.clickUsingJavascript(fsacb, "un check box for FSA");
			function.scrollIntoElement(addidtionalallbenefitcb, "");
			function.clickUsingwait(addidtionalallbenefitcb, "All checkbox");
			function.clickUsingwait(pfmlcb, "Paid Family Leave checkbox");
			function.clickUsingwait(dblcb, " checkbox");
			function.clickUsingwait(ltdbuyupcb, "LTD Buy-Up checkbox");
			
			function.clickUsingwait(employerpaideltdcb, "Employer-paid LTD checkbox");
			function.clickUsingwait(employerpaidestdcb, "Employer-paid STD checkbox");
			function.clickUsingwait(stdbuyupcb, " STD Buy-Up checkbox");
			function.clickUsingwait(supplimentalmedicalcb, "Supplemental Medical checkbox");
			function.clickUsingwait(gapmedicalcb, "Gap Medical checkbox");
			
			function.clickUsingwait(telemedicinecb, " Telemedicine checkbox");
			function.clickUsingwait(wellnesscb, " Wellness checkbox");
			
			
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(9000);
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(9000);

			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(medicaldependent1plantxtbox, proposaldatamap.get("MedicalEEShare").get(0), "medical contribution");
			function.enterDataUsingwait(medicaldependent1p2antxtbox, proposaldatamap.get("MedicalDependentShare").get(0), "medical contribution");
			function.enterDataUsingwait(dentaldependent1plantxtbox, proposaldatamap.get("DentalEEShare").get(0), "Dental contribution");
			function.enterDataUsingwait(dentaldependent2plantxtbox, proposaldatamap.get("DentalDependentShare").get(0), "Dental contribution");
			function.scrollIntoElement(visiondependent2plantxtbox, "");
			function.enterDataUsingwait(visiondependent1plantxtbox, proposaldatamap.get("VisionEEShare").get(0), "Vision contribution");
			function.enterDataUsingwait(visiondependent2plantxtbox, proposaldatamap.get("VisionDependentShare").get(0), "Vision contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.scrollIntoElement(parkingLimittxtbox, "");

			function.enterDataUsingwait(hraemployeeContributiontxtbox, proposaldatamap.get("HRAEE").get(0), "HRA employee Contribution");
			function.enterDataUsingwait(hraemployeeSpouseContributiontxtbox,proposaldatamap.get("HRASpouse").get(0), "HRA employee Spouse Contribution");
			function.enterDataUsingwait(hraemployeeDependentContributiontxtbox, proposaldatamap.get("HRAChildren").get(0), "HRA employee dependent Contribution");
			function.enterDataUsingwait(hrafamilyContributiontxtbox, proposaldatamap.get("HRAFamily").get(0), "HRA family Contribution");


			function.enterDataUsingwait(hsaemployeeContributiontxtbox, proposaldatamap.get("HSAEE").get(0), "HSA employee Contribution");
			function.enterDataUsingwait(hsaemployeeSpouseContributiontxtbox, proposaldatamap.get("HSASpouse").get(0), "HSA employee Spouse Contribution");
			function.enterDataUsingwait(hsaemployeeDependentContributiontxtbox, proposaldatamap.get("HSAChildren").get(0), "HSA employee Dependent Contribution");
			function.enterDataUsingwait(hsafamilyContributiontxtbox, proposaldatamap.get("HSAFamily").get(0), "HSA Family Contribution");



			//function.enterDataUsingwait(fsaemployeeContributiontxtbox, proposaldatamap.get("FSA").get(0), "fsa employee Contribution");
			function.enterDataUsingwait(lpfsaemployeeContributiontxtbox, "2600", "lpfs employee Contribution");
			function.enterDataUsingwait(dcfaemployeeContributiontxtbox, "2600", "dcfa employee Contribution");
			function.enterDataUsingwait(transitLimittxtbox, "0", "Transit Limit");
			function.enterDataUsingwait(parkingLimittxtbox, "0", "parking Limit");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(childvoluntrycontrtxtbox, "");


			function.enterDataUsingwait(employeevoluntrycontrtxtbox, "0", "Voluntary STD contribution ");
			function.enterDataUsingwait(childvoluntrycontrtxtbox, "0", "Voluntary STD contribution");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.scrollIntoElement(salarychangevoluntaryltdrb, "");


			function.clickUsingJavascript(salarychangebasicliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementliferb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangesupplementaddrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicstdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntarystdrb, "1st of the month following salary change radio button");
			//function.clickUsingJavascript(salarychangebasicltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(salarychangevoluntaryltdrb, "1st of the month following salary change radio button");
			function.clickUsingJavascript(nextbutton, "Next button");
			function.clickUsingJavascript(gotitbutton, "Got it button");
			Thread.sleep(9000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationmedicalplanheader, "Automation Medical Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationdentalplanheader, "Automation Dental Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationvisionplanheader, "Automation Vision Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcriticalillnessplanheader, "Automation Critical Illness Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationaccidentinsuranceplanheader, "Automation Accident Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationcancerinsuranceplanheader, "Automation Cancer Insurance");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.isElementPresent(auomationhospitalindemnityplanheader, "Automation Hospital Indemnity");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(5000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			Thread.sleep(10000);
			function.scrollIntoElement(eeHRAtxtbox, "");
			function.enterDataUsingwait(eeHRAtxtbox, "100", "HRA data for Employee");
			function.enterDataUsingwait(eeandchildrenHRAtxtbox, "100", "HRA data for  Employee and children");
			function.enterDataUsingwait(eeandspouseHRAtxtbox, "100", "HRA data for Employee and spouse");
			function.enterDataUsingwait(eeandfamilyHRAtxtbox, "100", "HRA data for Employee and family");
			function.clickUsingJavascript(defaultclasscb, "uncheck default class");
			Thread.sleep(5000);
			
			int sisecart=driver.findElements(By.xpath("updatecartbutton")).size();
			if(sisecart>0)
			{
				
				function.clickUsingJavascript(updatecartbutton, "update Cart button");
			}
			
			int size=driver.findElements(By.xpath("(//button[contains(.,'Add to Cart')])")).size();
			if(size>0)
			{
			function.clickUsingJavascript(addtocart2button, "Add To Cart button");
			}
			Thread.sleep(5000);
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(7000);
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");


			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
			Thread.sleep(3000);
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");
/*
			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");




			function.clickUsingJavascript(glassiconlink, "glass icon");
			Thread.sleep(3000);
			function.scrollIntoElement(searchbox, "");
			function.enterAndPressEnterUsingAction(searchbox, "Automation", "search Automation Plan");
			function.clickUsingJavascript(addtocartbutton, "Add To Cart button");
			function.clickUsingJavascript(nextbutton, "Next button");

*/
			Thread.sleep(9000);
			function.clickUsingJavascript(finalizebutton, "Finalize button");
			function.clickUsingwait(yesbtn, "Yes button");
			Thread.sleep(600000);
			driver.navigate().refresh();


		} catch (Exception e) {
			e.printStackTrace();
		}




	}

	public void registerERUser(String url,String Environment,String sheetnameforSecondaryWorkLocation,String xlsName,int number)
	{

		try {

			driver.get(url);
			System.out.println("Url ==> "+url);
			String valuenumber=String.valueOf(number);
			String updatedvalue="employer"+valuenumber;
			employerName=updatedvalue;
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







}

