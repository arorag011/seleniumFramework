package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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


public class GenerateReconPage extends BaseTestClass {



	@FindBy(xpath = "//div[contains(text(),'Payroll Management')]")
	public WebElement payrollmanagmentlink;

	@FindBy(xpath = "//a[contains(.,'Tax Reconciliation')]")
	public WebElement taxreconciliationlink;



	@FindBy(xpath = "(//button[@class='btn-link btnLabel'])[1]/label/span[2]")
	public WebElement searcharrowbutton;


	@FindBy(id="searchForClientID")
	public WebElement searchinputbox;



	@FindBy(xpath = "(//label[@id='rowSelectRecon'])[1]")
	public WebElement rowseleectioncb;


	@FindBy(xpath = "(//button[contains(.,'Initiate Reconciliation')])[1]")
	public WebElement initiaterecon;


	@FindBy(xpath = "//select[@name='taxReconYear']/following-sibling::span/span[1]")
	public WebElement taxreconyeardd;



	@FindBy(xpath = "//select[@id='taxReconQuarter']/following-sibling::span/span[1]")
	public WebElement taxreconquarterarrowdd;


	@FindBy(xpath = "//li[contains(.,'Quarter 1')]")
	public WebElement quarter1link;


	@FindBy(xpath = "//li[contains(.,'Quarter 2')]")
	public WebElement quarter2link;

	@FindBy(xpath = "//li[contains(.,'Quarter 3')]")
	public WebElement quarter3link;

	@FindBy(xpath = "//li[contains(.,'Quarter 4')]")
	public WebElement quarter4link;



	@FindBy(xpath = "//li[contains(.,'2020')]")
	public WebElement year2020Link;

	@FindBy(xpath = "//li[contains(.,'2021')]")
	public WebElement year2021Link;


	@FindBy(xpath = "//li[contains(.,'2022')]")
	public WebElement year2022Link;


	@FindBy(xpath = "//button[contains(.,'Submit')]")
	public WebElement submitbutton;


	@FindBy(xpath = "//a[contains(.,'Reconciliation Status')]")
	public WebElement reconcilationstatuslink;


	@FindBy(xpath = "(//button[@class='btn-link btnLabel']/label/span[1]/following-sibling::span[1])[2]")
	public WebElement taxreconarrowlink;



	@FindBy(id="search")
	public WebElement taxreconstatusinputbox;

	@FindBy(xpath = "//select[@name='taxReconYear']/following-sibling::span/span[1]")
	public WebElement taxreconyear;


	@FindBy(xpath = "//select[@name='taxReconQuarter']/following-sibling::span/span[1]")
	public WebElement taxreconquarter;


	@FindBy(xpath = "//a[contains(.,'Reconciliation Status')]")
	public WebElement reconstatusLink;
	



	@FindBy(xpath = "(//span[@class='overviewCaret offsetR10'])[2]")
	public WebElement searchcarretrecontxt;


	@FindBy(xpath = "(//button[contains(.,'Initiate Reconciliation')])[1]")
	public WebElement initatereconbutton;


	@FindBy(xpath = "(//input[@id='searchForClient'])[2]")
	public WebElement search2box;

	@FindBy(xpath = "//h5[contains(.,'No variance found.')]")
	public WebElement novariancefoundtax;

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void generateRecon(String Environment)
	{


		try {

			function.clickUsingJavascript(payrollmanagmentlink, "Payroll Managment Link");
			function.clickUsingJavascript(taxreconciliationlink, "Tax Reconcilation Link");
			String empName=Reusables.DevPropReader("EmployerUserName", Environment);
			function.clickUsingJavascript(searcharrowbutton, "search arrow link");
			function.enterAndPressEnterUsingAction(searchinputbox, empName.replace("@mailinator.com", ""), "search input box");
			WebElement checkbox=driver.findElement(By.xpath("//tr[td[contains(.,'"+empName.replace("@mailinator.com", "")+"')]]/td/div/label"));
			function.clickUsingJavascript(checkbox, "selected checkbox");
			function.clickUsingJavascript(initatereconbutton, "Initiate Reconciliation button");

			//Need to check quarter

			String month=function.getcurrentMonth();
			String quarter="";

			if(month.equals("JANUARY")||month.equals("FEBRUARY")||month.equals("MARCH"))
			{

				quarter="Quarter 1";
			}

			else if(month.equals("APRIL")||month.equals("MAY")||month.equals("JUNE"))
			{
				quarter="Quarter 2";
			}

			else if(month.equals("JULY")||month.equals("AUGUST")||month.equals("SEPTEMBER"))
			{
				quarter="Quarter 3";
			}

			else if(month.equals("OCTOBER")||month.equals("NOVEMBER")||month.equals("DECEMBER"))
			{
				quarter="Quarter 4";  
			}

			function.clickUsingJavascript(taxreconyear, "Tax Recon year");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("//li[contains(.,'"+year+"')]"));

			function.clickUsingwait(yearelement, ""+year+" year");

			function.clickUsingJavascript(taxreconquarter, "select quarter ");
			WebElement quarterelement=driver.findElement(By.xpath("//li[contains(.,'"+quarter+"')]"));
			function.clickUsingwait(quarterelement, ""+quarter+" selected");
			function.clickUsingJavascript(submitbutton, "Submit");
			Thread.sleep(50000);
			function.clickUsingJavascript(reconstatusLink, "Reconciliation Status");
			function.clickUsingJavascript(taxreconarrowlink, "Search recon status");
			function.enterDataAndPressEnterkey(search2box, empName.replace("@mailinator.com", ""), "search input box");
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(text(),'Ready for Review')]][td[contains(text(),'Yes')]][td[contains(text(),'Yes')]]"));
			function.isElementPresent(element, " data present for ER "+empName.replace("@mailinator.com", "").replace("uzioemployer", "")+" with Ready for Review status");

			WebElement searchedelement=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(.,'Yes')]][td[contains(.,'Yes')]][td[contains(.,'Ready for Review')]]/td/div/button[@class='hc-three-dots'])[2]"));
			function.clickUsingJavascript(searchedelement, "three dot for client");

			WebElement viewdetailsLink=  driver.findElement(By.xpath("(//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(.,'Yes')]][td[contains(.,'Yes')]][td[contains(.,'Ready for Review')]]/td/div/button[@class='hc-three-dots']//following-sibling::ul/li/button[contains(text(),'View Details')])[2]"));
			function.clickUsingJavascript(viewdetailsLink, "View Deatils Link");
			
			String ee1=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
			PayrollRunIndividualEEUTPage nvpage = PageFactory.initElements(driver, PayrollRunIndividualEEUTPage.class);
			nvpage.clickuserNameLink(ee1.split(" ")[0].toString());
			validateEmployerAndEmployeeTax();
			WebElement cancelbtn=driver.findElement(By.xpath("//button[contains(.,'Cancel')]"));
			function.clickUsingJavascript(cancelbtn, "");
			WebElement approvebtn=driver.findElement(By.xpath("//button[contains(.,'Approve Payroll')]"));
			Thread.sleep(5000);
			function.clickUsingJavascript(approvebtn, "");
			Thread.sleep(3000);
			function.clickUsingJavascript(submitbutton, "");
			Thread.sleep(3000);
			WebElement updatedelement=driver.findElement(By.xpath("//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(text(),'Approved')]][td[contains(text(),'Yes')]][td[contains(text(),'Yes')]]"));
			function.isElementPresent(updatedelement, " After Payroll approve ER "+empName.replace("@mailinator.com", "").replace("uzioemployer", "")+" with Approved status");


		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void generateReconForUAT(String Environment,String empName)
	{


		try {

			function.clickUsingJavascript(payrollmanagmentlink, "Payroll Managment Link");
			function.clickUsingJavascript(taxreconciliationlink, "Tax Reconcilation Link");
			function.clickUsingJavascript(searcharrowbutton, "search arrow link");
			function.enterAndPressEnterUsingAction(searchinputbox, empName.replace("@mailinator.com", "").replace("uzio", ""), "search input box");
			WebElement checkbox=driver.findElement(By.xpath("//tr[td[contains(.,'"+empName.replace("@mailinator.com", "").replace("uzio", "")+"')]]/td/div/label"));
			function.clickUsingJavascript(checkbox, "selected checkbox");
			function.clickUsingJavascript(initatereconbutton, "Initiate Reconciliation button");

			//Need to check quarter

			String month=function.getcurrentMonth();
			String quarter="";

			if(month.equals("JANUARY")||month.equals("FEBRUARY")||month.equals("MARCH"))
			{

				quarter="Quarter 1";
			}

			else if(month.equals("APRIL")||month.equals("MAY")||month.equals("JUNE"))
			{
				quarter="Quarter 2";
			}

			else if(month.equals("JULY")||month.equals("AUGUST")||month.equals("SEPTEMBER"))
			{
				quarter="Quarter 3";
			}

			else if(month.equals("OCTOBER")||month.equals("NOVEMBER")||month.equals("DECEMBER"))
			{
				quarter="Quarter 4";  
			}

			function.clickUsingJavascript(taxreconyear, "Tax Recon year");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("//li[contains(.,'"+year+"')]"));

			function.clickUsingwait(yearelement, ""+year+" year");

			function.clickUsingJavascript(taxreconquarter, "select quarter ");
			WebElement quarterelement=driver.findElement(By.xpath("//li[contains(.,'"+quarter+"')]"));
			function.clickUsingwait(quarterelement, ""+quarter+" selected");
			function.clickUsingJavascript(submitbutton, "Submit");
			Thread.sleep(10000);
			function.clickUsingJavascript(reconstatusLink, "Reconciliation Status");
			function.clickUsingJavascript(taxreconarrowlink, "Search recon status");
			function.enterAndPressEnterUsingAction(search2box, empName.replace("@mailinator.com", ""), "search input box");
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(text(),'Completed')]][td[contains(text(),'Yes')]][td[contains(text(),'Yes')]]"));
			function.isElementPresent(element, " data present for ER "+empName.replace("@mailinator.com", "").replace("uzioemployer", "")+" with Completed status");

			WebElement searchedelement=driver.findElement(By.xpath("//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(.,'Yes')]][td[contains(.,'Yes')]][td[contains(.,'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.clickUsingJavascript(searchedelement, "three dot for client");

			WebElement viewdetailsLink=  driver.findElement(By.xpath("(//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(.,'Yes')]][td[contains(.,'No')]][td[contains(.,'Completed')]]/td/div/button[@class='hc-three-dots']//following-sibling::ul/li/button)[1]"));
			function.clickUsingJavascript(viewdetailsLink, "View Deatils Link");
			String ee1=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
			PayrollRunIndividualEEUTPage nvpage = PageFactory.initElements(driver, PayrollRunIndividualEEUTPage.class);
			nvpage.clickuserNameLink(ee1.split(" ")[0].toString());
			validateEmployerAndEmployeeTax();


		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void validateEmployerAndEmployeeTax()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("GenerateRconTestData", "Employer Taxes");

		try {
			List<WebElement> row=driver.findElements(By.xpath("//div[@ng-if='page.data.employeeData.employerTaxes.length>0']/div/div/div"));



			for(int i=0;i<row.size();i++)
			{
				List<String> list=new ArrayList<String>();
				int p=i+1;
				List<WebElement> column=driver.findElements(By.xpath("(//div[@ng-if='page.data.employeeData.employerTaxes.length>0']/div/div/div)["+p+"]/div"));

				for(int j=0;j<column.size();j++)
				{

					String text=column.get(j).getText();
					list.add(text);

				}
				map.put(i+1, list);
			}



			Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();

			List<String> list1=data.get(1);
			List<String> list2=data.get(2);
			list1.remove(0);
			list2.remove(0);
			List<String> row1 = Stream.of(list1,list2)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(1, row1);



			Map<Integer, List<String>> dataMap=new LinkedHashMap<Integer, List<String>>();

			List<String> listdata1=data.get(1);
			List<String> listdata2=data.get(2);

			List<String> rowui1 = Stream.of(listdata1,listdata2)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			dataMap.put(1, rowui1);

			if(dataMap.equals(uiMap))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid for Employer Tax ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify Captured Grid for Employer Tax ", ExtentColor.RED));

			}

			function.isElementPresent(novariancefoundtax, "No Variance found Tax");

			List<WebElement> netpayList=driver.findElements(By.xpath("//div[div[@class='cardbox'][div[contains(.,'Net Pay')]]]/div/div[3]/div/div"));

			Map<Integer, List<String>> mapnetPay=new LinkedHashMap<Integer, List<String>>();
			Map<Integer, List<String>> datanetPay=ExcelUtils.readxlsAllrowDataWithoutHeader("GenerateRconTestData", "NetPay");

			List<String> netpayListData=new ArrayList<>();
			for(int i=0;i<netpayList.size();i++)
			{

				String text=netpayList.get(i).getText();
				netpayListData.add(text);
			}

			mapnetPay.put(1, netpayListData);
			if(mapnetPay.equals(datanetPay))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid net Pay ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.INFO, MarkupHelper.createLabel("Unable to Verify Captured Grid Net Pay", ExtentColor.RED));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}




	}

	public boolean capturedGridEEdetailsWithTax()
	{



		boolean flag=false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("paymentMethodForNetPay","AllData");                                                                            

			PayrollRunGridVerificationMainPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationMainPage.class);
			Map<Integer, List<String>> uiMap=mainpage.capturegridAfterPayrollRun();
			if (uiMap.equals(xlsmap)) {
				flag=true;

			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;




	}


	public boolean verifyAllTaxes()
	{
		boolean flag=false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("paymentMethodForNetPay","All Taxes");                                                                            
			Map<Integer, List<String>> uiMap=AllTaxes();
			System.out.println(uiMap);
			System.out.println(xlsmap);
			if (uiMap.equals(xlsmap)) {
				flag=true;

			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;



	}

	public Map<Integer, List<String>> AllTaxes()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();


		try {
			int size=driver.findElements(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[1]/div")).size();

			List<String> headerTextValue=new ArrayList<String>();
			List<String> headerValue=new ArrayList<String>();

			for(int i=1;i<=size;i++) {
				String headerText=driver.findElement(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[1]/div["+i+"]/div[1]/h5")).getText();
				headerTextValue.add(headerText);
			}
			String totalheadertext=driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')])[1]")).getText();
			headerTextValue.add(totalheadertext);
			for(int i=1;i<=size;i++) {
				String value=driver.findElement(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[1]/div["+i+"]/div[2]/h5/div")).getText();
				headerValue.add(value);
			}
			String totalValue=driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')]/../../following-sibling::div/h5/strong/div)[1]")).getText();
			headerValue.add(totalValue);
			map.put(1, headerTextValue);
			map.put(2, headerValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}



	public boolean verifyamountLiabilities()
	{
		boolean flag=false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("paymentMethodForNetPay","Liabilities");                                                                            

			Map<Integer, List<String>> uiMap=amountLiabilities();

			if (uiMap.equals(xlsmap)) {
				flag=true;

			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;



	}




	public boolean verifydebitAmountCalculated()
	{
		boolean flag=false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("paymentMethodForNetPay","Debit");                                                                            

			Map<Integer, List<String>> uiMap=debitAmountCalculate();

			if (uiMap.equals(xlsmap)) {
				flag=true;

			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;



	}

	public Map<Integer, List<String>> debitAmountCalculate()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {
			int size=driver.findElements(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[2]/div")).size();

			List<String> headerTextValue=new ArrayList<String>();
			List<String> headerValue=new ArrayList<String>();

			for(int i=1;i<=size;i++) {
				String headerText=driver.findElement(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[2]/div["+i+"]/div[1]/h5")).getText();
				headerTextValue.add(headerText);
			}
			String totalheadertext=driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')])[2]")).getText();
			headerTextValue.add(totalheadertext);
			for(int i=1;i<=size;i++) {
				String value=driver.findElement(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[2]/div["+i+"]/div[2]/h5/div")).getText();

				headerValue.add(value);
			}
			String totalValue=driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')]/../../following-sibling::div/h5/strong/div)[2]")).getText();
			headerValue.add(totalValue);
			map.put(1, headerTextValue);
			map.put(2, headerValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}


	public Map<Integer, List<String>> amountLiabilities()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {
			int size=driver.findElements(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[3]/div")).size();
			List<String> headerTextValue=new ArrayList<String>();
			List<String> headerValue=new ArrayList<String>();

			for(int i=1;i<=size;i++) {
				String headerText=driver.findElement(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[3]/div["+i+"]/div[1]/h5")).getText();
				headerTextValue.add(headerText);

			}
			String totalheadertext=driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')])[3]")).getText();
			headerTextValue.add(totalheadertext);

			for(int i=1;i<=size;i++) {
				String value=driver.findElement(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[3]/div["+i+"]/div[2]/h5/div")).getText();
				headerValue.add(value);

			}
			String totalValue=driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')]/../../following-sibling::div/h5/strong/div)[3]")).getText();
			headerValue.add(totalValue);
			map.put(1, headerTextValue);
			map.put(2, headerValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}













	public void generateReconForZOHO(String empName)
	{


		try {

			function.clickUsingJavascript(payrollmanagmentlink, "Payroll Managment Link");
			function.clickUsingJavascript(taxreconciliationlink, "Tax Reconcilation Link");
			
			function.clickUsingJavascript(searcharrowbutton, "search arrow link");
			function.enterAndPressEnterUsingAction(searchinputbox, empName.replace("@mailinator.com", ""), "search input box");
			WebElement checkbox=driver.findElement(By.xpath("//tr[td[contains(.,'"+empName.replace("@mailinator.com", "")+"')]]/td/div/label"));
			function.clickUsingJavascript(checkbox, "selected checkbox");
			function.clickUsingJavascript(initatereconbutton, "Initiate Reconciliation button");

			//Need to check quarter

			String month=function.getcurrentMonth();
			String quarter="";

			if(month.equals("JANUARY")||month.equals("FEBRUARY")||month.equals("MARCH"))
			{

				quarter="Quarter 1";
			}

			else if(month.equals("APRIL")||month.equals("MAY")||month.equals("JUNE"))
			{
				quarter="Quarter 2";
			}

			else if(month.equals("JULY")||month.equals("AUGUST")||month.equals("SEPTEMBER"))
			{
				quarter="Quarter 3";
			}

			else if(month.equals("OCTOBER")||month.equals("NOVEMBER")||month.equals("DECEMBER"))
			{
				quarter="Quarter 4";  
			}

			function.clickUsingJavascript(taxreconyear, "Tax Recon year");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("//li[contains(.,'"+year+"')]"));

			function.clickUsingwait(yearelement, ""+year+" year");

			function.clickUsingJavascript(taxreconquarter, "select quarter ");
			WebElement quarterelement=driver.findElement(By.xpath("//li[contains(.,'"+quarter+"')]"));
			function.clickUsingwait(quarterelement, ""+quarter+" selected");
			function.clickUsingJavascript(submitbutton, "Submit");
			Thread.sleep(60000);
			function.clickUsingJavascript(reconstatusLink, "Reconciliation Status");
			function.clickUsingJavascript(taxreconarrowlink, "Search recon status");
			function.enterAndPressEnterUsingAction(search2box, empName.replace("@mailinator.com", ""), "search input box");
			Thread.sleep(30000);
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(text(),'"+empName.replace("@mailinator.com", "")+"')]][td[contains(text(),'Approved')]][td[contains(text(),'No')]][td[contains(text(),'No')]]"));
			function.isElementPresent(element, " data present for ER "+empName.replace("@mailinator.com", "").replace("uzioemployer", "")+" with Approved status");


		} catch (Exception e) {
			e.printStackTrace();
		}

	}













}

