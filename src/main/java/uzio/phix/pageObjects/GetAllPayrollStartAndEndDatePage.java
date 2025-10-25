package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.LinkedHashMap;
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


public class GetAllPayrollStartAndEndDatePage extends BaseTestClass {



	@FindBy(xpath = "(//span[contains(text(),'Bi weekly')])[1]")
	public WebElement biweeklytabLink;

	@FindBy(xpath = "(//span[contains(text(),'Semi')])[1]")
	public WebElement semimonthlytabLink;

	@FindBy(xpath = "(//span[contains(text(),'Monthly')])[1]")
	public WebElement monthlytabLink;

	@FindBy(xpath = "(//div[h4/Strong[contains(text(),'Payroll')]]/div//p[1])[2]")
	public WebElement upcomingpayrolltxt;

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void getStartAndEndDate(String Environment,String subSheet)
	{

		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			uipage.payrollDashboard();
			String weekly="";
			String biweekly="";
			String monthly="";
			String semimonthly="";
           int size=driver.findElements(By.xpath("//div[h4/Strong[contains(text(),'Payroll')]]/div//p[1]")).size();
           
           WebElement payrollrange=driver.findElement(By.xpath("(//div[h4/Strong[contains(text(),'Payroll')]]/div//p[1])["+size+"]"));
			weekly=payrollrange.getText();
			String dateweekly[]=weekly.split("to");
			String wstartDate=dateweekly[0].trim();
			String wenddate=dateweekly[1].trim();
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 1, 9, wstartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 1, 10, wenddate);

			function.clickUsingJavascript(biweeklytabLink, "Bi-Weekly Tab");
			Thread.sleep(5000);
			
			biweekly=upcomingpayrolltxt.getText();
			String datebiweekly[]=biweekly.split("to");
			String bistartDate=datebiweekly[0].trim();
			String bienddate=datebiweekly[1].trim();


			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 2, 9, bistartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 2, 10, bienddate);

			function.clickUsingJavascript(monthlytabLink, "Monthly Tab");
			monthly=upcomingpayrolltxt.getText();
			String datemonthly[]=monthly.split("to");
			String monthlystartDate=datemonthly[0].trim();
			String monthlyenddate=datemonthly[1].trim();

			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 3, 9, monthlystartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 3, 10, monthlyenddate);

			function.clickUsingJavascript(semimonthlytabLink, "Semi Monthly Tab");
			semimonthly=upcomingpayrolltxt.getText();
			String semimonthlyvalue[]=semimonthly.split("to");
			String semimonthlystartDate=semimonthlyvalue[0].trim();
			String semimonthlyenddate=semimonthlyvalue[1].trim();
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 4, 9, semimonthlystartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", subSheet, 4, 10, semimonthlyenddate);



		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	
	
	public void getStartAndEndDateSC2and3(String Environment,String sheetName)
	{

		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			uipage.payrollDashboard();
			String weekly="";
			String biweekly="";
			String semimonthly="";

			weekly=upcomingpayrolltxt.getText();
			String dateweekly[]=weekly.split("to");
			String wstartDate=dateweekly[0].trim();
			String wenddate=dateweekly[1].trim();
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 1, 9, wstartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 1, 10, wenddate);

			function.clickUsingJavascript(biweeklytabLink, "Bi-Weekly Tab");
			biweekly=upcomingpayrolltxt.getText();
			String datebiweekly[]=biweekly.split("to");
			String bistartDate=datebiweekly[0].trim();
			String bienddate=datebiweekly[1].trim();


			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 2, 9, bistartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 2, 10, bienddate);


			function.clickUsingJavascript(semimonthlytabLink, "Semi Monthly Tab");
			semimonthly=upcomingpayrolltxt.getText();
			String semimonthlyvalue[]=semimonthly.split("to");
			String semimonthlystartDate=semimonthlyvalue[0].trim();
			String semimonthlyenddate=semimonthlyvalue[1].trim();
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 3, 9, semimonthlystartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 3, 10, semimonthlyenddate);



		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	
	public void getStartAndEndDateSC4TO7(String Environment,String sheetName)
	{

		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			uipage.payrollDashboard();
			String weekly="";
			String biweekly="";
			String monthly="";

			weekly=upcomingpayrolltxt.getText();
			String dateweekly[]=weekly.split("to");
			String wstartDate=dateweekly[0].trim();
			String wenddate=dateweekly[1].trim();
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 1, 9, wstartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 1, 10, wenddate);

			function.clickUsingJavascript(biweeklytabLink, "Bi-Weekly Tab");
			biweekly=upcomingpayrolltxt.getText();
			String datebiweekly[]=biweekly.split("to");
			String bistartDate=datebiweekly[0].trim();
			String bienddate=datebiweekly[1].trim();


			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 2, 9, bistartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 2, 10, bienddate);

			function.clickUsingJavascript(monthlytabLink, "Monthly Tab");
			monthly=upcomingpayrolltxt.getText();
			String datemonthly[]=monthly.split("to");
			String monthlystartDate=datemonthly[0].trim();
			String monthlyenddate=datemonthly[1].trim();

			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 3, 9, monthlystartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningForER", sheetName, 3, 10, monthlyenddate);




		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void getStartAndEndDateForPerformance(String Environment,String sheetName)
	{

		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			uipage.payrollDashboard();
			String biweekly="";

			biweekly=upcomingpayrolltxt.getText();
			String datebiweekly[]=biweekly.split("to");
			String bistartDate=datebiweekly[0].trim();
			String bienddate=datebiweekly[1].trim();


			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningPOSTForPerformance", sheetName, 1, 9, bistartDate);
			ExcelUtils.setExcelAPISingleCellValue(Environment,"AddAllEarningPOSTForPerformance", sheetName, 1, 10, bienddate);





		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	
	
	@FindBy(xpath = "//a[contains(text(),'Cancel')]")
	public WebElement cancelbutton;
	
	@FindBy(xpath = "//button[contains(text(),'Cancel')]")
	public WebElement cancelbtn;
	
	@FindBy(xpath = "//button[contains(text(),'Save')]")
	public WebElement savebutton;
	
	@FindBy(xpath = "//button[contains(text(),'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(xpath = "(//div[contains(@col-id,'earnings-amount')]/span)[1]")
	public WebElement earningamountfirstee;
	
	@FindBy(xpath = "(//div[contains(@col-id,'earnings-amount')]/span)[2]")
	public WebElement earningamountsecondee;
	
	@FindBy(xpath = "(//div[contains(@col-id,'earnings-hours')]/span)[1]")
	public WebElement earninghoursfirstee;
	
	@FindBy(xpath = "(//div[contains(@col-id,'earnings-hours')]/span)[2]")
	public WebElement earninghourssecondtee;
	
	@FindBy(xpath = "(//div[contains(@col-id,'personalinfo-payType')])[2]")
	public WebElement paytypefirstee;
	
	@FindBy(xpath = "(//div[contains(@col-id,'personalinfo-payType')])[3]")
	public WebElement paytypesecondee;
	
	
	@FindBy(xpath = "//span[contains(@ng-click,'editJobCodeDetail')]")
	public WebElement editjobdetailsLink;
	
	@FindBy(xpath = "//a[contains(text(),'Aiken')]")
	public WebElement aikenLink;
	
	@FindBy(xpath = "//a[contains(text(),'Steve')]")
	public WebElement steveLink;
	
	@FindBy(xpath = "//a[contains(text(),'Aaron')]")
	public WebElement aaronLink;
	
	@FindBy(xpath = "//a[contains(text(),'Aldrich')]")
	public WebElement aldrichLink;
	
	@FindBy(xpath = "//a[contains(text(),'Alexander')]")
	public WebElement alexanderLink;
	
	@FindBy(xpath = "//a[contains(text(),'Adam')]")
	public WebElement adamLink;
	public void validateWeeklyEEData(String Enviornment)
	{
		try {
			
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(aikenLink, "Aiken Link");
			
			Map<Integer, List<String>> uimapaiken=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaiken=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Aiken Data");
			
			for(int i=1;i<=uimapaiken.size();i++)
			{
				uimapaiken.get(i).remove(uimapaiken.get(i).size()-1);
				xlsmapaiken.get(i).remove(xlsmapaiken.get(i).size()-1);
			
			}
			
			System.out.println(uimapaiken+" "+xlsmapaiken);
			
			if(uimapaiken.equals(xlsmapaiken))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaiken+" and "+uimapaiken+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaiken+" and "+uimapaiken+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaiken=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Deduction");
			Map<Integer, List<String>> uicontributionmapaiken=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Contribution");

			for(int i=1;i<=uideductionmapaiken.size();i++)
			{
				uideductionmapaiken.get(i).remove(uideductionmapaiken.get(i).size()-1);
				uicontributionmapaiken.get(i).remove(uicontributionmapaiken.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aikendeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aikencontributionUI=page.erContributionsUIData();
			
			for(int i=1;i<=aikendeductionsUI.size();i++)
			{
				aikendeductionsUI.get(i).remove(aikendeductionsUI.get(i).size()-1);
				aikencontributionUI.get(i).remove(aikencontributionUI.get(i).size()-1);
			
			}
			
			if(aikendeductionsUI.equals(uideductionmapaiken) && aikencontributionUI.equals(uicontributionmapaiken) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aikendeductionsUI+" and "+uideductionmapaiken+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aikencontributionUI+" and "+uicontributionmapaiken+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aikendeductionsUI+" and "+uideductionmapaiken+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aikencontributionUI+" and "+uicontributionmapaiken+"  ", ExtentColor.RED));

			}
			
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			function.clickUsingJavascript(steveLink, "Steve Link");
			Map<Integer, List<String>> uimapsteve=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapsteve=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Steve");
			
			
			for(int i=1;i<=uimapsteve.size();i++)
			{
				System.out.println(uimapsteve.get(i).size());
				uimapsteve.get(i).remove(uimapsteve.get(i).size()-1);
				xlsmapsteve.get(i).remove(xlsmapsteve.get(i).size()-1);
			
			}
			
			
			if(uimapsteve.equals(xlsmapsteve))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapsteve+" and "+uimapsteve+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapsteve+" and "+uimapsteve+"  ", ExtentColor.RED));
	
			}
			
			
			Map<Integer, List<String>> uideductionmapsteve=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Deduction");
			Map<Integer, List<String>> uicontributionmapsteve=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Contribution");
			for(int i=1;i<=uideductionmapsteve.size();i++)
			{
				uideductionmapsteve.get(i).remove(uideductionmapsteve.get(i).size()-1);
				uicontributionmapsteve.get(i).remove(uicontributionmapsteve.get(i).size()-1);
			
			}
			Map<Integer, List<String>> stevedeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> stevecontributionUI=page.erContributionsUIData();
			for(int i=1;i<=stevedeductionsUI.size();i++)
			{
				stevedeductionsUI.get(i).remove(stevedeductionsUI.get(i).size()-1);
				stevecontributionUI.get(i).remove(stevecontributionUI.get(i).size()-1);
			
			}
			if(stevedeductionsUI.equals(uideductionmapsteve) && stevecontributionUI.equals(uicontributionmapsteve) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+stevedeductionsUI+" and "+uideductionmapsteve+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+stevecontributionUI+" and "+uicontributionmapsteve+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+stevedeductionsUI+" and "+uideductionmapsteve+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+stevecontributionUI+" and "+uicontributionmapsteve+"  ", ExtentColor.RED));

			}
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void validateWeeklyPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","POSTDataWeekly_1");
			Map<Integer, List<String>> uimap=getWeeklyPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	public Map<Integer, List<String>> getWeeklyPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}
	public void validateBiWeeklyEEData(String Enviornment)
	{
		try {
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(aldrichLink, "Aldrich Link");
			
			Map<Integer, List<String>> uimapaldrich=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Aldrich");
			
			
			for(int i=1;i<=uimapaldrich.size();i++)
			{
				uimapaldrich.get(i).remove(uimapaldrich.get(i).size()-1);
				xlsmapaldrich.get(i).remove(xlsmapaldrich.get(i).size()-1);
			
			}
			
			if(uimapaldrich.equals(xlsmapaldrich))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","DeductionBIW");
			Map<Integer, List<String>> uicontributionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","ContributionBIW");
			for(int i=1;i<=uideductionmapaldrich.size();i++)
			{
				uideductionmapaldrich.get(i).remove(uideductionmapaldrich.get(i).size()-1);
				uicontributionmapaldrich.get(i).remove(uicontributionmapaldrich.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aldrichdeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aldrichcontributionUI=page.erContributionsUIData();
			
			for(int i=1;i<=aldrichdeductionsUI.size();i++)
			{
				aldrichdeductionsUI.get(i).remove(aldrichdeductionsUI.get(i).size()-1);
				aldrichcontributionUI.get(i).remove(aldrichcontributionUI.get(i).size()-1);
			
			}
			
			if(aldrichdeductionsUI.equals(uideductionmapaldrich) && aldrichcontributionUI.equals(uicontributionmapaldrich) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.RED));

			}
			
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			function.clickUsingJavascript(aaronLink, "Aaron Link");
			Map<Integer, List<String>> uimapaaron=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaaron=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Aaron");
			
			for(int i=1;i<=uimapaaron.size();i++)
			{
				uimapaaron.get(i).remove(uimapaaron.get(i).size()-1);
				xlsmapaaron.get(i).remove(xlsmapaaron.get(i).size()-1);
			
			}
			
			if(uimapaaron.equals(xlsmapaaron))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaaron+" and "+uimapaaron+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaaron+" and "+uimapaaron+"  ", ExtentColor.RED));
	
			}
			
			
			Map<Integer, List<String>> uideductionmapaaron=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","DeductionBIW");
			Map<Integer, List<String>> uicontributionmapaaron=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","ContributionBIW");
			for(int i=1;i<=uideductionmapaaron.size();i++)
			{
				uideductionmapaaron.get(i).remove(uideductionmapaaron.get(i).size()-1);
				uicontributionmapaaron.get(i).remove(uicontributionmapaaron.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aarondeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aaroncontributionUI=page.erContributionsUIData();
			for(int i=1;i<=aarondeductionsUI.size();i++)
			{
				aarondeductionsUI.get(i).remove(aarondeductionsUI.get(i).size()-1);
				aaroncontributionUI.get(i).remove(aaroncontributionUI.get(i).size()-1);
			
			}
			
			if(aarondeductionsUI.equals(uideductionmapaaron) && aaroncontributionUI.equals(uicontributionmapaaron) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aarondeductionsUI+" and "+uideductionmapaaron+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aaroncontributionUI+" and "+uicontributionmapaaron+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aarondeductionsUI+" and "+uideductionmapaaron+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aaroncontributionUI+" and "+uicontributionmapaaron+"  ", ExtentColor.RED));

			}
			
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateBiWeeklyPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","POSTDataBiW_1");
			Map<Integer, List<String>> uimap=getBiWeeklyPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	public Map<Integer, List<String>> getBiWeeklyPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//uipage.payrollDashboard();
			function.clickUsingJavascript(biweeklytabLink, "Bi-weekly Tab");

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}
	public void validateMonthlyEEData(String Enviornment)
	{
		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//uipage.payrollDashboard();
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			function.clickUsingJavascript(monthlytabLink, "Monthly Tab Link");
			mainpage.clickOnStartRegularPayroll();
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(adamLink, "Adam Link");
			
			Map<Integer, List<String>> uimapadam=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapadam=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Adam");
			
			for(int i=1;i<=uimapadam.size();i++)
			{
				uimapadam.get(i).remove(uimapadam.get(i).size()-1);
				xlsmapadam.get(i).remove(xlsmapadam.get(i).size()-1);
			
			}
			
			
			if(uimapadam.equals(xlsmapadam))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapadam+" and "+uimapadam+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapadam+" and "+uimapadam+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","DeductionM");
			Map<Integer, List<String>> uicontributionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","ContributionM");
		
			for(int i=1;i<=uideductionmapaldrich.size();i++)
			{
				uideductionmapaldrich.get(i).remove(uideductionmapaldrich.get(i).size()-1);
				uicontributionmapaldrich.get(i).remove(uicontributionmapaldrich.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aldrichdeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aldrichcontributionUI=page.erContributionsUIData();
			for(int i=1;i<=aldrichdeductionsUI.size();i++)
			{
				aldrichdeductionsUI.get(i).remove(aldrichdeductionsUI.get(i).size()-1);
				aldrichcontributionUI.get(i).remove(aldrichcontributionUI.get(i).size()-1);
			
			}
			if(aldrichdeductionsUI.equals(uideductionmapaldrich) && aldrichcontributionUI.equals(uicontributionmapaldrich) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.RED));

			}
			
			
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void validateMonthlyPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","POSTDataBiW_1");
			Map<Integer, List<String>> uimap=getsemiMonthlyPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	public Map<Integer, List<String>> validateMonthlyPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();
			function.clickUsingJavascript(monthlytabLink, "Monthly Tab");

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}


	public void validateSemiMonthlyEEData(String Enviornment)
	{
		try {
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(alexanderLink, "Alexander Link");
			
			
			Map<Integer, List<String>> uimapaldrich=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","Alexander");
			
			

			for(int i=1;i<=uimapaldrich.size();i++)
			{
				uimapaldrich.get(i).remove(uimapaldrich.get(i).size()-1);
				xlsmapaldrich.get(i).remove(xlsmapaldrich.get(i).size()-1);
			
			}
			
			if(uimapaldrich.equals(xlsmapaldrich))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","DeductionSemi");
			Map<Integer, List<String>> uicontributionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","ContributionSemi");
			for(int i=1;i<=uideductionmapaldrich.size();i++)
			{
				uideductionmapaldrich.get(i).remove(uideductionmapaldrich.get(i).size()-1);
				uicontributionmapaldrich.get(i).remove(uicontributionmapaldrich.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aldrichdeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aldrichcontributionUI=page.erContributionsUIData();
			
			for(int i=1;i<=aldrichdeductionsUI.size();i++)
			{
				aldrichdeductionsUI.get(i).remove(aldrichdeductionsUI.get(i).size()-1);
				aldrichcontributionUI.get(i).remove(aldrichcontributionUI.get(i).size()-1);
			
			}
			if(aldrichdeductionsUI.equals(uideductionmapaldrich) && aldrichcontributionUI.equals(uicontributionmapaldrich) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.RED));

			}
			
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateSemiMonthlyPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER","POSTDataSemi_1");
			Map<Integer, List<String>> uimap=getsemiMonthlyPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public Map<Integer, List<String>> getsemiMonthlyPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//uipage.payrollDashboard();
			function.clickUsingJavascript(semimonthlytabLink, "SemiMonthly Tab");

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			Thread.sleep(10000);
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}
	
	
	
	
	
	
	
	@FindBy(xpath = "//a/span[starts-with(text(),'Job')]")
	public WebElement jobLink;
	
	@FindBy(xpath = "//button[starts-with(text(),'Edit Compensation Details')]")
	public WebElement editcompensationdetailsLink;
	
	@FindBy(name="employee.annualSalary_1")
	public WebElement salariedeeamounttxtbox;
	
	@FindBy(name="employee.noOfHours")
	public WebElement noofhoursetxtbox;
	
	
	@FindBy(name="employee.paymentDetail.hourlyRate_1")
	public WebElement eehourlypaymentdetailstxtbox;
	
	@FindBy(xpath = "(//span[starts-with(text(),'Update')])[2]")
	public WebElement updatebutton;
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	
	
	
	public void resetearningsAndPayArteHourToTONonZero()
	{
		
		try {
			
			
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			
			List<WebElement> eeList=driver.findElements(By.xpath("//td/a[contains(@href,'#/workflow/employee')]"));
			for(int i=0;i<eeList.size();i++)
				
			{
				List<WebElement> eeList2=driver.findElements(By.xpath("//td/a[contains(@href,'#/workflow/employee')]"));

				function.clickUsingJavascript(eeList2.get(i), "EE link");
				
				function.clickUsingJavascript(jobLink, "Job Link");
				function.clickUsingJavascript(editcompensationdetailsLink, "Edit Job Compensation");
				
				if(i==0 ||i==1 || i==3)
				{
				salariedeeamounttxtbox.clear();
				function.enterData(salariedeeamounttxtbox, "1000", "Enetred 1000 salary");
				}
				
				if(i==2 ||i==4 || i==5)
				{
				
				//noofhoursetxtbox.clear();
				eehourlypaymentdetailstxtbox.clear();
				//function.enterData(noofhoursetxtbox, "0", "Enetred 0 salary");
				function.enterData(eehourlypaymentdetailstxtbox, "10", "Enetred 10 payrate");
				}
				function.clickUsingJavascript(updatebutton, "Update Button");
				function.clickUsingJavascript(savebutton, "Save Button");
				Thread.sleep(7000);
				function.clickUsingJavascript(cancelbtn, "Cancel Button");

				
			}
			

			//function.clickUsingJavascript(cancelbutton, "Cancel Button");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	public void resetearningsAndPayArteHourNonZeroToZero()
	{
		
		try {
			
			
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			
			List<WebElement> eeList=driver.findElements(By.xpath("//td/a[contains(@href,'#/workflow/employee')]"));
			for(int i=0;i<eeList.size();i++)
				
			{
				List<WebElement> eeList2=driver.findElements(By.xpath("//td/a[contains(@href,'#/workflow/employee')]"));

				function.clickUsingJavascript(eeList2.get(i), "EE link");
				
				function.clickUsingJavascript(jobLink, "Job Link");
				function.clickUsingJavascript(editcompensationdetailsLink, "Edit Job Compensation");
				
				if(i==0 ||i==1 || i==3)
				{
				salariedeeamounttxtbox.clear();
				function.enterData(salariedeeamounttxtbox, "0", "Enetred 1000 salary");
				}
				
				if(i==2 ||i==4 || i==5)
				{
				
				//noofhoursetxtbox.clear();
				eehourlypaymentdetailstxtbox.clear();
				//function.enterData(noofhoursetxtbox, "0", "Enetred 0 salary");
				function.enterData(eehourlypaymentdetailstxtbox, "0", "Enetred 10 payrate");
				}
				function.clickUsingJavascript(updatebutton, "Update Button");
				function.clickUsingJavascript(savebutton, "Save Button");
				Thread.sleep(7000);
				function.clickUsingJavascript(cancelbtn, "Cancel Button");

				
			}
			

			//function.clickUsingJavascript(cancelbutton, "Cancel Button");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	
	public void validateWeeklynonZeroEEData(String Enviornment)
	{
		try {
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(aikenLink, "Aiken Link");
			
			Map<Integer, List<String>> uimapaiken=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaiken=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Aiken Data");
			
			for(int i=1;i<=uimapaiken.size();i++)
			{
				uimapaiken.get(i).remove(uimapaiken.get(i).size()-1);
				xlsmapaiken.get(i).remove(xlsmapaiken.get(i).size()-1);
			
			}
			
			if(uimapaiken.equals(xlsmapaiken))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaiken+" and "+uimapaiken+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaiken+" and "+uimapaiken+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaiken=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Deduction");
			Map<Integer, List<String>> uicontributionmapaiken=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Contribution");

			for(int i=1;i<=uideductionmapaiken.size();i++)
			{
				uideductionmapaiken.get(i).remove(uideductionmapaiken.get(i).size()-1);
				uicontributionmapaiken.get(i).remove(uicontributionmapaiken.get(i).size()-1);
			
			}
			
			Map<Integer, List<String>> aikendeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aikencontributionUI=page.erContributionsUIData();
			
			for(int i=1;i<=aikendeductionsUI.size();i++)
			{
				aikendeductionsUI.get(i).remove(aikendeductionsUI.get(i).size()-1);
				aikencontributionUI.get(i).remove(aikencontributionUI.get(i).size()-1);
			
			}
			if(aikendeductionsUI.equals(uideductionmapaiken) && aikencontributionUI.equals(uicontributionmapaiken) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aikendeductionsUI+" and "+uideductionmapaiken+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aikencontributionUI+" and "+uicontributionmapaiken+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aikendeductionsUI+" and "+uideductionmapaiken+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aikencontributionUI+" and "+uicontributionmapaiken+"  ", ExtentColor.RED));

			}
			
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			function.clickUsingJavascript(steveLink, "Steve Link");
			Map<Integer, List<String>> uimapsteve=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapsteve=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Steve");
			
			for(int i=1;i<=uimapsteve.size();i++)
			{
				uimapsteve.get(i).remove(uimapsteve.get(i).size()-1);
				xlsmapsteve.get(i).remove(xlsmapsteve.get(i).size()-1);
			
			}
			
			if(uimapsteve.equals(xlsmapsteve))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapsteve+" and "+uimapsteve+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapsteve+" and "+uimapsteve+"  ", ExtentColor.RED));
	
			}
			
			
			Map<Integer, List<String>> uideductionmapsteve=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Deduction");
			Map<Integer, List<String>> uicontributionmapsteve=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Contribution");
			for(int i=1;i<=uideductionmapsteve.size();i++)
			{
				uideductionmapsteve.get(i).remove(uideductionmapsteve.get(i).size()-1);
				uicontributionmapsteve.get(i).remove(uicontributionmapsteve.get(i).size()-1);
			
			}
			Map<Integer, List<String>> stevedeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> stevecontributionUI=page.erContributionsUIData();

			for(int i=1;i<=stevedeductionsUI.size();i++)
			{
				stevedeductionsUI.get(i).remove(stevedeductionsUI.get(i).size()-1);
				stevecontributionUI.get(i).remove(stevecontributionUI.get(i).size()-1);
			
			}
			if(stevedeductionsUI.equals(uideductionmapsteve) && stevecontributionUI.equals(uicontributionmapsteve) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+stevedeductionsUI+" and "+uideductionmapsteve+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+stevecontributionUI+" and "+uicontributionmapsteve+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+stevedeductionsUI+" and "+uideductionmapsteve+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+stevecontributionUI+" and "+uicontributionmapsteve+"  ", ExtentColor.RED));

			}
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void validateWeeklynonZeroPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","POSTDataWeekly_1");
			Map<Integer, List<String>> uimap=getWeeklynonZeroPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	public Map<Integer, List<String>> getWeeklynonZeroPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}
	public void validateBiWeeklynonZeroEEData(String Enviornment)
	{
		try {
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(aldrichLink, "Aldrich Link");
			
			Map<Integer, List<String>> uimapaldrich=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Aldrich");
			for(int i=1;i<=uimapaldrich.size();i++)
			{
				uimapaldrich.get(i).remove(uimapaldrich.get(i).size()-1);
				xlsmapaldrich.get(i).remove(xlsmapaldrich.get(i).size()-1);
			
			}
			
			
			if(uimapaldrich.equals(xlsmapaldrich))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","DeductionBIW");
			Map<Integer, List<String>> uicontributionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","ContributionBIW");
			for(int i=1;i<=uideductionmapaldrich.size();i++)
			{
				uideductionmapaldrich.get(i).remove(uideductionmapaldrich.get(i).size()-1);
				uicontributionmapaldrich.get(i).remove(uicontributionmapaldrich.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aldrichdeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aldrichcontributionUI=page.erContributionsUIData();
			for(int i=1;i<=aldrichdeductionsUI.size();i++)
			{
				aldrichdeductionsUI.get(i).remove(aldrichdeductionsUI.get(i).size()-1);
				aldrichcontributionUI.get(i).remove(aldrichcontributionUI.get(i).size()-1);
			
			}
			if(aldrichdeductionsUI.equals(uideductionmapaldrich) && aldrichcontributionUI.equals(uicontributionmapaldrich) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.RED));

			}
			
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			function.clickUsingJavascript(aaronLink, "Aaron Link");
			Map<Integer, List<String>> uimapaaron=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaaron=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Aaron");
			
			
			for(int i=1;i<=uimapaaron.size();i++)
			{
				uimapaaron.get(i).remove(uimapaaron.get(i).size()-1);
				xlsmapaaron.get(i).remove(xlsmapaaron.get(i).size()-1);
			
			}
			
			if(uimapaaron.equals(xlsmapaaron))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaaron+" and "+uimapaaron+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaaron+" and "+uimapaaron+"  ", ExtentColor.RED));
	
			}
			
			
			Map<Integer, List<String>> uideductionmapaaron=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","DeductionBIW");
			Map<Integer, List<String>> uicontributionmapaaron=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","ContributionBIW");
			for(int i=1;i<=uideductionmapaaron.size();i++)
			{
				uideductionmapaaron.get(i).remove(uideductionmapaaron.get(i).size()-1);
				uicontributionmapaaron.get(i).remove(uicontributionmapaaron.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aarondeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aaroncontributionUI=page.erContributionsUIData();
			for(int i=1;i<=aarondeductionsUI.size();i++)
			{
				aarondeductionsUI.get(i).remove(aarondeductionsUI.get(i).size()-1);
				aaroncontributionUI.get(i).remove(aaroncontributionUI.get(i).size()-1);
			
			}
			if(aarondeductionsUI.equals(uideductionmapaaron) && aaroncontributionUI.equals(uicontributionmapaaron) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aarondeductionsUI+" and "+uideductionmapaaron+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aaroncontributionUI+" and "+uicontributionmapaaron+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aarondeductionsUI+" and "+uideductionmapaaron+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aaroncontributionUI+" and "+uicontributionmapaaron+"  ", ExtentColor.RED));

			}
			
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateBiWeeklynonZeroPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","POSTDataBiW_1");
			Map<Integer, List<String>> uimap=getBiWeeklynonZeroPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	public Map<Integer, List<String>> getBiWeeklynonZeroPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//uipage.payrollDashboard();
			function.clickUsingJavascript(biweeklytabLink, "Bi-weekly Tab");

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}
	public void validateMonthlynonZeroEEData(String Enviornment)
	{
		try {
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//uipage.payrollDashboard();
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			function.clickUsingJavascript(monthlytabLink, "Monthly Tab Link");
			mainpage.clickOnStartRegularPayroll();
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(adamLink, "Adam Link");
			
			Map<Integer, List<String>> uimapadam=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapadam=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Adam");
			
			for(int i=1;i<=uimapadam.size();i++)
			{
				uimapadam.get(i).remove(uimapadam.get(i).size()-1);
				xlsmapadam.get(i).remove(xlsmapadam.get(i).size()-1);
			
			}
			
			if(uimapadam.equals(xlsmapadam))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapadam+" and "+uimapadam+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapadam+" and "+uimapadam+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","DeductionM");
			Map<Integer, List<String>> uicontributionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","ContributionM");

			for(int i=1;i<=uideductionmapaldrich.size();i++)
			{
				uideductionmapaldrich.get(i).remove(uideductionmapaldrich.get(i).size()-1);
				uicontributionmapaldrich.get(i).remove(uicontributionmapaldrich.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aldrichdeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aldrichcontributionUI=page.erContributionsUIData();
			for(int i=1;i<=aldrichdeductionsUI.size();i++)
			{
				aldrichdeductionsUI.get(i).remove(aldrichdeductionsUI.get(i).size()-1);
				aldrichcontributionUI.get(i).remove(aldrichcontributionUI.get(i).size()-1);
			
			}
			if(aldrichdeductionsUI.equals(uideductionmapaldrich) && aldrichcontributionUI.equals(uicontributionmapaldrich) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.RED));

			}
			
			
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void validateMonthlynonZeroPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","POSTDataBiW_1");
			Map<Integer, List<String>> uimap=getsemiMonthlynonZeroPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	public Map<Integer, List<String>> validateMonthlynonZeroPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();
			function.clickUsingJavascript(monthlytabLink, "Monthly Tab");

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			
			function.clickUsingJavascript(uipage.columnlink, "column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}


	public void validateSemiMonthlynonZeroEEData(String Enviornment)
	{
		try {
			PayrollRunIndividualEEAKPage page=PageFactory.initElements(driver, PayrollRunIndividualEEAKPage.class);
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			mainpage.clickOnContinueButton();
			function.clickUsingJavascript(alexanderLink, "Alexander Link");
			
			Map<Integer, List<String>> uimapaldrich=page.hourAndEarningUIData();
			Map<Integer, List<String>> xlsmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","Alexander");
			
			
			for(int i=1;i<=uimapaldrich.size();i++)
			{
				uimapaldrich.get(i).remove(uimapaldrich.get(i).size()-1);
				xlsmapaldrich.get(i).remove(xlsmapaldrich.get(i).size()-1);
			
			}
			
			if(uimapaldrich.equals(xlsmapaldrich))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmapaldrich+" and "+uimapaldrich+"  ", ExtentColor.RED));
	
			}
			
			Map<Integer, List<String>> uideductionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","DeductionSemi");
			Map<Integer, List<String>> uicontributionmapaldrich=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","ContributionSemi");
			for(int i=1;i<=uideductionmapaldrich.size();i++)
			{
				uideductionmapaldrich.get(i).remove(uideductionmapaldrich.get(i).size()-1);
				uicontributionmapaldrich.get(i).remove(uicontributionmapaldrich.get(i).size()-1);
			
			}
			Map<Integer, List<String>> aldrichdeductionsUI=page.deductionsUIData();
			Map<Integer, List<String>> aldrichcontributionUI=page.erContributionsUIData();
			
			for(int i=1;i<=aldrichdeductionsUI.size();i++)
			{
				aldrichdeductionsUI.get(i).remove(aldrichdeductionsUI.get(i).size()-1);
				aldrichcontributionUI.get(i).remove(aldrichcontributionUI.get(i).size()-1);
			
			}
			if(aldrichdeductionsUI.equals(uideductionmapaldrich) && aldrichcontributionUI.equals(uicontributionmapaldrich) )
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichdeductionsUI+" and "+uideductionmapaldrich+"  ", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+aldrichcontributionUI+" and "+uicontributionmapaldrich+"  ", ExtentColor.RED));

			}
			
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
			uipage.clickOnRegularPayrollSummary();
			approvepage.clickonApprovePayroll();
			approvepage.clickonYesButton();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void validateSemiMonthlynonZeroPOSTData(String Enviornment)
	{
		
		try {
			
			
			Map<Integer, List<String>> xlsmap=ExcelUtils.getAllRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","POSTDataSemi_1");
			Map<Integer, List<String>> uimap=getsemiMonthlynonZeroPOSTRequestData(Enviornment);
			
			if(xlsmap.equals(uimap))
			{
				
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully matched "+xlsmap+" and "+uimap+"  ", ExtentColor.GREEN));

				
			}
			
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to match "+xlsmap+" and "+uimap+"  ", ExtentColor.RED));
	
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public Map<Integer, List<String>> getsemiMonthlynonZeroPOSTRequestData(String Enviornment)
	{
		Map<Integer, List<String>> mapdata=new LinkedHashMap<Integer, List<String>>();
		try {


			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			//uipage.payrollDashboard();
			function.clickUsingJavascript(semimonthlytabLink, "SemiMonthly Tab");

			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			Thread.sleep(5000);
			function.clickUsingJavascript(uipage.columnlink, "column link");
			Thread.sleep(5000);
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");
			Thread.sleep(5000);
			function.clickUsingwait(uipage.selectallcolumnlink, "Select All column link");

			//function.clickUsingJavascript(uipage.columnlink, "column link");
			
			
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Enviornment,"AddAllEarningForER_NonZero","data");
			for(int p=0;p<map.get("columnName").size();p++)
			{
				function.enterDataUsingwait(uipage.filtercolumnsearchinputbox,map.get("columnName").get(p), "");
				Thread.sleep(3000);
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
					Thread.sleep(1000);
					//WebElement deselectcolumndatacb=driver.findElement(By.xpath("//div[span[text()='"+map.get("columnName").get(p)+"']]/div/div/input/.."));

					//function.clickUsingwait(deselectcolumndatacb, "");

				}
			}
			
			function.clickUsingJavascript(editjobdetailsLink, "Edit Job Details Link");
			Thread.sleep(10000);
			int totalrowsize=driver.findElements(By.xpath("//div[@ng-repeat='pd in jobEarnings']")).size();
			int count=1;
			for(int i=0;i<totalrowsize;i++)
			{
				List<String> rowList=new ArrayList<String>();
				int l=i+1;
				WebElement jobtext=driver.findElement(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div"));
				
				
				List<WebElement> textrowvalue=driver.findElements(By.xpath("(//div[@ng-repeat='pd in jobEarnings'])["+l+"]/div//input"));
			     rowList.add(jobtext.getText());
				for(int j=0;j<textrowvalue.size();j++)
				{
					
					rowList.add(textrowvalue.get(j).getAttribute("value"));
				}
				
				mapdata.put(count, rowList);
				count++;
				
			}
			
			
			System.out.println();
			
			function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(cancelbutton, "Cancel button");
			//function.clickUsingJavascript(yesbutton, "Yes button");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapdata;

	}
	
	@FindBy(xpath = "//p[contains(text(),'The system has calculated negative net pay for the employee(s)')]")
	public WebElement nagativepaytext;
	
	@FindBy(xpath = "//button[@disabled='disabled'][contains(.,'Approve Payroll')]")
	public WebElement disbaleapprovepayrollbutton;
	
	public void validateDisbaleApprovePayroll()
	{
		try {
			PayrollApproveAndLastPayrollPage approvepage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);

			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.payrollDashboard();
			PayrollRunGridVerificationARPage page = PageFactory.initElements(driver, PayrollRunGridVerificationARPage.class);
			page.clickOnStartRegularPayroll();
			uipage.clickGotItButton();
			PayrollRunGridVerificationNYPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationNYPage.class);
			mainpage.clickOnContinueButton();
			approvepage.clickonYesButton();
			mainpage.clickOnContinueButton();
            function.isElementPresent(nagativepaytext, "The system has calculated negative net pay for the employee(s) Braden, Aiken.");			
			function.isElementPresent(disbaleapprovepayrollbutton, "Disbale Approve Payroll button");
		   function.clickUsingJavascript(cancelbtn, "Cancel button");
		   approvepage.clickonYesButton();
		   Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
	}
	



}

