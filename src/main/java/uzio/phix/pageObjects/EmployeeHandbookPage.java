package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class EmployeeHandbookPage extends BaseTestClass {



	@FindBy(xpath = "//h4[contains(.,'Employees Document')]")
	public WebElement employeedocuments;


	@FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Employees Document']")
	public WebElement enterbutton;


	@FindBy(xpath = "//span[contains(.,'Get Started')]")
	public WebElement getstartedbutton;


	@FindBy(xpath = "//div[div[a[contains(text(),'I-9')]]]/following-sibling::div[contains(.,'Employment Eligibility Verification Form')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement i9onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'W-4')]]]/following-sibling::div[contains(.,'Federal Tax Form')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement w4onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'W-9')]]]/following-sibling::div[contains(.,'Request for Taxpayer Identification Number and Certification')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement w9onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'MW-507')]]]/following-sibling::div[contains(.,'State tax form for Maryland')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement mw507onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'NJ-W4')]]]/following-sibling::div[contains(.,'State tax form for New Jersey')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement njw4onboardingrowtxt;


	@FindBy(xpath = "//div[div[a[contains(text(),'IT-2104')]]]/following-sibling::div[contains(.,'State tax form for New York')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement it2104onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'M-4')]]]/following-sibling::div[contains(.,'State tax form for Massachusetts')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement m4onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'G-4')]]]/following-sibling::div[contains(.,'State tax form for Georgia')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement g4onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'VA-4')]]]/following-sibling::div[contains(.,'State tax form for Virginia')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement va4onboardingrowtxt;

	@FindBy(xpath = "//div[div[a[contains(text(),'NC-4')]]]/following-sibling::div[contains(.,'Employee withholding tax form')]/../following-sibling::div/button[@class='hc-three-dots']")
	public WebElement nc4onboardingrowtxt;

	@FindBy(xpath = "//div[div[div[a[contains(.,'I-9')]]]]/../label")
	public WebElement i9cb;

	@FindBy(xpath = "//a[span[contains(text(),'Home')]]")
	public WebElement homelink;

	@FindBy(xpath = "//div[@ng-hide='showAddTemplatePage']/div/button[contains(text(),'Assign to Employee(s)')]")
	public WebElement assigntoemployeebutton;

	@FindBy(xpath = "//select[@name='seachCriteria']/following-sibling::span/span[1]")
	public WebElement searchcrieteriaarrowlink;

	@FindBy(xpath = "//div[contains(text(),'Employee(s)')]")
	public WebElement employeelink;

	@FindBy(xpath = "//input[@class='input ng-pristine ng-untouched ng-valid ng-empty ng-not-modified']")
	public WebElement inputsearchbox;

	@FindBy(xpath = "//input[@class='input ng-valid ng-not-modified ng-dirty ng-touched ng-empty']")
	public WebElement input2searchbox;

	@FindBy(xpath = "(//button[contains(text(),'Share')])[1]")
	public WebElement sharebutton;



	@FindBy(xpath = "//a[span[contains(.,'Employees')]]")
	public WebElement employeesmainmenulink;

	@FindBy(xpath = "//tr/td/a[contains(.,'Adam')]")
	public WebElement adameeLink;


	@FindBy(xpath = "(//a[contains(.,'Documents')])[2]")
	public WebElement documentsTab;

	@FindBy(xpath = "(//div[span][contains(.,'Tax and Compliance Forms')])[2]")
	public WebElement taxandcomplianceformLink;
	
	@FindBy(xpath = "(//div[span][contains(.,'Tax and Compliance Forms')])[1]")
	public WebElement taxandcomplianceform1Link;

	@FindBy(xpath = "//div[div[contains(text(),'I-9')]][div[contains(text(),'Employment Eligibility Verification Form')]]/../following-sibling::div[3]/div//span[contains(text(),'Pending with Employee')]")
	public WebElement i9shareddocumentrowtxt;

	@FindBy(xpath = "//div[contains(@class,'bodyRow')][//div/span[contains(.,'I-9')]][div[contains(.,'Employment Eligibility Verification Form')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']")
	public WebElement rowwithpendingeetxt;

	@FindBy(xpath = "//li[@class='dropdown active']")
	public WebElement downarrowLink;


	@FindBy(xpath = "//a[contains(.,'My Documents')]")
	public WebElement mydocumentslink;


	@FindBy(xpath = "//button[contains(.,'Edit & Sign')]")
	public WebElement editandsignbutton;

	@FindBy(xpath = "(//a[contains(text(),'Document Library')])[1]")
	public WebElement documentlibrarylink;

	@FindBy(xpath = "//div[contains(@ng-repeat,'documentCategory')]/div[contains(.,'Tax and Compliance Forms')]")
	public WebElement taxandcomplianceformlink;

	@FindBy(xpath = "(//label[@data-qa-ref='checkbox-label']/..)[5]")
	public WebElement translatorcheckbox;

	@FindBy(xpath = "(//textarea[@data-qa-ref='text-input'])[8]")
	public WebElement textarealastName;

	@FindBy(xpath = "(//textarea[@data-qa-ref='text-input'])[9]")
	public WebElement textareafirstName;

	@FindBy(xpath = "(//textarea[@data-qa-ref='text-input'])[13]")
	public WebElement textareacityName;


	@FindBy(xpath = "(//textarea[@data-qa-ref='text-input'])[14]")
	public WebElement textareastateName;


	@FindBy(xpath = "(//textarea[@data-qa-ref='text-input'])[15]")
	public WebElement textareazipcodeName;

	@FindBy(xpath = "(//textarea[@data-qa-ref='text-input'])[28]")
	public WebElement lastNamesigntextbox;


	@FindBy(xpath = "(//label[@data-qa-ref='checkbox-label']/..)[1]")
	public WebElement citizencheckbox;


	@FindBy(xpath = "//a[contains(text(),'Documents')]")
	public WebElement documentsLink;

	@FindBy(xpath = "//div[@class='fileDetails']//a[contains(.,'Agreement Letter By Automation')]/../../../../label")
	public WebElement assignagreementLettercb;
	
	@FindBy(xpath = "//div[@class='fileDetails']//a[contains(.,'Custom Document Upload Only By Automation')]/../../../../label")
	public WebElement customdocumentuploadonlycb;
	
	@FindBy(xpath = "//div[@class='fileDetails']//a[contains(.,'Custom Document Config And Upload By Automation')]/../../../../label")
	public WebElement customdocumentconfiganduploadonlycb;

	@FindBy(xpath = "//div[@class='fileDetails']//a[contains(.,'Employee Handbooks By Automation')]/../../../../label")
	public WebElement assigneehandbookLettercb;

	@FindBy(xpath = "//select[@name='selectedAgreementList']/following-sibling::div/button/div")
	public WebElement agreementletterarrowLink;

	@FindBy(xpath = "//label[contains(.,'Agreement Letter By Automation')]")
	public WebElement agreementtemplatecb;



	@FindBy(xpath = "//label[@for='addLibraryDocs']")
	public WebElement assigndocumentscb;


	@FindBy(xpath = "//select[@name='selectedDocumentList']/following-sibling::div/button/div")
	public WebElement selectdocumentarrowLink;

	@FindBy(xpath = "//label[contains(.,'Custom Document Upload Only By Automation')]")
	public WebElement customdocumentuploadcb;

	@FindBy(xpath = "//label[contains(.,'Custom Document Config And Upload By Automation')]")
	public WebElement customdocumentuploadandconfigcb;

	@FindBy(xpath = "//label[@for='assignHandbook']")
	public WebElement assigneehandbook;



	@FindBy(xpath = "//select[@name='selectedHandbookList']/following-sibling::div/button/div")
	public WebElement handbookarrowLink;

	@FindBy(xpath = "//label[contains(.,'Employee Handbooks By Automation')]")
	public WebElement eehandbookdcb;

	@FindBy(xpath = "//span[contains(.,'Update')]")
	public WebElement updatebutton;

	@FindBy(xpath = "//a[contains(text(),'Next')]")
	public WebElement nextbutton;

	@FindBy(xpath = "//a[contains(text(),'Back')]")
	public WebElement backbutton;


	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Agreement Letter By Automation')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']")
	public WebElement agrrementtemplatesignaturependingstatustxt;
	
	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Upload Only By Automation')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']")
	public WebElement customdocumentsuploadonlyrowtxt;
	
	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']")
	public WebElement customdocumentsconfiganduploadonlyrowtxt;


	@FindBy(xpath = "//tr[td[contains(text(),'Custom Document Upload Only By Automation')]][td[contains(text(),'Custom')]]/td[contains(text(),'Employee Signature Pending')]")
	public WebElement customdocumentuploadsignaturependingtxt;


	@FindBy(xpath = "//tr[td[contains(text(),'Custom Document Config And Upload By Automation')]][td[contains(text(),'Custom')]]/td[contains(text(),'Employee Signature Pending')]")
	public WebElement customdocumentconfiganduploadbyautomationtxt;

	@FindBy(xpath = "//tr[td[contains(text(),'Employee Handbooks By Automation')]][td[contains(text(),'Employee handbook')]]/td[contains(text(),'Signature Not Required')]")
	public WebElement employeehandbookgignaturenotreqtxt;

	@FindBy(xpath = "//a[contains(.,'here')]")
	public WebElement hereLink;

	@FindBy(xpath = "//tr[td[contains(text(),'Agreement Letter By Automation')]][td[contains(text(),'Hiring Document')]][td[contains(text(),'Employee Signature Pending')]]/td/div/button")
	public WebElement agreementlettersigninbutton;

	@FindBy(xpath = "//li//button[contains(.,'Edit & Sign')][contains(@ng-click,'AGREEMENT')]")
	public WebElement agreementletterEditAndsigninbutton;


	@FindBy(xpath = "//tr[td[contains(text(),'Custom Document Upload Only By Automation')]][td[contains(text(),'Custom')]][td[contains(text(),'Employee Signature Pending')]]/td/div/button")
	public WebElement customdocumentuploadsigninbutton;

	@FindBy(xpath = "//button[@aria-expanded='true']/following-sibling::ul/div/li//button[contains(.,'Edit & Sign')][contains(@ng-click,'employeeFormModuleListCtrl')]")
	public WebElement customdocumentuploadEditAndsigninbutton;

	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']")
	public WebElement configanduploadsigninbutton;

	@FindBy(xpath = "//tr[td[contains(text(),'Custom Document Config And Upload By Automation')]][td[contains(text(),'Custom')]][td[contains(text(),'Employee Signature Pending')]]/td/div/button/following-sibling::ul/li//button[contains(.,'Edit & Sign')]")
	public WebElement configanduploadsEditAndigninbutton;

	@FindBy(xpath = "//tr[td[contains(text(),'Employee Handbooks By Automation')]][td[contains(text(),'Employee handbook')]][td[contains(text(),'Signature Not Required')]]/td/div/button")
	public WebElement employeehandbooksignaturenotrequiredbutton;

	@FindBy(xpath = "//canvas")
	public WebElement agreementdrawsignaturearea;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;


	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Agreement Letter By Automation')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']")
	public WebElement agrrementtemplatecompletestatustxt;

	
	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Upload Only By Automation')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']")
	public WebElement customdocumentscompletestatustxt;

	@FindBy(xpath = "//tr[td[contains(text(),'Custom Document Upload Only By Automation')]][td[contains(text(),'Custom')]]/td[contains(text(),'Completed')]")
	public WebElement customdocumentuploadcompletetxt;


	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']")
	public WebElement customdocumentconfiganduploadcompletetxt;

	@FindBy(xpath = "//span[contains(.,'OK')]")
	public WebElement okbutton;


	@FindBy(xpath = "//button[contains(.,'Documents')][contains(.,'Assign')]")
	public WebElement assigndocumentsLink;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Agreements')][contains(.,'(1)')]")
	public WebElement agreementsLink;
	
	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Custom')][contains(.,'(1)')]")
	public WebElement customdocumentsopenLink;
	
	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Custom')][contains(.,'(2)')]")
	public WebElement custom2documentsopenLink;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Employee Handbooks')][contains(.,'(1)')]")
	public WebElement eehandbookLink;

	@FindBy(xpath = "//button[contains(.,'Next')]")
	public WebElement nextsharedbutton;

	@FindBy(xpath = "//button[contains(.,'Document(s')]")
	public WebElement assigndocumentLink;

	@FindBy(xpath = "(//span/span[contains(text(),'Document(s) have been assigned successfully.')])[1]")
	public WebElement shareddocumentsucessmessagetxt;

	@FindBy(xpath = "//div[contains(@class,'bodyRow')][div[contains(.,'Employee Handbooks By Automation')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']")
	public WebElement eehandbookaddedrowdatatxt;

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void validateDocumentsByEmployerLoginAFterSignIn()
	{

		try {
			Thread.sleep(35000);
			function.clickUsingJavascript(employeesmainmenulink, "Employee Link");
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			String lastname=eename.replace("@mailinator.com", "").replace("Adam", "").replace("uzio", "");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+lastname+"')]"));
			function.clickUsingJavascript(eeLink, "");
			function.clickUsingJavascript(documentsLink, "Documents Link");
			
			
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(1500);
			function.isElementPresent(customdocumentscompletestatustxt, "Custom Document Upload Only By Automation with Employee Signature Complete");
			function.isElementPresent(customdocumentconfiganduploadcompletetxt, "Custom Document Upload Only By Automation with Employee Signature Complete");

			
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			Thread.sleep(7000);
			function.isElementPresent(agrrementtemplatecompletestatustxt, "Agreement Letter By Automation with Completed status");

			
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			Thread.sleep(4500);
			function.isElementPresent(eehandbookaddedrowdatatxt, "Employee Handbooks By Automation added with Complete status");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void employeehandbookSihnInValidation()
	{

		try {
			Thread.sleep(35000);
			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			Thread.sleep(4500);
			function.isElementPresent(eehandbookaddedrowdatatxt, "Employee Handbooks By Automation added with Complete status");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	@FindBy(xpath = "//a[@data-toggle='dropdown']")
	public WebElement dropdownarrowLink;
	
	@FindBy(xpath = "//a[contains(.,'My Documents')]")
	public WebElement mydocumentsLink;
	
	public void employeehandbookValidation()
	{

		try {
			Thread.sleep(35000);
			function.clickUsingJavascript(dropdownarrowLink, "Arrow Link");
			function.clickUsingJavascript(mydocumentsLink, "My Documents Link");
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			Thread.sleep(4500);
			function.isElementPresent(eehandbookaddedrowdatatxt, "Employee Handbooks By Automation added with Complete status");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void agreementLetterSignIn()
	{

		try {
			Thread.sleep(35000);
			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			function.clickUsingJavascript(agrrementtemplatesignaturependingstatustxt, "Agreement letter three dot button");
			function.clickUsingJavascript(agreementletterEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			function.signatureUsingActions(agreementdrawsignaturearea);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(35000);
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			Thread.sleep(7000);
			function.isElementPresent(agrrementtemplatecompletestatustxt, "Agreement Letter By Automation with Completed status");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@FindBy(xpath = "//span[contains(text(),'Document submitted successfully and the status will be updated as soon as the system processing gets completed.')]")
	public WebElement documentsuploadsucessmessagetxt;


	public void customDocumentUploadOnlySignIn()
	{

		try {
			HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);
			Thread.sleep(35000);
			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(customdocumentsopenLink, "Custom(1) Link");

			function.clickUsingJavascript(customdocumentsuploadonlyrowtxt, "Custom Document Upload three dot button");
			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			//function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			//driver.switchTo().defaultContent();
			//driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			Thread.sleep(10000);
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingJavascript(el1, "Click to sign button");
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			function.isElementPresent(documentsuploadsucessmessagetxt, "Document submitted successfully and the status will be updated as soon as the system processing gets completed.");

			driver.navigate().refresh();
			Thread.sleep(25000);
			function.clickUsingJavascript(customdocumentsopenLink, "Custom(1) Link");
			function.isElementPresent(customdocumentscompletestatustxt, "Custom Document Upload Only By Automation with Completed status");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void customDocumentUploadAndCOnfigSignIn()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			Thread.sleep(15000);
			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");
			function.clickUsingJavascript(configanduploadsigninbutton, "custom documentr three dot button");
			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(10000);
		//	function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingwait(el1, "Click to sign button");
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			Thread.sleep(25000);
			function.isElementPresent(customdocumentconfiganduploadcompletetxt, "Custom Document Config And Upload By Automation with Completed Status");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


@FindBy(xpath = "//a[span[contains(text(),'Documents')]]")
public WebElement documentssidemenuLink;

	public void validateDocumentsLibrary(String enviornment)
	{


		try {
			Thread.sleep(10000);
			//function.moveToelementAndclickUsingAction(employeedocuments, enterbutton, "click on Employee Documents");
			function.moveToElement(documentssidemenuLink, "Documents");
			function.clickUsingJavascript(documentssidemenuLink, "Documents");
			function.clickUsingJavascript(documentlibrarylink, "Document Library");
			function.clickUsingwait(taxandcomplianceformlink, "Tax and Compliance Forms");
			function.isElementPresent(i9onboardingrowtxt, "Onboarding document for  Employment Eligibility Verification Form ");
			function.isElementPresent(w4onboardingrowtxt, "Onboarding document for Federal Tax Form");
			function.isElementPresent(w9onboardingrowtxt, "Onboarding document for Request for Taxpayer Identification Number and Certification");
			function.isElementPresent(mw507onboardingrowtxt, "Onboarding document for State tax form for Maryland ");
			function.isElementPresent(njw4onboardingrowtxt, "Onboarding document for State tax form for New Jersey ");
			function.isElementPresent(it2104onboardingrowtxt, "Onboarding document for State tax form for New York ");
			function.isElementPresent(m4onboardingrowtxt, "Onboarding document for State tax form for Massachusetts");
			function.isElementPresent(g4onboardingrowtxt, "Onboarding document for State tax form for Georgia ");
			function.isElementPresent(va4onboardingrowtxt, "Onboarding document for State tax form for Virginia");
			function.isElementPresent(nc4onboardingrowtxt, "Onboarding document for Employee withholding tax form");

			function.clickUsingJavascript(i9cb, "check checkbox for I-9 onbarding documents");
			function.clickUsingJavascript(assigntoemployeebutton, "sharewithemployee button");
			function.clickUsingJavascript(searchcrieteriaarrowlink, "search arrow link");			
			function.clickUsingwait(employeelink, "employee(s) link");
			function.enterDataUsingwait(inputsearchbox, "adam", "employeename entered");
			Thread.sleep(10000);
			driver.findElement(By.xpath("//span[contains(.,'Adam')]")).click();
			Thread.sleep(7000);
			//function.enterDataUsingwait(input2searchbox, "Alex", "employeename entered");
			//Thread.sleep(10000);
			//WebElement ee2=driver.findElement(By.xpath("//span[contains(.,'Alex')]"));
			//function.clickUsingJavascript(ee2, "Alexander EE link button");
			function.clickUsingJavascript(sharebutton, "share button");

			WebElement element=driver.findElement(By.xpath("//span[contains(text(),'Document(s) have been assigned successfully.')]"));
			function.isElementPresent(element, "Document(s) have been assigned successfully.");
			Thread.sleep(17000);
			function.clickUsingJavascript(employeesmainmenulink, "Employee Main Menu Link");
			Thread.sleep(17000);
			function.clickUsingJavascript(adameeLink, "Adam Employee Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(documentsTab, "Documents tab");

			function.clickUsingJavascript(taxandcomplianceform1Link, "Tax and Compliance Forms link");
			function.isElementPresent(i9shareddocumentrowtxt, "Verfied Shared I-9 document with Employee Signature Pending");





		} catch (Exception e) {
			e.printStackTrace();
		}
	}





	@FindBy(xpath = "//div[span][contains(.,'Tax and Compliance Form')]")
	public WebElement taxandcomplianceform2link;

	public void verifySharedDocumentByEELogin()
	{

		try {

			function.clickUsingwait(downarrowLink, "down arrow link");
			function.clickUsingJavascript(mydocumentslink, "My Documents Link");
			function.clickUsingwait(taxandcomplianceform2link, "Tax and Compliance Form link");
			function.isElementPresent(rowwithpendingeetxt, "Verfied Shared I-9 document with Employee Signature Pending");
			function.clickUsingJavascript(rowwithpendingeetxt, "three dot buuton");
			function.clickUsingJavascript(editandsignbutton, "Edit & Sign buuton");
			Thread.sleep(12000);
			HireOnboardingPage hireonboardingpage=PageFactory.initElements(driver, HireOnboardingPage.class);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));
			function.clickUsingAction(hireonboardingpage.okbutton, "");
			//function.clickUsingJavascript(hireonboardingpage.getstartedsigninbutton, "Get started button");
			Thread.sleep(10000);

			function.enterDataUsingwait(textareafirstName, "Test1", "");
			function.enterDataUsingwait(textarealastName, "Test2", "");
			function.enterDataUsingwait(textareacityName, "NewYork", "");
			function.enterDataUsingwait(textareastateName, "NY", "");
			function.enterDataUsingwait(textareazipcodeName, "10004", "");

			//function.clickUsingwait(translatorcheckbox, "");
			function.clickUsingwait(citizencheckbox, "");
			


			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.clickUsingJavascript(el1, "Click to sign button");
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(hireonboardingpage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(hireonboardingpage.iagreebutton, "I agree button");



			int size=driver.findElements(By.xpath("//button[contains(.,'Submit')]")).size();
			if(size>0)
			{
				function.clickUsingJavascript(hireonboardingpage.submitbutton, "submit button button");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}





	public void shareAgreementLetter()
	{

		try {
			function.clickUsingJavascript(employeesmainmenulink, "Employee Link");

			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			String lastname=eename.replace("@mailinator.com", "").replace("Adam", "").replace("uzio", "");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+lastname+"')]"));
			function.clickUsingJavascript(eeLink, "");
			function.clickUsingJavascript(documentsLink, "Documents Link");
			function.clickUsingJavascript(assigndocumentsLink, "Assign documents link");
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			function.clickUsingJavascript(assignagreementLettercb, "Assign Aggreement Letter checkbox");
			function.clickUsingJavascript(nextsharedbutton, "Next button");
			function.clickUsingJavascript(assigndocumentLink, "Assign documents button");
			function.isElementPresent(shareddocumentsucessmessagetxt, "Document(s) have been assigned successfully.");


			Thread.sleep(3500);
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			Thread.sleep(1500);
			function.isElementPresent(agrrementtemplatesignaturependingstatustxt, "Agreement Letter By Automation with Employee Signature Pending");
			Thread.sleep(2500);


		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void shareemployeehandbook()
	{

		try {
			function.clickUsingJavascript(employeesmainmenulink, "Employee Link");

			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			String lastname=eename.replace("@mailinator.com", "").replace("Adam", "").replace("uzio", "");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+lastname+"')]"));
			function.clickUsingJavascript(eeLink, "");
			function.clickUsingJavascript(documentsLink, "Documents Link");

			function.clickUsingJavascript(assigndocumentsLink, "Assign documents link");
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			function.clickUsingJavascript(assigneehandbookLettercb, "Assign EE Hand book  checkbox");
			function.clickUsingJavascript(nextsharedbutton, "Next button");
			function.clickUsingJavascript(assigndocumentLink, "Assign documents button");
			function.isElementPresent(shareddocumentsucessmessagetxt, "Document(s) have been assigned successfully.");
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			Thread.sleep(4500);
			function.isElementPresent(eehandbookaddedrowdatatxt, "Employee Handbooks By Automation added with Complete status");



		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Custom')][contains(.,'(2)')]")
	public WebElement customLink;
	
	
	public void shareAssignDocuments()
	{

		try {
			function.clickUsingJavascript(employeesmainmenulink, "Employee Link");

			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			String lastname=eename.replace("@mailinator.com", "").replace("Adam", "").replace("uzio", "");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+lastname+"')]"));
			function.clickUsingJavascript(eeLink, "");
			function.clickUsingJavascript(documentsLink, "Documents Link");
			function.clickUsingJavascript(assigndocumentsLink, "Assign documents link");
			Thread.sleep(7000);
			function.clickUsingJavascript(customLink, "Custom Link");
			
			function.clickUsingJavascript(customdocumentuploadonlycb, "Custom Document Upload Only By Automation checkbox");
			function.clickUsingJavascript(nextsharedbutton, "Next button");
			function.clickUsingJavascript(assigndocumentLink, "Assign documents button");
			function.isElementPresent(shareddocumentsucessmessagetxt, "Document(s) have been assigned successfully.");


			Thread.sleep(3500);
			function.clickUsingJavascript(customdocumentsopenLink, "Custom(1) Link");
			Thread.sleep(1500);
			function.isElementPresent(customdocumentsuploadonlyrowtxt, "Custom Document Upload Only By Automation with Employee Signature Pending");
			Thread.sleep(2500);




		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	public void shareAssigncustomDocuments()
	{

		try {
			function.clickUsingJavascript(employeesmainmenulink, "Employee Link");

			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String eename=maptestData.get("EmailId").get(2);
			String lastname=eename.replace("@mailinator.com", "").replace("Adam", "").replace("uzio", "");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(.,'"+lastname+"')]"));
			function.clickUsingJavascript(eeLink, "");
			function.clickUsingJavascript(documentsLink, "Documents Link");
			function.clickUsingJavascript(assigndocumentsLink, "Assign documents link");
			Thread.sleep(7000);
			function.clickUsingJavascript(customLink, "Custom Link");
			
			function.clickUsingJavascript(customdocumentconfiganduploadonlycb, "Custom Document Upload And config By Automation checkbox");
			function.clickUsingJavascript(nextsharedbutton, "Next button");
			function.clickUsingJavascript(assigndocumentLink, "Assign documents button");
			function.isElementPresent(shareddocumentsucessmessagetxt, "Document(s) have been assigned successfully.");

			Thread.sleep(3500);
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(1500);
			function.isElementPresent(customdocumentsconfiganduploadonlyrowtxt, "Custom Document Config And Upload By Automation with Employee Signature Pending");
			Thread.sleep(2500);




		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void registernewEE(String Environment)
	{

		try {
			function.clickUsingJavascript(employeesmainmenulink, "Employee Main menu link");
			HireOnboardingPage onbaordingpage = PageFactory.initElements(driver, HireOnboardingPage.class);
			NewERCreationPage newpage = PageFactory.initElements(driver, NewERCreationPage.class);
			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("HireOnBoardingData", "EEData");
			String emailid=maptestData.get("EmailId").get(3);
			String lastname=emailid.replace("Aldrich", "").replace("@mailinator.com", "").replace("uzio", "");
			onbaordingpage.sendRegistrationLinkForEE(lastname);
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			newpage.getNewregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}





}

