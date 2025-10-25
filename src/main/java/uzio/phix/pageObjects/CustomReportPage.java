package uzio.phix.pageObjects;

import java.util.ArrayList;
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


public class CustomReportPage extends BaseTestClass {



	@FindBy(xpath = "//a[contains(@href,'/reports')]")
	public WebElement reportLink;

	@FindBy(xpath = "//h4[@data-toggle='collapse'][contains(.,'Payroll Reports')]")
	public WebElement payrollreportLink;


	@FindBy(xpath = "//a[contains(.,'Custom Reports')]")
	public WebElement customreportLink;

	@FindBy(xpath = "//a[contains(.,'HR Reports')]")
	public WebElement HRreportLink;

	@FindBy(xpath = "//a[contains(.,'Create New Report')]")
	public WebElement createNewreportLink;

	@FindBy(xpath = "//label[input[@id='personal']]")
	public WebElement personalcb;

	@FindBy(xpath = "//label[input[@name='job']]")
	public WebElement jobcb;

	@FindBy(xpath = "//label[input[@name='additionalJobs']]")
	public WebElement additionaljobcb;

	@FindBy(xpath = "//label[input[@name='family']]")
	public WebElement familycb;

	@FindBy(xpath = "//label[input[@name='homeAddress']]")
	public WebElement homeaddresscb;

	@FindBy(xpath = "//label[input[@name='mailingAddress']]")
	public WebElement mailingaddresscb;

	@FindBy(xpath = "//label[input[@name='emergencyContactDetails']]")
	public WebElement emergencycontactdetailscb;

	@FindBy(xpath = "//label[input[@name='additionalInfo']]")
	public WebElement additionalinfocb;

	@FindBy(xpath = "//label[input[@name='paymentMethod']]")
	public WebElement paymentMethodcb;

	@FindBy(xpath = "//button[contains(.,'Preview Report')]")
	public WebElement previewreportbutton;


	@FindBy(xpath = "//input[@aria-label='Filter Columns Input']")
	public WebElement filtersearchinput;


	@FindBy(xpath = "//span[contains(.,'Columns')]")
	public WebElement columnLink;


	@FindBy(xpath = "//input[@aria-label='Toggle Select All Columns']/..")
	public WebElement deselectallcolumnscb;


	@FindBy(xpath = "//label[input[@name='earningsBreakdown']]")
	public WebElement earningbreakdownLink;

	@FindBy(xpath = "//label[input[@name='includeHoursAndRate']]")
	public WebElement includehoursratecb;

	@FindBy(xpath = "//label[input[@name='deductionsBreakdown']]")
	public WebElement deductionbreakdowncb;

	@FindBy(xpath = "//label[input[@name='contributionsBreakdown']]")
	public WebElement contributionbreakdowncb;

	@FindBy(xpath = "//label[input[@name='employeeTaxesBreakdown']]")
	public WebElement employeetaxesbreakdowncb;

	@FindBy(xpath = "//label[input[@name='employerTaxesBreakdown']]")
	public WebElement employertaxesbreakdowncb;

	@FindBy(xpath = "//label[input[@name='includeTaxableWages']]")
	public WebElement includetaxablewagescb;

	@FindBy(id="startDate")
	public WebElement startdatetxtbox;

	@FindBy(id="endDate")
	public WebElement enddatetxtbox;


	@FindBy(xpath = "//div[span[contains(text(),'Contact Information')]]/div/div/input/..")
	public WebElement continfocb;


	@FindBy(xpath = "//div[span[contains(text(),'Job Information')]]/div/div/input/..")
	public WebElement jobinfocb;



	@FindBy(xpath = "//div[span[starts-with(text(),'Employer Taxes')]]/div/div/input/..")
	public WebElement ertaxescb;

	@FindBy(xpath = "//div[span[starts-with(text(),'VA State Unemployment')]]/div/div/input/..")
	public WebElement vasutacb;

	@FindBy(xpath = "//div[span[starts-with(text(),'DC State Unemployment')]]/div/div/input/..")
	public WebElement dcsutacb;

	@FindBy(xpath = "//div[span[starts-with(text(),'DC Paid Family Leave')]]/div/div/input/..")
	public WebElement dcpaidleavecb;

	@FindBy(xpath = "//div[span[starts-with(text(),'DC Administrative Funding Tax')]]/div/div/input/..")
	public WebElement dcadministrativefundingcb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Federal Unemployment Tax')]]/div/div/input/..")
	public WebElement futacb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Employer Medicare')]]/div/div/input/..")
	public WebElement ermedicarecb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Employer FICA Tax')]]/div/div/input/..")
	public WebElement erficataxcb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Employee Taxes')]]/div/div/input/..")
	public WebElement eetaxescb;

	@FindBy(xpath = "//div[span[starts-with(text(),'VA State Income Tax')]]/div/div/input/..")
	public WebElement vasittaxcb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Additional Medicare Tax')]]/div/div/input/..")
	public WebElement additionalmedicaretaxcb;

	@FindBy(xpath = "//div[span[starts-with(text(),'FICA Medicare Tax')]]/div/div/input/..")
	public WebElement ficamedicaretaxcb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Federal Income Tax')]]/div/div/input/..")
	public WebElement fitcb;


	@FindBy(xpath = "//div[span[starts-with(text(),'Contributions')]]/div/div/input/..")
	public WebElement contributionscb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Deductions')]]/div/div/input/..")
	public WebElement deductionscb;

	@FindBy(xpath = "//div[span[starts-with(text(),'FICA Social Security Tax')]]/div/div/input/..")
	public WebElement ficasutataxcb;

	@FindBy(xpath = "//button[contains(.,'Action')]")
	public WebElement actionbutton;

	@FindBy(xpath = "//button[contains(.,'Save As')]")
	public WebElement saveasbutton;

	@FindBy(name="templateName")
	public WebElement templatenametxtbox;

	@FindBy(id="description")
	public WebElement descriptiontxtbox;

	@FindBy(xpath = "//button[contains(text(),'Save')][not (contains(.,'As'))]")
	public WebElement savebutton;


	@FindBy(xpath = "//button[contains(.,'Run')]")
	public WebElement runbutton;

	@FindBy(id="startDate")
	public WebElement templatestartdatetxtbox;


	@FindBy(id="endDate")
	public WebElement templateenddatetxtbox;


	@FindBy(xpath = "//button[contains(.,'Run Report')]")
	public WebElement runreportbutton;


	@FindBy(xpath = "//button[contains(.,'Save as New Template')]")
	public WebElement saveasnewtemplatebutton;


	@FindBy(xpath = "(//li/button[contains(text(),'Edit')])[2]")
	public WebElement editbutton;


	@FindBy(xpath = "(//button[contains(.,'Close')])[2]")
	public WebElement closebutton;



	@FindBy(xpath = "(//button[contains(.,'Delete')])[2]")
	public WebElement deletetemplatebutton;

	@FindBy(xpath = "(//button[contains(.,'Delete')])[1]")
	public WebElement deletebutton;

	@FindBy(xpath = "//button[contains(.,'CSV Export ')]")
	public WebElement csvexportbutton;

	@FindBy(xpath = "//button[contains(.,'Excel Export')]")
	public WebElement excelexportbutton;
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	public static String startDate="";
	public static String endDate="";


	public void fetchstartAndEndDetails()
	{

		try {
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();

			String text=driver.findElement(By.xpath("//div[h4/strong[contains(.,'Current Payroll')]]/div/div/p[1]")).getText();
			String payrolldate[]=text.split("to");
			startDate=payrolldate[0];
			endDate=payrolldate[1];
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void savePayrollReport()
	{
		try {

			function.clickUsingJavascript(actionbutton, "Actions button");
			function.clickUsingJavascript(saveasbutton, "SaveAs button");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String templateName="Automation Payroll Report Template "+date;
			String templatedescription="Automation Payroll Report Description "+date;
			function.enterDataUsingwait(templatenametxtbox,templateName , ""+templateName+" entered");
			function.enterDataUsingwait(descriptiontxtbox,templatedescription , ""+templatedescription+" entered");
			function.clickUsingJavascript(savebutton, "Save button");

			WebElement element=driver.findElement(By.xpath("//tr/td[span[contains(.,'"+templateName+"')]]/following-sibling::td/div/button"));

			function.isElementPresent(element, ""+templateName+" with description "+templatedescription+" ");
			getScreenshot("Save Template ");
			function.clickUsingJavascript(element, "three dot button for cretaed Template");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void runPayrollReport()
	{
		try {

			function.clickUsingJavascript(runbutton, "Run button");
			function.enterDataUsingwait(startdatetxtbox,startDate , ""+startDate+" entered");
			function.enterDataUsingwait(enddatetxtbox,endDate , ""+endDate+" entered");
			function.clickUsingJavascript(runreportbutton, "Run Report button");
			function.clickUsingJavascript(actionbutton, "Actions button");
			function.clickUsingJavascript(saveasnewtemplatebutton, "Save As new Template button");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String templateName="Updated Automation Payroll Report Template "+date;
			String templatedescription="Updated Automation Payroll Report Description "+date;
			function.enterDataUsingwait(templatenametxtbox,templateName , ""+templateName+" entered");
			function.enterDataUsingwait(descriptiontxtbox,templatedescription , ""+templatedescription+" entered");
			function.clickUsingJavascript(savebutton, "Save button");
			WebElement element=driver.findElement(By.xpath("//tr/td[span[contains(.,'"+templateName+"')]]/following-sibling::td/div/button"));

			function.isElementPresent(element, ""+templateName+" with description "+templatedescription+" ");
			getScreenshot("Run");
			function.clickUsingJavascript(element, "Three dot link for template "+templateName+"");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void runPayrollReportForZOHO()
	{
		try {

			function.clickUsingJavascript(runbutton, "Run button");
			function.enterDataUsingwait(startdatetxtbox,function.firstDateOfCurrentMonth() , ""+function.firstDateOfCurrentMonth()+" entered");
			function.enterDataUsingwait(enddatetxtbox,function.lastDateOfCurrentMonth() , ""+function.lastDateOfCurrentMonth()+" entered");
			function.clickUsingJavascript(runreportbutton, "Run Report button");
			function.clickUsingJavascript(actionbutton, "Actions button");
			function.clickUsingJavascript(saveasnewtemplatebutton, "Save As new Template button");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String templateName="Updated Automation Payroll Report Template "+date;
			String templatedescription="Updated Automation Payroll Report Description "+date;
			function.enterDataUsingwait(templatenametxtbox,templateName , ""+templateName+" entered");
			function.enterDataUsingwait(descriptiontxtbox,templatedescription , ""+templatedescription+" entered");
			function.clickUsingJavascript(savebutton, "Save button");
			WebElement element=driver.findElement(By.xpath("//tr/td[span[contains(.,'"+templateName+"')]]/following-sibling::td/div/button"));

			function.isElementPresent(element, ""+templateName+" with description "+templatedescription+" ");
			getScreenshot("Run");
			function.clickUsingJavascript(element, "Three dot link for template "+templateName+"");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void editPayrollReport()
	{
		try {

			function.clickUsingJavascript(editbutton, "Edit button");
			function.clickUsingJavascript(includetaxablewagescb, "Include taxable wages checkbox uncehcked");

			function.enterDataUsingwait(startdatetxtbox, startDate, "start date "+startDate+"");
			function.enterDataUsingwait(enddatetxtbox, endDate, "End date "+endDate+"");
			function.clickUsingJavascript(previewreportbutton, "Preview report button");
			function.clickUsingwait(columnLink, "column Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","PayrollColumnReport");

			function.enterDataUsingwait(filtersearchinput, map.get("Federal Income Tax").get(0), "Federal Income Tax");

			int size=driver.findElements(By.xpath("//div[span[starts-with(text(),'Taxable Wages')]]/div/div/input/..")).size();

			if(size==0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated No Taxable wages on grid because it unchecked for grid ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate  Taxable wages on grid because it unchecked for grid ", ExtentColor.GREEN));


			}


		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public void deletePayrollReport()
	{
		try {

			function.clickUsingJavascript(closebutton, "close button");


			String date=ApplicationCommonFunction.getCurrentSystemDate();
			String templateName="Updated Automation Payroll Report Template "+date;
			String templatedescription="Updated Automation Payroll Report Description "+date;
			WebElement element=driver.findElement(By.xpath("//tr/td[span[contains(.,'"+templateName+"')]]/following-sibling::td/div/button"));

			function.clickUsingJavascript(element, "Three dot link for template "+templateName+"");
			function.clickUsingJavascript(deletetemplatebutton, "Delete template button");
			function.clickUsingJavascript(deletebutton, "Delete  button");
			Thread.sleep(12000);
			int size=driver.findElements(By.xpath("//tr/td[span[contains(.,'"+templateName+"')]]/following-sibling::td/div/button")).size();

			if(size==0)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Deleted Template name "+templateName+" and description "+templatedescription+" ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to delete Template ", ExtentColor.GREEN));


			}
			getScreenshot("Template Delete");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public void customReportSetup()
	{

		try {
			Thread.sleep(3000);
			function.clickUsingJavascript(reportLink, "Report Link");
			Thread.sleep(9000);
			function.clickUsingJavascript(customreportLink, "Custom ort Link");
			function.clickUsingJavascript(HRreportLink, "HR Report Link");
			function.clickUsingJavascript(createNewreportLink, "Create New Report Link");

			function.clickUsingJavascript(personalcb, "Personal Checkbox");
			function.clickUsingJavascript(jobcb, "Job Checkbox");
			function.clickUsingJavascript(additionaljobcb, "Additional Job Checkbox");
			function.clickUsingJavascript(familycb, "Family Checkbox");
			function.clickUsingJavascript(homeaddresscb, "Home Address Checkbox");
			function.clickUsingJavascript(mailingaddresscb, "Mailing Address checkbox");
			function.clickUsingJavascript(emergencycontactdetailscb, "Emergency Contact Details Checkbox");
			function.clickUsingJavascript(additionalinfocb, "Additional Information Checkbox");
			function.clickUsingJavascript(paymentMethodcb, "Payment Method Checkbox");
			function.clickUsingJavascript(previewreportbutton, "Preview Report button");


		} catch (Exception e) {
			e.printStackTrace();
		}	

	}

	public List<String> readrowData()
	{
		List<String> dataList=new ArrayList<String>();
		try {
			int rowCount=driver.findElements(By.xpath("//div[@class='ag-center-cols-container']/div")).size();


			for(int i=0;i<rowCount;i++)
			{
				int number=i+1;
				List<WebElement> columnCount=driver.findElements(By.xpath("//div[@class='ag-center-cols-container']/div["+number+"]/div"));	

				for(int j=0;j<columnCount.size();j++)
				{
					String data=columnCount.get(j).getText();

					if(!data.equals("") && !data.isEmpty())
					{
						dataList.add(data);
					}

				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dataList;
	}

	public void readcustomReportGridAndValidateData()
	{
		try {

			function.clickUsingJavascript(columnLink, "Column Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","HRColumnReport");

			int cinfoSize=map.get("CompanyInformation").size();

			List<List<String>> comanyinfoList=new ArrayList<List<String>>();
			for(int i=0;i<cinfoSize;i++)
			{
				if(!map.get("CompanyInformation").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("CompanyInformation").get(i), "Company Information");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					comanyinfoList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}



			int personalSize=map.get("Personal").size();

			List<List<String>> personalList=new ArrayList<List<String>>();
			for(int i=0;i<personalSize;i++)
			{
				if(!map.get("Personal").get(i).equals("NA"))
				{

					function.enterDataUsingwait(filtersearchinput, map.get("Personal").get(i), "Personal");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					personalList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}





			int paymentMethodize=map.get("PaymentMethod").size();

			List<List<String>> paymentMethodList=new ArrayList<List<String>>();
			for(int i=0;i<paymentMethodize;i++)
			{
				if(!map.get("PaymentMethod").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("PaymentMethod").get(i), "Payment Method");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					paymentMethodList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}






			int homeAddressSize=map.get("HomeAddress").size();

			List<List<String>> homeAddressList=new ArrayList<List<String>>();
			for(int i=0;i<homeAddressSize;i++)
			{
				if(!map.get("HomeAddress").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("HomeAddress").get(i), "Home Address");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					homeAddressList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}





			int jobSize=map.get("Job").size();

			List<List<String>> jobList=new ArrayList<List<String>>();
			for(int i=0;i<jobSize;i++)
			{
				if(!map.get("Job").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Job").get(i), "Job");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					jobList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}


			System.out.println(comanyinfoList);
			System.out.println(personalList);
			System.out.println(jobList);
			System.out.println(homeAddressList);
			System.out.println(paymentMethodList);

			System.out.println("********************************************************>>>>>>>");

			Map<String, List<String>> dataset=ExcelUtils.getCensusData("Employee_Census_VA");
			System.out.println(dataset);
			System.out.println("********************************************************>>>>>>>");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	@FindBy(xpath = "//a[contains(.,'Payroll Reports')]")
	public WebElement custompayrollreportLink;

	public void setupPayrollReportForZOHO()
	{




		try {

			Thread.sleep(9000);
			function.clickUsingJavascript(customreportLink, "Custom ort Link");
		
			function.clickUsingJavascript(createNewreportLink, "Create New Report Link");

			function.clickUsingJavascript(earningbreakdownLink, "Earning breakdown checkbox");
			function.clickUsingJavascript(includehoursratecb, "include hours Checkbox");
			function.clickUsingJavascript(deductionbreakdowncb, "deduction breakdown Checkbox");
			function.clickUsingJavascript(contributionbreakdowncb, "contribution breakdown Checkbox");
			function.clickUsingJavascript(employeetaxesbreakdowncb, "Employee Taxes Breakdown Checkbox");
			function.clickUsingJavascript(employertaxesbreakdowncb, "Employer Taxes Breakdown Checkbox");
			function.clickUsingJavascript(includetaxablewagescb, "Include Taxable Wages Checkbox");
			String monthstartDate=function.firstDateOfCurrentMonth();
			String monthEndDate=function.lastDateOfCurrentMonth();

			function.enterDataUsingwait(startdatetxtbox, monthstartDate, "start date "+monthstartDate+"");
			function.enterDataUsingwait(enddatetxtbox, monthEndDate, "End date "+monthEndDate+"");
			function.clickUsingJavascript(previewreportbutton, "Preview report button ");



		} catch (Exception e) {
			e.printStackTrace();
		}





	}
	public void setupPayrollReport()
	{




		try {

			Thread.sleep(3000);
			function.clickUsingJavascript(reportLink, "Report Link");
			Thread.sleep(9000);
			function.clickUsingJavascript(customreportLink, "Custom ort Link");
			function.clickUsingJavascript(custompayrollreportLink, "Payroll Reports Link");
			function.clickUsingJavascript(createNewreportLink, "Create New Report Link");

			function.clickUsingJavascript(earningbreakdownLink, "Earning breakdown checkbox");
			function.clickUsingJavascript(includehoursratecb, "include hours Checkbox");
			function.clickUsingJavascript(deductionbreakdowncb, "deduction breakdown Checkbox");
			function.clickUsingJavascript(contributionbreakdowncb, "contribution breakdown Checkbox");
			function.clickUsingJavascript(employeetaxesbreakdowncb, "Employee Taxes Breakdown Checkbox");
			function.clickUsingJavascript(employertaxesbreakdowncb, "Employer Taxes Breakdown Checkbox");
			function.clickUsingJavascript(includetaxablewagescb, "Include Taxable Wages Checkbox");

			function.enterDataUsingwait(startdatetxtbox, "01/01/2022", "start date 01/01/2022");
			function.enterDataUsingwait(enddatetxtbox, "12/30/2022", "End date 12/30/2022");
			function.clickUsingJavascript(previewreportbutton, "Preview report button ");



		} catch (Exception e) {
			// TODO: handle exception
		}





	}


	public void readpayrollcustomReportGridData()
	{
		try {

			function.clickUsingJavascript(columnLink, "Column Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","PayrollColumnReport");

			int cinfoSize=map.get("CompanyInformation").size();

			List<List<String>> comanyinfoList=new ArrayList<List<String>>();
			for(int i=0;i<cinfoSize;i++)
			{
				if(!map.get("CompanyInformation").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("CompanyInformation").get(i), "Company Information");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					comanyinfoList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}

			Map<String, List<String>> cmpinfomap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","CompanyInformation");

			List<List<String>> comanyinfoListbase=new ArrayList<List<String>>();
			comanyinfoListbase.add(cmpinfomap.get("Company Name"));
			comanyinfoListbase.add(cmpinfomap.get("Client ID"));
			comanyinfoListbase.add(cmpinfomap.get("FEIN"));

			function.compareListGridData(comanyinfoList, comanyinfoListbase, "Company Information");



			int personalSize=map.get("Personal").size();

			List<List<String>> personalList=new ArrayList<List<String>>();
			for(int i=0;i<personalSize;i++)
			{
				if(!map.get("Personal").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Personal").get(i), "Personal");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					personalList.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}

			Map<String, List<String>> personalmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Personal");

			List<List<String>> personalListbase=new ArrayList<List<String>>();
			personalListbase.add(personalmap.get("First Name"));
			personalListbase.add(personalmap.get("Last Name"));
			personalListbase.add(personalmap.get("Date Of Birth"));
			personalListbase.add(personalmap.get("Gender"));
			personalListbase.add(personalmap.get("SSN"));

			function.compareListGridData(personalList, personalListbase, "Personal");







			int contactinformationSize=map.get("ContactInformation").size();

			List<List<String>> contactinformationlist=new ArrayList<List<String>>();
			for(int i=0;i<contactinformationSize;i++)
			{
				if(!map.get("ContactInformation").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("ContactInformation").get(i), "ContactInformation");
					//WebElement continfocb=driver.findElement(By.xpath("//div[span[contains(text(),'Contact Information')]]/div/div/input/.."));
					function.clickUsingwait(continfocb, "");
					List<String> data=readrowData();
					contactinformationlist.add(data);
					function.clickUsingwait(continfocb, "");
				}
			}


			Map<String, List<String>> ContactInformationmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","ContactInformation");

			List<List<String>> ContactInformationListbase=new ArrayList<List<String>>();
			ContactInformationListbase.add(ContactInformationmap.get("Email"));
			ContactInformationListbase.add(ContactInformationmap.get("Address Line 1"));
			ContactInformationListbase.add(ContactInformationmap.get("Address Line 2"));
			ContactInformationListbase.add(ContactInformationmap.get("City"));
			ContactInformationListbase.add(ContactInformationmap.get("State"));
			ContactInformationListbase.add(ContactInformationmap.get("Zip Code"));

			function.compareListGridData(contactinformationlist, ContactInformationListbase, "ContactInformation");






			int jobinformationSize=map.get("JobInformation").size();

			List<List<String>> jobinformationlist=new ArrayList<List<String>>();
			for(int i=0;i<jobinformationSize;i++)
			{
				if(!map.get("JobInformation").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("JobInformation").get(i), "JobInformation");
					//WebElement jobinfocb=driver.findElement(By.xpath(""));

					function.clickUsingwait(jobinfocb, "");
					List<String> data=readrowData();
					jobinformationlist.add(data);
					function.clickUsingwait(jobinfocb, "");
				}
			}

			Map<String, List<String>> jobInformationmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","JobInformation");


			List<List<String>> jobInformationListbase=new ArrayList<List<String>>();
			jobInformationListbase.add(jobInformationmap.get("Employee ID"));
			jobInformationListbase.add(jobInformationmap.get("Date Of Hire"));
			jobInformationListbase.add(jobInformationmap.get("Employment Type I"));
			jobInformationListbase.add(jobInformationmap.get("Pay Type"));
			jobInformationListbase.add(jobInformationmap.get("Annula Salary"));
			jobInformationListbase.add(jobInformationmap.get("Status"));

			function.compareListGridData(jobinformationlist, jobInformationListbase, "JobInformation");







			int payrollInformationSize=map.get("payrollInformation").size();

			List<List<String>> payrollInformationlist=new ArrayList<List<String>>();
			for(int i=0;i<payrollInformationSize;i++)
			{
				if(!map.get("payrollInformation").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("payrollInformation").get(i), "payrollInformation");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					payrollInformationlist.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}



			Map<String, List<String>> payrollInformationmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","payrollInformation");


			List<List<String>> payrollInformationListbase=new ArrayList<List<String>>();
			payrollInformationListbase.add(payrollInformationmap.get("Payroll Work State"));
			payrollInformationListbase.add(payrollInformationmap.get("Payroll Home State"));
			payrollInformationListbase.add(payrollInformationmap.get("Payroll Type"));
			payrollInformationListbase.add(payrollInformationmap.get("Pay Frequency"));
			payrollInformationListbase.add(payrollInformationmap.get("Pay Period Start Date"));
			payrollInformationListbase.add(payrollInformationmap.get("Pay Period End Date"));
			payrollInformationListbase.add(payrollInformationmap.get("Pay Date"));
			payrollInformationListbase.add(payrollInformationmap.get("Payroll Number"));
			payrollInformationListbase.add(payrollInformationmap.get("Voucher Number"));
			payrollInformationListbase.add(payrollInformationmap.get("Payment Method"));
			payrollInformationListbase.add(payrollInformationmap.get("Payroll Status"));

			function.compareListGridData(payrollInformationlist, payrollInformationListbase, "payrollInformation");





			int earningsSize=map.get("Earnings").size();

			List<List<String>> earninglist=new ArrayList<List<String>>();
			for(int i=0;i<earningsSize;i++)
			{
				if(!map.get("Earnings").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Earnings").get(i), "Earnings");
					WebElement earningscb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Earnings").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(earningscb, "");
					List<String> data=readrowData();
					earninglist.add(data);
					WebElement earningscb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Earnings").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(earningscb2, "");
				}
			}


			Map<String, List<String>> earningsmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Earnings");


			List<List<String>> earningsListbase=new ArrayList<List<String>>();
			earningsListbase.add(earningsmap.get("Regular Wage | Primary Job Hours"));
			earningsListbase.add(earningsmap.get("Regular Wage | Primary Job Rate"));
			earningsListbase.add(earningsmap.get("Regular Wage | Primary Job Amount"));
			earningsListbase.add(earningsmap.get("Overtime | Primary Job Hours"));
			earningsListbase.add(earningsmap.get("Overtime | Primary Job Rate"));
			earningsListbase.add(earningsmap.get("Overtime | Primary Job Amount"));
			earningsListbase.add(earningsmap.get("Double Overtime | Primary Job Hours"));
			earningsListbase.add(earningsmap.get("Double Overtime | Primary Job Rate"));
			earningsListbase.add(earningsmap.get("Double Overtime | Primary Job Amount"));
			earningsListbase.add(earningsmap.get("Bonus Amount"));
			earningsListbase.add(earningsmap.get("Commision Amount"));
			earningsListbase.add(earningsmap.get("Expense reimbursement Amount"));
			earningsListbase.add(earningsmap.get("Group Term Life Insurance Amount"));
			earningsListbase.add(earningsmap.get("Incentive Pay Amount"));
			earningsListbase.add(earningsmap.get("Retro Pay Amount"));
			earningsListbase.add(earningsmap.get("Severance Amount"));
			earningsListbase.add(earningsmap.get("Sign On Bonus Amount"));
			earningsListbase.add(earningsmap.get("Waiver Subs Amount"));
			earningsListbase.add(earningsmap.get("Mileage reimbursement Amount"));
			earningsListbase.add(earningsmap.get("Other - Non taxable Amount"));
			earningsListbase.add(earningsmap.get("Gross Pay"));

			function.compareListGridData(earninglist, earningsListbase, "Earnings");








			int DeductionsSize=map.get("Deductions").size();

			List<List<String>> Deductionslist=new ArrayList<List<String>>();
			for(int i=0;i<DeductionsSize;i++)
			{
				if(!map.get("Deductions").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Deductions").get(i), "Deductions");
					function.clickUsingwait(deductionscb, "");
					List<String> data=readrowData();
					Deductionslist.add(data);
					function.clickUsingwait(deductionscb, "");
				}
			}



			Map<String, List<String>> deductionsmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Deductions");


			List<List<String>> deductionsListbase=new ArrayList<List<String>>();
			deductionsListbase.add(deductionsmap.get("Total"));

			function.compareListGridData(Deductionslist, deductionsListbase, "Deductions");












			int contributionsSize=map.get("Contributions").size();

			List<List<String>> contributionslist=new ArrayList<List<String>>();
			for(int i=0;i<contributionsSize;i++)
			{
				if(!map.get("Contributions").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Contributions").get(i), "Contributions");

					function.clickUsingwait(contributionscb, "");
					List<String> data=readrowData();
					contributionslist.add(data);
					function.clickUsingwait(contributionscb, "");
				}
			}




			Map<String, List<String>> contributionsmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Contributions");


			List<List<String>> contributionsListbase=new ArrayList<List<String>>();
			contributionsListbase.add(contributionsmap.get("Total"));

			function.compareListGridData(contributionslist, contributionsListbase, "Contributions");









			int federalIncomeTaxSize=map.get("Federal Income Tax").size();

			List<List<String>> federalIncomeTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<federalIncomeTaxSize;i++)
			{
				if(!map.get("Federal Income Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Federal Income Tax").get(i), "Federal Income Tax");

					function.clickUsingwait(fitcb, "");
					List<String> data=readrowData();
					federalIncomeTaxlist.add(data);
					function.clickUsingwait(fitcb, "");
				}
			}




			Map<String, List<String>> federalincometaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Federal Income Tax");


			List<List<String>> federalincometaxListbase=new ArrayList<List<String>>();
			federalincometaxListbase.add(federalincometaxmap.get("Taxable Wages"));
			federalincometaxListbase.add(federalincometaxmap.get("ER Amount"));

			function.compareListGridData(federalIncomeTaxlist, federalincometaxListbase, "Federal Income Tax");





			int fICASocialSecurityTaxSize=map.get("FICA Social Security Tax").size();

			List<List<String>> fICASocialSecurityTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<fICASocialSecurityTaxSize;i++)
			{
				if(!map.get("FICA Social Security Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("FICA Social Security Tax").get(i), "FICA Social Security Tax");

					function.clickUsingwait(ficasutataxcb, "");
					List<String> data=readrowData();
					fICASocialSecurityTaxlist.add(data);
					function.clickUsingwait(ficasutataxcb, "");
				}
			}






			Map<String, List<String>> ficasocialsecuritytaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","FICA Social Security Tax");


			List<List<String>> ficasocialsecuritytaxbase=new ArrayList<List<String>>();
			ficasocialsecuritytaxbase.add(ficasocialsecuritytaxmap.get("Taxable Wages"));
			ficasocialsecuritytaxbase.add(ficasocialsecuritytaxmap.get("ER Amount"));

			function.compareListGridData(fICASocialSecurityTaxlist, ficasocialsecuritytaxbase, "FICA Social Security Tax");






			int fICAMedicareTaxSize=map.get("FICA Medicare Tax").size();

			List<List<String>> fICAMedicareTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<fICAMedicareTaxSize;i++)
			{
				if(!map.get("FICA Medicare Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("FICA Medicare Tax").get(i), "FICA Medicare Tax");


					function.clickUsingwait(ficamedicaretaxcb, "");
					List<String> data=readrowData();
					fICAMedicareTaxlist.add(data);
					function.clickUsingwait(ficamedicaretaxcb, "");
				}
			}





			Map<String, List<String>> ficamedicaretaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","FICA Medicare Tax");


			List<List<String>> ficamedicaretaxbase=new ArrayList<List<String>>();
			ficamedicaretaxbase.add(ficamedicaretaxmap.get("Taxable Wages"));
			ficamedicaretaxbase.add(ficamedicaretaxmap.get("ER Amount"));

			function.compareListGridData(fICAMedicareTaxlist, ficamedicaretaxbase, "FICA Medicare Tax");









			int additionalMedicareTaxSize=map.get("Additional Medicare Tax").size();

			List<List<String>> additionalMedicareTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<additionalMedicareTaxSize;i++)
			{
				if(!map.get("Additional Medicare Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Additional Medicare Tax").get(i), "Additional Medicare Tax");

					function.clickUsingwait(additionalmedicaretaxcb, "");
					List<String> data=readrowData();
					additionalMedicareTaxlist.add(data);
					function.clickUsingwait(additionalmedicaretaxcb, "");
				}
			}



			Map<String, List<String>> additopnalmedicaretaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Additional Medicare Tax");


			List<List<String>> additionalmedicaretaxbase=new ArrayList<List<String>>();
			additionalmedicaretaxbase.add(additopnalmedicaretaxmap.get("Taxable Wages"));
			additionalmedicaretaxbase.add(additopnalmedicaretaxmap.get("ER Amount"));

			function.compareListGridData(additionalMedicareTaxlist, additionalmedicaretaxbase, "Additional Medicare Tax");






			int VAStateIncomeTaxSize=map.get("VA State Income Tax").size();

			List<List<String>> VAStateIncomeTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<VAStateIncomeTaxSize;i++)
			{
				if(!map.get("VA State Income Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("VA State Income Tax").get(i), "VA State Income Tax");
					function.scrollIntoElement(vasittaxcb, "");
					function.clickUsingwait(vasittaxcb, "");
					List<String> data=readrowData();
					VAStateIncomeTaxlist.add(data);
					function.clickUsingwait(vasittaxcb, "");
				}
			}




			Map<String, List<String>> vastateincometaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","VA State Income Tax");


			List<List<String>> vastateincometaxbase=new ArrayList<List<String>>();
			vastateincometaxbase.add(vastateincometaxmap.get("Taxable Wages"));
			vastateincometaxbase.add(vastateincometaxmap.get("ER Amount"));

			function.compareListGridData(VAStateIncomeTaxlist, vastateincometaxbase, "VA State Income Tax");





			int employeeTaxesSize=map.get("Employee Taxes").size();

			List<List<String>> employeeTaxeslist=new ArrayList<List<String>>();
			for(int i=0;i<employeeTaxesSize;i++)
			{
				if(!map.get("Employee Taxes").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Employee Taxes").get(i), "Employee Taxes");
					function.scrollIntoElement(eetaxescb, "");
					function.clickUsingwait(eetaxescb, "");
					List<String> data=readrowData();
					employeeTaxeslist.add(data);
					function.clickUsingwait(eetaxescb, "");
				}
			}




			Map<String, List<String>> eetaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Employee Taxes");


			List<List<String>> eetaxbase=new ArrayList<List<String>>();
			eetaxbase.add(eetaxmap.get("Total"));

			function.compareListGridData(employeeTaxeslist, eetaxbase, "Employee Taxes");




			int employerFICATaxSize=map.get("Employer FICA Tax").size();

			List<List<String>> employerFICATaxlist=new ArrayList<List<String>>();
			for(int i=0;i<employerFICATaxSize;i++)
			{
				if(!map.get("Employer FICA Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, "Employer FICA Tax", "Employer FICA Tax");
					Thread.sleep(7000);
					WebElement ficacb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Employer FICA Tax").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(ficacb, "");
					List<String> data=readrowData();
					employerFICATaxlist.add(data);
					WebElement ficacb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Employer FICA Tax").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(ficacb2, "");
				}
			}


			Map<String, List<String>> erficataxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Employer FICA Tax");


			List<List<String>> erficataxbase=new ArrayList<List<String>>();
			erficataxbase.add(erficataxmap.get("Taxable Wages"));
			erficataxbase.add(erficataxmap.get("ER Amount"));

			function.compareListGridData(employerFICATaxlist, erficataxbase, "Employer FICA Tax");





			int employerMedicareTaxSize=map.get("Employer Medicare Tax").size();

			List<List<String>> employerMedicareTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<employerMedicareTaxSize;i++)
			{
				if(!map.get("Employer Medicare Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput,"Employer Medicare Tax", "Employer Medicare Tax");
					Thread.sleep(7000);
					WebElement medicarecb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Employer Medicare Tax").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(medicarecb, "");
					List<String> data=readrowData();
					employerMedicareTaxlist.add(data);
					WebElement medicarecb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Employer Medicare Tax").get(i)+"')]]/div/div/input/.."));
					function.clickUsingwait(medicarecb2, "");
				}
			}



			Map<String, List<String>> ermedicaretaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Employer Medicare Tax");


			List<List<String>> ermedicaretaxbase=new ArrayList<List<String>>();
			ermedicaretaxbase.add(ermedicaretaxmap.get("Taxable Wages"));
			ermedicaretaxbase.add(ermedicaretaxmap.get("ER Amount"));

			function.compareListGridData(employerMedicareTaxlist, ermedicaretaxbase, "Employer Medicare Tax");




			int federalUnemploymentTaxSize=map.get("Federal Unemployment Tax").size();

			List<List<String>> federalUnemploymentTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<federalUnemploymentTaxSize;i++)
			{
				if(!map.get("Federal Unemployment Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, "Federal Unemployment Tax", "Federal Unemployment Tax");
					Thread.sleep(7000);
					WebElement futacb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Federal Unemployment Tax").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(futacb, "");
					List<String> data=readrowData();
					federalUnemploymentTaxlist.add(data);
					WebElement futacb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("Federal Unemployment Tax").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(futacb2, "");
				}
			}




			Map<String, List<String>> federalunemployementtaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Federal Unemployment Tax");


			List<List<String>> federalunemploymenttaxbase=new ArrayList<List<String>>();
			federalunemploymenttaxbase.add(federalunemployementtaxmap.get("Taxable Wages"));
			federalunemploymenttaxbase.add(federalunemployementtaxmap.get("ER Amount"));

			function.compareListGridData(federalUnemploymentTaxlist, federalunemploymenttaxbase, "Federal Unemployment Tax");




			int DCAdministrativeFundingTaxSize=map.get("DC Administrative Funding Tax").size();

			List<List<String>> DCAdministrativeFundingTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<DCAdministrativeFundingTaxSize;i++)
			{
				if(!map.get("DC Administrative Funding Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, "DC Administrative Funding Tax", "DC Administrative Funding Tax");
					Thread.sleep(7000);
					WebElement dcadministrativefundingcb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("DC Administrative Funding Tax").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(dcadministrativefundingcb, "");
					List<String> data=readrowData();
					DCAdministrativeFundingTaxlist.add(data);
					WebElement dcadministrativefundingcb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("DC Administrative Funding Tax").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(dcadministrativefundingcb2, "");
				}
			}


			Map<String, List<String>> dcadministrativefuntaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","DC Administrative Funding Tax");
			List<List<String>> dcadminstrativetaxbase=new ArrayList<List<String>>();
			dcadminstrativetaxbase.add(dcadministrativefuntaxmap.get("Taxable Wages"));
			dcadminstrativetaxbase.add(dcadministrativefuntaxmap.get("ER Amount"));

			function.compareListGridData(DCAdministrativeFundingTaxlist, dcadminstrativetaxbase, "DC Administrative Funding Tax");




			int DCPaidFamilyLeaveSize=map.get("DC Paid Family Leave").size();

			List<List<String>> DCPaidFamilyLeavelist=new ArrayList<List<String>>();
			for(int i=0;i<DCPaidFamilyLeaveSize;i++)
			{
				if(!map.get("DC Paid Family Leave").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput,"DC Paid Family Leave", "DC Paid Family Leave");
					Thread.sleep(7000);
					WebElement dcpaidleavecb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("DC Paid Family Leave").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(dcpaidleavecb, "");
					List<String> data=readrowData();
					DCPaidFamilyLeavelist.add(data);
					WebElement dcpaidleavecb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("DC Paid Family Leave").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(dcpaidleavecb2, "");
				}
			}


			Map<String, List<String>> dcpaidfailyleavetaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","DC Paid Family Leave");
			List<List<String>> dcpaidfamilyleavetaxbase=new ArrayList<List<String>>();
			dcpaidfamilyleavetaxbase.add(dcpaidfailyleavetaxmap.get("Taxable Wages"));
			dcpaidfamilyleavetaxbase.add(dcpaidfailyleavetaxmap.get("ER Amount"));

			function.compareListGridData(DCPaidFamilyLeavelist, dcpaidfamilyleavetaxbase, "DC Paid Family Leave");



			int DCStateUnemploymentTaxSize=map.get("DC State Unemployment Tax").size();

			List<List<String>> DCStateUnemploymentTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<DCStateUnemploymentTaxSize;i++)
			{
				if(!map.get("DC State Unemployment Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, "DC State Unemployment Tax", "DC State Unemployment Tax");
					Thread.sleep(7000);
					WebElement dcsutacb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("DC State Unemployment Tax").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(dcsutacb, "");
					List<String> data=readrowData();
					DCStateUnemploymentTaxlist.add(data);
					WebElement dcsutacb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("DC State Unemployment Tax").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(dcsutacb2, "");
				}
			}


			Map<String, List<String>> dcsutataxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","DC State Unemployment Tax");
			List<List<String>> dcsutataxbase=new ArrayList<List<String>>();
			dcsutataxbase.add(dcsutataxmap.get("Taxable Wages"));
			dcsutataxbase.add(dcsutataxmap.get("ER Amount"));

			function.compareListGridData(DCStateUnemploymentTaxlist, dcsutataxbase, "DC State Unemployment Tax");




			int VAStateUnemploymentTaxSize=map.get("VA State Unemployment Tax").size();

			List<List<String>> VAStateUnemploymentTaxlist=new ArrayList<List<String>>();
			for(int i=0;i<VAStateUnemploymentTaxSize;i++)
			{
				if(!map.get("VA State Unemployment Tax").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, "VA State Unemployment Tax", "VA State Unemployment Tax");
					Thread.sleep(7000);
					WebElement vasutacb=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("VA State Unemployment Tax").get(i)+"')]]/div/div/input/.."));


					function.clickUsingwait(vasutacb, "");
					List<String> data=readrowData();
					VAStateUnemploymentTaxlist.add(data);
					WebElement vasutacb2=driver.findElement(By.xpath("//div[span[starts-with(text(),'"+map.get("VA State Unemployment Tax").get(i)+"')]]/div/div/input/.."));

					function.clickUsingwait(vasutacb2, "");
				}
			}

			Map<String, List<String>> vasutataxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","VA State Unemployment Tax");
			List<List<String>> vasutataxbase=new ArrayList<List<String>>();
			vasutataxbase.add(vasutataxmap.get("Taxable Wages"));
			vasutataxbase.add(vasutataxmap.get("ER Amount"));

			function.compareListGridData(VAStateUnemploymentTaxlist, vasutataxbase, "VA State Unemployment Tax");




			int employerTaxesSize=map.get("Employer Taxes").size();

			List<List<String>> employerTaxeslist=new ArrayList<List<String>>();
			for(int i=0;i<employerTaxesSize;i++)
			{
				if(!map.get("Employer Taxes").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Employer Taxes").get(i), "Employer Taxes");

					function.scrollIntoElement(ertaxescb, "");

					function.clickUsingwait(ertaxescb, "");
					List<String> data=readrowData();
					employerTaxeslist.add(data);
					function.clickUsingwait(ertaxescb, "");
				}
			}



			Map<String, List<String>> ertaxmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Employer Taxes");
			List<List<String>> ertaxbase=new ArrayList<List<String>>();
			ertaxbase.add(ertaxmap.get("Total"));

			function.compareListGridData(employerTaxeslist, ertaxbase, "Employer Taxes");




			int netpaySize=map.get("Net Pay").size();

			List<List<String>> netpaylist=new ArrayList<List<String>>();
			for(int i=0;i<netpaySize;i++)
			{
				if(!map.get("Net Pay").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Net Pay").get(i), "Net Pay");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					netpaylist.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}


			Map<String, List<String>> netpaymap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Net Pay");
			List<List<String>> netpaybase=new ArrayList<List<String>>();
			netpaybase.add(netpaymap.get("Net Pay"));

			function.compareListGridData(netpaylist, netpaybase, "Net Pay");


			int bankDisbursementSize=map.get("Bank Disbursement").size();

			List<List<String>> bankDisbursementlist=new ArrayList<List<String>>();
			for(int i=0;i<bankDisbursementSize;i++)
			{
				if(!map.get("Bank Disbursement").get(i).equals("NA"))
				{
					function.enterDataUsingwait(filtersearchinput, map.get("Bank Disbursement").get(i), "Bank Disbursement");
					function.clickUsingwait(deselectallcolumnscb, "");
					List<String> data=readrowData();
					bankDisbursementlist.add(data);
					function.clickUsingwait(deselectallcolumnscb, "");
				}
			}

			Map<String, List<String>> bankdisbursementmap=ExcelUtils.getMultipleRowsFromExcel("HRCustomReport","Bank Disbursement");
			List<List<String>> bankdisbursementbase=new ArrayList<List<String>>();
			bankdisbursementbase.add(bankdisbursementmap.get("Bank 1 Account Number"));
			bankdisbursementbase.add(bankdisbursementmap.get("Bank 1 Amount"));

			function.compareListGridData(bankDisbursementlist, bankdisbursementbase, "Bank Disbursement");


			fetchstartAndEndDetails();
			setupPayrollReport();

			savePayrollReport();
			runPayrollReport();
			editPayrollReport();
			deletePayrollReport();







		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}


	@FindBy(xpath = "//button[contains(.,'Excel Export')]")
	public WebElement excelreportbutton;

	public void downloadExcelReport()
	{
		try {
			function.clickUsingJavascript(actionbutton, "Actions button");
			function.clickUsingJavascript(excelexportbutton, "Excel report button");
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "Payroll Report");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;

			Map<Integer, List<String>> actualmap=ExcelUtils.readxlsAllrowDataReport("Payroll Report_2022-11-22-18-06-02", "Payroll Report");
			Map<Integer, List<String>> expectedmap=ExcelUtils.readxlsAllrowDataReportwithoutPath(downloadFileFullPath, "Payroll Report");
			if(actualmap.equals(expectedmap))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Matching both  "+actualmap+"  --- "+expectedmap, ExtentColor.GREEN));

			}
			else
			{

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Difference found "+actualmap+"  --- "+expectedmap, ExtentColor.RED));

			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	public void DownloadsaveAndRunReport()
	{
		try {

			function.clickUsingJavascript(columnLink, "Column Link");
			function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");
			//function.clickUsingwait(deselectallcolumnscb, "Deselect All Link");
			downloadExcelReport();
			savePayrollReport();
			runPayrollReportForZOHO();
			System.out.println("********************************************************>>>>>>>");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	//Direct Deposit Detail report(JO payroll run kiya tha aana chahiye),Check payment detail report
	//deduction history,Payroll Allocation Report,Payroll COst Report,Payroll Register report 
	//Payroll Summary Report,Tax Summary
	
	@FindBy(xpath = "//a[contains(.,'Download')]")
	public WebElement downloadLink;
	public void downloadStatndardsReports()
	{
		
		String utcDate=ApplicationCommonFunction.getCurrentUtcTime();
		String monthstartDate=function.firstDateOfCurrentMonth();
		String monthenddate=function.lastDateOfCurrentMonth();
		
		try {
			
			PayrollReportDownloadWAPage page=PageFactory.initElements(driver, PayrollReportDownloadWAPage.class);
			function.moveToElement(reportLink, "");
			function.scrollIntoElement(reportLink, "");
			function.clickUsingJavascript(reportLink, "Report Link");
			Thread.sleep(9000);
			function.clickUsingwait(payrollreportLink, "Payroll report Link");
			Thread.sleep(7000);
			
			
			function.clickUsingJavascript(page.checkpaymentdeatilsreportlink, "Check Payment Details Report Link");			
			Thread.sleep(3000);
			function.clickUsingwait(page.selectpayrollarrowlink, "Select Payroll from dropdown");
			function.clickUsingwait(page.selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.clickUsingwait(page.selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			function.clickUsingwait(page.selectpayrollfrequencyarrowtxt, "Select Bi Weekly Payroll frequency from dropdown");
			function.enterDataUsingwait(page.fromdate_txtbox, monthstartDate, "Entered from Date "+monthstartDate+"");
			function.enterDataUsingwait(page.todate_txtbox, monthenddate, "Entered To Date "+monthenddate+"");			
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement checkPaymentdetailsLink=driver.findElement(By.xpath("(//tr[td[contains(.,'Check Payment Details Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots'])[1]"));
			function.isElementPresent(checkPaymentdetailsLink, "Check Payment Details Report Downloaded Sucessfully");
			function.clickUsingJavascript(checkPaymentdetailsLink, "check payment detail report link");
			function.clickUsingJavascript(downloadLink, "Download check payment detail report ");
			function.validatedownloadFile("Check Payment Details Report");
			
			function.clickUsingwait(page.deductionhistoryreportlink, "Deduction History Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(page.fromdate_txtbox, monthstartDate, "Entered from Date");
			function.enterDataUsingwait(page.todate_txtbox, monthenddate, "Entered To Date");
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement deductionhistoryrowtxt=driver.findElement(By.xpath("(//tr[td[contains(.,'Deduction History Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots'])[1]"));
			function.isElementPresent(deductionhistoryrowtxt, "Deduction History Report Downloaded Sucessfully");

			function.clickUsingJavascript(deductionhistoryrowtxt, "Deduction History Report  link");
			function.clickUsingJavascript(downloadLink, "Download Deduction History Report ");
			function.validatedownloadFile("Deduction History");
			
			function.clickUsingwait(page.directdepositdetailreportlink, "Direct Deposit Details Report Link");
			Thread.sleep(3000);
			
			function.clickUsingwait(page.selectpayrollarrowlink, "Select Payroll from dropdown");
			function.clickUsingwait(page.selectpayrollarrowtxt, "Select Regular Payroll from dropdown");
			function.clickUsingwait(page.selectpayrollfrequencyarrowlink,"Select Payroll frequency from dropdown");
			function.clickUsingwait(page.selectpayrollfrequencyarrowtxt, "Select Bi Weekly Payroll frequency from dropdown");
			
			function.enterDataUsingwait(page.fromdate_txtbox, monthstartDate, "Entered from Date");
			function.enterDataUsingwait(page.todate_txtbox, monthenddate, "Entered To Date");
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement directdepositrowtxt=driver.findElement(By.xpath("(//tr[td[contains(.,'Direct Deposit Details Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots'])[1]"));
			function.isElementPresent(directdepositrowtxt, "Direct Deposit Details  Report Downloaded Sucessfully");
			function.clickUsingJavascript(directdepositrowtxt, "Direct Deposit Details  link");
			function.clickUsingJavascript(downloadLink, "Download Direct Deposit Details  ");
			function.validatedownloadFile("Direct Deposit");
			
			
			function.clickUsingwait(page.payrollsummarylink, "Payroll Summary Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.selectpayrollcomponent_arrowLink, "select Payroll components  Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.selectAll_checkbox, "Select All checkbox");
			Thread.sleep(3000);
			function.clickUsingwait(page.multiselectasOfDateCriteria_arrowLink, "Please select As of Date Criteria  Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.selectAll_checkbox, "Select All checkbox");
			Thread.sleep(3000);
			function.enterDataUsingwait(page.dateofdate_txtbox, monthstartDate, "Entered from Date");
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement grouppayrollsummaryrowtxt=driver.findElement(By.xpath("(//tr[td[contains(.,'Payroll Summary')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots'])[1]"));
			function.isElementPresent(grouppayrollsummaryrowtxt, "Group Payroll Summary Report Downloaded Sucessfully");

			function.clickUsingJavascript(grouppayrollsummaryrowtxt, "Payroll Summary  link");
			function.clickUsingJavascript(downloadLink, "Download Payroll Summary report  ");
			function.validatedownloadFile("Payroll Summary");
			
			
			function.clickUsingwait(page.payrollallocationreportlink, "Payroll Allocation Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.selectAllocationcrieteriadd, "Payroll Slect Allocation Report arrow Link");
			function.clickUsingwait(page.byemployeetxt, "Select By Employee Value");
			function.enterDataUsingwait(page.fromdate_txtbox, monthstartDate, "Entered from Date");
			function.enterDataUsingwait(page.todate_txtbox, monthenddate, "Entered To Date");
			WebElement selecteearrow=driver.findElement(By.xpath("//select[@name='multiselectemployee']/following-sibling::div/button/div"));
			function.clickUsingwait(selecteearrow, "");
			WebElement eecb=driver.findElement(By.xpath("(//li[@class='ms-select-all']/label[contains(text(),'Select All')])[1]"));
			function.clickUsingwait(eecb, "checkbox for ER");
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollallocationrowtxt=driver.findElement(By.xpath("(//tr[td[contains(.,'Payroll Allocation Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots'])[1]"));
			function.isElementPresent(payrollallocationrowtxt, "Payroll Allocation Report Downloaded Sucessfully");

			function.clickUsingJavascript(payrollallocationrowtxt, "Payroll Allocation Report  link");
			function.clickUsingJavascript(downloadLink, "Download Payroll Allocation Report report  ");
			function.validatedownloadFile("Payroll Allocation");
			
			
			function.clickUsingwait(page.payrollcostreportlink, "Payroll Cost Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(page.calendartxt, "Select Calendar Year 2023 text");
			function.clickUsingwait(page.payrollyeararrowlink, "Select Payroll arrow Link");
			function.clickUsingwait(page.selectpayrollarrowtxt, "Select Payroll  Regular text");
			function.clickUsingwait(page.payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(page.payfrequencytxt, "Select Pay Frequency Bi Weekly");
			function.clickUsingwait(page.payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(page.payperiodtxt, "Select Pay Period first link");
			
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollcostrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Cost Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(payrollcostrowtxt, "Payroll Cost Report Downloaded Sucessfully");

			function.clickUsingJavascript(payrollcostrowtxt, "Payroll Cost Report  link");
			function.clickUsingJavascript(downloadLink, "Download Payroll Cost Report report  ");
			function.validatedownloadFile("Payroll Cost");
			
			function.clickUsingwait(page.payrollregisterreportlink, "Payroll Register Report Link");
			Thread.sleep(3000);
			function.clickUsingwait(page.selectreportformatarrowlink, "Select Report Format arrow Link");
			function.clickUsingwait(page.selectreportformattxt, "Select Report Format XLS text");
			function.clickUsingwait(page.calendararrowlink, "Select Calendar Year arrow Link");
			function.clickUsingwait(page.calendartxt, "Select Calendar Year 2021 text");
			function.clickUsingwait(page.payrollyeararrowlink, "Select Payroll arrow Link");
			function.clickUsingwait(page.payrollyeartxt, "Select Payroll  Regular text");
			function.clickUsingwait(page.payfrequencyarrowlink, "Select Pay Frequency arrow Link");
			function.clickUsingwait(page.payfrequencytxt, "Select Pay Frequency Bi Weekly");
			function.clickUsingwait(page.payperiodarrowlink, "Select Pay Period arrow Link");
			function.clickUsingwait(page.payperiodtxt, "Select Pay Period first link");
			
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement payrollregisterrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Payroll Register')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(payrollregisterrowtxt, "Payroll Register Report Downloaded Sucessfully");
			
			function.clickUsingJavascript(payrollregisterrowtxt, "Payroll Register Report  link");
			function.clickUsingJavascript(downloadLink, "Download Payroll Register Report report  ");
			function.validatedownloadFile("Payroll Register");
			
			
			function.clickUsingwait(page.taxeswithheldreportlink, "Tax Summary Report Link");
			Thread.sleep(3000);
			function.enterDataUsingwait(page.fromdate_txtbox, monthstartDate, "Entered from Date");
			function.enterDataUsingwait(page.todate_txtbox, monthenddate, "Entered To Date");
			function.clickUsingwait(page.runreportbtn, "Run Report Button");
			Thread.sleep(7000);
			WebElement taxwithheldrowtxt=driver.findElement(By.xpath("//tr[td[contains(.,'Tax Summary Report')]][td[contains(.,'Completed')]][td[contains(.,'"+utcDate+"')]]/td//button[@class='hc-three-dots']"));
			function.isElementPresent(taxwithheldrowtxt, "Taxes Withheld Report Downloaded Sucessfully");
			function.clickUsingJavascript(taxwithheldrowtxt, "Tax Summary Report  link");
			function.clickUsingJavascript(downloadLink, "Download Tax Summary Report  ");
			function.validatedownloadFile("Tax Summary");
			
			


		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
		
	}
	
	

}
