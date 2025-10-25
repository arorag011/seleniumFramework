package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;
/**
 * 
 * This class contains all the page objects for CSR login page
 * @author Gaurav Arora
 *
 */
public class NewReportFromBRPortalPage extends BaseTestClass {




	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotproposalLink;


	@FindBy(xpath = "(//a[contains(.,'Employees')])[1]")
	public WebElement manageeeLink;


	@FindBy(xpath = "//a[contains(.,'Download Compensation Statement')]")
	public WebElement downloadcomensationstatementLink;


	@FindBy(xpath = "//li/span[contains(.,'Client:')]")
	public WebElement clienttopLink;


	@FindBy(xpath = "//a[contains(.,'Download Benefit Proposal')]")
	public WebElement downloadbenfitproposallink;


	@FindBy(xpath = "//a[contains(.,'Download Coverage Validation Report')]")
	public WebElement downloadcoveragevalidationlink;


	@FindBy(xpath = "//div[@role='alert']//span/a[contains(text(),'File Center')][@href='/broker/fileCenter#?activeTab=1']")
	public WebElement filecentreLink;



	@FindBy(xpath = "(//tr[td[contains(text(),'Benefit Package')]][td/span[contains(text(),'uzio61586')]]/td/div/button[@class='hc-three-dots'])[1]")
	public WebElement benefitpackagethreedotlink;


	@FindBy(xpath = "(//tr[td[contains(text(),'Coverage Validation Report')]][td/span[contains(text(),'uzio61586')]]/td/div/button[@class='hc-three-dots'])[1]")
	public WebElement coveragevalidationthreedotlink;


	@FindBy(xpath = "(//a[contains(text(),'Download Benefit Package File')])[1]")
	public WebElement downloadbenefitpackagelink;


	@FindBy(xpath = "(//a[contains(text(),'Download Coverage Validation Report')])[1]")
	public WebElement downloadcoveragevalidationreportlink;


	ApplicationCommonFunction function=new ApplicationCommonFunction();
	Reusables com=new Reusables();


	public void clickonERLink(String ERName)
	{

		try {

			WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'"+ERName.trim().replace("employer", "").replace("@mailinator.com", "")+"')]"));
			function.clickUsingJavascript(element, "click on company name ");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	/**
	 * 
	 * Coverage validation,Benefit Proposal Report,Download Compensation Statement
	 * 
	 * @param ERName
	 */

	public void downloadReportPart1(String ERName)
	{


		try {

			function.clickUsingJavascript(manageeeLink, "Manage EE Link");
			function.clickUsingJavascript(threedotproposalLink, "Three dot Link");
			function.clickUsingJavascript(downloadcomensationstatementLink, "Download compensation statement Link");
			Thread.sleep(30000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "Compensation");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			if(downloadFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Compensation Statement file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate ACH file ", ExtentColor.RED));


			}

			
			com.cleanDirecctory("downloadFolder");
			driver.navigate().refresh();
			function.clickUsingJavascript(clienttopLink, "Client Link");
			function.clickUsingJavascript(threedotproposalLink, "three dot link");
			function.clickUsingJavascript(downloadbenfitproposallink, "download benefit proposal link");
			function.clickUsingJavascript(threedotproposalLink, "three dot link");
			function.clickUsingJavascript(downloadcoveragevalidationlink, "Download coverage validation link");
			function.clickUsingJavascript(filecentreLink, "File centre link");
            String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement benefitpackagethreedotlink=driver.findElement(By.xpath("(//tr[td[contains(text(),'Benefit Package')]][td[contains(text(),'"+date+"')]]/td/div/button[@class='hc-three-dots'])[1]"));
			function.clickUsingJavascript(benefitpackagethreedotlink, "Benefit Package three dot link");
			function.clickUsingJavascript(downloadbenefitpackagelink, "Benefit package link");


			String downloadedbenefitFile=function.readFileName(path+"\\downloadFolder", "Benefit_Proposal");
			String downloadbenefitFileFullPath=path+"\\downloadFolder\\"+downloadedbenefitFile;


			if(downloadbenefitFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Benefit package file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Benefit package file ", ExtentColor.RED));


			}

			Thread.sleep(7000);
			com.cleanDirecctory("downloadFolder");

			WebElement coveragevalidationthreedotlink=driver.findElement(By.xpath("(//tr[td[contains(text(),'Coverage Validation Report')]][td[contains(text(),'"+date+"')]]/td/div/button[@class='hc-three-dots'])[1]"));
			function.clickUsingJavascript(coveragevalidationthreedotlink, "Coverage validation three dot link");
			function.clickUsingJavascript(downloadcoveragevalidationreportlink, "Coverage validation link");
			String downloadedcoverageFile=function.readFileName(path+"\\downloadFolder", "Coverage Validation");
			String downloadcoverageFileFullPath=path+"\\downloadFolder\\"+downloadedcoverageFile;


			if(downloadcoverageFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Coverage validation file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Coverage validation file ", ExtentColor.RED));


			}

			com.cleanDirecctory("downloadFolder");
		} catch (Exception e) {
			e.printStackTrace();
		}




	}

	@FindBy(xpath = "//a[contains(.,'Reports')]")
	public WebElement reportsLink;

	@FindBy(xpath = "//a[contains(.,'Migration Report')]")
	public WebElement migrationreportLink;

	@FindBy(xpath = "//select[@name='selectbroker']/following-sibling::span/span[1]")
	public WebElement selectbrokerLink;

	@FindBy(xpath = "//li/div[contains(.,'Others')]")
	public WebElement othersLink;


	@FindBy(xpath = "//select[@name='selectemployer']/following-sibling::span/span[1]")
	public WebElement selectERarrowLink;


	@FindBy(xpath = "//li/div[contains(.,'uzio25816')]")
	public WebElement selecterddLink;

	@FindBy(xpath = "//select[@name='selectcoverageEffectiveDate']/following-sibling::span/span[1]")
	public WebElement selectdateLink;


	@FindBy(xpath = "(//li/div[contains(.,'uzio25816')])[2]")
	public WebElement packageeffectivedateLink;

	@FindBy(xpath = "//button[contains(.,'Run Report')]")
	public WebElement runreportbutton;


	@FindBy(xpath = "(//tr[td[contains(.,'Migration Report')]][td[contains(.,'uzio25816')]]/td//button)[1]")
	public WebElement migrationreportthreedotLink;


	@FindBy(xpath = "(//li/a[contains(text(),'Download Migration Report')])[1]")
	public WebElement downloadmigrationreportLink;


	@FindBy(xpath = "//h4[contains(.,'Deduction Reports (1)')]")
	public WebElement deductionreportLink;


	
	/**
	 * Migration report, 25816
	 * 	
	 */

	public void downloadreport2(String ERName)

	{
		try {
			function.clickUsingJavascript(reportsLink, "Reports Link");
			Thread.sleep(17000);
			function.clickUsingJavascript(migrationreportLink, "Migration Reports Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(selectbrokerLink, "Select broker dropdown arrow Link");
			function.clickUsingwait(othersLink, "Others Link");
			function.clickUsingJavascript(selectERarrowLink, "Select ER Arrow Link");
			WebElement erName=driver.findElement(By.xpath("//li/div[contains(.,'"+ERName+"')]"));
			function.clickUsingwait(erName, "Selected ER Link");
			function.clickUsingJavascript(selectdateLink, "Select Date arrow Link");
			WebElement date=driver.findElement(By.xpath("(//li/div[contains(.,'"+ERName+"')])[2]"));
			function.clickUsingwait(date, "Date Link");
			function.clickUsingJavascript(runreportbutton, "Run Report button");
			Thread.sleep(37000);
			WebElement threedotlink=driver.findElement(By.xpath("(//tr[td[contains(.,'Migration Report')]][td[contains(.,'"+ERName+"')]]/td//button)[1]"));
			function.clickUsingJavascript(threedotlink, "Three dot Link");

			function.clickUsingJavascript(downloadmigrationreportLink, "Download Migration Report Link");
			Thread.sleep(27000);
			String path=System.getProperty("user.dir");
			String downloadedcoverageFile=function.readFileName(path+"\\downloadFolder", "Migration Report");
			String downloadcoverageFileFullPath=path+"\\downloadFolder\\"+downloadedcoverageFile;


			if(downloadcoverageFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Migration Report file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Migration Report file ", ExtentColor.RED));


			}
		} catch (Exception e) {
			e.printStackTrace();
		}





	}

	@FindBy(xpath = "//a[contains(.,'Benefits Deduction Report')]")
	public WebElement benefitdeductionreportLink;

	@FindBy(xpath = "//select[@name='selectEmployers']/following-sibling::span/span[1]")
	public WebElement selectERSarrowLink;

	@FindBy(xpath = "//label[contains(.,'Others')]")
	public WebElement otherscb;


	@FindBy(xpath = "//select[@name='multiselectemployer']/following-sibling::span/span[1]")
	public WebElement selectMultiERSarrowLink;


	@FindBy(xpath = "//label[contains(.,'uzio25816')]")
	public WebElement uzioersLink;

	
	@FindBy(xpath = "(//a[contains(text(),'Benefit Change Report')])[1]")

     public WebElement  benefitchangereportLink;
	
	@FindBy(xpath = "//select[@name='selectreportType']/following-sibling::span/span[1]")

    public WebElement selectreporttypearrowlink ;
	
	@FindBy(xpath = "//li/div[contains(.,'By Date Range')]")

    public WebElement daterangeLink ;
	
	@FindBy(xpath = "//h4[contains(.,'Billing')]")

    public WebElement  billingreportLink;
	
	@FindBy(xpath = "//a[contains(.,'Ancillary Billing Report')]")

    public WebElement ancillarybillingreportlink ;
	
	@FindBy(id="rangeFrom")

    public WebElement billingdatetxtbox ;
	
	@FindBy(xpath = "//select[@name='selectemployer']/following-sibling::span/span[1]")

    public WebElement billingselecterlink ;
	
	@FindBy(xpath = "//li/div[contains(.,'uzio25816')]")

    public WebElement billingerlink ;
	
	@FindBy(xpath = "//a[contains(.,'Consolidated Billing Report')]")

    public WebElement consoledatedbillingreportlink;
	
	
	@FindBy(xpath = "(//button[span[contains(.,'Select')]]/div)[1]")

    public WebElement selectbrforconsildatedbillingarrowlink;
	
	@FindBy(xpath = "(//button[span[contains(.,'Select')]]/div)[2]")

    public WebElement selecterforconsildatedbillingarrowlink;
	
	@FindBy(xpath = "(//button[span[contains(.,'Select')]]/div)[3]")

    public WebElement selectproductcatearrowlink;
	
	@FindBy(xpath = "(//label[contains(text(),'Select All')])[3]")

    public WebElement  selectallcb;
	
	
	
	@FindBy(xpath = "(//li/a[contains(text(),'Download Benefit Change Report')])[1]")

    public WebElement  downloadbenefitreportLink;
	

	@FindBy(xpath = "(//li/a[contains(text(),'Download Benefits Deduction Report')])[1]")

    public WebElement  downloadbenefitdeductionreportLink;
	

	@FindBy(xpath = "(//li/a[contains(text(),'Download Consolidated Billing Report')])[1]")

    public WebElement  downloadconsolidatedreportLink;
	

	@FindBy(xpath = "(//li/a[contains(text(),'Download Ancillary Billing Report')])[1]")

    public WebElement  downloadancillaryreportLink;
	
	@FindBy(name="from")

    public WebElement fromdatetxtbox ;
	
	@FindBy(name="to")

    public WebElement todatetxtbox ;
	
	@FindBy(xpath = "//div[@class='open']")
	public WebElement openerarrowLink;
	
	@FindBy(xpath = "//span[contains(.,'Select')]/span[1]")
	public WebElement selectdatetypearrowLink;
	

	/**
	 * 41850
	 * Benefit change report,Benefit deduction ,Ancillary Billing Report ,Consolidated Billing Report
	 * 	
	 */

	public void downloadreport3(String ER)

	{
		try {
            function.clickUsingJavascript(reportsLink, "Reports Link");
            String path=System.getProperty("user.dir");
          
			function.clickUsingJavascript(benefitchangereportLink, "Benefit Change report Link");
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, " Select BR arrow Link");
			function.clickUsingwait(otherscb, "Others checkbox selected");
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, " Select BR arrow Link");
			
			WebElement ercb=driver.findElement(By.xpath("//label[contains(.,'"+ER+"')]"));
			function.clickUsingJavascript(ercb, "checkbox for ER selected");
			function.clickUsingJavascript(openerarrowLink, "Close ERs Link");		
			function.enterDataUsingwait(fromdatetxtbox, "01/01/2022","From Date");
			function.enterDataUsingwait(todatetxtbox, "03/10/2022","TO Date");
			function.clickUsingJavascript(runreportbutton, "Run Report Button");
			Thread.sleep(37000);
			
			WebElement threedotlink=driver.findElement(By.xpath("(//tr[td[contains(.,'Benefit Change Report')]][td[contains(.,'"+ER+"')]]/td//button)[1]"));
			function.clickUsingJavascript(threedotlink, "Three dot Link");

			function.clickUsingJavascript(downloadbenefitreportLink, "Download Benefit Change Report Link");
			Thread.sleep(27000);
			
			String downloadedcoverageFile=function.readFileName(path+"\\downloadFolder", "Benefit Change Report");
			String downloadcoverageFileFullPath=path+"\\downloadFolder\\"+downloadedcoverageFile;


			if(downloadcoverageFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Benefit Change Report file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Benefit Change Report file ", ExtentColor.RED));


			}
			com.cleanDirecctory("downloadFolder");
			
			function.clickUsingJavascript(deductionreportLink, "Deduction report Link");
			function.clickUsingJavascript(benefitdeductionreportLink, "Benefit deduction report Link");
			
			
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, " Select BR arrow Link");
			function.clickUsingwait(otherscb, "Others checkbox selected");
			function.clickUsingJavascript(openerarrowLink, "Close ERs Link");
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, "selected ERs Link");
			WebElement er1cb=driver.findElement(By.xpath("//label[contains(.,'"+ER+"')]"));
			function.clickUsingJavascript(er1cb, "checkbox for ER selected");
			function.clickUsingJavascript(openerarrowLink, "Close ERs Link");
			function.clickUsingJavascript(selectdatetypearrowLink, "select report type arrow link");
			function.clickUsingwait(daterangeLink, "Date range link");			
			function.enterDataUsingwait(fromdatetxtbox, "01/01/2022","From Date");
			function.enterDataUsingwait(todatetxtbox, "03/10/2022","TO Date");
			function.clickUsingJavascript(runreportbutton, "Run Report Button");
			Thread.sleep(27000);
			
			WebElement threedotdeductionlink=driver.findElement(By.xpath("(//tr[td[contains(.,'Benefits Deduction Report')]][td[contains(.,'"+ER+"')]]/td//button)[1]"));
			function.clickUsingJavascript(threedotdeductionlink, "Three dot Link");

			function.clickUsingJavascript(downloadbenefitdeductionreportLink, "Download Benefit Deduction Report Link");
			Thread.sleep(27000);
			String downloadedBenefitDeductionReportFile=function.readFileName(path+"\\downloadFolder", "Benefit Deduction Report");
			String downloadbenefitdeductionFileFullPath=path+"\\downloadFolder\\"+downloadedBenefitDeductionReportFile;


			if(downloadbenefitdeductionFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Benefit Deduction Report file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Benefit Deduction Report file ", ExtentColor.RED));


			}
			
			
			function.clickUsingJavascript(billingreportLink, "Billing report Link");
			function.clickUsingJavascript(ancillarybillingreportlink, "Ancillary Billing Report Link");
			function.enterDataUsingwait(billingdatetxtbox, "01/01/2022","Billing date");
			function.clickUsingJavascript(billingselecterlink, "Billing Select ER arrow Link");
			WebElement erlink=driver.findElement(By.xpath("//li/div[contains(.,'"+ER+"')]"));
			function.clickUsingwait(erlink, "ER Link");
			function.clickUsingJavascript(runreportbutton, "Run Report button");
			
			Thread.sleep(27000);
			WebElement threedotancillarylink=driver.findElement(By.xpath("(//tr[td[contains(.,'Ancillary Billing Report')]][td[contains(.,'"+ER+"')]]/td//button)[1]"));
			function.clickUsingJavascript(threedotancillarylink, "Three dot Link");

			function.clickUsingJavascript(downloadancillaryreportLink, "Download Ancillary Billing Report Link");
			Thread.sleep(27000);
			String downloadedancillaryReportFile=function.readFileName(path+"\\downloadFolder", "Ancillary Billing Report");
			String downloadancillaryFileFullPath=path+"\\downloadFolder\\"+downloadedancillaryReportFile;


			if(downloadancillaryFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Ancillary Billing Reportt file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Ancillary Billing Report file ", ExtentColor.RED));


			}
			
			com.cleanDirecctory("downloadFolder");
			
			
			function.clickUsingJavascript(consoledatedbillingreportlink, "Consolidated Billing Report Link");
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, " Select BR arrow Link");
			function.clickUsingwait(otherscb, "Others checkbox selected");
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, "selected ERs Link");
			WebElement er3cb=driver.findElement(By.xpath("//label[contains(.,'"+ER+"')]"));
			function.clickUsingJavascript(er3cb, "checkbox for ER selected");
			
			function.enterDataUsingwait(billingdatetxtbox, "01/01/2022","From Date");
			
			function.clickUsingJavascript(selectbrforconsildatedbillingarrowlink, " Select Product category arrow Link");
			function.clickUsingwait(selectallcb, "Select All checkbox selected");
			function.clickUsingJavascript(openerarrowLink, "open arrow Link");
			
			function.clickUsingJavascript(runreportbutton, "Run Report Button");
			Thread.sleep(27000);
			
			WebElement threedotbillinglink=driver.findElement(By.xpath("(//tr[td[contains(.,'Consolidated Billing Report')]][td[contains(.,'"+ER+"')]]/td//button)[1]"));
			function.clickUsingJavascript(threedotbillinglink, "Three dot Link");

			function.clickUsingJavascript(downloadconsolidatedreportLink, "Download Consolidated Billing Report Link");
			Thread.sleep(27000);
			String downloadedbillingFile=function.readFileName(path+"\\downloadFolder", "Consolidated Billing Report");
			String downloadbillingFileFullPath=path+"\\downloadFolder\\"+downloadedbillingFile;


			if(downloadbillingFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated Consolidated Billing Report file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate Consolidated Billing Report file ", ExtentColor.RED));


			}

		} catch (Exception e) {
			e.printStackTrace();
		}





	}





}
