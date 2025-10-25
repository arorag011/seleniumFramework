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


public class TaxAndComplianceFormShairingPage extends BaseTestClass {



	@FindBy(xpath = "//h4[contains(.,'Employees Document')]")
	public WebElement employeedocuments;


	@FindBy(xpath = "//button[contains(.,'Enter')][@log-label='Employees Document']")
	public WebElement enterbutton;


	@FindBy(xpath = "//span[contains(.,'Get started')]")
	public WebElement getstartedbutton;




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

	@FindBy(xpath = "(//div[span[@class='arrow']][contains(.,'Tax and Compliance Forms')])")
	public WebElement taxandcomplianceformLink;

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



	@FindBy(xpath = "//tr[td[contains(text(),'Custom Document Upload Only By Automation')]][td[contains(text(),'Custom')]][td[contains(text(),'Employee Signature Pending')]]/td/div/button")
	public WebElement customdocumentuploadsigninbutton;


	@FindBy(xpath = "//button[@aria-expanded='true']/following-sibling::ul/div/li//button[contains(.,'Edit & Sign')]")
	public WebElement editAndsigninERbutton;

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

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Agreements')]")
	public WebElement agreementsLink;

	@FindBy(xpath = "(//div[@class='uzAccordContainer']/div[contains(.,'Custom')])[1]")
	public WebElement customdocumentsopenLink;

	@FindBy(xpath = "(//div[@class='uzAccordContainer']/div[contains(.,'Custom')])[1]")
	public WebElement custom2documentsopenLink;

	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Employee Handbooks')]")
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
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}

	public void employeehandbookSignInValidation()
	{

		try {
			//Thread.sleep(35000);
			//function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(eehandbookLink, "EE Handbook Link");
			Thread.sleep(4500);
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			WebElement eehandbookcompletestatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'EE Handbook "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(eehandbookcompletestatustxt, "Employee Handbooks By Automation added with Complete status");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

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
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
	}

	public void agreementLetterSignIn()
	{

		try {
			Thread.sleep(25000);
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			WebElement agreementLetterpendingstatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Agreement "+date+"')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(agreementLetterpendingstatustxt, "Agreement letter three dot button");
			WebElement agreementletterEditAndsigninbutton=driver.findElement(By.xpath("//div[div/span[contains(text(),'Agreement "+date+"')]]/../following-sibling::div/div/ul/div/li//button[contains(.,'Edit & Sign')]"));
			function.clickUsingJavascript(agreementletterEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(10000);
			function.signatureUsingActions(agreementdrawsignaturearea);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(15000);
			function.clickUsingJavascript(agreementsLink, "Agreements Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement agrrementlettercompletestatustxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Agreement "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(agrrementlettercompletestatustxt, "Agreement "+date+" with Completed status");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//span[contains(text(),'Document submitted successfully and the status will be updated as soon as the system processing gets completed.')]")
	public WebElement documentsuploadsucessmessagetxt;

	@FindBy(xpath = "//span[contains(@class,'dig-IconButton-content')]")
	public WebElement declinethreedotLink;

	@FindBy(xpath = "//div[contains(text(),'Decline')]")
	public WebElement declineLink;

	@FindBy(xpath = "//textarea[@data-testid='decline-reason']")
	public WebElement declinereasontextbox;

	@FindBy(xpath = "//button/span[contains(.,'Decline')]")
	public WebElement declinebutton;

	@FindBy(xpath = "//span[contains(text(),'Document declined successfully and the status will be updated as soon as the system processing gets completed.')]")
	public WebElement declinedmessagetxt;

	
	public void clickonHereLink()
	{
		
		function.clickUsingJavascript(hereLink, "Here Link");
	}


	public void declinecustomDocumentUploadOnlySignIn()
	{
		try {

			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			//Thread.sleep(35000);
			//function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");

			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document By Automation "+date+"')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[div/span[contains(text(),'Custom Document By Automation "+date+"')]]/../following-sibling::div/div/ul/div/li//button[contains(.,'Edit & Sign')]"));
			
			
			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);

			function.clickUsingJavascript(declinethreedotLink, "ok button");
			Thread.sleep(3000);
			function.clickUsingJavascript(declineLink, "Decline Link ");
			function.enterDataUsingwait(declinereasontextbox,"Declined Message", "Declined");
			function.clickUsingJavascript(declinebutton, "Decline button");
			Thread.sleep(7000);
			driver.switchTo().defaultContent();
			function.isElementPresent(declinedmessagetxt, "Document declined successfully and the status will be updated as soon as the system processing gets completed.");

			Thread.sleep(9000);

			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocuments1completestatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document By Automation "+date+"')]]//div//span[contains(.,'Declined by Employee')]"));
			function.isElementPresent(customdocuments1completestatustxt, "Custom Document By Automation "+date+" with Declined by Employee status");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	public void declinecustomDocumentUploadOnlySignInByBR()
	{
		try {

			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			//Thread.sleep(35000);
			//function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");

			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document By Automation From BR "+date+"')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[div/span[contains(text(),'Custom Document By Automation From BR "+date+"')]]/../following-sibling::div/div/ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(3000);
			function.clickUsingJavascript(declinethreedotLink, "ok button");
			Thread.sleep(3000);
			function.clickUsingJavascript(declineLink, "Decline Link ");
			function.enterDataUsingwait(declinereasontextbox,"Declined Message", "Declined");
			function.clickUsingJavascript(declinebutton, "Decline button");
			Thread.sleep(7000);
			driver.switchTo().defaultContent();
			function.isElementPresent(declinedmessagetxt, "Document declined successfully and the status will be updated as soon as the system processing gets completed.");

			Thread.sleep(9000);

			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocuments1completestatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document By Automation From BR "+date+"')]]//div//span[contains(.,'Declined by Employee')]"));
			function.isElementPresent(customdocuments1completestatustxt, "Custom Document By Automation "+date+" with Declined by Employee status");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	public void customDocumentUploadOnlySignIn()
	{

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);
			//Thread.sleep(35000);
			//function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");

			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document By Automation "+date+"')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[div/span[contains(text(),'Custom Document By Automation "+date+"')]]/../following-sibling::div/div/ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			Thread.sleep(7000);
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingJavascript(el1, "Click to sign button");
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(15000);
			function.isElementPresent(documentsuploadsucessmessagetxt, "Document submitted successfully and the status will be updated as soon as the system processing gets completed.");

			driver.navigate().refresh();
			Thread.sleep(25000);
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocuments1completestatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document By Automation "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocuments1completestatustxt, "Custom Document By Automation "+date+" with Completed status");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	public void customDocumentUploadAndConfigSignIn()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(5000);
			//function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");

			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[div/span[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/../following-sibling::div/div/ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			Thread.sleep(7000);
			function.clickUsingwait(el1, "Click to sign button");

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.clickUsingwait(signature, "");
			function.signaturewithActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocumentconfiganduploadedcompletetxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(.,'Pending with Employer')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocumentconfiganduploadedcompletetxt, "Custom Document Config And Upload By Automation "+date+" with Pending with Employer Status");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}
	
	public void customDocumentUploadAndConfigSignInByBR()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(5000);
			//function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");

			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(.,'Pending with Employee')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[div/span[contains(text(),'Custom Document Config And Upload By Automation From BR "+date+"')]]/../following-sibling::div/div/ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			Thread.sleep(7000);
			function.clickUsingwait(el1, "Click to sign button");

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.clickUsingwait(signature, "");
			function.signaturewithActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocumentconfiganduploadedcompletetxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(.,'Pending with Employer')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocumentconfiganduploadedcompletetxt, "Custom Document Config And Upload By Automation From BR "+date+" with Pending with Employer Status");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//td/a[contains(.,'adam')]")
	public WebElement adameeFordocumentLink;

	@FindBy(xpath = "//td/a[contains(.,'aiken')]")
	public WebElement aikeneeFordocumentLink;

	@FindBy(xpath = "//a[contains(.,'Documents')][@ng-click='selectTab(tab)']")
	public WebElement documentsTabLink;

	public void customDocumentUploadAndCOnfigSignInByER()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(3000);
			function.clickUsingJavascript(employeesmainmenulink, "Employees Main Menu Link");

			function.clickUsingJavascript(adameeFordocumentLink, "Adam EE Link	");
			function.clickUsingJavascript(documentsTabLink, "documents Tab");
			Thread.sleep(5000);

			function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");
			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(.,'Pending with Employer')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");

			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(text(),'Pending with Employer')]]//div//button[@class='hc-three-dots']/following-sibling::ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			Thread.sleep(7000);
			function.clickUsingwait(el1, "Click to sign button");

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.clickUsingwait(signature, "");
			function.signaturewithActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocumentconfiganduploadedcompletetxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocumentconfiganduploadedcompletetxt, "Custom Document Config And Upload By Automation "+date+" with Completed Status");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}

	
	public void customDocumentUploadAndCOnfigSignInByERForBR()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(3000);
			function.clickUsingJavascript(employeesmainmenulink, "Employees Main Menu Link");

			function.clickUsingJavascript(adameeFordocumentLink, "Adam EE Link	");
			function.clickUsingJavascript(documentsTabLink, "documents Tab");
			Thread.sleep(5000);

			function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");
			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(.,'Pending with Employer')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");

			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(text(),'Pending with Employer')]]//div//button[@class='hc-three-dots']/following-sibling::ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			Thread.sleep(7000);
			function.clickUsingwait(el1, "Click to sign button");

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.clickUsingwait(signature, "");
			function.signaturewithActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocumentconfiganduploadedcompletetxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocumentconfiganduploadedcompletetxt, "Custom Document Config And Upload By Automation From BR "+date+" with Completed Status");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}

	
	public void customDocument2UploadAndConfigSignInByER()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(3000);
			function.clickUsingJavascript(employeesmainmenulink, "Employees Main Menu Link");
			function.clickUsingJavascript(aikeneeFordocumentLink, "Aiken EE Link	");
			function.clickUsingJavascript(documentsTabLink, "documents Tab");
			Thread.sleep(5000);

			function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");
			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(.,'Pending with Employer')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(text(),'Pending with Employer')]]//div//button[@class='hc-three-dots']/following-sibling::ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			Thread.sleep(7000);
			function.clickUsingwait(el1, "Click to sign button");

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.clickUsingwait(signature, "");
			function.signaturewithActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocumentconfiganduploadedcompletetxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocumentconfiganduploadedcompletetxt, "Custom Document Config And Upload By Automation "+date+" with Completed Status");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}
	
	
	public void customDocument2UploadAndConfigSignInByERForBR()
	{
		HireOnboardingPage eepage = PageFactory.initElements(driver, HireOnboardingPage.class);

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(3000);
			function.clickUsingJavascript(employeesmainmenulink, "Employees Main Menu Link");
			function.clickUsingJavascript(aikeneeFordocumentLink, "Aiken EE Link	");
			function.clickUsingJavascript(documentsTabLink, "documents Tab");
			Thread.sleep(5000);

			function.clickUsingJavascript(custom2documentsopenLink, "custom document three dot button");
			WebElement customform1threedotLink=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(.,'Pending with Employer')]]//div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(customform1threedotLink, "Custom Document Upload three dot button");
			WebElement customdocumentuploadEditAndsigninbutton=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(text(),'Pending with Employer')]]//div//button[@class='hc-three-dots']/following-sibling::ul/div/li//button[contains(.,'Edit & Sign')]"));

			function.clickUsingJavascript(customdocumentuploadEditAndsigninbutton, "Edit & Sign button");
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(okbutton, "ok button");
			Thread.sleep(7000);
			function.clickUsingJavascript(getstartedbutton, "Getstarted button");
			WebElement el1=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			Thread.sleep(7000);
			function.clickUsingwait(el1, "Click to sign button");

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			WebElement signature=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.clickUsingwait(signature, "");
			function.signaturewithActions(signature);
			WebElement el4=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el4, "Insert button");
			function.clickUsingJavascript(eepage.signincontinuebutton, "continue button");
			function.clickUsingJavascript(eepage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			function.clickUsingJavascript(custom2documentsopenLink, "Custom(2) Link");
			Thread.sleep(7000);
			function.scrollDown();
			getScreenshot("1");
			WebElement customdocumentconfiganduploadedcompletetxt =driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]][//div//span[contains(.,'Completed')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(customdocumentconfiganduploadedcompletetxt, "Custom Document Config And Upload By Automation From BR "+date+" with Completed Status");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//a[span[contains(text(),'Documents')]]")
	public WebElement documentssidemenuLink;


	@FindBy(xpath = "(//a[contains(text(),'Add Document')])[1]")
	public WebElement agreementsadddocumentsLink;

	@FindBy(id="formName")
	public WebElement documentNametxtbox;

	@FindBy(xpath = "//label[input[@name='Handbook2']]")
	public WebElement eehandbookrb;

	@FindBy(xpath = "//input[@id='pdfTemplateStream']")
	public WebElement uploadpdffile;

	@FindBy(xpath = "(//a[contains(text(),'Add Document')])[2]")
	public WebElement eehandbookadddocumentsLink;

	@FindBy(xpath = "(//a[contains(text(),'Add Document')])[3]")
	public WebElement customadddocumentsLink;

	@FindBy(xpath = "//label[input[@id='Yes']]")
	public WebElement yesEEdocumentsignrb;



	@FindBy(xpath="(//div/span[contains(text(),'Employee')])")
	public WebElement selectERdd;

	@FindBy(xpath="//span[contains(text(),'Employer')]")
	public WebElement employervaluedd;


	@FindBy(xpath = "(//div[@class='uzAccordContainer']/div[1])[1]")
	public WebElement agreementcollapseLink;

	@FindBy(xpath = "(//div[@class='uzAccordContainer']/div[1])[2]")
	public WebElement eeHandbookcollapseLink;

	@FindBy(xpath = "(//div[@class='uzAccordContainer']/div[1])[3]")
	public WebElement taxandcomplianceformcollapseLink;

	@FindBy(xpath = "(//div[@class='uzAccordContainer']/div[1])[4]")
	public WebElement customcollapseLink;



	@FindBy(xpath = "//div[@class='fileDetails']//a[contains(.,'I-9')]/../../../../label")
	public WebElement i9cb;



	@FindBy(xpath = "//a[contains(.,'Employees Document')]")
	public WebElement employeesdocumentsLink;




	public void createDocumentsLibrary(String enviornment)
	{

		String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";
		HireOnboardingPage hbPage=PageFactory.initElements(driver, HireOnboardingPage.class);

		try {

			Thread.sleep(10000);
			function.moveToElement(documentssidemenuLink, "Documents");
			function.scrollIntoElement(documentssidemenuLink, "Documents");
			function.clickUsingJavascript(documentssidemenuLink, "Documents");
			function.clickUsingJavascript(documentlibrarylink, "Document Library");
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			function.clickUsingJavascript(agreementsadddocumentsLink, "add documents for Agreemant Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(documentNametxtbox, "Agreement "+date, "Agreement "+date);
			function.clickUsingJavascript(savebutton, "Save button for Agreemant ");

			function.clickUsingJavascript(eehandbookadddocumentsLink, "add Documents for EE Handbook");
			function.clickUsingJavascript(eehandbookrb, "Upload Employee Handbook radio button");

			function.enterDataUsingwait(documentNametxtbox, "EE Handbook "+date, "Agreement "+date);
			uploadpdffile.sendKeys(path);
			function.clickUsingJavascript(savebutton, "Save button for Agreemant ");





			function.clickUsingJavascript(customadddocumentsLink, "Add Template for Custom Document");
			Thread.sleep(5000);
			function.clickUsingJavascript(hbPage.proceedbutton, "Proceed button");
			function.enterDataUsingwait(hbPage.customdocumentnamettxbox, "Custom Document By Automation "+date,"Employee Handbooks");
			function.enterDataUsingwait(hbPage.customnamedescriptiontxtbox, "Custom Document Description By Automation "+date,"Custom Document Description");
			hbPage.uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);

			function.clickUsingJavascript(customadddocumentsLink, "Add Template for Custom Document");
			function.clickUsingJavascript(hbPage.configanduploafrb, "Config and upload button");
			function.clickUsingJavascript(hbPage.proceedbutton, "Proceed button");
			function.clickUsingJavascript(yesEEdocumentsignrb, "Select yes radio button for Do the Employer(s) also need to complete and sign this document");
			function.enterDataUsingwait(hbPage.customdocumentnamettxbox, "Custom Document Config And Upload By Automation "+date,"Custom Document");
			function.enterDataUsingwait(hbPage.customnamedescriptiontxtbox, "Custom Document Description Config And Upload By Automation "+date,"Custom Document Description");
			hbPage.uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(hbPage.configurebutton, "Configure button");
			Thread.sleep(37000);
			Actions ac1=new Actions(driver);
			ac1.sendKeys(Keys.ESCAPE).build().perform();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(hbPage.editorframe);
			//WebElement source=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(dest, dest);


			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@data-qa-ref='editor-iframe']")));

			int size=driver.findElements(By.xpath("(//div/span[contains(text(),'Employee')])")).size();
			System.out.println(size);
			function.clickUsingwait(selectERdd, "click on Employer drop down");
			function.clickUsingJavascript(employervaluedd, "Select Employer from drop down");

			Thread.sleep(5000);
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(hbPage.editorframe);
			WebElement source1=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest1=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(source1, dest1);
			function.clickUsingwait(dest1, "");
			Thread.sleep(5000);

			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(hbPage.savetemplatebutton, "Save template button");
			Thread.sleep(10000);
			//function.acceptAlertMessage();
			driver.switchTo().defaultContent();
			Thread.sleep(27000);






		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
	}





	@FindBy(xpath = "//div[span][contains(.,'Tax and Compliance Form')]")
	public WebElement taxandcomplianceform2link;


	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[contains(.,'Custom')][contains(.,'(2)')]")
	public WebElement customLink;



	public void shareAndAssignAllDocuments()
	{

		try {

			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			function.clickUsingJavascript(agreementcollapseLink, "Agreement Collapse Link");
			function.clickUsingJavascript(eeHandbookcollapseLink, "EE Handbook Collapse Link");
			function.clickUsingJavascript(taxandcomplianceformcollapseLink, "Tax And Compilance Form Collapse Link");
			function.clickUsingJavascript(customcollapseLink, "Custom Collapse Link");

			WebElement agreementcb=driver.findElement(By.xpath("//div[@class='fileDetails']//a[contains(.,'Agreement "+date+"')]/../../../../label"));
			WebElement eehandbookcb=driver.findElement(By.xpath("//div[@class='fileDetails']//a[contains(.,'EE Handbook "+date+"')]/../../../../label"));
			WebElement customform1cb=driver.findElement(By.xpath("//div[@class='fileDetails']//a[contains(.,'Custom Document By Automation "+date+"')]/../../../../label"));
			WebElement customform2cb=driver.findElement(By.xpath("//div[@class='fileDetails']//a[contains(.,'Custom Document Config And Upload By Automation "+date+"')]/../../../../label"));

			function.clickUsingJavascript(agreementcb, "Agreement checkbox");
			function.clickUsingJavascript(eehandbookcb, "EE Handbook checkbox");
			function.clickUsingJavascript(i9cb, "I-9 checkbox");
			function.clickUsingJavascript(customform1cb, "custom form1 checkbox");
			function.clickUsingJavascript(customform2cb, "Custom form2 checkbox");
			function.clickUsingJavascript(assigntoemployeebutton, "Assign to EE button");
			function.clickUsingJavascript(sharebutton, "Share button");



		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}


	}


	public void validateAllAssignedDocuments()
	{

		try {
            ApplicationCommonFunction.waitForElement(7);
			function.moveToElement(documentssidemenuLink, "Documents");
			function.scrollIntoElement(employeesdocumentsLink, "Employees Documents Link");
			function.clickUsingJavascript(employeesdocumentsLink, "Employees Documents Link");
			function.clickUsingJavascript(agreementcollapseLink, "Agreement Collapse Link");
			function.clickUsingJavascript(eeHandbookcollapseLink, "EE Handbook Collapse Link");
			function.clickUsingJavascript(taxandcomplianceformcollapseLink, "Tax And Compilance Form Collapse Link");
			function.clickUsingJavascript(customcollapseLink, "Custom Collapse Link");
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			WebElement eeAgreementAfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'Agreement "+date+"')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));
			function.isElementPresent(eeAgreementAfterShairing, "Validated Agreement Letter");
			WebElement eeHandbookAfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'EE Handbook "+date+"')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));
			function.isElementPresent(eeHandbookAfterShairing, "Validated EE Handbook");
			WebElement i9AfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'I-9')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));

			function.isElementPresent(i9AfterShairing, "Validated I-9 Compliance Form");
			WebElement customform1AfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'Custom Document By Automation "+date+"')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));
			function.isElementPresent(customform1AfterShairing, "Custom Form 1");
			WebElement customform2AfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));
			function.isElementPresent(customform2AfterShairing, "Custom Form 2");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	public void submitTaxAndComplianceForm()
	{
		try {
			Thread.sleep(15000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			function.clickUsingJavascript(taxandcomplianceformLink, "Tax And Compliance Form Link");
			Thread.sleep(5000);
			WebElement i9pendingstatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'I-9')]][//div//span[contains(.,'Pending with Employee')]][//div//div[contains(.,'"+date+"')]]//div//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(i9pendingstatustxt, "i9 three dot button");
			WebElement i9EditAndsigninbutton=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'I-9')]][//div//span[contains(.,'Pending with Employee')]][//div//div[contains(.,'"+date+"')]]//div//button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(text(),'Edit & Sign')]"));
			function.clickUsingJavascript(i9EditAndsigninbutton, "Edit & Sign button");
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
			Thread.sleep(5000);
			WebElement el3=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingJavascript(el3, "Click to sign button");
			Thread.sleep(5000);
			WebElement signature3=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature3);
			WebElement el6=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el6, "Insert button");
			Thread.sleep(5000);
			function.clickUsingJavascript(hireonboardingpage.continuebutton, "continue button");
			Thread.sleep(3000);
			function.clickUsingJavascript(hireonboardingpage.iagreebutton, "I agree button");

			Thread.sleep(25000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			String todaydate=ApplicationCommonFunction.getCurrentSystemDate();
			function.clickUsingJavascript(taxandcomplianceformLink, "Tax And Compliance Form Link");
			WebElement i9pendingERstatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'I-9')]][//div//span[contains(.,'Pending with Employer')]][//div//div[contains(.,'"+todaydate+"')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(i9pendingERstatustxt,"");
			function.scrollDown();
			getScreenshot("1");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}



	}

	public void submitTaxAndComplianceFormByER()
	{
		try {
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			Thread.sleep(5000);
			function.clickUsingJavascript(taxandcomplianceformLink, "Tax And Compliance Form Link");
			Thread.sleep(5000);
			WebElement i9pendingstatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'I-9')]][//div//span[contains(.,'Pending with Employer')]][//div//div[contains(.,'"+date+"')]]//div//button[@class='hc-three-dots']"));

			function.clickUsingJavascript(i9pendingstatustxt, "i9 three dot button");
			WebElement i9EditAndsigninbutton=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'I-9')]][//div//span[contains(.,'Pending with Employer')]][//div//div[contains(.,'"+date+"')]]//div//button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(text(),'Edit & Sign')]"));
			function.clickUsingJavascript(i9EditAndsigninbutton, "Edit & Sign button");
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
			function.enterDataUsingwait(eehandbookpage.lastNamesigntextbox, "Adam", "Adam");
			Thread.sleep(5000);
			WebElement el3=driver.findElement(By.xpath("//div[contains(text(),'Click to sign')]"));
			function.clickUsingJavascript(el3, "Click to sign button");
			Thread.sleep(5000);
			WebElement signature3=driver.findElement(By.xpath("//canvas[@id='signature-modal-draw__canvas']"));
			function.signatureUsingActions(signature3);
			WebElement el6=driver.findElement(By.xpath("//button[contains(.,'Insert')]"));
			function.clickUsingJavascript(el6, "Insert button");
			Thread.sleep(3000);
			function.clickUsingwait(hireonboardingpage.continuebutton, "continue button");
			function.clickUsingJavascript(hireonboardingpage.iagreebutton, "I agree button");
			Thread.sleep(25000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			function.clickUsingJavascript(taxandcomplianceformLink, "Tax And Compliance Form Link");
			WebElement i9CompletedERstatustxt=driver.findElement(By.xpath("//div[contains(@class,'bodyRow')][div[contains(.,'I-9')]][//div//span[contains(.,'Completed')]][//div//div[contains(.,'"+date+"')]]//div//button[@class='hc-three-dots']"));
			function.isElementPresent(i9CompletedERstatustxt,"I-9 Completed status data");
			function.scrollDown();
			getScreenshot("1");




		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}



	}


	@FindBy(xpath = "//a[contains(.,'Employees Document')]")
	public WebElement employeedocumentsLink;

	@FindBy(xpath = "//a[contains(text(),'+ Add Document')]")
	public WebElement adddocumentsLink;

	@FindBy(xpath = "//li/a[contains(text(),'Employees Document')]")
	public WebElement employeesdocumentBRLink;




	public void navigatetoformSharingPageFromBR(String xlsName,String subsheetName)
	{
		String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";
		String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

		try {

			ProposalNewERAndEECreationPage page=PageFactory.initElements(driver, ProposalNewERAndEECreationPage.class);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel(xlsName, subsheetName);

			function.clickUsingJavascript(page.clientLink, "Client Link");
			Thread.sleep(5000);

			String companyName=map.get("companyName").get(0).trim();
			function.enterDataUsingwait(page.searchemployers_txtbox, companyName, "Enter data for search company");
			function.clickUsingJavascript(page.searchemployersBtn, "Search Employer button");
			Thread.sleep(5000);
			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+map.get("companyName").get(0).trim()+"')]"));
			function.clickUsingJavascript(element, "click on company name ");
			function.clickUsingJavascript(employeedocumentsLink, "Employee Document Link");
			function.clickUsingJavascript(adddocumentsLink, "Add Documents Link");
			HireOnboardingPage hbPage=PageFactory.initElements(driver, HireOnboardingPage.class);


			Thread.sleep(5000);
			function.clickUsingJavascript(hbPage.proceedbutton, "Proceed button");
			function.enterDataUsingwait(hbPage.brcustomdocumentnamettxbox, "Custom Document By Automation From BR "+date,"Employee Handbooks");
			function.enterDataUsingwait(hbPage.brcustomnamedescriptiontxtbox, "Custom Document Description By Automation "+date,"Custom Document Description");
			hbPage.bruploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(5000);

			function.clickUsingJavascript(adddocumentsLink, "Add Documents Link");
			function.clickUsingJavascript(hbPage.configanduploafrb, "Config and upload button");
			function.clickUsingJavascript(hbPage.proceedbutton, "Proceed button");
			function.clickUsingJavascript(yesEEdocumentsignrb, "Select yes radio button for Do the Employer(s) also need to complete and sign this document");
			function.enterDataUsingwait(hbPage.brcustomdocumentnamettxbox, "Custom Document Config And Upload By Automation From BR "+date,"Custom Document");
			function.enterDataUsingwait(hbPage.brcustomnamedescriptiontxtbox, "Custom Document Description Config And Upload By Automation "+date,"Custom Document Description");
			hbPage.bruploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(hbPage.configurebutton, "Configure button");
			Thread.sleep(37000);
			Actions ac1=new Actions(driver);
			ac1.sendKeys(Keys.ESCAPE).build().perform();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(hbPage.editorframe);
			//WebElement source=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(dest, dest);


			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@data-qa-ref='editor-iframe']")));

			int size=driver.findElements(By.xpath("(//div/span[contains(text(),'Employee')])")).size();
			System.out.println(size);
			function.clickUsingwait(selectERdd, "click on Employer drop down");
			function.clickUsingJavascript(employervaluedd, "Select Employer from drop down");


			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(hbPage.editorframe);
			WebElement source1=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest1=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(source1, dest1);
			function.clickUsingwait(dest1, "");


			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(hbPage.savetemplatebutton, "Save template button");
			Thread.sleep(10000);
			//function.acceptAlertMessage();
			driver.switchTo().defaultContent();
			Thread.sleep(27000);



			function.clickUsingJavascript(agreementcollapseLink, "Tax And Compliance Form Link");
			function.clickUsingJavascript(eeHandbookcollapseLink, "Custom Document Link");

			WebElement customform1cb=driver.findElement(By.xpath("//div[@class='fileDetails']//a[contains(.,'Custom Document By Automation From BR "+date+"')]/../../../../label"));
			WebElement customform2cb=driver.findElement(By.xpath("//div[@class='fileDetails']//a[contains(.,'Custom Document Config And Upload By Automation From BR "+date+"')]/../../../../label"));

			function.clickUsingJavascript(i9cb, "I-9 checkbox");
			function.clickUsingJavascript(customform1cb, "custom form1 checkbox");
			function.clickUsingJavascript(customform2cb, "Custom form2 checkbox");
			function.clickUsingJavascript(assigntoemployeebutton, "Assign to EE button");
			function.clickUsingJavascript(sharebutton, "Share button");
			Thread.sleep(7000);
			function.clickUsingJavascript(employeesdocumentBRLink, "Employees Documents Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(taxandcomplianceformLink, "Tax And Compliance Form Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(customdocumentsopenLink, "Custom  Link");
			getScreenshot("1");
			WebElement i9AfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'I-9')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));

			function.isElementPresent(i9AfterShairing, "Validated I-9 Compliance Form");
			WebElement customform1AfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'Custom Document By Automation From BR "+date+"')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));
			function.isElementPresent(customform1AfterShairing, "Custom Form 1");
			WebElement customform2AfterShairing=driver.findElement(By.xpath("(//div[//a[contains(text(),'Custom Document Config And Upload By Automation From BR "+date+"')]]/div/span[contains(@hc-tooltip,'Assigned')])[1]"));
			function.isElementPresent(customform2AfterShairing, "Custom Form 2");
			getScreenshot("2");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}




	}








}

