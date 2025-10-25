package uzio.phix.pageObjects;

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
import uzio.phix.utilities.Reusables;


public class MidYearEnrollmentPage extends BaseTestClass {
	
	
	
	
	@FindBy(xpath = "//a[contains(.,'Mid Year')]")
	public WebElement midyearenrollmentlink;
	
	@FindBy(xpath = "//button[contains(.,'Get Started')]")
	public WebElement getstartedbutton;
	
	
	
	@FindBy(xpath = "//button[contains(.,'Create proposal')]")
	public WebElement createproposalbutton;
	
	
	@FindBy(xpath = "//a[contains(.,'Enrollment Template')]")
	public WebElement enrollmenttemplatelink;
	
	
	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotlink;
	
	@FindBy(xpath = "//a[contains(.,'Download Enrollment Data Report')]")
	public WebElement downloadenrollmentdatalink;
	
	@FindBy(xpath = "//button[contains(.,'Upload via Template')]")
	public WebElement uploadviatemplatelink;
	
	@FindBy(xpath="//span[@name='enrollmentData']")
	public WebElement browsefield;
	
	@FindBy(id="browseField")
	public WebElement uploadfilebutton;
	
	@FindBy(xpath = "//button[contains(.,'Start upload')]")
	public WebElement startUploadbutton;
	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continue_button;
	
	@FindBy(xpath = "//a[contains(.,'Beneficiary Template')]")
	public WebElement beneficiarytemplate;
	
	@FindBy(xpath = "//button[span[contains(.,'Upload Beneficiary')]]")
	public WebElement uploadbeneficiarybutton;
	

	
	@FindBy(xpath = "//button[contains(.,'View Enrollments')]")
	public WebElement viewenrollmentLink;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Medical Plan')])[1]")
	public WebElement medicalPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Dental Plan')])[1]")
	public WebElement dentalPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Vision Plan')])[1]")
	public WebElement visionPlanheader;
	
	@FindBy(xpath = "//label[@for='browseField']")
	public WebElement browsefieldlink;
	
	
	@FindBy(xpath = "(//span[contains(.,'Automation Basic Life Plan')])[1]")
	public WebElement basiclifeplanPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Basic Life')])[1]")
	public WebElement basiclifeplanPlan;
	
	
	@FindBy(xpath = "(//span[contains(.,'Automation Voluntary Life')])[1]")
	public WebElement voluntarylifePlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Voluntary AD')])[1]")
	public WebElement voluntaryADandDPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Employer-Paid')])[1]")
	public WebElement employerpaidADandDPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Voluntary Short')])[1]")
	public WebElement voluntaryshortPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Employer-Paid Long Term Disability Plan')])[1]")
	public WebElement longtermdisabilityplanheader;
	
	
	@FindBy(xpath = "(//span[contains(.,'Automation Employer-Paid Long Term Disability')])[1]")
	public WebElement longtermdisabilityplan;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Voluntary Long Term Disability Plan')])[1]")
	public WebElement longtermdisabilityPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Critical Illness Plan')])[1]")
	public WebElement criticalillinessplanPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Accident Insurance Plan')])[1]")
	public WebElement accidentinsuranceplanplanPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Accident Insurance')])[1]")
	public WebElement accidentinsuranceplanplan;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Cancer Insurance Plan')])[1]")
	public WebElement cancerinsuranceplanPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Cancer Insurance')])[1]")
	public WebElement cancerinsuranceplan;
	
	
	@FindBy(xpath = "(//span[contains(.,'Automation Hospital Indemnity Plan')])[1]")
	public WebElement hospitalindeminityplanPlanheader;
	
	@FindBy(xpath = "(//span[contains(.,'Automation Hospital Indemnity')])[1]")
	public WebElement hospitalindeminityplanPlan;
	
	@FindBy(xpath = "(//p[contains(.,'HRA')])[1]")
	public WebElement hraPlanheader;
	
	@FindBy(xpath = "(//p[contains(.,'HSA')])[1]")
	public WebElement hsaPlanheader;
	
	
	@FindBy(xpath = "(//p[contains(.,'LPFSA')])[1]")
	public WebElement lpfsaPlanheader;
	
	@FindBy(xpath = "(//p[contains(.,'DCAP')])[1]")
	public WebElement dcapPlanheader;
	
	@FindBy(xpath = "(//p[contains(.,'Commuter')])[1]")
	public WebElement commuterPlanheader;
	
	@FindBy(xpath = "//span[contains(.,'Plans')]/i")
	public WebElement planslink;
	
	
	@FindBy(xpath = "//span[contains(.,'Employee')]/i")
	public WebElement employeearrowlink;
	
	@FindBy(xpath = "//tr[contains(.,'Submitted')]")
	public WebElement submittedtxt;
	
	@FindBy(xpath = "//button[contains(.,'Back')]")
	public WebElement backbutton;
	
	
	@FindBy(xpath = "//button[contains(.,'View Enrollments')]")
	public WebElement viewenrollmentslink;
	
	
	@FindBy(xpath = "//button[contains(.,'Group Setup')]")
	public WebElement groupsetuplink;
	
	@FindBy(xpath = "//button[contains(.,'Submit Package')]")
	public WebElement submitpackagebutton;
	
	
	@FindBy(xpath = "//a[contains(.,'Medical')]")
	public WebElement medicalcarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Dental')]")
	public WebElement dentalcarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Critical Illness')]")
	public WebElement criticalillnesscarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Accident Insurance')]")
	public WebElement accidentinsurancecarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Cancer Insurance')]")
	public WebElement cancerInsurancecarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Hospital Indemnity')]")
	public WebElement hospitalindemnitycarrierenrollmenthdr;
	
	
	@FindBy(xpath = "//a[contains(.,'HRA')]")
	public WebElement hracarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'HSA')]")
	public WebElement hsacarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'DCAP')]")
	public WebElement dcapcarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'LPFSA')]")
	public WebElement lpfsacarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Basic Life')]")
	public WebElement basiclifecarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Voluntary Life')]")
	public WebElement voluntarylifecarrierenrollmenthdr;
	
	
	@FindBy(xpath = "//a[contains(.,'Voluntary AD&D')]")
	public WebElement voluntaryadanddcarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Commuter')]")
	public WebElement commutercarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Employer-paid STD')]")
	public WebElement employerpaidstdcarrierenrollmenthdr;
	
	
	@FindBy(xpath = "//a[contains(.,'Voluntary STD')]")
	public WebElement voluntarystdcarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Employer-paid LTD')]")
	public WebElement employerpaidltdcarrierenrollmenthdr;
	
	@FindBy(xpath = "//a[contains(.,'Voluntary LTD')]")
	public WebElement voluntaryltdcarrierenrollmenthdr;
	
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "//button[contains(.,'Notify Employees')]")
	public WebElement notifyemployeesbutton;
	
	@FindBy(xpath = "(//button[contains(.,'Notify Employees')])[1]")
	public WebElement notifyemployees1button;
	
	@FindBy(xpath = "(//a[@data-toggle='collapse'])[1]")
	public WebElement datatoggleplanlink;
	
	@FindBy(xpath = "(//td[h4[contains(.,'Automation Voluntary Life Plan')]]/p)[1]")
	public WebElement voluntarylifeplantxt;
	
	@FindBy(xpath = "(//a[contains(@href,'/broker/home?employerFlowFragment')])[1]")
	public WebElement plannamelink;
	
	
	@FindBy(xpath = "//li[span[contains(.,'Client')]]")
	public WebElement clientLink;
	
	@FindBy(xpath = "//a[contains(.,'Employees')]")
	public WebElement manageemployesslink;
	
	@FindBy(xpath = "//a[contains(.,'uzio employee')]")
	public WebElement uzioemployeelink;
	
	@FindBy(xpath = "//a[starts-with(.,'Job')]")
	public WebElement joblink;
	
	
	@FindBy(xpath = "//input[@name='employee.externalEmployeeCode']")
	public WebElement employeeid;
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	public void midyearenrollment()
	{
		
		try {
			
		function.clickUsingJavascript(midyearenrollmentlink, "Mid Year Enrollment Link");	
		function.clickUsingJavascript(getstartedbutton, "Get started Link");
		function.clickUsingJavascript(createproposalbutton, "Create Proposal button");

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void midyearenrollmentContinuePage()
	{
		
		try {
			
		function.clickUsingJavascript(midyearenrollmentlink, "Mid Year Enrollment Link");	
		function.clickUsingJavascript(getstartedbutton, "Get started Link");
		function.clickUsingJavascript(continue_button, "continue button");

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	public void downloadtemplateforEnrollment(String enviorenment)
	{
		
		
		
		try {
			
			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
			function.clickUsingJavascript(enrollmenttemplatelink, "Enrollment Template Link");	
			String url=Reusables.DevPropReader("URL", enviorenment);
			driver.get(""+url+"/broker/fileCenter#/parentDownloadFileCenter/downloadedFiles");
			WebElement downloadrequestlink=driver.findElement(By.xpath("//a[contains(text(),'Download Request')]"));
			function.clickUsingJavascript(downloadrequestlink, "");
			function.clickUsingJavascript(threedotlink, "Three dot Link");
			function.clickUsingJavascript(downloadenrollmentdatalink, "download Link");
			driver.navigate().back();
			Thread.sleep(7000);
			function.clickUsingJavascript(uploadviatemplatelink, "Upload Via Template Link");
			
			 String path=System.getProperty("user.dir");
             String downloadedFile=function.readFileName(path+"\\downloadFolder", "Enrollment");
             String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
             //FSA ,HSA ,DCAP ,voluntry life,AD&D
            /*
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 39, "2300");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 45, "140");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 48, "2300");
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 51, "100");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 52, "100");

 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 25, "abc");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 26, "123");

 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 19, "abc");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 20, "123");

 			
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 59, "2300");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 63, "2300");
 			
 			String date=function.cuurrentDatePlusEightDays();
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 18, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 24, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 29, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 33, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 36, date);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 37, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 40, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 46, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 49, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 53, date);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 56, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 60, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 64, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 67, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 71, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 74, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 78, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 81, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 84, date);
 			
 			*/
             
             ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 25, "abc");
  			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 26, "123");

  			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 19, "abc");
  			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 20, "123");
            ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 51, "91");
            ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 52, "87");

             ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 59, "10000");
  			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 12, "No");
  			
  			
  			
 			Thread.sleep(5000);
 			driver.findElement(By.xpath("//input[@id='browseField']")).sendKeys(downloadFileFullPath);
 			Thread.sleep(5000);
			function.clickUsingJavascript(startUploadbutton, "Start upload button");	
			Thread.sleep(60000);
			driver.navigate().refresh();
			Thread.sleep(60000);
			driver.navigate().refresh();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void downloadtemplateforEnrollmentForProd(String enviorenment)
	{
		
		
		
		try {

			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
			function.clickUsingJavascript(enrollmenttemplatelink, "Enrollment Template Link");	
			String url=Reusables.DevPropReader("URL", enviorenment);
			driver.get(""+url+"/broker/fileCenter#/parentDownloadFileCenter/downloadedFiles");
			WebElement downloadrequestlink=driver.findElement(By.xpath("//a[contains(text(),'Download Request')]"));
			function.clickUsingJavascript(downloadrequestlink, "");
			function.clickUsingJavascript(threedotlink, "Three dot Link");
			function.clickUsingJavascript(downloadenrollmentdatalink, "download Link");
			driver.navigate().back();
			Thread.sleep(7000);
			function.clickUsingJavascript(uploadviatemplatelink, "Upload Via Template Link");
			 String path=System.getProperty("user.dir");
             String downloadedFile=function.readFileName(path+"\\downloadFolder", "Enrollment");
             String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
            
             //FSA ,HSA ,DCAP ,voluntry life,AD&D
 			/*
             ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 39, "2300");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 45, "140");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 48, "2300");
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 51, "100");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 52, "100");

 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 25, "abc");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 26, "123");

 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 19, "abc");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 20, "123");

 			
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 59, "2300");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 63, "2300");
 			
 			String date=function.cuurrentDatePlusMonth(30);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 18, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 24, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 29, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 33, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 36, date);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 37, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 40, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 46, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 49, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 53, date);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 56, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 60, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 64, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 67, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 71, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 74, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 78, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 81, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 84, date);
 			
 			
 			
 			
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 18, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 24, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 29, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 33, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 36, date);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 37, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 40, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 46, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 49, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 53, date);
 			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 56, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 60, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 64, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 67, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 71, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 74, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 78, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 81, date);
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 84, date);
 			*/
 			//ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 19, "Yes");
 			//ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 19, "Yes");
		
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 59, "10000");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",3, 12, "No");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Enrollment Data",4, 12, "No");
 			
 			
 			
 			
 			
 			
 			Thread.sleep(5000);
 			driver.findElement(By.xpath("//input[@id='browseField']")).sendKeys(downloadFileFullPath);
 			Thread.sleep(5000);
			function.clickUsingJavascript(startUploadbutton, "Start upload button");	
			Thread.sleep(60000);
			driver.navigate().refresh();
			Thread.sleep(60000);
			driver.navigate().refresh();
			Thread.sleep(1200000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void downloadAndUploadBeneficiaryTemplate()
	{
		
		
		try {
			function.clickUsingJavascript(beneficiarytemplate, "Beneficiary Template Link");
			 String path=System.getProperty("user.dir");
            String downloadedFile=function.readFileName(path+"\\downloadFolder", "Beneficiary");
            String downloadFileFullPath=path+"\\src\\main\\resources\\Assets\\Beneficiary Template.xlsx";
            if(downloadedFile.length()>0)
            
            {
            	
    			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Downloaded Beneficary Template ", ExtentColor.GREEN));

            	
            }
            
            else
            {
            	
    			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Download Beneficary Template ", ExtentColor.RED));
	
            	
            }
            driver.findElement(By.xpath("//li[contains(.,'Client:')]")).click();
            Thread.sleep(5000);
            driver.findElement(By.xpath("(//a[contains(@href,'broker/home?employerFlowFragment')])[1]")).click();
            String planexchangeid= driver.findElement(By.xpath("(//td[h4[contains(.,'Automation Voluntary Life Plan')]]/p)[1]")).getText();
            String plan[]=planexchangeid.split(":");
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Beneficiary Info",3, 1,plan[1].toString().trim());
 		   driver.findElement(By.xpath("//li[contains(.,'Client:')]")).click();
 		  Thread.sleep(5000);
 		  function.clickUsingJavascript(midyearenrollmentlink, "Mid year enrollment Link");
 		 Thread.sleep(5000);
 		 function.clickUsingJavascript(getstartedbutton, "Get started button");
			function.clickUsingJavascript(continue_button, "continue button");
			function.clickUsingJavascript(beneficiarytemplate, "Beneficiary Template Link");
			function.clickUsingJavascript(uploadbeneficiarybutton, "Upload Beneficiary button");
			driver.findElement(By.xpath("//input[@id='browseField']")).sendKeys(downloadFileFullPath);
 			Thread.sleep(5000);
			function.clickUsingJavascript(startUploadbutton, "Start upload button");	
			Thread.sleep(60000);
			driver.navigate().refresh();


			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	
	
	
	public void validateviewEnrollmentAndGroupSetup()
	{
		
		
		try {
			
			function.clickUsingJavascript(viewenrollmentLink, "View Enrollment link");
			Thread.sleep(7000);
			WebElement planLink=driver.findElement(By.xpath("//span[contains(.,'Plans')]/i"));
			function.clickUsingJavascript(planLink, "Plan  link");
			function.isElementPresent(medicalPlanheader, "Medical Plan");
			function.isElementPresent(dentalPlanheader, "Dental Plan");
			function.isElementPresent(visionPlanheader, "Vision Plan");
			function.isElementPresent(basiclifeplanPlanheader, "Basic life plan");
			
			function.isElementPresent(voluntarylifePlanheader, "Voluntary Life Plan");
			function.isElementPresent(voluntaryADandDPlanheader, "Voluntary AD and D plan");
			//function.isElementPresent(employerpaidADandDPlanheader, "Employer paid AD&D");
			function.isElementPresent(voluntaryshortPlanheader, "Voluntary Short Plan");
			
			
		//	function.isElementPresent(longtermdisabilityplanheader, "Long term disability");
			function.isElementPresent(criticalillinessplanPlanheader, "critical illiness plan");
			//function.isElementPresent(hospitalindeminityplanPlanheader, "hospital indeminity");
			
			function.isElementPresent(accidentinsuranceplanplanPlanheader, "accident insurance plan");
			//function.isElementPresent(cancerinsuranceplanPlanheader, "cancer insurance");
			function.clickUsingJavascript(planslink, "Plans link");

		
			
			function.isElementPresent(lpfsaPlanheader, "LPFSA");
			function.isElementPresent(dcapPlanheader, "DCAP");
			function.isElementPresent(commuterPlanheader, "Commuter plan");
			function.isElementPresent(hsaPlanheader, "HSA");
			function.isElementPresent(hraPlanheader, "HRA");
			function.scrollIntoElement(backbutton, "");
			function.clickUsingJavascript(backbutton, "back button");
			function.clickUsingJavascript(groupsetuplink, "Group setup link");
			Thread.sleep(7000);

			function.isElementPresent(hracarrierenrollmenthdr, "HRA Carrier enrollment");
			function.isElementPresent(hsacarrierenrollmenthdr, "HSA carrier enrollment");
			function.isElementPresent(dcapcarrierenrollmenthdr, "DCAP carrier enrollment");
			function.isElementPresent(lpfsacarrierenrollmenthdr, "LPFSA carrier enrollment");
			function.isElementPresent(basiclifecarrierenrollmenthdr, "basic life carrier enrollment");
			function.isElementPresent(voluntarylifecarrierenrollmenthdr, "voluntary life carrier enrollment");
			function.isElementPresent(voluntaryadanddcarrierenrollmenthdr, "Voluntary AD&D carrier enrollment");
			function.isElementPresent(commutercarrierenrollmenthdr, "commuter carrier enrollment");
			//function.isElementPresent(employerpaidstdcarrierenrollmenthdr, "employer paid STD");
			function.isElementPresent(voluntarystdcarrierenrollmenthdr, "voluntary STD");
			//function.isElementPresent(employerpaidltdcarrierenrollmenthdr, "employer paid carrier enrollment");
			function.isElementPresent(voluntaryltdcarrierenrollmenthdr, "voluntary ltd carrier enrollment");
			driver.navigate().back();
			
			function.clickUsingJavascript(submitpackagebutton, "submit package button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			function.clickUsingJavascript(notifyemployeesbutton, "Notify Employees button");
			function.clickUsingJavascript(notifyemployees1button, "Notify Employees button");
			function.clickUsingJavascript(clientLink, "client Link");
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(.,'Published')]]"));
			function.isElementPresent(element, "Verified Mid year in published State");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateviewEnrollmentAndGroupSetupForProd()
	{
		
		
		try {
			
			function.clickUsingJavascript(viewenrollmentLink, "View Enrollment link");
			Thread.sleep(7000);
			WebElement planLink=driver.findElement(By.xpath("//span[contains(.,'Plans')]/i"));
			function.clickUsingJavascript(planLink, "Plan  link");
			function.isElementPresent(medicalPlanheader, "Medical Plan");
			function.isElementPresent(dentalPlanheader, "Dental Plan");
			function.isElementPresent(visionPlanheader, "Vision Plan");
			function.isElementPresent(basiclifeplanPlan, "Basic life plan");
			
			function.isElementPresent(voluntarylifePlanheader, "Voluntary Life Plan");
			function.isElementPresent(voluntaryADandDPlanheader, "Voluntary AD and D plan");
			//function.isElementPresent(employerpaidADandDPlanheader, "Employer paid AD&D");
			function.isElementPresent(voluntaryshortPlanheader, "Voluntary Short Plan");
			
			
			//function.isElementPresent(longtermdisabilityplan, "Long term disability");
			function.isElementPresent(criticalillinessplanPlanheader, "critical illiness plan");
			function.isElementPresent(hospitalindeminityplanPlan, "hospital indeminity");
			
			function.isElementPresent(accidentinsuranceplanplan, "accident insurance plan");
			function.isElementPresent(cancerinsuranceplan, "cancer insurance");
			function.clickUsingJavascript(planslink, "Plans link");

		
			
			function.isElementPresent(lpfsaPlanheader, "LPFSA");
			function.isElementPresent(dcapPlanheader, "DCAP");
			function.isElementPresent(commuterPlanheader, "Commuter plan");
			function.isElementPresent(hsaPlanheader, "HSA");
			function.isElementPresent(hraPlanheader, "HRA");
			function.scrollIntoElement(backbutton, "");
			function.clickUsingJavascript(backbutton, "back button");
			function.clickUsingJavascript(groupsetuplink, "Group setup link");
			Thread.sleep(7000);

			function.isElementPresent(hracarrierenrollmenthdr, "HRA Carrier enrollment");
			function.isElementPresent(hsacarrierenrollmenthdr, "HSA carrier enrollment");
			function.isElementPresent(dcapcarrierenrollmenthdr, "DCAP carrier enrollment");
			function.isElementPresent(lpfsacarrierenrollmenthdr, "LPFSA carrier enrollment");
			function.isElementPresent(basiclifecarrierenrollmenthdr, "basic life carrier enrollment");
			function.isElementPresent(voluntarylifecarrierenrollmenthdr, "voluntary life carrier enrollment");
			function.isElementPresent(voluntaryadanddcarrierenrollmenthdr, "Voluntary AD&D carrier enrollment");
			function.isElementPresent(commutercarrierenrollmenthdr, "commuter carrier enrollment");
			//function.isElementPresent(employerpaidstdcarrierenrollmenthdr, "employer paid STD");
			function.isElementPresent(voluntarystdcarrierenrollmenthdr, "voluntary STD");
			//function.isElementPresent(employerpaidltdcarrierenrollmenthdr, "employer paid carrier enrollment");
			function.isElementPresent(voluntaryltdcarrierenrollmenthdr, "voluntary ltd carrier enrollment");
			driver.navigate().back();
			
			function.clickUsingJavascript(submitpackagebutton, "submit package button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			function.clickUsingJavascript(notifyemployeesbutton, "Notify Employees button");
			function.clickUsingJavascript(notifyemployees1button, "Notify Employees button");
			function.clickUsingJavascript(clientLink, "client Link");
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(.,'Published')]]"));
			function.isElementPresent(element, "Verified Mid year in published State");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
	
	public void checkBeneficiaryTemplate(String downloadFileFullPath)
	{
		try {
			/*
			function.clickUsingJavascript(clientLink, "client Employee link");
			function.clickUsingJavascript(plannamelink, "Plan Name Link");
			String planName=voluntarylifeplantxt.getText();
			function.clickUsingJavascript(clientLink, "client Employee link");
			function.clickUsingJavascript(midyearenrollmentlink, "Mid Year Enrollment link");
			
			function.clickUsingJavascript(getstartedbutton, "Get started button");
			function.clickUsingJavascript(continue_button, "continue button");
			
			String beneficarytype="Primary";
			String entitytype="Individual";
			String relationship="Spouse";
			String percentage="100";
			String firstname="uzio";
			String lastname="employee"+function.generateRandomNumber();
			String cityandcounty="Lehigh";
			String state="PA";
			String zipcode="18017";
			function.clickUsingJavascript(manageemployesslink, "Manage Employees link");
			function.clickUsingJavascript(uzioemployeelink, "uzio Employee link");
			String empid=employeeid.getAttribute("value");
			
 			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Beneficiary Info",4, 1, "Va-001");
*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	public void checkERRegisterEmailData(String Enviornment,String email)
	{

		try {
            ProductionTimeOffPage page=PageFactory.initElements(driver, ProductionTimeOffPage.class);
			
            if(Enviornment.toLowerCase().equals("uat"))
            {
            driver.get("https://mailtrap.io/inboxes/1092341/messages");
            }
            else if(Enviornment.toLowerCase().equals("teamadmin"))
            {
            	
            	driver.get("https://mailtrap.io/inboxes/2177958/messages");
            }
            
            
            if(driver.findElements(By.xpath("//button[contains(text(),'Allow all')]")).size()>0)
			{
			function.clickUsingJavascript(page.acceptbutton, "login button");
			}
			Thread.sleep(7000);
			function.enterDataUsingwait(page.useremailtxtbox, "mailtrap@uzio.com", "user email textbox");
			function.clickUsingJavascript(page.nextbutton, "Next button");
			Thread.sleep(5000);
			function.enterDataUsingwait(page.passwordtxtbox, "Internal@321", "Password Entered");
			function.clickUsingJavascript(page.logininbutton, "login button");
			Thread.sleep(7000);
			function.enterDataUsingwait(page.quickfiltersearchbutton, email, "searched email");
			Thread.sleep(25000);
			
			WebElement eereportinglink=driver.findElement(By.xpath("//a[span[contains(text(),'Register on Uzio!')]]//span[contains(text(),'"+email+"')]"));
			function.clickUsingJavascript(eereportinglink, "click on Register ER Link");
			Thread.sleep(5000);
			getScreenshot("1st");
			WebElement element=driver.findElement(By.xpath("//iframe[@title='Message view']"));
			driver.switchTo().frame(element);
			String oldwindow=driver.getWindowHandle();
			CPProductionSanityPage cppage=PageFactory.initElements(driver, CPProductionSanityPage.class);
			function.isElementPresent(cppage.supportlink, "Support Link");
			Thread.sleep(5000);
			getScreenshot("2nd");
			function.moveToElement(cppage.uziotechbottomheadertxt, "");
			function.isElementPresent(cppage.uziotechbottomheadertxt, "Uzio Technology, Inc. © 2023. All Rights Reserved.");
			function.clickUsingJavascript(cppage.termsofuseLink, "Terms Of Use Link");
			function.moveToNewWindow();
			function.isElementPresent(cppage.termsAndConditionsheader, "Verifying header TERMS AND CONDITIONS");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);
	        getScreenshot("3rd");
		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	
	
}

