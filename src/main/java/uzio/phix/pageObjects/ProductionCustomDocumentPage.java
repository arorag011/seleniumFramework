package uzio.phix.pageObjects;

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
import uzio.phix.utilities.Reusables;


public class ProductionCustomDocumentPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Documents')]")
	public WebElement documentsLink;


	@FindBy(xpath = "//button[contains(text(),'Add Document(s)')]")
	public WebElement adddocumentsLink;

	@FindBy(name="formDTOList[0].name")
	public WebElement customdocumentnamettxbox;


	@FindBy(name="formDTOList[0].description")
	public WebElement customnamedescriptiontxtbox;

	@FindBy(xpath = "//input[@name='formDTOList[0].pdfTemplateStream']")
	public WebElement uploadcustomdocuments;



	@FindBy(xpath = "//label[@for='configureDoc']")
	public WebElement configanduploafrb;


	@FindBy(xpath = "//select[@name='linkedEmployerDetails']/following-sibling::div/button/div")
	public WebElement selectertosharedd;

	@FindBy(xpath = "//input[@type='text'][@autocomplete='off']")
	public WebElement searchtextbox;

	@FindBy(xpath = "//button[@class='btn-link btnLabel']/label/span[2]")
	public WebElement searchcustomdocumentarrow;

	@FindBy(xpath = "//input[@id='search']")
	public WebElement searchcustomdocumenttxtbox;








	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	
	
	
	@FindBy(xpath = "//a[contains(text(),'Clients')]")
	public WebElement clientsLink;
	
	@FindBy(name="search")
	public WebElement searchtxtbox;
	
	@FindBy(xpath ="//button[contains(@ng-click,'search')]")
	public WebElement searchbutton;
	
	@FindBy(xpath = "//a/span[contains(text(),'uzio')]")
	public WebElement ersearchedLink;
	
	@FindBy(xpath = "//a[contains(.,'Employees') and contains(.,'Manage')]")
	public WebElement managEEsLink;
	
	
	
	
	
	
	public void downloadCustomDoumentFromBR(String companyName)
	
	{
		
		try {
			
			Thread.sleep(7000);
			function.clickUsingJavascript(clientsLink, "client Link");
			function.enterDataUsingwait(searchtxtbox, companyName, companyName);
			function.clickUsingJavascript(searchbutton, "search button");
			Thread.sleep(3000);
			function.clickUsingJavascript(ersearchedLink, "ER searched Link");
		
			function.clickUsingJavascript(managEEsLink, "Manage Employee link");
			Thread.sleep(3000);
			function.clickUsingJavascript(eeBRsearchLink, "Employee link");
			Thread.sleep(3000);
			function.clickUsingJavascript(documentsEEtabLink, "Documents Tab");
			
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(10000);
			String path=System.getProperty("user.dir");
			function.clickUsingJavascript(customdocumentscollapseLink, "Custom documents collapse");
			WebElement threedotconfigupload2link=driver.findElement(By.xpath("//div[div/div[contains(text(),'Custom Document By Automation For BR "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigupload2link, "Threedot link");
			function.clickUsingJavascript(downloaddocumentLink, "Download documents link");
			Thread.sleep(9000);

			String downloadedcustomuploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document By Automation For BR "+date+".pdf");

			if(downloadedcustomuploadFile.equalsIgnoreCase("Custom Document By Automation For BR "+date+".pdf"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document For BR "+downloadedcustomuploadFile, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document "+downloadedcustomuploadFile, ExtentColor.RED));

			}


			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
			WebElement threedotconfigAndupload2link=driver.findElement(By.xpath("//div[div/div[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigAndupload2link, "Threedot link");


			function.clickUsingJavascript(downloaddocumentLink, "Download documents collapse");
			Thread.sleep(9000);
			String downloadedcustomcofiganduploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document Config And Upload By Automation For BR "+date+".pdf");

			if(downloadedcustomcofiganduploadFile.equalsIgnoreCase("Custom Document Config And Upload By Automation For BR "+date+".pdf") )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document For BR "+downloadedcustomcofiganduploadFile, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document "+downloadedcustomcofiganduploadFile, ExtentColor.RED));

			}

			com.cleanDirecctory("downloadFolder");
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	public void createCustomDocumentUploadOnlyFromBR(String companyName)
	{
		String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";

		try {

			function.clickUsingJavascript(documentsLink, "Documents Link");
			function.clickUsingJavascript(adddocumentsLink, "Add Documents Link");

			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
			Thread.sleep(15000);
			function.clickUsingJavascript(page.proceedbutton, "Proceed button");
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			function.enterDataUsingwait(customdocumentnamettxbox, "Custom Document By Automation For BR "+date,"Employee Handbooks "+date+"");
			function.enterDataUsingwait(customnamedescriptiontxtbox, "Custom Document Description By Automation For BR "+date,"Custom Document Description "+date+"");
			uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(page.savebutton, "Save button");
			Thread.sleep(5000);
			function.clickUsingJavascript(searchcustomdocumentarrow, "search document arrow");
			function.enterAndPressEnterUsingAction(searchcustomdocumenttxtbox, "Custom Document By Automation For BR "+date+"", "Custom Document By Automation "+date+"");
            Thread.sleep(5000);
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Custom Document By Automation For BR "+date+"')]]/td/div/button[@class='hc-three-dots offsetL10']"));
			function.clickUsingJavascript(threedotLink, "Three dot link for document config and upload");
			WebElement shareLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Custom Document By Automation For BR "+date+"')]]/td/div/button[@class='hc-three-dots offsetL10']/following-sibling::ul/li/button[contains(text(),'Share')]"));
			function.clickUsingJavascript(shareLink, "Share Link");

			function.clickUsingJavascript(selectertosharedd, "Select drop down arrow");
			function.enterDataUsingwait(searchtextbox,companyName, "Search ER data");
			WebElement ercb=driver.findElement(By.xpath("//label[contains(text(),'"+companyName+"')]"));
			function.clickUsingJavascript(ercb, "searched ER checkbox");
			function.clickUsingJavascript(selectertosharedd, "Select drop down arrow");
			Thread.sleep(3000);
			function.clickUsingJavascript(page.savebutton, "Save button");
			Thread.sleep(5000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	public void createCustomDocumentConfigAndUploadFromBR(String companyName)
	{
		HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
		String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";

		try {
			function.clickUsingJavascript(documentsLink, "Documents Link");
			function.clickUsingJavascript(adddocumentsLink, "Add Documents Link");
			function.clickUsingJavascript(configanduploafrb, "Config and upload button");
			function.clickUsingJavascript(page.proceedbutton, "Proceed button");
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			function.enterDataUsingwait(customdocumentnamettxbox, "Custom Document Config And Upload By Automation For BR "+date,"Custom Document");
			function.enterDataUsingwait(customnamedescriptiontxtbox, "Custom Document Description Config And Upload By Automation For BR "+date,"Custom Document Description "+date+"");
			uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(page.configurebutton, "Configure button");
			Thread.sleep(37000);
			Actions ac1=new Actions(driver);
			ac1.sendKeys(Keys.ESCAPE).build().perform();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(page.editorframe);
			//WebElement source=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(dest, dest);
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(page.savetemplatebutton, "Save template button");
			Thread.sleep(10000);
			function.acceptAlertMessage();
			driver.switchTo().defaultContent();
			Thread.sleep(27000);
			function.clickUsingJavascript(searchcustomdocumentarrow, "search document arrow");
			function.enterAndPressEnterUsingAction(searchcustomdocumenttxtbox, "Custom Document Config And Upload By Automation For BR "+date+"", "Custom Document Config And Upload By Automation "+date+"");
			 Thread.sleep(5000);
			WebElement threedotLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/td/div/button[@class='hc-three-dots offsetL10']"));
			function.clickUsingJavascript(threedotLink, "Three dot link for document config and upload");
			WebElement shareLink=driver.findElement(By.xpath("//tr[td/a[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/td/div/button[@class='hc-three-dots offsetL10']/following-sibling::ul/li/button[contains(text(),'Share')]"));
			function.clickUsingJavascript(shareLink, "Share Link");

			function.clickUsingJavascript(selectertosharedd, "Select drop down arrow");
			function.enterDataUsingwait(searchtextbox,companyName, "Search ER data");
			WebElement ercb=driver.findElement(By.xpath("//label[contains(text(),'"+companyName+"')]"));
			function.clickUsingJavascript(ercb, "searched ER checkbox");
			function.clickUsingJavascript(selectertosharedd, "Select drop down arrow");
			function.clickUsingJavascript(page.savebutton, "Save button");
			Thread.sleep(5000);




		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//a[span[contains(text(),'Documents')]]")
	public WebElement hoverdoumentsLink;

	@FindBy(xpath = "//a/span[contains(text(),'Documents')]")
	public WebElement doumentssidemenuLink;

	@FindBy(xpath = "//a[contains(text(),'Document Library')]")
	public WebElement documentsLibraryLink;


	@FindBy(xpath = "//div[@class='uzAccordContainer']/div[@data-toggle='collapse'][contains(.,'Custom') and contains(.,'(') and contains(.,')')]")
	public WebElement customdocumentscollapseLink;

	@FindBy(xpath = "//button[contains(text(),'Share')]")
	public WebElement sharebutton;

	


	public void createAndShareCustomDocumentFromERPortal()
	{
		HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
		String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\test.pdf";

		String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

		try {

			Thread.sleep(5000);
			function.moveToElement(hoverdoumentsLink, "Documents Link");
			function.clickUsingJavascript(doumentssidemenuLink, "Documents sidemenu Link");
			function.clickUsingJavascript(documentsLibraryLink, "Documents Library Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.employeehandbookadddocumentLink, "Add Template for Custom Document");
			Thread.sleep(5000);
			function.clickUsingJavascript(page.proceedbutton, "Proceed button");
			Thread.sleep(3000);
			function.moveToElement(page.customnamedescriptiontxtbox, "");
			Thread.sleep(3000);
			function.enterDataUsingwait(page.customdocumentnamettxbox, "Custom Document By Automation "+date+"","Employee Handbooks");
			function.enterDataUsingwait(page.customnamedescriptiontxtbox, "Custom Document Description By Automation "+date+"","Custom Document Description");
			page.uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(page.savebutton, "Save button");
			Thread.sleep(5000);

			function.clickUsingJavascript(page.employeehandbookadddocumentLink, "Add Template for Custom Document");
			function.clickUsingJavascript(configanduploafrb, "Config and upload button");
			function.clickUsingJavascript(page.proceedbutton, "Proceed button");
			function.enterDataUsingwait(page.customdocumentnamettxbox, "Custom Document Config And Upload By Automation "+date+"","Custom Document");
			function.enterDataUsingwait(page.customnamedescriptiontxtbox, "Custom Document Description Config And Upload By Automation "+date+"","Custom Document Description");
			page.uploadcustomdocuments.sendKeys(path);
			function.clickUsingJavascript(page.configurebutton, "Configure button");
			Thread.sleep(37000);
			Actions ac1=new Actions(driver);
			ac1.sendKeys(Keys.ESCAPE).build().perform();
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			driver.switchTo().frame(page.editorframe);
			//WebElement source=driver.findElement(By.xpath("//button[@data-qa-ref='new-field-signature']"));
			WebElement dest=driver.findElement(By.xpath("//img[@data-qa-ref='page-image']"));
			function.dragAndDropElement(dest, dest);
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='x-hellosign-embedded__iframe']")));
			function.clickUsingJavascript(page.savetemplatebutton, "Save template button");
			Thread.sleep(10000);
			function.acceptAlertMessage();
			driver.switchTo().defaultContent();
			Thread.sleep(27000);

			function.clickUsingJavascript(customdocumentscollapseLink, "Custome documents collapse");
			WebElement uploadonly=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document By Automation "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(uploadonly, "upload onlyFile ");

			WebElement uploadonlyassignbutton=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document By Automation "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(text(),'Assign')]"));
			function.clickUsingJavascript(uploadonlyassignbutton, "assign buuton");
			function.clickUsingJavascript(sharebutton, "share button");

			WebElement configandupload=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(configandupload, "Three Dot button");

			WebElement configanduploadassignbutton=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(text(),'Assign')]"));
			function.clickUsingJavascript(configanduploadassignbutton, "assign button");
			function.clickUsingJavascript(sharebutton, "share button");
			Thread.sleep(3000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}

	}
	
	
	
	
	
	public void shareCustomDocumentFromERPortal()
	{
		//HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);

		String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

		try {

			Thread.sleep(5000);
			function.moveToElement(hoverdoumentsLink, "Documents Link");
			function.clickUsingJavascript(doumentssidemenuLink, "Documents sidemenu Link");
			function.clickUsingJavascript(documentsLibraryLink, "Documents Library Link");
			Thread.sleep(5000);

			function.clickUsingJavascript(customdocumentscollapseLink, "Custome documents collapse");
			WebElement uploadonly=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document By Automation For BR "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(uploadonly, "upload onlyFile ");

			WebElement uploadonlyassignbutton=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document By Automation For BR "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(text(),'Assign')]"));
			function.clickUsingJavascript(uploadonlyassignbutton, "assign buuton");
			function.clickUsingJavascript(sharebutton, "share button");

			WebElement configandupload=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(configandupload, "Three Dot button");

			WebElement configanduploadassignbutton=driver.findElement(By.xpath("//div/div/div[a[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/../..//following-sibling::div//button[@class='hc-three-dots']/following-sibling::ul/div/li/button[contains(text(),'Assign')]"));
			function.clickUsingJavascript(configanduploadassignbutton, "assign button");
			function.clickUsingJavascript(sharebutton, "share button");
			Thread.sleep(3000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}

	}

	@FindBy(xpath = "//a[contains(.,'here')]")
	public WebElement hereLink;

	@FindBy(xpath = "//button[@class='hc-three-dots'][@aria-expanded='true']/following-sibling::ul/div/li/a[contains(text(),'Download')]")
	public WebElement downloaddocumentLink;

	public void signDocumentAndDownloadDocumentbyEE()
	{

		try {

			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(customdocumentscollapseLink, "Custome documents collapse");

			WebElement threedotconfiguploadlink=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document By Automation "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfiguploadlink, "Threedot link");
			WebElement editAndSignLink=driver.findElement(By.xpath("//button[@class='hc-three-dots'][@aria-expanded='true']/following-sibling::ul/div/li/button[contains(text(),'Edit')]"));
			function.clickUsingJavascript(editAndSignLink, "Edit And sign For Custom");
			Thread.sleep(10000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));
			function.clickUsingJavascript(page.okbutton, "OK button");
			Thread.sleep(10000);
			function.clickUsingJavascript(page.getstartedsigninbutton, "Get started button");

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
			function.clickUsingJavascript(page.signincontinuebutton, "continue button");
			function.clickUsingJavascript(page.iagreebutton, "I agree button");

			Thread.sleep(5000);
			function.clickUsingJavascript(customdocumentscollapseLink, "Custome documents collapse");

			WebElement threedotconfigAnduploadlink=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigAnduploadlink, "Threedot link");
			WebElement editAndSign2Link=driver.findElement(By.xpath("//button[@class='hc-three-dots'][@aria-expanded='true']/following-sibling::ul/div/li/button[contains(text(),'Edit')]"));
			function.clickUsingJavascript(editAndSign2Link, "Edit And sign For Custom");
			Thread.sleep(10000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));

			function.clickUsingJavascript(page.okbutton, "OK button");
			function.clickUsingJavascript(page.getstartedsigninbutton, "Get started button");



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
			function.clickUsingJavascript(page.signincontinuebutton, "continue button");
			function.clickUsingJavascript(page.iagreebutton, "I agree button");
			Thread.sleep(5000);
			driver.switchTo().defaultContent();
			getScreenshot("2");
			Thread.sleep(17000);
			driver.navigate().refresh();
			Thread.sleep(10000);
			String path=System.getProperty("user.dir");
			function.clickUsingJavascript(customdocumentscollapseLink, "Custom documents collapse");
			WebElement threedotconfigupload2link=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document By Automation "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigupload2link, "Threedot link");
			function.clickUsingJavascript(downloaddocumentLink, "Download documents link");
			Thread.sleep(9000);

			String downloadedcustomuploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document By Automation "+date+".pdf");


			if(downloadedcustomuploadFile.equalsIgnoreCase("Custom Document By Automation "+date+".pdf") )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document ", ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document ", ExtentColor.RED));

			}

			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");

			WebElement threedotconfigAndupload2link=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigAndupload2link, "Threedot link");


			function.clickUsingJavascript(downloaddocumentLink, "Download documents collapse");
			Thread.sleep(9000);
			String downloadedcustomcofiganduploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document Config And Upload By Automation "+date+".pdf");




			if(downloadedcustomcofiganduploadFile.equalsIgnoreCase("Custom Document Config And Upload By Automation "+date+".pdf") )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document ", ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document ", ExtentColor.RED));

			}

			com.cleanDirecctory("downloadFolder");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}


	}


	public void signDocumentAndDownloadDocumentbyEEForBR()
	{

		try {

			HireOnboardingPage page=PageFactory.initElements(driver, HireOnboardingPage.class);
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			
			function.clickUsingJavascript(hereLink, "Here Link");
			function.clickUsingJavascript(customdocumentscollapseLink, "Custome documents collapse");
            Thread.sleep(5000);
			WebElement threedotconfiguploadlink=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document By Automation For BR "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfiguploadlink, "Threedot link");
			WebElement editAndSignLink=driver.findElement(By.xpath("//button[@class='hc-three-dots'][@aria-expanded='true']/following-sibling::ul/div/li/button[contains(text(),'Edit')]"));
			function.clickUsingJavascript(editAndSignLink, "Edit And sign For Custom");
			Thread.sleep(10000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));
			function.clickUsingJavascript(page.okbutton, "OK button");
			Thread.sleep(10000);
			function.clickUsingJavascript(page.getstartedsigninbutton, "Get started button");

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
			function.clickUsingJavascript(page.signincontinuebutton, "continue button");
			function.clickUsingJavascript(page.iagreebutton, "I agree button");

			Thread.sleep(5000);
			function.clickUsingJavascript(customdocumentscollapseLink, "Custome documents collapse");

			WebElement threedotconfigAnduploadlink=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigAnduploadlink, "Threedot link");
			WebElement editAndSign2Link=driver.findElement(By.xpath("//button[@class='hc-three-dots'][@aria-expanded='true']/following-sibling::ul/div/li/button[contains(text(),'Edit')]"));
			function.clickUsingJavascript(editAndSign2Link, "Edit And sign For Custom");
			Thread.sleep(10000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='x-hellosign-embedded']")));

			function.clickUsingJavascript(page.okbutton, "OK button");
			function.clickUsingJavascript(page.getstartedsigninbutton, "Get started button");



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
			function.clickUsingJavascript(page.signincontinuebutton, "continue button");
			function.clickUsingJavascript(page.iagreebutton, "I agree button");
			Thread.sleep(5000);
			driver.switchTo().defaultContent();
			getScreenshot("2");
			driver.navigate().refresh();
			Thread.sleep(10000);
			
			String path=System.getProperty("user.dir");
			function.clickUsingJavascript(customdocumentscollapseLink, "Custom documents collapse");
			Thread.sleep(5000);
			WebElement threedotconfigupload2link=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document By Automation For BR "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigupload2link, "Threedot link");
			function.clickUsingJavascript(downloaddocumentLink, "Download documents link");
			Thread.sleep(9000);

			String downloadedcustomuploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document By Automation For BR "+date+".pdf");


			if(downloadedcustomuploadFile.equalsIgnoreCase("Custom Document By Automation For BR "+date+".pdf") )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document ", ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document ", ExtentColor.RED));

			}
			Reusables com=new Reusables();

			com.cleanDirecctory("downloadFolder");
             driver.navigate().refresh();
			Thread.sleep(7000);
             function.clickUsingJavascript(customdocumentscollapseLink, "Custom documents collapse");
 			Thread.sleep(5000);
			WebElement threedotconfigAndupload2link=driver.findElement(By.xpath("//div[div/div/span[contains(text(),'Custom Document Config And Upload By Automation For BR "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigAndupload2link, "Threedot link");
			function.clickUsingJavascript(downloaddocumentLink, "Download documents collapse");
			Thread.sleep(9000);
			String downloadedcustomcofiganduploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document Config And Upload By Automation "+date+".pdf");

			if(downloadedcustomcofiganduploadFile.equalsIgnoreCase("Custom Document Config And Upload By Automation For BR "+date+".pdf")  )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document ", ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document ", ExtentColor.RED));

			}

			com.cleanDirecctory("downloadFolder");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//a[contains(text(),'uzio')]")
	public WebElement eeLink;
	
	@FindBy(xpath = "//a[contains(text(),'uzio')][contains(text(),'employee')]")
	public WebElement eeBRsearchLink;

	@FindBy(xpath = "//a[contains(text(),'Documents')]")
	public WebElement documentstabLink;
	
	@FindBy(xpath = "//a[contains(text(),'Documents')][@ng-click='selectTab(tab)']")
	public WebElement documentsEEtabLink;

	public void downloadDocumentByERLogin()
	{

		try {

			function.clickUsingJavascript(eemainMenuLink, "Employee main Menu link");

			function.clickUsingJavascript(eeLink, "Employee link");
			function.clickUsingJavascript(documentstabLink, "Documents Tab");

			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			Thread.sleep(10000);
			String path=System.getProperty("user.dir");
			function.clickUsingJavascript(customdocumentscollapseLink, "Custom documents collapse");
			WebElement threedotconfigupload2link=driver.findElement(By.xpath("//div[div/div[contains(text(),'Custom Document By Automation "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigupload2link, "Threedot link");
			function.clickUsingJavascript(downloaddocumentLink, "Download documents link");
			Thread.sleep(9000);

			String downloadedcustomuploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document By Automation "+date+".pdf");

			if(downloadedcustomuploadFile.equalsIgnoreCase("Custom Document By Automation "+date+".pdf"))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document "+downloadedcustomuploadFile, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document "+downloadedcustomuploadFile, ExtentColor.RED));

			}


			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
			WebElement threedotconfigAndupload2link=driver.findElement(By.xpath("//div[div/div[contains(text(),'Custom Document Config And Upload By Automation "+date+"')]]/following-sibling::div/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(threedotconfigAndupload2link, "Threedot link");


			function.clickUsingJavascript(downloaddocumentLink, "Download documents collapse");
			Thread.sleep(9000);
			String downloadedcustomcofiganduploadFile=function.readFileName(path+"\\downloadFolder", "Custom Document Config And Upload By Automation "+date+".pdf");

			if(downloadedcustomcofiganduploadFile.equalsIgnoreCase("Custom Document Config And Upload By Automation "+date+".pdf") )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully download custom shared document "+downloadedcustomcofiganduploadFile, ExtentColor.GREEN));


			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download custom document "+downloadedcustomcofiganduploadFile, ExtentColor.RED));

			}

			com.cleanDirecctory("downloadFolder");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Cases ", ExtentColor.RED));

			e.printStackTrace();
		}


	}









}
