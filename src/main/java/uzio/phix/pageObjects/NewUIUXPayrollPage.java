package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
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


public class NewUIUXPayrollPage extends BaseTestClass {

	
	public static String payDate="";
	@FindBy(xpath = "(//label[contains(text(),'Applied For')])[1]")
	public WebElement applied1forcb;

	@FindBy(xpath = "(//label[contains(text(),'Applied For')])[2]")
	public WebElement applied2forcb;

	@FindBy(xpath = "(//label[contains(text(),'Applied For')])[3]")
	public WebElement applied3forcb;


	@FindBy(xpath = "//a[span[contains(text(),'Payroll')]]")
	public WebElement payrollMenuLink;

	@FindBy(xpath = "//a[span[contains(.,'Projects and Jobs')]]")
	public WebElement projectandjobsLink;

	@FindBy(xpath = "//a[starts-with(text(),'Jobs')]")
	public WebElement jobsLink;

	@FindBy(xpath = "//a[contains(.,'Payroll Dashboard')]")
	public WebElement payrolldashboardLink;

	@FindBy(xpath = "//a/span[contains(text(),'Payroll')]")
	public WebElement payrollmainMenuLink;

	@FindBy(xpath = "//a[starts-with(text(),'Payroll Setup')]")
	public WebElement payrollsetUpLink;
	
	@FindBy(xpath = "//span[@class='icn-payroll']")
	public WebElement payrolliconimage;
	
	@FindBy(xpath = "(//div[strong[contains(text(),'Pay Date')]])[2]/following-sibling::div")
	public List<WebElement> payDateLink;

	@FindBy(xpath = "//a[starts-with(text(),'Company Deductions')]")
	public WebElement companydeuctionLink;

	@FindBy(xpath = "//a[starts-with(text(),'Company Contribution')]")
	public WebElement companycontributionLink;

	@FindBy(xpath = "//a[starts-with(text(),'Company Earning')]")
	public WebElement companyearningLink;


	@FindBy(xpath = "//a[contains(.,'Regular Payroll Summary')]")
	public WebElement regularpayrollSummaryLink;
	@FindBy(xpath = "//div[@ref='eIconWrapper']/span")
	public WebElement columnlink;

	@FindBy(xpath = "//input[@aria-label='Toggle Select All Columns']/..")
	public WebElement selectallcolumnlink;

	@FindBy(xpath = "//input[@aria-label='Filter Columns Input']")
	public WebElement filtercolumnsearchinputbox;

	@FindBy(xpath = "//input[@aria-label='Press Space to toggle all rows selection (unchecked)']/..")
	public WebElement selectalleecb;
	
	@FindBy(xpath = "//button[contains(.,'Resume   Special Payroll')]")
	public WebElement resumespecialPayroll;


	@FindBy(xpath = "//div[@ref='cbSelect']/div[@ref='eWrapper']/input[@ref='eInput']")
	public WebElement columncb;

	@FindBy(xpath = "//div[span[starts-with(text(),'Overtime (Hours)')]]/div/div/input/..")
	public WebElement overtimehourscb;

	@FindBy(xpath = "//input[@class='customabc']")
	public WebElement datacb;

	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continuebutton;

	@FindBy(xpath = "//img[contains(@src,'employer')]")
	public WebElement homepageLink;

	@FindBy(xpath = "//button[contains(.,'OK,Got it')]")
	public WebElement gotitbutton;

	@FindBy(xpath = "//button[contains(text(),'Process Payroll Normally')]")
	public WebElement processpayrollnormallytbutton;

	@FindBy(xpath = "//input[@aria-label='Press Space to toggle all rows selection (checked)']/..")
	public WebElement deselectalleenamecb;

	@FindBy(xpath = "(//input[@aria-label='Press Space to toggle row selection (unchecked)']/..)[3]")
	public WebElement adameecb;

	@FindBy(xpath = "//button[@ng-click='selectSupplementalWages()']")
	public WebElement dollorSymbolBtn;

	@FindBy(xpath = "//label[@class='customCheckBox grayText ng-binding'][contains(.,'Flag Flat')]")
	public WebElement flagflatCb;

	@FindBy(xpath = "//label[@class='customCheckBox grayText ng-binding'][contains(.,'Flag Hour')]")
	public WebElement flagHourCb;

	@FindBy(xpath = "//a[contains(.,'Payroll History')]")
	public WebElement payrollhistorybutton;

	@FindBy(xpath = "//a[contains(.,'Manage and Pay Contractors')]")
	public WebElement managepaycontractorsLink;

	@FindBy(xpath = "//p[contains(text(),'Payroll Data Import')]")
	public WebElement payrolldataimportLink;

	@FindBy(xpath = "//p/a[contains(text(),'Template.')]")
	public WebElement templatedownloadLink;


	@FindBy(xpath = "//input[@name='document']")
	public WebElement browsefilebutton;

	@FindBy(xpath = "//button[contains(text(),'Upload')]")
	public WebElement uploadFilebutton;


	public void uploadEarningTemplate(String enviorenment)
	{

		try {
			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
			function.clickUsingJavascript(payrolldataimportLink, "Payroll Data Import Link");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(templatedownloadLink, "Template. Link");
			ApplicationCommonFunction.waitForElement(15);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "Employee_Payroll");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",4, 23, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",5, 23, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",6, 23, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",7, 23, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",8, 23, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",9, 23, "100");
			ApplicationCommonFunction.waitForElement(5);
			browsefilebutton.sendKeys(downloadFileFullPath);
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(uploadFilebutton, " upload button");	
			ApplicationCommonFunction.waitForElement(6);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void uploadEarningTemplateForUAT(String enviorenment)
	{

		try {
			Reusables com=new Reusables();
			com.cleanDirecctory("downloadFolder");
			function.clickUsingJavascript(payrolldataimportLink, "Payroll Data Import Link");
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(templatedownloadLink, "Template. Link");
			ApplicationCommonFunction.waitForElement(15);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "Employee_Payroll");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",4, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",5, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",6, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",7, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",8, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",9, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",10, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",11, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",12, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",13, 19, "100");
			ExcelUtils.setExcelSinglTemplateeCellValue(downloadFileFullPath, "Employee Earnings",14, 19, "100");

			ApplicationCommonFunction.waitForElement(5);
			browsefilebutton.sendKeys(downloadFileFullPath);
			ApplicationCommonFunction.waitForElement(5);
			function.clickUsingJavascript(uploadFilebutton, " upload button");	
			ApplicationCommonFunction.waitForElement(5);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	ApplicationCommonFunction function =new ApplicationCommonFunction();

	public void payrollDashboard()  {
		ApplicationCommonFunction.waitForElement(15);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrollmainMenuLink, "Payroll Dashboard menu link");
		function.clickUsingJavascript(payrolldashboardLink, "Payroll Dashboard menu link");
		ApplicationCommonFunction.waitForElement(9);
		if(payDateLink.size()>0)
		{
			
			payDate=payDateLink.get(0).getText();
		}
	}

	public void clickonpayrollDashboardonly()  {
		ApplicationCommonFunction.waitForElement(15);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrolldashboardLink, "Payroll Dashboard menu link");
		ApplicationCommonFunction.waitForElement(9);
	}



	public void clickonProjectAndJOb()  {
		ApplicationCommonFunction.waitForElement(15);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(projectandjobsLink, "Project And JObs link");
		function.clickUsingJavascript(projectandjobsLink, "Project And JObs link");
		ApplicationCommonFunction.waitForElement(9);
		function.clickUsingJavascript(jobsLink, "JObs link");
	}

	public void payrollHistory()  {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrollhistorybutton, "Payroll Dashboard menu link");
		ApplicationCommonFunction.waitForElement(9);
	}


	public void manageAndPayContractors() {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrollmainMenuLink, "Payroll Dashboard menu link");
		function.clickUsingJavascript(managepaycontractorsLink, "Manage And Pay Contractors link");
		ApplicationCommonFunction.waitForElement(9);
	}


	public void payrollSetup()  {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.clickUsingJavascript(payrollmainMenuLink, "Payroll Dashboard menu link");
		function.clickUsingJavascript(payrollsetUpLink, "Payroll Setup link");
		ApplicationCommonFunction.waitForElement(9);
	}

	public void payrollSetupLinkOnly() {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrolldashboardLink, "Payroll setup  link");
		function.clickUsingJavascript(payrollsetUpLink, "Payroll Dashboard menu link");
		function.clickUsingJavascript(payrollsetUpLink, "Payroll setup link");
		ApplicationCommonFunction.waitForElement(9);
	}

	public void clickonpayrollSetup()  {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrolldashboardLink, "Payroll setup  link");
		function.clickUsingJavascript(payrollsetUpLink, "Payroll setup link");
		ApplicationCommonFunction.waitForElement(9);
	}

	public void clickOnpayrollSetupLink() {

		ApplicationCommonFunction.waitForElement(7);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		WebElement ele=driver.findElement(By.xpath("//a[span[contains(.,'Payroll')]]/span[1]"));
		function.moveToElement(ele, "Payroll Dashboard menu link");
		function.moveToElement(payrollsetUpLink, "Payroll Dashboard menu link");
		function.clickUsingJavascript(payrollsetUpLink, "Payroll setup link");
		ApplicationCommonFunction.waitForElement(9);
	}

	public void payrollSetupDraftOnly()  {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.moveToElement(payrollsetUpLink, "Payroll setup link");
		function.clickUsingJavascript(payrollsetUpLink, "Payroll setup link");
		ApplicationCommonFunction.waitForElement(9);
	}
	public void mouseoverpayrollSetup()  {
		ApplicationCommonFunction.waitForElement(5);
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		function.moveToElement(payrollMenuLink, "Payroll main menu link");
		function.moveToElement(payrollsetUpLink, "Payroll setup link");
	}
	public void clickOnCompanyEarning()
	{

		try {
			ApplicationCommonFunction.waitForElement(5);
			WebElement glink=driver.findElement(By.xpath("//a[contains(text(),'Company Earnings')]"));
			function.scrollIntoElement(glink, "");
			function.clickUsingJavascript(companyearningLink, "Company Earning Link");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void clickOnCompanyDeduction()
	{

		function.clickUsingJavascript(companydeuctionLink, "Company Deduction Link");
	}

	public void clickOnCompanyContribution()
	{

		function.clickUsingJavascript(companycontributionLink, "Company Earning Link");
	}


	public void clickOnRegularPayrollSummary()
	{
		try {

			function.clickUsingJavascript(regularpayrollSummaryLink, "Regular Summary Link");
             ApplicationCommonFunction.waitForElement(10);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@FindBy(xpath = "//a[contains(text(),'Regular Pay Details')]")
	public WebElement regularpaydetailsLink;

	@FindBy(xpath = "//ul[@class='breadcrumbs']/li/a[contains(text(),'Payroll Dashboard')]")
	public WebElement payrollbreadcrumbLink;

	public void reachPayrollDashboard()
	{
		try {

			function.clickUsingJavascript(regularpaydetailsLink, "Regular Summary Link");
			ApplicationCommonFunction.waitForElement(7);	
			function.clickUsingJavascript(payrollbreadcrumbLink, "payroll dashboard Link");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void payrolldashboardLinkOnly()
	{

		try {
			function.moveToElement(payrolldashboardLink, "Payroll Dashboard menu link");
			function.clickUsingJavascript(payrolldashboardLink, "Payroll Dashboard menu link");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void mouseOverOnPayrollSetup()
	{

		try {
			 ApplicationCommonFunction.waitForElement(5);
			function.moveToElement(payrollMenuLink, "Payroll main menu link");
			function.clickUsingJavascript(payrollsetUpLink, "Payroll Set up link");
            ApplicationCommonFunction.waitForElement(10);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void clickonHomePage()
	{

		try {
			function.clickUsingJavascript(homepageLink, "Home Page Link");
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}



	public void clickGotItButton()
	{
		try {
			ApplicationCommonFunction.waitForElement(10);
			int size= driver.findElements(By.xpath("//button[contains(.,'OK,Got it')]")).size();
			if(size>0)
			{
				function.clickUsingJavascript(gotitbutton, "Got it button");
				ApplicationCommonFunction.waitForElement(10);
			}

			int processpayrollsize= driver.findElements(By.xpath("//button[contains(text(),'Process Payroll Normally')]")).size();
			if(processpayrollsize>0)
			{
				function.clickUsingJavascript(processpayrollnormallytbutton, "Process payroll Normally button");
				ApplicationCommonFunction.waitForElement(10);
			}


		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}



	public Map<Integer, List<String>> readgridEarningUiData()
	{
		Map<Integer, List<String>> gridMap=new LinkedHashMap<Integer, List<String>>();
		Map<Integer, List<String>> maingridMap=new LinkedHashMap<Integer, List<String>>();
		try {

			function.clickUsingJavascript(columnlink, "column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			int count=0;
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("AllPayrollGrid","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				ApplicationCommonFunction.waitForElement(3);
				WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));
				function.clickUsingwait(columndatacb, "");


				for(int i=1;i<2;i++)
				{

					List<WebElement> columncount=driver.findElements(By.xpath("//div[@ref='eRightContainer' or @ref='eCenterContainer']/div/div"));
					List<String> list=new ArrayList<String>();
					for(int j=0;j<columncount.size();j++)
					{
						list.add(columncount.get(j).getText().toString());

					}
					gridMap.put(count+1, list);
					ApplicationCommonFunction.waitForElement(3);
					WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					function.clickUsingwait(deselectcolumndatacb, "");

					count++;
				}
			}

			List<WebElement> eedata=driver.findElements(By.xpath("//div[@ref='eLeftContainer']//span/span/span"));
			List<String> eelist=new ArrayList<String>();
			for(int i=0;i<eedata.size();i++)
			{
				eelist.add(eedata.get(i).getText());

			}
			gridMap.put(count+1, eelist);
			filtercolumnsearchinputbox.clear();





			List<String> ee1=new ArrayList<String>();
			List<String> ee2=new ArrayList<String>();
			List<String> ee3=new ArrayList<String>();
			List<String> ee4=new ArrayList<String>();
			List<String> ee5=new ArrayList<String>();

			Iterator <Integer> it = gridMap.keySet().iterator();       
			while(it.hasNext())  
			{  
				int key=(int)it.next();  

				for(int i=0;i<1;i++)
				{
					ee1.add(gridMap.get(key).get(0));
					ee2.add(gridMap.get(key).get(1));
					ee3.add(gridMap.get(key).get(2));
					ee4.add(gridMap.get(key).get(3));
					ee5.add(gridMap.get(key).get(4));
				}
			}  
			maingridMap.put(1, ee1);
			maingridMap.put(2, ee2);
			maingridMap.put(3, ee3);
			maingridMap.put(4, ee4);
			maingridMap.put(5, ee5);
			System.out.println(ee1);
			System.out.println(ee2);
			System.out.println(ee3);
			System.out.println(ee4);
			System.out.println(ee5);

			childTest.log(Status.PASS, MarkupHelper.createLabel("GRID UI "+maingridMap, ExtentColor.GREEN));


		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return maingridMap;


	}

	@FindBy(xpath = "//div[@aria-label='Next Page']/span")
	public WebElement nextbutton;

	@FindBy(xpath = "//div[@aria-label='Previous Page']/span")
	public WebElement previouspagebutton;

	public Map<Integer, List<String>> readgridEarningUiDataPA()
	{
		Map<Integer, List<String>> gridMap=new LinkedHashMap<Integer, List<String>>();
		Map<Integer, List<String>> maingridMap=new LinkedHashMap<Integer, List<String>>();
		try {

			function.clickUsingJavascript(columnlink, "column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			int count=0;
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("AllPayrollGrid","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				ApplicationCommonFunction.waitForElement(3);
				WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));
				function.clickUsingwait(columndatacb, "");


				for(int i=1;i<2;i++)
				{

					List<WebElement> columncount=driver.findElements(By.xpath("//div[@ref='eRightContainer' or @ref='eCenterContainer']/div/div"));
					List<String> list=new ArrayList<String>();
					for(int j=0;j<columncount.size();j++)
					{
						list.add(columncount.get(j).getText().toString());

					}

					ApplicationCommonFunction.waitForElement(1);
					function.clickUsingJavascript(nextbutton, "");
					List<WebElement> columncount2=driver.findElements(By.xpath("//div[@ref='eRightContainer' or @ref='eCenterContainer']/div/div"));

					for(int j=0;j<columncount2.size();j++)
					{
						list.add(columncount2.get(j).getText().toString());

					}
					gridMap.put(count+1, list);
					function.clickUsingJavascript(previouspagebutton, "");
					WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					function.clickUsingwait(deselectcolumndatacb, "");

					count++;
				}
			}

			List<WebElement> eedata=driver.findElements(By.xpath("//div[@ref='eLeftContainer']//span/span/span"));
			List<String> eelist=new ArrayList<String>();

			for(int i=0;i<eedata.size();i++)
			{


				eelist.add(eedata.get(i).getText());

			}
			function.clickUsingJavascript(nextbutton, "");
			List<WebElement> eedata2=driver.findElements(By.xpath("//div[@ref='eLeftContainer']//span/span/span"));

			for(int i=0;i<eedata2.size();i++)
			{


				eelist.add(eedata2.get(i).getText());
				function.clickUsingJavascript(previouspagebutton, "");

			}
			gridMap.put(count+1, eelist);
			filtercolumnsearchinputbox.clear();





			List<String> ee1=new ArrayList<String>();
			List<String> ee2=new ArrayList<String>();
			List<String> ee3=new ArrayList<String>();
			List<String> ee4=new ArrayList<String>();
			List<String> ee5=new ArrayList<String>();
			List<String> ee6=new ArrayList<String>();
			List<String> ee7=new ArrayList<String>();
			List<String> ee8=new ArrayList<String>();
			List<String> ee9=new ArrayList<String>();
			List<String> ee10=new ArrayList<String>();
			List<String> ee11=new ArrayList<String>();
			List<String> ee12=new ArrayList<String>();
			List<String> ee13=new ArrayList<String>();

			Iterator <Integer> it = gridMap.keySet().iterator();       
			while(it.hasNext())  
			{  
				int key=(int)it.next();  

				for(int i=0;i<1;i++)
				{
					ee1.add(gridMap.get(key).get(0));
					ee2.add(gridMap.get(key).get(1));
					ee3.add(gridMap.get(key).get(2));
					ee4.add(gridMap.get(key).get(3));
					ee5.add(gridMap.get(key).get(4));
					ee1.add(gridMap.get(key).get(5));
					ee2.add(gridMap.get(key).get(6));
					ee3.add(gridMap.get(key).get(7));
					ee4.add(gridMap.get(key).get(8));
					ee5.add(gridMap.get(key).get(9));
					ee1.add(gridMap.get(key).get(10));
					ee2.add(gridMap.get(key).get(11));
					ee3.add(gridMap.get(key).get(12));
				}
			}  
			maingridMap.put(1, ee1);
			maingridMap.put(2, ee2);
			maingridMap.put(3, ee3);
			maingridMap.put(4, ee4);
			maingridMap.put(5, ee5);
			maingridMap.put(6, ee6);
			maingridMap.put(7, ee7);
			maingridMap.put(8, ee8);
			maingridMap.put(9, ee9);
			maingridMap.put(10, ee10);
			maingridMap.put(11, ee11);
			maingridMap.put(12, ee12);
			maingridMap.put(13, ee13);
			System.out.println(ee1);
			System.out.println(ee2);
			System.out.println(ee3);
			System.out.println(ee4);
			System.out.println(ee5);

			childTest.log(Status.PASS, MarkupHelper.createLabel("GRID UI "+maingridMap, ExtentColor.GREEN));


		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return maingridMap;


	}




	public void updategridEarningUiData()
	{
		try {
			ApplicationCommonFunction.waitForElement(10);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("AllPayrollGrid","data");

			function.enterDataUsingwait(filtercolumnsearchinputbox,"Regular Wage (Hours)", "Regular Wage (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(5)+"']]/div/div/input/.."));
			function.clickUsingwait(columndatacb, "");

			WebElement regularhouraiken=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingwait(regularhouraiken, "");
			ApplicationCommonFunction.waitForElement(7);
			Actions ac=new Actions(driver);
			ac.moveToElement(regularhouraiken).doubleClick(regularhouraiken).build().perform();
			function.enterDataUsingwait(datacb,"70", "70 hour");
			WebElement regularhour=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingwait(regularhour, "");
			WebElement updatedcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(5)+"']]/div/div/input/.."));
			function.clickUsingJavascript(updatedcolumndatacb, "");

			function.clickUsingJavascript(filtercolumnsearchinputbox, "");
			function.enterData(filtercolumnsearchinputbox,"Overtime (Hours)", "Overtime (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement overtimehourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(7)+"']]/div/div/input/.."));
			function.clickUsingwait(overtimehourcb, "");

			WebElement ot=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingJavascript(ot, "");
			ApplicationCommonFunction.waitForElement(7);
			ac.moveToElement(ot).doubleClick(ot).build().perform();
			function.enterDataUsingwait(datacb,"2.5", "2.5");
			WebElement othour=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingwait(othour, "");
			ApplicationCommonFunction.waitForElement(7);
			WebElement updatedovertimehourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(7)+"']]/div/div/input/.."));

			function.clickUsingwait(updatedovertimehourcb, "");
			ApplicationCommonFunction.waitForElement(7);

			function.enterDataUsingwait(filtercolumnsearchinputbox,"Flag Flat (Hours)", "Flag Flat (Hours)");
			ApplicationCommonFunction.waitForElement(3);
			WebElement flagflatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(20)+"']]/div/div/input/.."));
			function.clickUsingwait(flagflatacb, "");


			WebElement flagflathours=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingJavascript(flagflathours, "");
			ApplicationCommonFunction.waitForElement(3);
			ac.moveToElement(flagflathours).doubleClick(flagflathours).build().perform();
			function.enterDataUsingwait(datacb,"1", "1");
			WebElement flagflat=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[3]/span"));
			function.clickUsingwait(flagflat, "");
			ApplicationCommonFunction.waitForElement(7);
			WebElement updatedflagflatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(20)+"']]/div/div/input/.."));

			function.clickUsingwait(updatedflagflatacb, "");
			ApplicationCommonFunction.waitForElement(17);

			function.enterDataUsingwait(filtercolumnsearchinputbox,"Flag Hour (Hours)", "Flag Hour (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement flaghourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(22)+"']]/div/div/input/.."));
			function.clickUsingwait(flaghourcb, "");


			WebElement flaghour=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingwait(flaghour, "");
			ac.moveToElement(flaghour).doubleClick(flaghour).build().perform();
			function.enterDataUsingwait(datacb,"2", "2");
			ApplicationCommonFunction.waitForElement(17);
			WebElement flagflathourscol=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingJavascript(flagflathourscol, "");
			ApplicationCommonFunction.waitForElement(17);
			WebElement flaghourrate=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[3]/span"));
			function.clickUsingwait(flaghourrate, "");
			ApplicationCommonFunction.waitForElement(7);

			WebElement updatedflaghourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(22)+"']]/div/div/input/.."));

			function.clickUsingwait(updatedflaghourcb, "");
			ApplicationCommonFunction.waitForElement(7);
			filtercolumnsearchinputbox.clear();
			function.enterDataUsingwait(filtercolumnsearchinputbox,"a", "a");
			filtercolumnsearchinputbox.click();
			filtercolumnsearchinputbox.clear();
			ac.click(filtercolumnsearchinputbox).sendKeys(Keys.BACK_SPACE).build().perform();
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingJavascript(columnlink, "column link");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}





	public void updateVAgridEarningUiData()
	{
		try {
			ApplicationCommonFunction.waitForElement(10);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("AllPayrollGrid","data");

			function.enterDataUsingwait(filtercolumnsearchinputbox,"Regular Wage (Hours)", "Regular Wage (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(5)+"']]/div/div/input/.."));
			function.clickUsingwait(columndatacb, "");
          
			int size=driver.findElements(By.xpath("(//div[@ref='eCenterContainer']/div/div)/span")).size();
			WebElement regularhouraiken=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)["+size+"]/span"));
			function.clickUsingwait(regularhouraiken, "");
			ApplicationCommonFunction.waitForElement(7);
			Actions ac=new Actions(driver);
			ac.moveToElement(regularhouraiken).doubleClick(regularhouraiken).build().perform();
			function.enterDataUsingwait(datacb,"70", "70 hour");
			WebElement regularhour=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[1]/span"));
			function.clickUsingwait(regularhour, "");
			WebElement updatedcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(5)+"']]/div/div/input/.."));
			function.clickUsingJavascript(updatedcolumndatacb, "");

			function.clickUsingJavascript(filtercolumnsearchinputbox, "");
			function.enterData(filtercolumnsearchinputbox,"Overtime (Hours)", "Overtime (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement overtimehourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(7)+"']]/div/div/input/.."));
			function.clickUsingwait(overtimehourcb, "");

			WebElement ot=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[9]/span"));
			function.clickUsingJavascript(ot, "");
			ApplicationCommonFunction.waitForElement(7);
			ac.moveToElement(ot).doubleClick(ot).build().perform();
			function.enterDataUsingwait(datacb,"2.5", "2.5");
			WebElement othour=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingwait(othour, "");
			ApplicationCommonFunction.waitForElement(7);
			WebElement updatedovertimehourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(7)+"']]/div/div/input/.."));

			function.clickUsingwait(updatedovertimehourcb, "");
			ApplicationCommonFunction.waitForElement(7);

			function.enterDataUsingwait(filtercolumnsearchinputbox,"Flag Flat (Hours)", "Flag Flat (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement flagflatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(20)+"']]/div/div/input/.."));
			function.clickUsingwait(flagflatacb, "");


			WebElement flagflathours=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[9]/span"));
			function.clickUsingJavascript(flagflathours, "");
			ApplicationCommonFunction.waitForElement(3);
			ac.moveToElement(flagflathours).doubleClick(flagflathours).build().perform();
			function.enterDataUsingwait(datacb,"1", "1");
			WebElement flagflat=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[3]/span"));
			function.clickUsingwait(flagflat, "");
			ApplicationCommonFunction.waitForElement(7);
			WebElement updatedflagflatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(20)+"']]/div/div/input/.."));

			function.clickUsingwait(updatedflagflatacb, "");
			ApplicationCommonFunction.waitForElement(17);

			function.enterDataUsingwait(filtercolumnsearchinputbox,"Flag Hour (Hours)", "Flag Hour (Hours)");
			ApplicationCommonFunction.waitForElement(7);
			WebElement flaghourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(22)+"']]/div/div/input/.."));
			function.clickUsingwait(flaghourcb, "");


			WebElement flaghour=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[9]/span"));
			function.clickUsingwait(flaghour, "");
			ac.moveToElement(flaghour).doubleClick(flaghour).build().perform();
			function.enterDataUsingwait(datacb,"2", "2");
			ApplicationCommonFunction.waitForElement(17);
			WebElement flagflathourscol=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[2]/span"));
			function.clickUsingJavascript(flagflathourscol, "");
			ApplicationCommonFunction.waitForElement(17);
			WebElement flaghourrate=driver.findElement(By.xpath("(//div[@ref='eCenterContainer']/div/div)[3]/span"));
			function.clickUsingwait(flaghourrate, "");
			ApplicationCommonFunction.waitForElement(7);

			WebElement updatedflaghourcb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(22)+"']]/div/div/input/.."));

			function.clickUsingwait(updatedflaghourcb, "");
			ApplicationCommonFunction.waitForElement(7);
			filtercolumnsearchinputbox.clear();
			function.enterDataUsingwait(filtercolumnsearchinputbox,"a", "a");
			filtercolumnsearchinputbox.click();
			filtercolumnsearchinputbox.clear();
			ac.click(filtercolumnsearchinputbox).sendKeys(Keys.BACK_SPACE).build().perform();
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingJavascript(columnlink, "column link");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	public void clickonContinuebutton()
	{

		function.moveToElement(continuebutton, "continue button");
		function.clickUsingJavascript(continuebutton, "continue button");
	}





	public void modifySecondPaycheckgrid()
	{

		try {
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.clickGotItButton();
			function.clickUsingwait(deselectalleenamecb, "deselected all EE checkbox");
			function.clickUsingwait(adameecb, "selected adam EE checkbox");

			function.clickUsingwait(dollorSymbolBtn, "dollor symbol");
			function.clickUsingwait(flagflatCb, "flag flat checkbox");
			function.clickUsingwait(flagHourCb, "flag hour checkbox");
			WebElement savebutton=driver.findElement(By.xpath("//button[contains(.,'Save')]"));
			function.clickUsingwait(savebutton, "save button");
		} catch (Exception e) {
			e.printStackTrace();
		}




	}

	public void moveFromCSRToER(String Environment)
	{


		try {

			CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
			CSRLogin.openLoginPage(Environment);
			CSRLogin.CSRLogin(Environment);
			CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
			CSRHome.enterExchange(Environment);
			CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);

			CSRExchage.navigateToAgencyListing();
			CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
			CSRagencyList.searchAgency(Environment);
			CSRagencyList.impersonatAgency();
			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
			BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
			ApplicationCommonFunction.waitForElement(3);
			BR_Clients.brokerImpersonatingEmployer();
			ApplicationCommonFunction.waitForElement(7);
			EmployerHomePageObjects  employerHome = PageFactory.initElements(driver, EmployerHomePageObjects.class);
			employerHome.navigateToPayrollInitializer();

			PayrollInitializerPageObjects payInitialize = PageFactory.initElements(driver, PayrollInitializerPageObjects.class);
			payInitialize.navigateToPayrollSetup();


		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	public void moveCSRToERonPayrollPage(String Environment,String Email)
	{


		try {

			CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
			CSRLogin.openLoginPage(Environment);
			CSRLogin.CSRLogin(Environment);
			CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
			CSRHome.enterExchange(Environment);
			CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);

			CSRExchage.navigateToAgencyListing();
			CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
			CSRagencyList.searchAgency(Environment);
			CSRagencyList.impersonatAgency();
			BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
			BR_Home.navigateToEmployersPage();
			BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
			BR_Clients.SearchforClient(Email);
			ApplicationCommonFunction.waitForElement(3);
			BR_Clients.brokerImpersonatingEmployer();
			ApplicationCommonFunction.waitForElement(7);
			payrollDashboard();


		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	@FindBy(xpath = "(//div/label[contains(text(),'SUTA Exempt')]/following-sibling::div//select/following-sibling::span[contains(@id,'stateTaxSetup')]/span[1])[2]")
	public WebElement sutaexmptarrowlink;

	@FindBy(xpath = "//ul[@aria-hidden='false']/li/div[contains(text(),'Yes')]")
	public WebElement yeslink;

	@FindBy(xpath = "(//div/label[contains(text(),'Effective Date')]/following-sibling::div//select/following-sibling::span[contains(@id,'sutaTaxEffectiveDate')])[2]/span[1]")
	public WebElement effectivedatearrowlink;

	@FindBy(xpath = "(//ul[@aria-hidden='false']/li/div)[2]")
	public WebElement datelink;


	public void changesutaexemptandEffectiveDate()
	{

		try {
			ApplicationCommonFunction.waitForElement(10);
			function.moveToElement(sutaexmptarrowlink, "");
			function.clickUsingJavascript(sutaexmptarrowlink, "SUTA Exempt arrow link");
			function.clickUsingwait(yeslink, "Yes link");
            ApplicationCommonFunction.waitForElement(5);
            function.scrollIntoElement(effectivedatearrowlink, "");
			function.clickUsingJavascript(effectivedatearrowlink, "Effective date arrow link");	
			function.clickUsingwait(datelink, "Date link");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void clickonFourthUserLink(String userName)
	{
		try {


			WebElement element =driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]"));
			function.clickUsingJavascript(element, "");
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on link for "+userName+"", ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to click on link for "+userName+"", ExtentColor.RED));
			e.printStackTrace();
		}
	}

	public void checkappliedforcheckbox()
	{

		try {

			ApplicationCommonFunction.waitForElement(3);

			List<WebElement> count=driver.findElements(By.xpath("(//label[contains(text(),'Applied For')])"));

			if(count.size()>0)
			{

				if(count.size()==1)
				{
					function.clickUsingJavascript(count.get(0), "");

				}

				if(count.size()==2)
				{

					boolean flag1=count.get(0).isDisplayed();
					if(flag1)
					{
						function.clickUsingJavascript(count.get(0), "");	
					}
					else
					{
						function.clickUsingJavascript(count.get(1), "");
					}


				}
				if(count.size()==3)
				{

					boolean flag1=count.get(0).isDisplayed();
					if(flag1)
					{
						function.clickUsingJavascript(count.get(0), "");	
					}
					else if(count.get(1).isDisplayed())
					{
						function.clickUsingJavascript(count.get(1), "");
					}
					else 
					{
						function.clickUsingJavascript(count.get(2), "");
					}
				}


			}




		} catch (Exception e) {
			e.printStackTrace();
		}



	}

	public void validateuploadedEarningData()
	{
		try {

			function.clickUsingJavascript(columnlink, "column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			function.clickUsingwait(selectallcolumnlink, "Select All column link");
			List<String> list=new ArrayList<String>();
			for(int p=0;p<1;p++)
			{
				function.enterDataUsingwait(filtercolumnsearchinputbox,"Bonus", "");
				ApplicationCommonFunction.waitForElement(3);
				WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='Bonus']]/div/div/input/.."));
				function.clickUsingwait(columndatacb, "");


				for(int i=1;i<2;i++)
				{

					List<WebElement> columncount=driver.findElements(By.xpath("//div[@ref='eRightContainer' or @ref='eCenterContainer']/div/div"));

					for(int j=0;j<columncount.size();j++)
					{
						list.add(columncount.get(j).getText().toString());

					}
				}
			}
			getScreenshot("1");
			for(int i=0;i<list.size();i++)
			{

				if(list.get(i).equals("$100.00"))
				{

					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated All The Data"+list, ExtentColor.GREEN));

				}
				else
				{

					childTest.log(Status.INFO, MarkupHelper.createLabel("compare the data for "+list+" ", ExtentColor.GREEN));

				}


			}



		} 
		catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	public void resumeSpecialPayroll()
	{
		
		function.clickUsingJavascript(resumespecialPayroll, "Resume Special Payroll");
	}


	
	
	@FindBy(xpath = "(//div[div[contains(text(),'Bonus')]]/div[contains(@ng-bind-html,'earning.earningAmount')])[1]")
	public WebElement earningamount_bonustxt;
	
	
	@FindBy(xpath = "(//div[div[contains(text(),'Regular Wage')]]/div[contains(@ng-bind-html,'earningAmount')])[1]")
	public WebElement totalRegularwageAmounttxt;
	
	@FindBy(xpath = "(//div[div[contains(text(),'Total')]]/div[contains(@ng-bind-html,'Total')])[1]")
	public WebElement totalearningAmounttxt;
	
	@FindBy(xpath = "(//div[div[contains(text(),'Total')]]/div[contains(@ng-bind-html,'getTotalEmployeeTax')])[1]")
	public WebElement totaleeTaxAmounttxt;
	
	
	@FindBy(xpath = "(//div[div[contains(text(),'Total Net Pay')]]/div/span[contains(@ng-bind-html,'netPay')])[1]")
	public WebElement totalNetPayamounttxt;
	
	
	
	public void calculateBonusAndValidateData(String bonusColumnName)
	{
		
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","ContinuePage_Bonus");
			String bonustestdata=map.get(bonusColumnName).get(0);
			
			String uiBonus=earningamount_bonustxt.getText();
			
			
			if(uiBonus.equals(bonustestdata))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Compared Bonus Amount Bonus amount from UI "+uiBonus+" and test data "+bonustestdata+" ", ExtentColor.GREEN));
	
			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Unable to compare Bonus amount from UI "+uiBonus+" and test data "+bonustestdata+" ", ExtentColor.RED));

				
			}
			
			
			String totalRegularwageamount=totalRegularwageAmounttxt.getText().replace("$", "").replace(",", "");
			String totalbounusamount=uiBonus.replace("$", "").replace(",", "");
			String totaltaxmount=totaleeTaxAmounttxt.getText().replace("$", "").replace(",", "");;

			String totalnetpayamount=totalNetPayamounttxt.getText().replace("$", "").replace(",", "");;

			double finalexpectednnetPay=Double.parseDouble(totalRegularwageamount)+
					                    Double.parseDouble(totalbounusamount)-
					                    Double.parseDouble(totaltaxmount);
			
					                    
					
			if(String.valueOf(finalexpectednnetPay).equals(totalnetpayamount))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Compared Bonus Amount NetPay amount from UI "+finalexpectednnetPay+" and test data "+totalnetpayamount+" ", ExtentColor.GREEN));
	
			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Unable to compare NetPay amount from UI "+finalexpectednnetPay+" and test data "+totalnetpayamount+" ", ExtentColor.RED));

				
			}
			
		} catch (Exception e) {
            e.printStackTrace();
		}
		
	}
	
	
	public void checkgrossupNetAndValidateData(String bonusColumnName)
	{
		
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","GrossupNet");
			String gossupnetPay=map.get(bonusColumnName).get(0);
			
			String uigrossupnet=totalNetPayamounttxt.getText();
			
			
			if(gossupnetPay.equals(uigrossupnet))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Compared gossupnet Amount gossupnet amount from UI "+uigrossupnet+" and test data "+gossupnetPay+" ", ExtentColor.GREEN));
	
			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Unable to compare gossupnet amount from UI "+uigrossupnet+" and test data "+gossupnetPay+" ", ExtentColor.RED));

				
			}
			
			if(totalearningAmounttxt.getText().equals(earningamount_bonustxt.getText()))
			{
			String totalRegularwageamount=totalearningAmounttxt.getText().replace("$", "").replace(",", "");
			String totaltaxmount=totaleeTaxAmounttxt.getText().replace("$", "").replace(",", "");;

			String totalnetpayamount=totalNetPayamounttxt.getText().replace("$", "").replace(",", "");;

			double finalexpectednnetPay=Double.parseDouble(totalRegularwageamount)-
					                    Double.parseDouble(totaltaxmount);
			
					                    
					
			if(String.valueOf(finalexpectednnetPay).equals(totalnetpayamount))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Compared Bonus Amount NetPay amount from UI "+finalexpectednnetPay+" and test data "+totalnetpayamount+" ", ExtentColor.GREEN));
	
			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Unable to compare NetPay amount from UI "+finalexpectednnetPay+" and test data "+totalnetpayamount+" ", ExtentColor.RED));

				
			}
			}
			else
			{
				
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed Unable to compare NetPay amount from UI  ", ExtentColor.RED));

			}
			
		} catch (Exception e) {
            e.printStackTrace();
		}
		
	}
	
	
	
	@FindBy(xpath = "//a[contains(text(),'Special Payroll Summary')]")
	public WebElement specialpayrollSummaryLink;
	
	
	@FindBy(xpath = "//tr/td/a")
	public List<WebElement> specialpayrolleeLink;
	
	
	
	public void validateEEBonusAndGroupsNetDataforSpecialPayroll(String bonusColumnName)
	{
		
		
		try {
			
			ApplicationCommonFunction.waitForElement(7);
			for(int i=0;i<specialpayrolleeLink.size();i++)
			{
				
				specialpayrolleeLink.get(i).click();
				calculateBonusAndValidateData(bonusColumnName);
				function.clickUsingJavascript(specialpayrollSummaryLink, "Special Payroll Summary Link");
				ApplicationCommonFunction.waitForElement(5);
				
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	
	public void validateEEGroupsNetDataforSpecialPayroll(String bonusColumnName)
	{
		
		
		try {
			
			
			for(int i=0;i<specialpayrolleeLink.size();i++)
			{
				
				specialpayrolleeLink.get(i).click();
				checkgrossupNetAndValidateData(bonusColumnName);
				function.clickUsingJavascript(specialpayrollSummaryLink, "Special Payroll Summary Link");
				ApplicationCommonFunction.waitForElement(5);
				
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	public void validateData(boolean flag)
	{
		
		if (flag) {
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Data on Grid ", ExtentColor.GREEN));

		} else {
			childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify  Data on Grid ", ExtentColor.AMBER));

		}
		
		
	}
	
	
	
	
	
}