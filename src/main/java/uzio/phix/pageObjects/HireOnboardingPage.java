package uzio.phix.pageObjects;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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


public class HireOnboardingPage extends BaseTestClass {



	@FindBy(xpath = "//h4[contains(.,'Hire and Onboarding')]")
	public WebElement hireonboarding;


	@FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Hire and Onboarding']")
	public WebElement enterbutton;


	@FindBy(xpath = "//span[contains(.,'Get Started')]")
	public WebElement getstartedbutton;


	@FindBy(xpath = "(//button[contains(.,'Add Template')])[1]")
	public WebElement offerlettertemplatelink;


	@FindBy(xpath = "(//button[contains(.,'Add Template')])[2]")
	public WebElement agreementtemplatelink;

	@FindBy(xpath = "(//button[contains(.,'Upload Template')])[1]")
	public WebElement employeehandbooktemplatelink;

	@FindBy(xpath = "(//button[contains(.,'Add Template')])[4]")
	public WebElement customdocumenttemplatelink;

	@FindBy(id="formName")
	public WebElement offerletternametxtbox;


	@FindBy(name="formDTO.name")
	public WebElement customdocumentnamettxbox;

	@FindBy(name="formDTOList[0].name")
	public WebElement brcustomdocumentnamettxbox;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//span[contains(.,'Browse file')]")
	public WebElement browsefilelink;

	@FindBy(xpath = "//input[@id='pdfTemplateStream']")
	public WebElement uploademployeehandbook;

	@FindBy(xpath = "//input[@name='formDTO.pdfTemplateStream']")
	public WebElement uploadcustomdocuments;

	@FindBy(xpath = "//input[@name='formDTOList[0].pdfTemplateStream']")
	public WebElement bruploadcustomdocuments;

	@FindBy(xpath = "//button[contains(.,'Proceed')]")
	public WebElement proceedbutton;

	@FindBy(id="formDescription")
	public WebElement customdescriptiontxtbox;


	@FindBy(name="formDTO.description")
	public WebElement customnamedescriptiontxtbox;

	@FindBy(name="formDTOList[0].description")
	public WebElement brcustomnamedescriptiontxtbox;

	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continuebutton;

	@FindBy(xpath = "//span/span[contains(text(),'Save template')]")
	public WebElement savetemplatebutton;


	@FindBy(id="signatureName")
	public WebElement signaturenametxtbox;


	@FindBy(id="signatureJobTitle")
	public WebElement signaturejobtitle;


	@FindBy(xpath = "//canvas")
	public WebElement drawsignature;

	@FindBy(xpath = "//button[contains(.,'Finish')]")
	public WebElement finishbutton;

	@FindBy(xpath = "//div[h2[contains(.,'Congratulations!')]]/p[contains(.,'You have successfully done the initial set up to hire and onboard the prospective employees.')]")
	public WebElement congratestxt;

	@FindBy(xpath = "//li[contains(.,'You have successfully accepted the offer of employment from')]")
	public WebElement congratesresendoffertxt;

	@FindBy(xpath = "//button[contains(.,'Start Hiring')]")
	public WebElement starthiringbutton;

	@FindBy(id="firstname")
	public WebElement firstnametxtxbox;

	@FindBy(id="lastName")
	public WebElement lastnametxtbox;

	@FindBy(xpath  ="(//input[@name='email'])[2]")
	public WebElement emailtxtbox;


	@FindBy(xpath = "//select[@id='workLocation']/following-sibling::span/span[1]")
	public WebElement wlarrowlink;

	@FindBy(xpath = "//li[contains(.,'Headquarters')]")
	public WebElement headquarterslink;


	@FindBy(id="dobSpouse")
	public WebElement dobspusetxtbox;


	@FindBy(xpath = "//select[@name='employee.designation']/following-sibling::span/span[1]/span/span[2]")
	public WebElement designationlink;

	@FindBy(xpath = "//li[contains(text(),'Add new')]")
	public WebElement addnewjobtitlelink;


	@FindBy(xpath = "//select[@name='employee.departmentName']/following-sibling::span/span")
	public WebElement departmentarrowlink;


	@FindBy(name="employee.newJtName")
	public WebElement newjobtitletxtbox;


	@FindBy(xpath = "//li[contains(.,'Add new department')]")
	public WebElement addnewdeptlink;

	@FindBy(name="employee.newDepartmentName")
	public WebElement employeedepartmenttxtbox;


	@FindBy(xpath = "(//span[contains(.,'Select an option')])[1]")
	public WebElement reportingmanagerlink;

	@FindBy(xpath = "(//input[@class='select2-search__field'])[2]")
	public WebElement searchfieldtxtbox;

	@FindBy(xpath = "//select[@id='employmentType']/following-sibling::span/span[1]")
	public WebElement employmenttypearrowlink;


	@FindBy(xpath = "//li[contains(.,'Full Time')]")
	public WebElement fulltimelink;


	@FindBy(xpath = "//select[@id='payType']/following-sibling::span/span[1]")
	public WebElement paytypearrowlink;


	@FindBy(xpath = "//li[contains(.,'Salaried')]")
	public WebElement salariedlink;

	@FindBy(name="annualSalary_1")
	public WebElement annualsalarytxtbox;


	@FindBy(xpath = "//select[@id='bonusType']/following-sibling::span/span[1]")
	public WebElement bonustypearrowlink;


	@FindBy(xpath = "(//div[contains(text(),'Flat $')])[1]")
	public WebElement flatdollorlink;


	@FindBy(name="bonusAmount_1")
	public WebElement bonusamounttxtbox;


	@FindBy(xpath = "//input[@name='employeeDetail.address.addressLine1']")
	public WebElement addressline1txtbox;
	
	@FindBy(xpath = "(//input[contains(@name,'addressLine1')])[1]")
	public WebElement hbaddressline1txtbox;
	
	@FindBy(xpath = "(//input[contains(@name,'addressLine1')])[2]")
	public WebElement emergencyaddressline1txtbox;

	@FindBy(xpath = "//input[@name='employeeDetail.address.addressLine2']")
	public WebElement addressline2txtbox;
	
	@FindBy(xpath = "(//input[contains(@name,'addressLine2')])[1]")
	public WebElement hbaddressline2txtbox;

	@FindBy(name="employeeDetail.address.city")
	public WebElement citytxtbox;
	
	@FindBy(xpath = "(//input[contains(@name,'city')])[1]")
	public WebElement hbcitytxtbox;
	
	@FindBy(xpath = "(//input[contains(@name,'city')])[2]")
	public WebElement emergencycitytxtbox;

	@FindBy(name="employeeDetail.address.zip")
	public WebElement zipcodetxtbox;

	
	@FindBy(xpath = "(//input[contains(@name,'zip')])[1]")
	public WebElement hbzipcodetxtbox;

	@FindBy(xpath = "(//input[contains(@name,'zip')])[2]")
	public WebElement emergencyzipcodetxtbox;

	
	@FindBy(xpath = "//select[@name='employeeDetail.address.county']/following-sibling::span/span[1]")
	public WebElement countyarrowlink;
	
	@FindBy(xpath = "(//select[contains(@name,'county')]/following-sibling::span/span[1])[1]")
	public WebElement hbcountyarrowlink;
	
	@FindBy(xpath = "(//select[contains(@name,'county')]/following-sibling::span/span[1])[2]")
	public WebElement emergencycountyarrowlink;


	@FindBy(xpath = "//div[contains(text(),'JACKSON')]")
	public WebElement countylink;

	@FindBy(xpath = "//select[@name='employeeDetail.address.state']/following-sibling::span/span[1]")
	public WebElement statearrowlink;
	
	@FindBy(xpath = "//select[@name='employeeDetail.address.state']/following-sibling::span/span[1]")
	public WebElement hbstatearrowlink;

	@FindBy(xpath = "//li/div[contains(.,'MI')]")
	public WebElement milink;


	@FindBy(name="hireDate")
	public WebElement dohtxtbox;	

	@FindBy(xpath = "(//span[span[contains(@class,'select2-selection select2-selection--single')]]/span)[1]/span[1]")
	public WebElement jobtitlearrowlink;

	@FindBy(name="employee.newDepartmentName")
	public WebElement newdeptnametxtbox;

	@FindBy(xpath = "(//input[@class='select2-search__field'])[2]")
	public WebElement search2fieldtxtbox;

	@FindBy(xpath = "//button[contains(.,'Send an Offer Letter')]")
	public WebElement sendanofferletterbutton;

	@FindBy(name="offerExpire")
	public WebElement offerexpiretxtbox;

	@FindBy(xpath = "//label[input[@id='offerTemplate0']]")
	public WebElement offerlettercb;

	@FindBy(xpath = "//label[input[@id='agreementTemplate0']]")
	public WebElement agreementlettercb;

	@FindBy(xpath = "//label[input[@id='employeeHandbook0']]")
	public WebElement employeehanbooklettercb;

	@FindBy(xpath = "//button[contains(.,'Send Offer')]")
	public WebElement sendofferbutton;

	@FindBy(xpath = "//div[@role='alert'][contains(.,'Offer has been shared successfully with')]")
	public WebElement checkofferedalertmessage;

	@FindBy(xpath = "//label[@for='male']")
	public WebElement malerb;


	@FindBy(id="dateOfBirth")
	public WebElement dobtxtbox;

	@FindBy(xpath = "//button[contains(.,'Decline Offer')]")
	public WebElement declineofferbutton;

	@FindBy(id="reasonToDecline")
	public WebElement reasondeclinetxtbox;

	@FindBy(xpath = "(//button[contains(.,'Decline Offer')])[1]")
	public WebElement declineoffer2button;

	@FindBy(id="addressLine1")
	public WebElement addresslineeetxtbox;

	@FindBy(id="addressLine2")
	public WebElement addressline2eetxtbox;

	@FindBy(id="city")
	public WebElement cityeetxtbox;

	@FindBy(xpath = "(//div//button[@class='hc-three-dots'])[1]")
	public WebElement offerletterthreedotbutton;

	@FindBy(xpath = "(//tr//button[@class='hc-three-dots'])[2]")
	public WebElement agreementletterthreedotbutton;

	@FindBy(xpath = "(//tr//button[@class='hc-three-dots'])[3]")
	public WebElement employeehandbookthreedotbutton;

	@FindBy(xpath = "(//tr//button[@class='hc-three-dots'])[4]")
	public WebElement customdocumentthreedotbutton;

	@FindBy(xpath = "(//button[contains(.,'Edit & Sign')])[1]")
	public WebElement editandsignbutton;

	@FindBy(xpath = "(//button[contains(.,'Edit & Acknowledge')])[1]")
	public WebElement editandacknowledgebutton;

	@FindBy(xpath = "//label[@for='signatureUseAuthorised']")
	public WebElement signatureauthorizedcb;

	@FindBy(xpath = "//button[span[contains(.,'OK')]]")
	public WebElement okbutton;

	@FindBy(xpath = "//span[contains(.,'Get started')]")
	public WebElement getstartedsigninbutton;



	@FindBy(xpath = "//canvas")
	public WebElement canvastxtarea;

	@FindBy(xpath = "//button[contains(.,'Submit')]")
	public WebElement submitbutton;


	@FindBy(xpath = "//span[contains(.,'Offer Declined')]")
	public WebElement offerdeclinedtxt;

	@FindBy(xpath = "//li[contains(.,'The system has processed your decision to decline the employment offer.')]")
	public WebElement employementofferdeclinetext;

	@FindBy(xpath = "//span[contains(.,'You have declined the offer')]")
	public WebElement employementofferdeclinedatatext;



	@FindBy(xpath = "//button[span[contains(.,'Continue')]]")
	public WebElement signincontinuebutton;

	@FindBy(xpath = "//button[span[contains(.,'I agree')]]")
	public WebElement iagreebutton;

	@FindBy(xpath = "//a[contains(.,'Prospective Employees')]")
	public WebElement prospectuseelink;

	@FindBy(xpath = "//a[contains(.,'Employees')]")
	public WebElement employeemainmenulink;

	@FindBy(xpath = "(//button[contains(text(),'Resend Offer')])[1]")
	public WebElement resendofferbutton;

	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;

	@FindBy(xpath = "//span[contains(text(),'Yes')]")
	public WebElement yesrejectbutton;

	@FindBy(xpath = "//a[span[contains(text(),'Home')]]")
	public WebElement homelink;

	@FindBy(xpath = "//select[@name='employee.designation']/following-sibling::span[1]/span/span/span[2]")
	public WebElement addnewjobtitlearrowLink;

	@FindBy(xpath = "//li[contains(text(),'Add new')]")
	public WebElement addnewjobtitleLink;

	@FindBy(name="employee.newJtName")
	public WebElement newjobtextbox;

	@FindBy(xpath = "//select[@name='page.data.prospectEmployeeDetailDTO.prospectEmployeeDTO.bonusType']/following-sibling::span/span[1]")
	public WebElement selectbonusddValue;

	@FindBy(xpath = "(//div[contains(text(),'Flat $')])[1]")
	public WebElement selectflatdollor;

	@FindBy(xpath = "//a[contains(.,'link')]")
	public WebElement offerofemplymentLink;

	@FindBy(xpath = "//label[@for='configureDoc']")
	public WebElement configanduploafrb;

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public static String email="";

	@FindBy(xpath = "(//a[contains(.,'+ Add Document')])[1]")
	public WebElement adddocumentsofferletterLink;

	@FindBy(xpath = "//a[contains(.,'Add Signature')]")
	public WebElement addsignatureLink;

	@FindBy(xpath = "//label[input[@id='Male']]")
	public WebElement maledocumentrb;

	@FindBy(xpath = "//button[contains(.,'Save and Continue')]")
	public WebElement saveandcontinuebutton;

	@FindBy(xpath = "//button[contains(.,'Yes, send an offer letter')]")
	public WebElement yesendofferbutton;

	@FindBy(id="subjectLine")
	public WebElement subjectlinetxtbox;

	@FindBy(name="offerTemplate")
	public WebElement offerletterdd;

	@FindBy(xpath = "//select[@id='payFrequency']/following-sibling::span/span[1]")
	public WebElement payfrequencyLink;

	@FindBy(xpath = "//div[contains(text(),'Bi-Weekly')]")
	public WebElement biweeklyLink;



	@FindBy(xpath = "//button[contains(.,'Sign and Accept Offer')]")
	public WebElement signandacceptofferbutton;

	@FindBy(xpath = "//input[@id='signature']/../..")
	public WebElement signature2button;

	@FindBy(xpath = "(//button/span[starts-with(text(),'Accept Offer')])[1]")
	public WebElement acceptoffer1button;

	@FindBy(xpath = "//span[contains(.,'Congratulations')]")
	public WebElement congrates2txt;

	@FindBy(xpath = "//p[contains(.,'We will send you an email to register on UZIO platform to access your account.')]")
	public WebElement offersentsucessmessagetxt;


	@FindBy(xpath = "//button[contains(.,'Setup Self Onboarding')]")
	public WebElement setupselfonboardingdocumentsLink;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Agreements (1)')]")
	public WebElement agreementsLink;

	@FindBy(xpath = "//label[input[@name='category_1_form_0']]")
	public WebElement agreementletterselectcb;


	@FindBy(xpath = "//input[@name='dueDate_0_1']")
	public WebElement agreementduedatecb;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Employee Handbooks (1)')]")
	public WebElement eehandbookLink;

	@FindBy(xpath="//label[input[@name='category_2_form_0']]")
	public WebElement eehandbookcb;

	@FindBy(name="dueDate_0_2")
	public WebElement eehandbookduedatecb;



	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Tax and Compliance Forms (11)')]")
	public WebElement taxandccomplianceformLink;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Tax and Compliance Forms')]")
	public WebElement taxandccomplianceformeeLink;

	@FindBy(xpath="//label[input[@name='category_3_form_1']]")
	public WebElement taxandcomplianceg4cb;


	@FindBy(name="dueDate_1_3")
	public WebElement taxandcomplianceduedatecb;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Custom (2)')]")
	public WebElement customdocumentsLink;


	@FindBy(xpath="//label[input[@name='category_4_form_0']]")
	public WebElement customdoc1selectcb;


	@FindBy(name="dueDate_0_4")
	public WebElement customdoc1duedatecb;


	@FindBy(xpath="//label[input[@name='category_4_form_1']]")
	public WebElement customdoc2selectcb;


	@FindBy(name="dueDate_1_4")
	public WebElement customdoc2duedatecb;

	@FindBy(xpath = "//a[contains(.,'Preview email')]")
	public WebElement previewemailLink;

	@FindBy(xpath = "//p[@id='hiringDocPreview']")
	public WebElement hiringdocpreviewtxt;

	@FindBy(xpath = "//h3[contains(.,'Preview of Onboard Invitation Email')]")
	public WebElement previewonboardemailtxt;


	@FindBy(xpath = "//span[@class='icon-close-popup']")
	public WebElement closepopupLink;

	@FindBy(xpath = "//span[contains(.,'Send Onboarding Invitation')]")
	public WebElement sendonboardinviteLink;

	@FindBy(xpath = "//a[contains(.,'Steve')]")
	public WebElement eeLink;

	@FindBy(name="employee.contactDetails.emailOfficial")
	public WebElement emailtxtboxvalue;

	@FindBy(xpath = "//span[contains(.,'Congratulations!')]")
	public WebElement congratedonboardedeetxt;

	@FindBy(xpath = "//p[contains(.,'You have successfully submitted your onboarding')]")
	public WebElement onboardedeetxt;
	
	@FindBy(xpath = "//select[@id='segment']/following-sibling::span/span[1]")
	public WebElement classdropdownarrow;
	
	@FindBy(xpath = "//li/div[contains(text(),'Default')]")
	public WebElement defaultLink;


	public static String eeemail="";

	public void setupHireOnboarding(String enviornment)
	{
		try {
			Thread.sleep(15000);
			function.moveToelementAndclickUsingAction(hireonboarding, enterbutton, "click on Hire and Onboarding");

			function.clickUsingJavascript(getstartedbutton, "Get started button");

			function.clickUsingJavascript(adddocumentsofferletterLink, "Add Documents for Offer Letter Templates");
			Thread.sleep(7000);
			function.enterDataUsingwait(offerletternametxtbox, "Offer Letter By Automation","Offer Letter");
			function.clickUsingJavascript(savebutton, "Save button");


			function.clickUsingJavascript(aggrementsadddocumentLink, "Add Template for Agreement Letters");
			Thread.sleep(15000);
			function.enterDataUsingwait(offerletternametxtbox, "Agreement Letter By Automation","Agreement Letter");
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);

			function.clickUsingJavascript(employeehandbookadddocumentLink, "Upload Template for Employee Handbooks");
			function.clickUsingJavascript(uploadeehandbookrb, "Upload Employee Handbook");
			Thread.sleep(5000);
			function.enterDataUsingwait(offerletternametxtbox, "Employee Handbooks By Automation","Employee Handbooks");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";
			uploademployeehandbook.sendKeys(path);
			function.clickUsingJavascript(savebutton, "Save button");

			Thread.sleep(5000);
			function.clickUsingJavascript(customadddocumentLink, "Add Template for Custom Document");
			Thread.sleep(5000);
			function.clickUsingJavascript(proceedbutton, "Proceed button");
			Thread.sleep(5000);
			function.enterDataUsingwait(customdocumentnamettxbox, "Custom Document By Automation","Employee Handbooks");
			function.enterDataUsingwait(customnamedescriptiontxtbox, "Custom Document Description By Automation","Custom Document Description");
			uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);

			function.clickUsingJavascript(customadddocumentLink, "Add Template for Custom Document");
			function.clickUsingJavascript(configanduploafrb, "Config and upload button");
			function.clickUsingJavascript(proceedbutton, "Proceed button");
			Thread.sleep(5000);
			function.enterDataUsingwait(customdocumentnamettxbox, "Custom Document Config And Upload By Automation","Custom Document");
			function.enterDataUsingwait(customnamedescriptiontxtbox, "Custom Document Description Config And Upload By Automation","Custom Document Description");
			uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(configurebutton, "Configure button");
			Thread.sleep(37000);
			Actions ac1=new Actions(driver);
			ac1.sendKeys(Keys.ESCAPE).build().perform();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(editorframe);
			//WebElement source=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(dest, dest);
			//function.clickUsingAction(imagedrop, "Signature");
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			//driver.switchTo().frame(editorframe);
			function.clickUsingJavascript(savetemplatebutton, "Save template button");
			Thread.sleep(10000);
			//function.acceptAlertMessage();
			driver.switchTo().defaultContent();
			Thread.sleep(27000);



			function.clickUsingJavascript(continuebutton, "continue button");
			Thread.sleep(17000);
			function.enterDataUsingwait(signaturenametxtbox, "Company Sign name By Automation","Company Sign name By Automation");
			function.enterDataUsingwait(signaturejobtitle, "Job Title By Automation","Job Title By Automation");

			function.clickUsingJavascript(addsignatureLink, "Add signature link");
			Thread.sleep(7000);
			function.signatureUsingActions(drawsignature);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(7000);
			function.clickUsingJavascript(continuebutton, "continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(continuebutton, "continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(finishbutton, "finish button");
			Thread.sleep(7000);
			function.isElementPresent(congratestxt, "Congratulations! You have successfully done the initial set up to hire and onboard the prospective employees.");
			WebElement starthiring=driver.findElement(By.xpath("//button[contains(.,'Start Hiring')]"));
			function.clickUsingJavascript(starthiring, "Start hiring button");

			int number=function.generateRandomNumber();
			email="uzioemployee"+number+"@mailinator.com";
			ExcelUtils.setExcelSingleCellValue("ProductionHireOnBoarding", "LoginData", 1, 1, email);
			function.enterData(firstnametxtxbox, "Steve", "First name entered!");	
			function.enterData(lastnametxtbox, "smith", "Last name entered!");
			function.enterData(emailtxtbox, email, "email entered sucessfully");




			String todaydate=function.cuurrentDatePlusOneDays();

			function.clickUsingJavascript(maledocumentrb, "Male radio button");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			function.clickUsingJavascript(yesendofferbutton, "Yes,Send an offer Letter button");
			WebElement offertemplatearrowlink=driver.findElement(By.xpath("//select[@name='offerTemplate']/following-sibling::span/span[1]"));
			Thread.sleep(7000);
			WebElement offerletterlink=driver.findElement(By.xpath("//div[contains(text(),'Offer Letter By Automation')]"));
			function.enterDataUsingwait(offerexpiretxtbox, todaydate, " "+todaydate+" enetered!");
			function.clickUsingJavascript(offertemplatearrowlink,  "Offer Letter By Automation");
			function.clickUsingwait(offerletterlink, "offer letter dropdown link");
			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");


			function.enterData(subjectlinetxtbox, "Offer Letter Subject By Automation", "Offer Letter Subject By Automation");


			function.clickUsingJavascript(saveandcontinuebutton, "Save And continue button");
			Thread.sleep(7000);

			Thread.sleep(7000);
			function.clickUsingJavascript(wlarrowlink, "worklocation arrow link");
			function.clickUsingwait(headquarterslink, "headquarter Link");
			function.enterDataUsingwait(dohtxtbox, todaydate, ""+todaydate+" entered sucessfully");
			function.moveToElement(jobtitlearrowlink, "Job Title arrow Link");
			function.clickUsingwait(jobtitlearrowlink, "Job Title arrow Link");

			function.clickUsingwait(addnewjobtitlelink, "Add new Job title link");	

			function.enterDataUsingwait(newjobtitletxtbox, "QA Manager", "QA Manager entered!");	

			function.clickUsingJavascript(departmentarrowlink, "department Link");

			function.clickUsingwait(addnewdeptlink, "Add new Department  link");	


			function.enterDataUsingwait(newdeptnametxtbox, "QA", "QA entered!");	

			function.clickUsingwait(reportingmanagerlink, "Reporting Manager Link");


			function.enterDataAndPressEnterkey(search2fieldtxtbox, "uzio", "aiken entered");

			function.clickUsingJavascript(employmenttypearrowlink, "employment type arrow link");

			function.clickUsingwait(fulltimelink, "Full time link");

			function.clickUsingJavascript(paytypearrowlink, "Pay type arrow link");

			function.clickUsingwait(salariedlink, "Salaried link");

			function.enterDataUsingwait(annualsalarytxtbox, "10000", "10000 entered");

			function.clickUsingJavascript(bonustypearrowlink, "Bonus arrow link");

			function.clickUsingwait(flatdollorlink, "Flat Dollor link");

			function.enterDataUsingwait(bonusamounttxtbox, "100", "100 entered");





			function.clickUsingJavascript(payfrequencyLink, "Pay Frequency Link");

			function.clickUsingwait(biweeklyLink, "Bi-weekly link");


			/*
			function.enterDataUsingwait(addressline1txtbox, "Mtdc, 209", "Mtdc, 209 enetered!");

			function.enterDataUsingwait(addressline2txtbox, "E Washington Ave Suite 500", "E Washington Ave Suite 500 eneterd!");
			function.enterDataUsingwait(zipcodetxtbox, "49201", "49201 entered");
			function.enterDataUsingwait(citytxtbox, "Jackson", " Jackson city text box");
			function.clickUsingJavascript(countyarrowlink, "county arrow link");
			function.clickUsingwait(countylink, "county Link");
			function.clickUsingJavascript(statearrowlink, "State Arrow link");
			function.clickUsingwait(milink, "MI State");

			function.clickUsingJavascript(addnewjobtitlearrowLink, "Add New Job Title arrow Link");
			function.clickUsingwait(addnewjobtitleLink, "Add New Job Title");

			function.enterDataUsingwait(newjobtextbox, "Senior QA", "Senior QA Entered");

			function.clickUsingJavascript(selectbonusddValue,"click on bonus arrow");
			function.clickUsingwait(selectflatdollor, "Flat $ link");

			function.enterDataUsingwait(bonusamounttxtbox, "1000", "1000 entered");
			 */
			
			function.clickUsingJavascript(classdropdownarrow, "");
			function.clickUsingwait(defaultLink, "");
			Thread.sleep(3000);
			function.clickUsingJavascript(saveandcontinuebutton, "Save Continue button");

			function.clickUsingJavascript(sendofferbutton, "Send offer button button");
            Thread.sleep(5000);
			function.isElementPresent(checkofferedalertmessage, "Offer has been shared successfully with");

			getScreenshot("HireonBoarding");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}




	public void checkofferLinkAndDecineOffer(String enviornment)
	{

		try {
			Thread.sleep(30000);
			ProductionTimeOffPage pagemailtrap=PageFactory.initElements(driver, ProductionTimeOffPage.class);

			String url="";

			if(enviornment.toLowerCase().equals("teamadmin"))
			{

				url="https://mailtrap.io/inboxes/2177958/messages";
			}
			else if(enviornment.toLowerCase().equals("phix1301"))
			{
				url="https://mailtrap.io/inboxes/156208/messages";
			}
			else if(enviornment.toLowerCase().equals("qa05"))
			{
				url="https://mailtrap.io/inboxes/156250/messages";	
			}
			else if(enviornment.toLowerCase().equals("uat"))
			{
				url="https://mailtrap.io/inboxes/1092341/messages";	
			}
			driver.get(url);
			Thread.sleep(7000);
			int size=driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size();
			if(size>0)
			{
			function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");
			
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(pagemailtrap.useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			Thread.sleep(5000);
			function.clickUsingJavascript(pagemailtrap.nextbutton, "Next button");
			Thread.sleep(5000);
			function.enterDataUsingwait(pagemailtrap.passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(pagemailtrap.logininbutton, "login button");
			Thread.sleep(7000);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");
			}
			function.enterDataUsingwait(pagemailtrap.quickfiltersearchbutton, HireOnboardingPage.email, "searched email");
			WebElement emailLink=driver.findElement(By.xpath("(//span[contains(.,'"+email+"')])[1]"));
			function.clickUsingJavascript(emailLink, "Offer of Employment Link");
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			function.clickUsingJavascript(offerofemplymentLink, "Link");
			function.moveToNewWindow();

			/*
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			WebElement newHire=driver.findElement(By.xpath("//a[@target='_blank'][contains(@href,'newHire')]"));
			function.clickUsingJavascript(newHire, "New Hire Link");
			function.moveToNewWindow();

			function.clickUsingJavascript(malerb, "Male Radio button");
			function.enterDataUsingwait(dobtxtbox, "01/01/1989", "DOB entered");


			function.enterDataUsingwait(addresslineeetxtbox, "Mtdc, 209", "Mtdc, 209 enetered!");

			function.enterDataUsingwait(addressline2eetxtbox, "E Washington Ave Suite 500", "E Washington Ave Suite 500 eneterd!");
			function.enterDataUsingwait(cityeetxtbox, "Jackson", " Jackson city text box");

			 */

			function.clickUsingJavascript(declineofferbutton, "declineoffer button");
			function.clickUsingJavascript(yesrejectbutton, "declineoffer button");
			//function.enterDataUsingwait(reasondeclinetxtbox, "Rejected Offer", "Rejected Offer");
			//function.clickUsingJavascript(declineoffer2button, "Decined offer button");
			//function.isElementPresent(offerdeclinedtxt, "Offer Declined text");
			//function.isElementPresent(employementofferdeclinetext, "Offer Declined text");
			function.isElementPresent(employementofferdeclinedatatext, "Offer Declined text");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void ressendOffer()
	{

		try {

			function.clickUsingJavascript(employeemainmenulink, "Employee main menu link");
			function.clickUsingJavascript(prospectuseelink, "Prospective Employees link");
			//function.clickUsingJavascript(offerletterthreedotbutton, "three dot link");
			WebElement element=driver.findElement(By.xpath("//tr[td/a[contains(.,'Steve smith')]][td[contains(.,'Offer Rejected')]]/td/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(element, "three dot link");
			function.clickUsingJavascript(resendofferbutton, "ReSend Offer button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(5000);
			WebElement offerresendtext=driver.findElement(By.xpath("//div[@role='alert'][contains(.,'The offer has been resent successfully to')]"));
			function.isElementPresent(offerresendtext, "The offer has been resent successfully to Steve smith");
			getScreenshot("HireonBoarding");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void rejectedOfferValidation()
	{

		try {

			function.clickUsingJavascript(employeemainmenulink, "Employee main menu link");
			function.clickUsingJavascript(prospectuseelink, "Prospective Employees link");
			Thread.sleep(3000);
			getScreenshot("hireonboardingCase");
			WebElement element=driver.findElement(By.xpath("//tr[td/a[contains(.,'Steve smith')]][td[contains(.,'Offer Rejected')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(element, "Steve smith with Reject offer status");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void acceptedOfferValidation()
	{

		try {

			function.clickUsingJavascript(employeemainmenulink, "Employee main menu link");
			function.clickUsingJavascript(prospectuseelink, "Prospective Employees link");
			getScreenshot("hireonboardingCase");
			WebElement element=driver.findElement(By.xpath("//tr[td/a[contains(.,'Steve smith')]][td[contains(.,'Offer Accepted')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(element, "Steve smith with Accept offer status");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void checkofferLinkAndAcceptOffer(String enviornment)
	{



		try {

			Thread.sleep(30000);
			ProductionTimeOffPage pagemailtrap=PageFactory.initElements(driver, ProductionTimeOffPage.class);

			String url="";

			if(enviornment.toLowerCase().equals("teamadmin"))
			{

				url="https://mailtrap.io/inboxes/2177958/messages";
			}
			else if(enviornment.toLowerCase().equals("phix1301"))
			{
				url="https://mailtrap.io/inboxes/156208/messages";
			}
			else if(enviornment.toLowerCase().equals("qa05"))
			{
				url="https://mailtrap.io/inboxes/156250/messages";	
			}
			else if(enviornment.toLowerCase().equals("uat"))
			{
				url="https://mailtrap.io/inboxes/1092341/messages";	
			}
			driver.get(url);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(pagemailtrap.useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			Thread.sleep(5000);
			function.clickUsingJavascript(pagemailtrap.nextbutton, "Next button");
			function.enterDataUsingwait(pagemailtrap.passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(pagemailtrap.logininbutton, "login button");
			Thread.sleep(7000);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(pagemailtrap.quickfiltersearchbutton, HireOnboardingPage.email, "searched email");

			WebElement emailLink=driver.findElement(By.xpath("(//span[contains(.,'"+email+"')])[1]"));
			function.clickUsingJavascript(emailLink, "Offer of Employment Link");


			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			function.clickUsingJavascript(offerofemplymentLink, "Offer of Employment Link");
			function.moveToNewWindow();
			/*
			WebElement newHire=driver.findElement(By.xpath("//a[@target='_blank'][contains(@href,'newHire')]"));
			function.clickUsingJavascript(newHire, "New Hire Link");
			function.moveToNewWindow();

			function.clickUsingJavascript(malerb, "Male Radio button");
			function.enterDataUsingwait(dobtxtbox, "01/01/1989", "DOB entered");


			function.enterDataUsingwait(addresslineeetxtbox, "Mtdc, 209", "Mtdc, 209 enetered!");

			function.enterDataUsingwait(addressline2eetxtbox, "E Washington Ave Suite 500", "E Washington Ave Suite 500 eneterd!");
			function.enterDataUsingwait(cityeetxtbox, "Jackson", " Jackson city text box");


			function.clickUsingJavascript(continuebutton, "continue button");

			function.clickUsingJavascript(offerletterthreedotbutton, "Three dot button for offer letter");
			function.clickUsingJavascript(editandsignbutton, "Edit & Sign button");
			function.signatureUsingActions(canvastxtarea);
			function.clickUsingJavascript(savebutton, "save button");

			function.clickUsingJavascript(agreementletterthreedotbutton, "Three dot button for Agreement letter");
			function.clickUsingJavascript(editandsignbutton, "Edit & Sign button");
			function.signatureUsingActions(canvastxtarea);
			function.clickUsingJavascript(savebutton, "save button");


			function.clickUsingJavascript(employeehandbookthreedotbutton, "Three dot button for Employee handbook");
			function.clickUsingJavascript(editandacknowledgebutton, "Edit & Acknowledge button");
			function.signatureUsingActions(canvastxtarea);
			function.clickUsingJavascript(savebutton, "save button");



			function.clickUsingJavascript(customdocumentthreedotbutton, "Three dot button for Custom document");
			function.clickUsingJavascript(editandsignbutton, "Edit & Sign button");
			function.clickUsingJavascript(okbutton, "OK button");
			function.clickUsingJavascript(getstartedsigninbutton, "Get started button");



			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(el1, "Click to sign button");
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(signincontinuebutton, "continue button");
			function.clickUsingJavascript(iagreebutton, "I agree button");
			function.clickUsingJavascript(submitbutton, "submit button button");
			 */





			function.clickUsingJavascript(signandacceptofferbutton, "Sign and Accept Offer button");
			Thread.sleep(5000);
			WebElement signarea=driver.findElement(By.xpath("//canvas/.."));
			function.signatureUsingActions(signarea);
			function.clickUsingJavascript(signature2button, "Select chekbox for I understand");
			function.clickUsingJavascript(acceptoffer1button, "accept offer button");

			function.isElementPresent(congratesresendoffertxt, "Congratulations");
			//function.isElementPresent(offersentsucessmessagetxt, "We will send you an email to register on UZIO platform to access your account.");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//button[span[contains(.,'Got it')]]")
	public WebElement gotitbutton;

	@FindBy(xpath = "//label[@for='configureDoc']")
	public WebElement configgureanduploadonlyrb;


	@FindBy(xpath = "//button[contains(.,'Configure')]")
	public WebElement configurebutton;


	@FindBy(xpath = "//iframe[@data-qa-ref='editor-iframe']")
	public WebElement editorframe;

	@FindBy(xpath = "//button[@data-qa-ref='new-field-signature']")
	public WebElement signaturebutton;


	@FindBy(xpath = "//button[@data-qa-ref='new-field-date']")
	public WebElement newfielddatebutton;

	@FindBy(xpath = "//div[contains(@class,'src-hellospa-components-editor-settings-panel-assigned-to')]")
	public WebElement employerdd;


	@FindBy(xpath = "//li/span[contains(.,'Employer')]")
	public WebElement employerLink;


	@FindBy(xpath = "(//img[contains(@class,'src-hellospa-components-signature-request-document-page')])[1]")
	public WebElement imagedrop;

	@FindBy(xpath = "(//a[contains(.,'+ Add Document')])[1]")
	public WebElement offerlettersadddocumentLink;

	@FindBy(xpath = "(//a[contains(.,'+ Add Document')])[2]")
	public WebElement aggrementsadddocumentLink;

	@FindBy(xpath = "(//a[contains(.,'+ Add Document')])[3]")
	public WebElement employeehandbookadddocumentLink;

	@FindBy(xpath = "(//a[contains(.,'+ Add Document')])[4]")
	public WebElement customadddocumentLink;

	@FindBy(xpath = "//label[@for='second']")
	public WebElement uploadeehandbookrb;


	public void setupHireOnboardingDocument(String enviornment)
	{
		try {
			Thread.sleep(25000);

			function.moveToelementAndclickUsingAction(hireonboarding, enterbutton, "click on Hire and Onboarding");

			function.clickUsingJavascript(getstartedbutton, "Get started button");

			Thread.sleep(5000);
			function.clickUsingJavascript(aggrementsadddocumentLink, "Add Template for Agreement Letters");
			Thread.sleep(9000);
			function.enterDataUsingwait(offerletternametxtbox, "Agreement Letter By Automation","Agreement Letter");
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);

			function.clickUsingJavascript(employeehandbookadddocumentLink, "Upload Template for Employee Handbooks");
			function.clickUsingJavascript(uploadeehandbookrb, "Upload Employee Handbook");
			function.enterDataUsingwait(offerletternametxtbox, "Employee Handbooks By Automation","Employee Handbooks");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";
			uploademployeehandbook.sendKeys(path);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);


			function.clickUsingJavascript(customadddocumentLink, "Add Template for Custom Document");


			function.clickUsingJavascript(proceedbutton, "Proceed button");
			Thread.sleep(5000);
			function.enterDataUsingwait(customdocumentnamettxbox, "Custom Document Upload Only By Automation","Employee Handbooks");
			function.enterDataUsingwait(customnamedescriptiontxtbox, "Custom Document Description Upload By Automation","Custom Document Description");

			uploadcustomdocuments.sendKeys(path);

			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);



			function.clickUsingJavascript(customadddocumentLink, "Add Template for Custom Document");
			function.clickUsingJavascript(configanduploafrb, "Config and upload button");
			function.clickUsingJavascript(proceedbutton, "Proceed button");
			Thread.sleep(5000);
			function.enterDataUsingwait(customdocumentnamettxbox, "Custom Document Config And Upload By Automation","Custom Document");
			function.enterDataUsingwait(customnamedescriptiontxtbox, "Custom Document Description Config And Upload By Automation","Custom Document Description");
			uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(configurebutton, "Configure button");
			Thread.sleep(37000);
			Actions ac1=new Actions(driver);
			ac1.sendKeys(Keys.ESCAPE).build().perform();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(editorframe);
			//WebElement source=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(dest, dest);
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			//driver.switchTo().frame(editorframe);
			function.clickUsingJavascript(savetemplatebutton, "Save template button");
			Thread.sleep(10000);
			function.acceptAlertMessage();
			driver.switchTo().defaultContent();
			Thread.sleep(27000);

		}
		catch(Exception e)
		{
			e.printStackTrace();

		}
	}
	public  List<String> AddEmployeesDataToCensus()    {
		List<String> emaillist=null;
		try {
			String fileName = root+"/src/main/resources/Assets/Employee_Census_MN_HireonBoarding.xlsm";
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			emaillist=new ArrayList<String>();
			List<String> lastname=new ArrayList<String>();
			for(int i=0;i<5;i++)
			{
				int randomnumber=function.generateRandomNumber();
				String finalemailid="uzioemployee"+String.valueOf(randomnumber)+"@mailinator.com";
				String lastnameEE="employee"+String.valueOf(randomnumber);
				ExcelUtils.setExcelSingleCellValue("HireOnBoardingData", "EEData",i+1, 0, finalemailid);
				emaillist.add(finalemailid);
				lastname.add(lastnameEE);

			}
			FileInputStream fileIn = new FileInputStream(new File(fileName));
			Workbook wb;
			wb = new XSSFWorkbook(OPCPackage.open(fileIn));
			Sheet sh =  wb.getSheetAt(1);
			Cell cl = null;
			String currentdate=function.firstDayOfMonth();
			//ArrayList<String> EmployeeEmail = generateEmployeeEmail();
			//ArrayList<String> SSN = generateEmployeeSSN();
			for(int i = 0;i<5;i++) {
				cl = sh.getRow(i+4).getCell(12);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(4);
				cl.setCellValue(lastname.get(i));
				cl = sh.getRow(i+4).getCell(20);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(34);
				cl.setCellValue(emaillist.get(i));
			}
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fileName));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(IOException e) {
			e.printStackTrace();	
		}catch(InvalidFormatException i) {
			i.printStackTrace();
		}
		return emaillist;
	}


	public void sendRegistrationLinkForEE(String lastName)
	{

		try {



			WebElement threedotforEE=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+lastName+"')]]/td/div/button"));
			function.clickUsingJavascript(threedotforEE, "Three dot for EE "+lastName+"");
			WebElement sendregistarionLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+lastName+"')]]/td/div/button/following-sibling::ul/li/button[contains(.,'Send Registration Link')]"));
			function.clickUsingJavascript(sendregistarionLink, "send Registration link");
			function.clickUsingJavascript(yesbutton, "Yes button");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	public void setupselfonBoarding()
	{

		try {

			function.clickUsingJavascript(employeemainmenulink, "Employee main menu link");
			function.clickUsingJavascript(prospectuseelink, "Prospective Employees link");
			WebElement element=driver.findElement(By.xpath("//tr[td/a[contains(.,'Steve smith')]][td[contains(.,'Offer Accepted')]]/td/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(element, "three dot Link");
			getScreenshot("HireonBoarding");
			function.clickUsingJavascript(setupselfonboardingdocumentsLink, "Setup self onboarding");
			
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			String date=function.cuurrentDatePlusOneDays();
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			function.clickUsingJavascript(agreementletterselectcb, "select checkbox");
			Thread.sleep(3000);
			function.enterOnlyData(agreementduedatecb,date, "Due date for agreement Letter");
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			function.clickUsingJavascript(eehandbookcb, "select checkbox");
			Thread.sleep(3000);
			function.enterDataUsingwait(eehandbookduedatecb,date, "Due date for EE Handbook");

			function.clickUsingJavascript(taxandccomplianceformLink, "Tax and Compliance Link");
			function.clickUsingJavascript(taxandcomplianceg4cb, "select checkbox");
			Thread.sleep(3000);
			function.enterDataUsingwait(taxandcomplianceduedatecb,date, "Due date for Tax and Compliance");



			function.clickUsingJavascript(customdocumentsLink, "Custom Document Link");
			function.clickUsingJavascript(customdoc1selectcb, "select checkbox");
			Thread.sleep(3000);
			function.enterDataUsingwait(customdoc1duedatecb,date, "Due date for Custom Document1");

			function.clickUsingJavascript(customdoc2selectcb, "select checkbox");
			Thread.sleep(5000);
			function.enterDataUsingwait(customdoc2duedatecb,date, "Due date for Custom Document2");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(5000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(5000);
			function.scrollIntoElement(saveandcontinuebutton, "");
			function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");
			Thread.sleep(5000);
			int size=driver.findElements(By.xpath("//button[contains(.,'Save and Continue')]")).size();
			if(size>0)
			{
				function.scrollIntoElement(saveandcontinuebutton, "");
				function.clickUsingJavascript(saveandcontinuebutton, "Save and continue button");

			}
			Thread.sleep(10000);
			function.clickUsingJavascript(previewemailLink, "Preview Email Link");
			Thread.sleep(5000);
			function.isElementPresent(hiringdocpreviewtxt, "Pop up With onboard event data ");
			function.isElementPresent(previewonboardemailtxt, "Preview of Onboard Invitation Email");
			function.clickUsingJavascript(closepopupLink, "Close poup Link");
			function.clickUsingJavascript(sendonboardinviteLink, "Send Onboard Invite link");
			Thread.sleep(3000);
			getScreenshot("HireonBoarding");
			WebElement inviteonboardLink=driver.findElement(By.xpath("//tr[td/a[contains(.,'Steve smith')]][td[contains(.,'Invited for Onboarding')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(inviteonboardLink, "Invited for Onboarding status for EE");
			getScreenshot("HireonBoarding");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void selfonboardingByEmail(String enviornment)
	{

		try {
			Thread.sleep(30000);
			ProductionTimeOffPage pagemailtrap=PageFactory.initElements(driver, ProductionTimeOffPage.class);

			String url="";

			if(enviornment.toLowerCase().equals("teamadmin"))
			{

				url="https://mailtrap.io/inboxes/2177958/messages";
			}
			else if(enviornment.toLowerCase().equals("phix1301"))
			{
				url="https://mailtrap.io/inboxes/156208/messages";
			}
			else if(enviornment.toLowerCase().equals("qa05"))
			{
				url="https://mailtrap.io/inboxes/156250/messages";	
			}
			else if(enviornment.toLowerCase().equals("uat"))
			{
				url="https://mailtrap.io/inboxes/1092341/messages";	
			}
			driver.get(url);
			if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(pagemailtrap.acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(pagemailtrap.useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			Thread.sleep(5000);
			function.clickUsingJavascript(pagemailtrap.nextbutton, "Next button");
			Thread.sleep(5000);
			function.enterDataUsingwait(pagemailtrap.passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(pagemailtrap.logininbutton, "login button");
			Thread.sleep(7000);
			function.enterDataUsingwait(pagemailtrap.quickfiltersearchbutton, "Invitation for the self onboarding", "Invitation for the self onboarding");
			Thread.sleep(7000);
			WebElement emailLink=driver.findElement(By.xpath("(//span[contains(.,'Invitation for the self onboarding')])[1]"));
			function.clickUsingJavascript(emailLink, "Invitation for the self onboarding Link");
			Thread.sleep(7000);
			eeemail=driver.findElement(By.xpath("//div[strong[contains(.,'To:')]]/span")).getText();
			eeemail=eeemail.replace("<", "").replace(">", "");
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			function.clickUsingJavascript(offerofemplymentLink, "Link");
			Thread.sleep(7000);
			function.moveToNewWindow();
			NewERCreationPage erpage=PageFactory.initElements(driver, NewERCreationPage.class);
			String password="Testing@123";
			Thread.sleep(7000);
			function.enterData(erpage.newuserpassword_txtbox, password, "Password");
			function.enterData(erpage.confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(erpage.accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			Thread.sleep(5000);
			function.clickUsingAction(erpage.registeremployee_button, "Register as Employee");
			Thread.sleep(7000);

		} catch (Exception e) {
			getScreenshot("1");
			e.printStackTrace();
		}
	}


	public void selfonboardingByEmailonProd(String email)
	{

		try {
			Thread.sleep(30000);
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			driver.get("https://www.mailinator.com/");
			function.enterDataUsingwait(page.searchtxtbox, email.trim(), ""+email+" entered");
			function.clickUsingJavascript(page.gobutton, "Go Button");
			getScreenshot("HireonBoarding");
			function.clickUsingJavascript(page.teamuzioLink, "Team uzio link");
			Thread.sleep(7000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			function.clickUsingJavascript(page.linkclickLink, "Link  link");
			function.moveToNewWindow();
			Thread.sleep(7000);
			NewERCreationPage erpage=PageFactory.initElements(driver, NewERCreationPage.class);
			String password="Testing@123";
			Thread.sleep(7000);
			function.enterData(erpage.newuserpassword_txtbox, password, "Password");
			function.enterData(erpage.confirmpass_txtbox, password, "confirmpassword");
			function.clickUsingJavascript(erpage.accept_cb, "I acknowledge and accept the Privacy Policy and Terms of Use.");
			Thread.sleep(5000);
			getScreenshot("HireonBoarding");
			function.clickUsingAction(erpage.registeremployee_button, "Register as Employee");
			Thread.sleep(7000);
			getScreenshot("HireonBoarding");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	@FindBy(xpath = "//button[contains(.,'Get Started')]")
	public WebElement letsgetstartedbutton;

	@FindBy(name="data.personalDetail.dateOfBirth")
	public WebElement onboardeedobtxtbox;

	@FindBy(id="emergencyContact[0].name")
	public WebElement emergencynametxtbox;

	@FindBy(name="emergencyContact[0].phone")
	public WebElement emergencycontacttxtbox;


	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Agreements')]")
	public WebElement agreementseeLink;


	@FindBy(xpath = "//div[div[contains(.,'Agreement Letter')]]/div/div/button[@class='hc-three-dots']")
	public WebElement agrrementletterthreedotLink;

	@FindBy(xpath = "//div[div[contains(.,'Agreement Letter')]]/div/div/button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(.,'Edit & Sign')]")
	public WebElement editandsignforagreementletterbutton;



	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Tax and Compliance Forms')]")
	public WebElement taxandcomplianceLink;

	@FindBy(xpath = "//div[div[contains(.,'I-9')]]/div/div/button[@class='hc-three-dots']")
	public WebElement taxandcompliancthreedotbutton;

	@FindBy(xpath = "//div[div[contains(.,'I-9')]]/div/div/button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(.,'Edit & Sign')]")
	public WebElement taxandcomplianceditandsignbutton;



	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Custom')]")
	public WebElement customLink;
	@FindBy(xpath = "((//div[@class='uzAccordContainer']/div[contains(.,'Custom')]))[1]")
	public WebElement hbcustomLink;

	@FindBy(xpath = "(//div[div[contains(.,'Custom Documen')]]/div/div/button[@class='hc-three-dots'])[1]")
	public WebElement custom1threedotbutton;

	@FindBy(xpath = "(//div[div[contains(.,'Custom Documen')]]/div/div/button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(.,'Edit & Sign')])[1]")
	public WebElement custom1editandsignbutton;

	@FindBy(xpath = "//div[div[contains(.,'Config And Upload By Automation')]]/div/div/button[@class='hc-three-dots']")
	public WebElement custom2threedotbutton;

	@FindBy(xpath = "//div[div[contains(.,'Config And Upload By Automation')]]/div/div/button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(.,'Edit & Sign')]")
	public WebElement custom2editandsignbutton;

	@FindBy(xpath = "//select[@id='maritalStatus']/following-sibling::span/span[1]")
	public WebElement maritalstatusLink;

	@FindBy(xpath = "//div[contains(text(),'Married')]")
	public WebElement marriedLink;

	@FindBy(id="employeeSSN_1")
	public WebElement eessn1txtbox;
	
	@FindBy(id="employeeSSN_2")
	public WebElement eessn2txtbox;
	
	@FindBy(id="employeeSSN_3")
	public WebElement eessn3txtbox;
	
	
	
	
	public void acceptOnBoardedEEDocuments()
	{


		try {
			Thread.sleep(7000);
			getScreenshot("HireonBoarding");
			function.clickUsingJavascript(letsgetstartedbutton, "Lets get started button");
			Thread.sleep(10000);
			getScreenshot("HireonBoarding");
			function.enterOnlyData(onboardeedobtxtbox, "01/10/1989", "DOB");
			Thread.sleep(3000);
			function.clickUsingJavascript(maritalstatusLink, "Marital status Link");
			function.clickUsingwait(marriedLink, "Married Link");
			Thread.sleep(5000);
			String time=String.valueOf(System.currentTimeMillis());
			function.scrollIntoElement(eessn1txtbox, "");
			function.enterOnlyData(eessn1txtbox, time.substring(0, 3), "");
			function.enterOnlyData(eessn2txtbox,  time.substring(0, 2), "");
			function.enterOnlyData(eessn3txtbox,  time.substring(0, 4), "");
			function.clickUsingJavascript(saveandcontinuebutton, "save and continue button");
			Thread.sleep(7000);

			function.enterDataUsingwait(hbaddressline1txtbox, "Mtdc, 209", "Mtdc, 209 enetered!");

			function.enterDataUsingwait(hbaddressline2txtbox, "E Washington Ave Suite 500", "E Washington Ave Suite 500 eneterd!");
			Thread.sleep(7000);
			function.scrollIntoElement(hbzipcodetxtbox, "");
			function.clickUsingwait(hbzipcodetxtbox, "");
			function.enterOnlyData(hbzipcodetxtbox, "49201", "49201 entered");

			Thread.sleep(5000);
			//function.enterOnlyData(hbcitytxtbox, "Jackson", " Jackson city text box");
			function.clickUsingJavascript(hbcountyarrowlink, "county arrow link");
			function.clickUsingwait(countylink, "county Link");
			//function.clickUsingJavascript(statearrowlink, "State Arrow link");
			//function.clickUsingwait(milink, "MI State");

			function.enterData(emergencynametxtbox, "Aaron", "Aaron entered");
			//function.clickUsingwait(emergencycontacttxtbox, "");
			function.scrollIntoElement(emergencycontacttxtbox, "");
			function.enterOnlyData(emergencycontacttxtbox, "123-456-7891", "123-456-7891 entered");

			
			function.enterDataUsingwait(emergencyaddressline1txtbox, "Mtdc, 209", "Mtdc, 209 enetered!");

			Thread.sleep(7000);
			function.scrollIntoElement(emergencyzipcodetxtbox, "");
			function.clickUsingwait(emergencyzipcodetxtbox, "");
			function.enterOnlyData(emergencyzipcodetxtbox, "49201", "49201 entered");

			Thread.sleep(5000);
			//function.enterOnlyData(hbcitytxtbox, "Jackson", " Jackson city text box");
			//function.clickUsingJavascript(emergencycountyarrowlink, "county arrow link");
			//function.clickUsingwait(countylink, "county Link");
		
			
			function.clickUsingJavascript(saveandcontinuebutton, "save and continue button");

			Thread.sleep(7000);

			function.clickUsingJavascript(agreementseeLink, "Agreements Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(agrrementletterthreedotLink, "Three dot Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(editandsignforagreementletterbutton, "Edit And sign");
			Thread.sleep(7000);
			function.signatureUsingActions(drawsignature);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(7000);

			function.clickUsingJavascript(hbcustomLink, "Custome EE Link");

			function.clickUsingJavascript(custom1threedotbutton, "Three dot Link For Custom");
			function.clickUsingJavascript(custom1editandsignbutton, "Edit And sign For Custom");
			Thread.sleep(10000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));
			function.clickUsingJavascript(okbutton, "OK button");
			Thread.sleep(10000);
			function.clickUsingJavascript(getstartedsigninbutton, "Get started button");

			Thread.sleep(5000);
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(el1, "Click to sign button");
			Thread.sleep(5000);
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature);
			Thread.sleep(5000);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			Thread.sleep(5000);
			function.clickUsingJavascript(signincontinuebutton, "continue button");
			function.clickUsingJavascript(iagreebutton, "I agree button");

			Thread.sleep(5000);
			function.clickUsingJavascript(hbcustomLink, "Custome EE Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(custom2threedotbutton, "Three dot Link For Custom");
			Thread.sleep(3000);
			function.clickUsingJavascript(custom2editandsignbutton, "Edit And sign For Custom");
			Thread.sleep(10000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));

			function.clickUsingJavascript(okbutton, "OK button");
			function.clickUsingJavascript(getstartedsigninbutton, "Get started button");



			WebElement el2=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingJavascript(el2, "Click to sign button");
			Thread.sleep(5000);


			WebElement signature2=driver.findElement(By.xpath("//canvas"));
			function.scrollIntoElement(signature2, "");
			function.clickandMoveUsingAction(signature2,"");

			function.signaturewithActions(signature2);
			function.clickUsingwait(signature2, "");
			WebElement el5=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el5, "Insert button");
			function.clickUsingJavascript(signincontinuebutton, "continue button");
			function.clickUsingJavascript(iagreebutton, "I agree button");
			Thread.sleep(5000);
			driver.switchTo().defaultContent();

			function.clickUsingJavascript(taxandccomplianceformeeLink, "Tax form and compliance EE Link");
			function.clickUsingJavascript(taxandcompliancthreedotbutton, "Three dot Link For Tax form and compliance");
			function.clickUsingJavascript(taxandcomplianceditandsignbutton, "Edit And sign For Tax form and compliance");
			Thread.sleep(10000);
			HireOnboardingPage hireonboardingpage=PageFactory.initElements(driver, HireOnboardingPage.class);
			EmployeeHandbookPage eehandbookpage=PageFactory.initElements(driver, EmployeeHandbookPage.class);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));
			function.clickUsingAction(hireonboardingpage.okbutton, "");
			function.clickUsingJavascript(hireonboardingpage.getstartedsigninbutton, "Get started button");
			System.out.println(driver.findElements(By.xpath("(//label[@data-qa-ref='checkbox-label']/..)[1]")).size());
			function.enterDataUsingwait(eehandbookpage.textareafirstName, "Test1", "");
			//	function.enterDataUsingwait(eehandbookpage.textarealastName, "Test2", "");
			function.enterDataUsingwait(eehandbookpage.textareafirstName, "Test2", "");

			function.enterDataUsingwait(eehandbookpage.textareacityName, "NewYork", "");
			function.enterDataUsingwait(eehandbookpage.textareastateName, "NY", "");
			function.enterDataUsingwait(eehandbookpage.textareazipcodeName, "10004", "");

			//function.clickUsingwait(eehandbookpage.translatorcheckbox, "");

			function.clickUsingwait(eehandbookpage.citizencheckbox, "");

			WebElement el3=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingJavascript(el3, "Click to sign button");
			Thread.sleep(5000);
			WebElement signature3=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature3);
			WebElement el6=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el6, "Insert button");
			Thread.sleep(3000);
			function.clickUsingwait(hireonboardingpage.continuebutton, "continue button");
			Thread.sleep(5000);
			function.clickUsingJavascript(hireonboardingpage.iagreebutton, "I agree button");

            Thread.sleep(5000);

			int size=driver.findElements(By.xpath("//button[contains(.,'Submit')]")).size();
			if(size>0)
			{
				function.clickUsingJavascript(hireonboardingpage.submitbutton, "submit button button");
			}
			function.clickUsingJavascript(hireonboardingpage.continuebutton, "continue button");
			Thread.sleep(7000);
			function.clickUsingJavascript(hireonboardingpage.submitbutton, "submit button button");
			getScreenshot("1");
			Thread.sleep(7000);
			function.isElementPresent(congratedonboardedeetxt, "Congratulations!");
			function.isElementPresent(onboardedeetxt, "You have successfully submitted your onboarding details.");
			getScreenshot("2");
		} catch (Exception e) {
			getScreenshot("2");
			e.printStackTrace();
		}



	}



	public void checkEEEmail()
	{



		try {
			function.clickUsingJavascript(employeemainmenulink, "Employee main menu link");
			function.clickUsingJavascript(prospectuseelink, " Prospectus Employee main menu link");
			function.clickUsingJavascript(eeLink, "Employee  link");
			Thread.sleep(10000);
			eeemail=emailtxtboxvalue.getAttribute("value");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void acceptAndRejectOfferviaMailinator(String email,int cellNumber)
	{
		try {
			Thread.sleep(60000);
			CPProductionSanityPage page=PageFactory.initElements(driver, CPProductionSanityPage.class);
			driver.get("https://www.mailinator.com/");
			function.enterDataUsingwait(page.searchtxtbox, email.trim(), ""+email+" entered");
			function.clickUsingJavascript(page.gobutton, "Go Button");
			function.clickUsingJavascript(page.teamuzioLink, "Team uzio link");
			Thread.sleep(7000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			function.clickUsingJavascript(page.linkclickLink, "Link  link");
			function.moveToNewWindow();
			Thread.sleep(7000);
			getScreenshot("HireonBoarding");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}



	}	

	public void declineOfferOnProd()
	{
		try {
			function.clickUsingJavascript(declineofferbutton, "declineoffer button");
			function.clickUsingJavascript(yesrejectbutton, "declineoffer button");
			function.isElementPresent(employementofferdeclinedatatext, "Offer Declined text");
			getScreenshot("1");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
	}
	
	public void acceptOfferOnProd()
	{
		
		
		try {
			function.clickUsingJavascript(signandacceptofferbutton, "Sign and Accept Offer button");
			Thread.sleep(5000);
			WebElement signarea=driver.findElement(By.xpath("//canvas/.."));
			function.signatureUsingActions(signarea);
			function.clickUsingJavascript(signature2button, "Select chekbox for I understand");
			function.clickUsingJavascript(acceptoffer1button, "accept offer button");
			getScreenshot("hireonboardingCase");
			function.isElementPresent(congratesresendoffertxt, "Congratulations");
			getScreenshot("HireonBoarding");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
		
	}

}

