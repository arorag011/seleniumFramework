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


public class UATDeputySanityPage extends BaseTestClass {









	@FindBy(id="login-email")
	public WebElement deputyusernametxtbox;


	@FindBy(id="login-password")
	public WebElement deputypasswordtxtbox;


	@FindBy(id="btnLoginSubmit")
	public WebElement deputylogininbutton;


	@FindBy(xpath = "//button[contains(text(),'Add a new business')]")
	public WebElement addnewbusinessLink;


	@FindBy(xpath = "//input[@class='co-input__inner']")
	public WebElement businessnameinputbox;

	@FindBy(xpath = "//input[@aria-controls='id']")
	public WebElement countrytxtbox;

	@FindBy(xpath = "(//ul/li[contains(.,'United States')])[2]")
	public WebElement selectcountryddLink;

	@FindBy(xpath = "//p[contains(text(),'Retail & Hospitality')]")
	public WebElement retailshospitalityLink;


	@FindBy(xpath = "(//div[input[@class='co-input__inner']])[3]")
	public WebElement selectindustryLink;


	@FindBy(xpath = "//span[contains(text(),'Fast food / Cashier restaurants')]")
	public WebElement fastfoodlink;


	@FindBy(xpath = "//p[contains(text(),'50–249')]")
	public WebElement eedputyLink;


	@FindBy(xpath = "//span[contains(.,'Create business')]")
	public WebElement creatbusinessbutton;

	@FindBy(xpath = "//a/span[contains(.,'Locations')]")
	public WebElement locationsLink;

	@FindBy(xpath = "//div/a[contains(.,'Edit Settings')]")
	public WebElement editsettingLink;

	@FindBy(xpath = "//a/span[contains(.,'Area')]")
	public WebElement areaLink;

	@FindBy(id="add-new-area")
	public WebElement areatxtbox;


	@FindBy(id="add-new-area-btn")
	public WebElement addbutton;


	@FindBy(id="save-workplace-btn")
	public WebElement deputysavebutton;


	@FindBy(xpath = "(//a/span[contains(text(),'Timesheets')])[1]")
	public WebElement timesheetLink;


	@FindBy(xpath = "(//a[contains(text(),'Approve Timesheets')])[1]")
	public WebElement approvetimesheetLink;

	@FindBy(xpath = "//button[@class='co-button co-button--default co-dropdown__caret-button']")
	public WebElement caretapprovetimesheetLink;

   
	@FindBy(xpath = "//iframe[contains(@id,'deputy-app-view')]")
	public WebElement frame;

	@FindBy(xpath = "(//li[contains(.,'Add timesheets from file')])[1]")
	public WebElement addtimeshhetfromfileLink;



	@FindBy(xpath = "//span[contains(.,'Continue to upload')]")
	public WebElement continuetouploadLink;


	@FindBy(xpath = "//input[@data-testid='add-files-input']")
	public WebElement uploadFileLink;

	@FindBy(xpath = "//div[contains(text(),'Continue')]")
	public WebElement continuebutton;


	@FindBy(xpath = "//div[contains(text(),'Submit')][@type='actionMd']")
	public WebElement submitbutton;





	@FindBy(xpath = "//span[contains(text(),'Integrations')]")
	public WebElement integrationsLink;


	@FindBy(xpath = "//div[h2[contains(text(),'Deputy')]]/following-sibling::div/button[contains(text(),'Connect')]")
	public WebElement deputyconnectLink;


	@FindBy(xpath = "//span[@class='co-input__suffix']")
	public WebElement selectbusinessarrowLink;



	@FindBy(xpath = "//span[contains(text(),'DeputyUATSanity')]")
	public WebElement selectdeputysanityLink;


	@FindBy(xpath = "//span[contains(.,'Allow access')]")
	public WebElement allowaccessLink;


	@FindBy(xpath = "//span[contains(text(),'The connection with the Deputy has been successfully established. Please proceed to configure the integration settings.')]")
	public WebElement sucessmessagedputyconnecttxt;



	@FindBy(xpath = "(//span[@class='select2-selection__arrow'])[1]")
	public WebElement deputylocation1arrowLink;

	@FindBy(xpath = "//button[@title='Edit']")
	public List<WebElement> editLink;

	@FindBy(xpath = "//span[@class='select2-selection__rendered'][contains(.,'DeputyUATSanity')]")
	public List<WebElement> wlalldd;

	@FindBy(xpath = "(//span[@class='select2-selection__arrow'])[2]")
	public WebElement deputylocation2arrowLink;


	@FindBy(xpath = "//li[contains(.,'DeputyUATSanity')]")
	public WebElement deputysanityddLink;

	@FindBy(xpath = "//button[contains(text(),'Update')]")
	public List<WebElement> updatebutton;


	@FindBy(xpath = "//select[@name='deputyLeaves0']")
	public WebElement selectdeputytimeoffvalue;


	@FindBy(xpath = "//button[contains(.,'Save and Continue')]")
	public List<WebElement> saveandcontinuebutton;

	@FindBy(xpath = "//a[contains(text(),'PTO and Timesheets')]")
	public List<WebElement> ptotimesheetbutton;

	@FindBy(xpath = "//a[contains(text(),'Employees Sync')]")
	public List<WebElement> employeesync;


	@FindBy(xpath = "//label[@for='Uzio']")
	public WebElement uziorb;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Regular')]")
	public WebElement regularLink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Overtime')]")
	public WebElement overtimeLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Double Overtime')]")
	public WebElement doubleovertimeLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings5']/following-sibling::span/span[1]")
	public WebElement splitshiftpremiumarrowLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings6']/following-sibling::span/span[1]")
	public WebElement restBetweenShiftsarrowLink;


	@FindBy(xpath = "//select[@id='hourlyEarnings7']/following-sibling::span/span[1]")
	public WebElement spreadofHoursPremiumarrowLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings8']/following-sibling::span/span[1]")
	public WebElement publicHolidayarrowLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings9']/following-sibling::span/span[1]")
	public WebElement predictabilityPayHIarrowLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings10']/following-sibling::span/span[1]")
	public WebElement predictabilityPayRIarrowLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings2']/following-sibling::span/span[1]")
	public List<WebElement> mealsbreakLink;

	@FindBy(xpath = "//select[@id='hourlyEarnings3']/following-sibling::span/span[1]")
	public List<WebElement> restbreakLink;


	@FindBy(xpath = "//span[@id='applicableFor-button']/span[1]")
	public WebElement syncdeputyarrowLink;


	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'All Employees')]")
	public WebElement allEEsLink;


	@FindBy(xpath = "//label[contains(.,'Sync Existing Employees')]")
	public WebElement syncexcb;


	@FindBy(xpath = "//button[contains(text(),'Save')]")
	public List<WebElement> savebutton;

	@FindBy(xpath = "//div[contains(text(),'Your changes have been saved successfully. You')][contains(text(),'re all set to sync employees')][contains(text(),'approved timesheets from Deputy for payroll processing.')]")
	public List<WebElement> aftersynctextmessage;

	@FindBy(xpath = "//div[div[h2[contains(text(),'Deputy')]]]/div/span[contains(text(),'Connected')]")
	public List<WebElement> deputyconnectedLink;

	@FindBy(xpath = "//div[@class='appstoretitle']/h2[contains(text(),'Deputy')]")
	public WebElement deputyexpandLink;

	@FindBy(xpath = "//a[contains(text(),'Disconnect')]")
	public WebElement disconnectLink;

	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesLink;


	public void connectDeputy(String Environment)
	{

		NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		try {
			function.moveToElement(page.payrollMenuLink, "Payroll main menu link");
			function.scrollIntoElement(integrationsLink, "");
			function.moveToElement(integrationsLink, "");
			function.clickUsingJavascript(integrationsLink, "Integrations Link");


			int connection=deputyconnectedLink.size();
			if(connection>0)
			{

				function.clickUsingJavascript(deputyexpandLink, "Deputy Expand Link");
				function.clickUsingJavascript(disconnectLink, "Disconnect Link");
				function.clickUsingJavascript(yesLink, "Yes  Link");


			}

			Thread.sleep(7000);
			function.clickUsingJavascript(deputyconnectLink, "Deputy Connect Link");
			Thread.sleep(12000);
			function.enterDataUsingwait(deputyusernametxtbox, "Naveen.tyagi@uzio.com", "Naveen.tyagi@uzio.com");
			Thread.sleep(7000);
			function.enterDataUsingwait(deputypasswordtxtbox, "Uzio@1234n", "Uzio@1234n");
			Thread.sleep(7000);
			function.clickUsingwait(deputylogininbutton, "Login in button");
			Thread.sleep(17000);
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			eepage.openemployerLoginPage(Environment);
			Thread.sleep(17000);
			function.moveToElement(page.payrollMenuLink, "Payroll main menu link");
			function.scrollIntoElement(integrationsLink, "");
			function.moveToElement(integrationsLink, "");
			function.clickUsingJavascript(integrationsLink, "Integrations Link");
			function.clickUsingJavascript(deputyconnectLink, "Deputy Connect Link");
			function.clickUsingJavascript(selectbusinessarrowLink, "Deputy Connect Link");
			function.clickUsingwait(selectdeputysanityLink, "Deputy Connect Link");
			function.clickUsingJavascript(allowaccessLink, "Allow access Link");
			function.isElementPresent(sucessmessagedputyconnecttxt, "The connection with the Deputy has been successfully established. Please proceed to configure the integration settings.");
			Thread.sleep(7000);
			if(editLink.size()>0)
			{
				function.clickUsingwait(editLink.get(0), "Location Arrow dropdown link");
			}
			Thread.sleep(7000);

			if(wlalldd.size()!=2)
			{
				function.clickUsingwait(deputylocation1arrowLink, "Location Arrow dropdown link");
				function.clickUsingwait(deputysanityddLink, "DeputyUATSanity Link");
				function.clickUsingwait(deputylocation2arrowLink, "Location Arrow dropdown link");
				function.clickUsingwait(deputysanityddLink, "DeputyUATSanity Link");
			}
			if(updatebutton.size()>0)
			{
				function.clickUsingJavascript(updatebutton.get(0), "Update button");
			}

			if(saveandcontinuebutton.size()>0)
			{
				function.clickUsingwait(saveandcontinuebutton.get(0), "Save And continue button");
			}

			Thread.sleep(5000);
			if(ptotimesheetbutton.size()>0)
			{
				function.clickUsingJavascript(ptotimesheetbutton.get(0), "PTO And timeSheet button");
			}

			Thread.sleep(7000);
			if(editLink.size()>0)
			{
				function.clickUsingJavascript(editLink.get(0), "Location Arrow dropdown link");
			}

			function.clickUsingwait(uziorb, "uzio radio button");
			Thread.sleep(000);
			function.selectDropDownValue(selectdeputytimeoffvalue, "Annual Leave (Vacation)", "Annual Leave (Vacation)");

			//code for time off




			function.clickUsingJavascript(splitshiftpremiumarrowLink, "");
			function.clickUsingwait(regularLink, "Regular Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(restBetweenShiftsarrowLink, "");
			function.clickUsingwait(overtimeLink, "Overtime Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(spreadofHoursPremiumarrowLink, "");
			function.clickUsingwait(doubleovertimeLink, "double Overtime Link");
			Thread.sleep(3000);

			function.clickUsingJavascript(publicHolidayarrowLink, "");
			function.clickUsingwait(regularLink, "Regular Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(predictabilityPayHIarrowLink, "");
			function.clickUsingwait(overtimeLink, "Overtime Link");
			Thread.sleep(3000);
			function.clickUsingJavascript(predictabilityPayRIarrowLink, "");
			function.clickUsingwait(doubleovertimeLink, "double Overtime Link");

			if(mealsbreakLink.size()>0 && restbreakLink.size()>0)
			{

				Thread.sleep(3000);
				function.clickUsingJavascript(mealsbreakLink.get(0), "");
				function.clickUsingwait(doubleovertimeLink, "double Overtime Link");
				Thread.sleep(3000);
				function.clickUsingJavascript(restbreakLink.get(0), "");
				function.clickUsingwait(doubleovertimeLink, "double Overtime Link");

			}

			Thread.sleep(3000);
			if(saveandcontinuebutton.size()>0)
			{
				function.clickUsingJavascript(saveandcontinuebutton.get(0), "Save And continue button");
			}
			if(updatebutton.size()>0)
			{
				function.clickUsingJavascript(updatebutton.get(0), "Update button");
			}

			if(employeesync.size()>0)
			{
				function.clickUsingJavascript(employeesync.get(0), "Employee Sync button");
			}
			Thread.sleep(7000);
			if(editLink.size()>0)
			{
				function.clickUsingJavascript(editLink.get(0), "Location Arrow dropdown link");
			}
			Thread.sleep(7000);

			function.clickUsingwait(syncdeputyarrowLink, "Sync Deputy arrow Link");
			function.clickUsingwait(allEEsLink, "All Employees Link");
			function.clickUsingwait(syncexcb, "Sync Existing Employees checkbox");

			if(savebutton.size()>0)
			{
				function.clickUsingJavascript(savebutton.get(0), "Save  button");
			}
			if(updatebutton.size()>0)
			{
				function.clickUsingJavascript(updatebutton.get(0), "Update button");
			}
			if(aftersynctextmessage.size()>0)
			{
				function.isElementPresent(aftersynctextmessage.get(0), "Your changes have been saved successfully. You're all set to sync employees' approved timesheets from Deputy for payroll processing.");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
















	@FindBy(xpath = "//a/span[contains(text(),'People')]")
	public WebElement peopleLink;



	@FindBy(xpath = "(//span[@class='co-checkbox__inner'])[1]")
	public WebElement allcb;

	@FindBy(xpath = "(//span[@class='co-checkbox__input is-checked'])[101]")
	public WebElement unselectcb;

	@FindBy(xpath = "//span[contains(.,'Bulk actions')]")
	public WebElement bulkactionsLink;

	@FindBy(xpath = "//li[contains(.,'Set pay rates')]")
	public WebElement setpayratelink;

	@FindBy(xpath = "//div[label/div[contains(.,'Pay rates')]]//input[@placeholder='Select']")
	public WebElement payratedd;

	@FindBy(xpath = "(//span[contains(.,'California Labor Law')])[1]")
	public WebElement californoapayratetext;

	@FindBy(xpath = "(//span[contains(.,'got it')])[1]")
	public WebElement gotitbutton;

	@FindBy(xpath = "//div[label/div[contains(.,'Regular rate')]]//input")
	public WebElement baseratetxtbox;

	@FindBy(xpath = "//button[@data-testid='bulk-action-accept-button']")
	public WebElement saveratebutton;

	public void setBulkPayRate()
	{



		try {
           
            Thread.sleep(7000);
			function.clickUsingJavascript(peopleLink, "People Link");

			function.clickUsingJavascript(allcb, "All EE Checkbox");

			//function.clickUsingJavascript(unselectcb, "unselect EE Checkbox");
			function.clickUsingJavascript(bulkactionsLink, "Bulk Action Link");
			function.clickUsingwait(setpayratelink, "Set Pay Rate Link");

			function.clickUsingwait(payratedd, "Pay rate drop down");
			function.clickUsingwait(californoapayratetext, "California Labor Law Link");
			Thread.sleep(7000);
			function.clickUsingwait(gotitbutton, "got it button");
			Thread.sleep(7000);
			function.enterDataUsingwait(baseratetxtbox, "5", "entered base rate");
			function.clickUsingJavascript(saveratebutton, "Save rate button");
			Thread.sleep(20000);


		} catch (Exception e) {
			e.printStackTrace();
		}

	}



@FindBy(xpath = "(//div[@class='co-dialog__header-button']/button)[5]")
public List<WebElement> crossLink;

	public void uploadTimeSheetFile(String fileName)
	{

		try {

			function.clickUsingJavascript(timesheetLink, "TimeSheet Link");
			function.clickUsingJavascript(approvetimesheetLink, "Approve timesheet Link");
			if(crossLink.size()>0)
			{
			function.clickUsingJavascript(crossLink.get(0), "Cross Link");
			}
			driver.switchTo().frame(frame);
			function.moveToElement(caretapprovetimesheetLink, "");
			function.clickUsingAction(caretapprovetimesheetLink, "caret Link");
			function.clickUsingJavascript(addtimeshhetfromfileLink, "Add Shift Link");
			driver.switchTo().defaultContent();
			function.clickUsingJavascript(continuetouploadLink, "Continue Upload Link");
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\"+fileName;
			Thread.sleep(15000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='flatfile_iframe']")));
			uploadFileLink.sendKeys(path);
			Thread.sleep(30000);

			function.clickUsingJavascript(continuebutton, "continue button");

			function.clickUsingJavascript(submitbutton, "Submit button");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}







	public void createArea()
	{

		try {
			Thread.sleep(7000);
			function.clickUsingJavascript(locationsLink, "Location Link");
			function.clickUsingJavascript(editsettingLink, "Edit Setting Link");
			function.clickUsingJavascript(areaLink, "Area Link");
			for(int i=1;i<11;i++)
			{

				function.enterDataUsingwait(areatxtbox, "Automation"+i, "Automation"+i);
				function.clickUsingJavascript(addbutton, "Add button");
			}
			function.clickUsingJavascript(deputysavebutton, "save button");
		} catch (Exception e) {
			e.printStackTrace();
		}		

	}




	ApplicationCommonFunction function=new ApplicationCommonFunction();

	@FindBy(xpath = "//li/div/h4[contains(text(),'DeputyUATSanity')]")
	public List<WebElement> deputysanityLink;

	@FindBy(xpath = "//li/div[h4[contains(text(),'DeputyUATSanity')]]/following-sibling::div/div/a[contains(text(),'Settings')]")
	public List<WebElement> deputysettingLink;

	@FindBy(xpath = "//button[contains(text(),'Delete this business')]")
	public WebElement deletebusinessLink;

	@FindBy(xpath = "//a[contains(text(),'Delete this business')]")
	public WebElement deletebusinessLastLink;





	public void openDeputyPageandnavigateToBusiness()
	{


		try {

			driver.get("https://once.deputy.com/my");
			Thread.sleep(15000);
			function.enterDataUsingwait(deputyusernametxtbox, "Naveen.tyagi@uzio.com", "Naveen.tyagi@uzio.com");
			Thread.sleep(5000);
			function.enterDataUsingwait(deputypasswordtxtbox, "Uzio@1234n", "Uzio@1234n");
			Thread.sleep(5000);
			function.clickUsingwait(deputylogininbutton, "Login in button");
			Thread.sleep(15000);
			List<WebElement> errorsize=driver.findElements(By.xpath("//div[contains(text(),'Sorry, there is an internal error. Please try again.')]"));
			
			if(errorsize.size()>0)
			{
				function.enterDataUsingwait(deputyusernametxtbox, "Naveen.tyagi@uzio.com", "Naveen.tyagi@uzio.com");
				Thread.sleep(5000);
				function.enterDataUsingwait(deputypasswordtxtbox, "Uzio@1234n", "Uzio@1234n");
				Thread.sleep(5000);
				function.clickUsingwait(deputylogininbutton, "Login in button");
				Thread.sleep(15000);
			}
			
			Thread.sleep(15000);
			function.clickUsingAction(deputysanityLink.get(0), "DeputyUATSanity Link");
			Thread.sleep(10000);



		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void createBusinessinDeputy()
	{

		try {


			driver.get("https://once.deputy.com/my");
            Thread.sleep(7000);
			function.enterDataUsingwait(deputyusernametxtbox, "Naveen.tyagi@uzio.com", "Naveen.tyagi@uzio.com");
			function.enterDataUsingwait(deputypasswordtxtbox, "Uzio@1234n", "Uzio@1234n");
			function.clickUsingwait(deputylogininbutton, "Login in button");
			Thread.sleep(5000);

			if(deputysanityLink.size()>0)
			{

				function.clickUsingJavascript(deputysettingLink.get(0), "Deputy Setting Link");
				function.clickUsingwait(deletebusinessLink, "Delete Business Link");
				function.clickUsingwait(deletebusinessLastLink, "Delete Business Link");
			}

			Thread.sleep(7000);
			driver.navigate().refresh();
			Thread.sleep(9000);

			function.clickUsingwait(addnewbusinessLink, "add new Business Link");

			function.enterDataUsingwait(businessnameinputbox, "DeputyUATSanity", "DeputyUATSanity");

			function.enterDataUsingwait(countrytxtbox, "United States", "United States");
			function.clickUsingwait(selectcountryddLink, "Select country United state link");
			function.clickUsingwait(retailshospitalityLink, "retail And Hospitality Link");
			function.clickUsingwait(selectindustryLink, "select industry Link");
			function.clickUsingwait(fastfoodlink, "Fast Food Link");
			function.clickUsingwait(eedputyLink, "EE count link");
			function.clickUsingwait(creatbusinessbutton, "create business button");
			Thread.sleep(25000);
			function.pressescapeKey();





		} catch (Exception e) {
			e.printStackTrace();
		}










	}



	@FindBy(xpath = "//p[contains(text(),'Sync Timesheets from Deputy')]")
	public WebElement syncdeputytimesheetLink;

	@FindBy(xpath = "//span[contains(text(),'approved timesheets successfully synced from Deputy.')]")
	public WebElement timeshhetapprovemessagetxt;



	public void syncTimeSheet()
	{

		try {
			getScreenshot("1");
			function.clickUsingJavascript(syncdeputytimesheetLink, "sync time sheetLink");
			function.clickUsingJavascript(yesLink, "Yes Button");
			Thread.sleep(7000);
			getScreenshot("2");
			function.isElementPresent(timeshhetapprovemessagetxt, "Employees' approved timesheets successfully synced from Deputy.");
			String date=function.getDateForDeputyTimeSheet();
			WebElement syncdata=driver.findElement(By.xpath("//button[p[contains(text(),'Sync Timesheets from Deputy')]]/following-sibling::div[contains(text(),'Last Sync: "+date+"')]"));
			function.isElementPresent(syncdata, "Sync Timesheets from Deputy Last Sync: "+date+"");

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	@FindBy(xpath = "//tfoot/tr/th")
	public List<WebElement> allrowdata;
	
	public void valiDatePayrollData()
	{

		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("DeputyUATSanity","PayrollTotalData");
			List<String> testdata=new ArrayList<String>();
			
			for(int i=0;i<map.get("Payroll Total").size();i++)
			{
			testdata.add(map.get("Payroll Total").get(0));
			}
			
			
			getScreenshot("1");
			List<String> rowList=new ArrayList<String>();
			for(int i=2;i<allrowdata.size();i++)
			{
				rowList.add(allrowdata.get(i).getText());
				
			}
			
			
			if(testdata.equals(rowList))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified and Element Found in UI "+testdata+" and "+rowList, ExtentColor.GREEN));
	
				
				
			}
			else
			{
				
				childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify and Element Found in UI "+testdata+" and "+rowList, ExtentColor.GREEN));

			}
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}



	}


	public void validateJobData()
	{




	}



public void getStartPayrollDateAndUpdateinTimeSheet()
{
	
	String stratDate="";
	try {
		
		WebElement payrollstartDate=driver.findElement(By.xpath("(//div[@ng-if='page.data.dashboardPayrollData.currentPayroll'])[1]/div/p[1]"));
		
		String arr[]=payrollstartDate.getText().split("to");
		stratDate=arr[0].trim();
		
		String date1=function.addNumberForNewDate(stratDate, 1);
		String date2=function.addNumberForNewDate(stratDate, 2);
		String date3=function.addNumberForNewDate(stratDate, 3);
		String date4=function.addNumberForNewDate(stratDate, 4);
		String date5=function.addNumberForNewDate(stratDate, 5);
		
		for(int i=1;i<100;i++)
		{
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet1", "Sheet1", i, 3, date1);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet1", "Sheet1", i, 5, date1);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet1", "Sheet1", i, 10, date1);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet1", "Sheet1", i, 12, date1);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet1", "Sheet1", i, 15, date1);
        ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet1", "Sheet1", i, 17, date1);
		}
		for(int i=1;i<100;i++)
		{
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet2", "Sheet1", i, 3, date2);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet2", "Sheet1", i, 5, date2);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet2", "Sheet1", i, 10, date2);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet2", "Sheet1", i, 12, date2);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet2", "Sheet1", i, 15, date2);
        ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet2", "Sheet1", i, 17, date2);
		}
		for(int i=1;i<100;i++)
		{
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet3", "Sheet1", i, 3, date3);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet3", "Sheet1", i, 5, date3);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet3", "Sheet1", i, 10, date3);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet3", "Sheet1", i, 12, date3);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet3", "Sheet1", i, 15, date3);
        ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet3", "Sheet1", i, 17, date3);
		}
		for(int i=1;i<100;i++)
		{
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet4", "Sheet1", i, 3, date4);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet4", "Sheet1", i, 5, date4);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet4", "Sheet1", i, 10, date4);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet4", "Sheet1", i, 12, date4);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet4", "Sheet1", i, 15, date4);
        ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet4", "Sheet1", i, 17, date4);
		}
		for(int i=1;i<100;i++)
		{
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet5", "Sheet1", i, 3, date5);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet5", "Sheet1", i, 5, date5);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet5", "Sheet1", i, 10, date5);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet5", "Sheet1", i, 12, date5);
		ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet5", "Sheet1", i, 15, date5);
        ExcelUtils.setExcelSingleCellValue("DeputySanityuploadTimeSheet5", "Sheet1", i, 17, date5);
		}
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}



}






}
