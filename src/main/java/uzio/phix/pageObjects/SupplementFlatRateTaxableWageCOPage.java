package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.ExcelUtils;


public class SupplementFlatRateTaxableWageCOPage extends BaseTestClass {
	
	@FindBy(xpath = "//p[@class='text-center ng-binding']")
	public WebElement upcomingPayrollDate;
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "(//label[@id='selectAllHeader'])[3]")
	public WebElement selectAllHeadercb;
	
	@FindBy(xpath = "//button[@ng-click='editEmployeeSummary()']")
	public WebElement editEESummaryLink;
	
	@FindBy(xpath = "//span[span[contains(.,' Employee Taxes')]]/i")
	public WebElement employeeTaxLink;
	
	@FindBy(xpath = "//button[@class='btn-link filterButtonAlign']")
	public WebElement dollorSymbolBtn;
	
	@FindBy(xpath = "//label[@class='customCheckBox grayText ng-binding'][contains(.,'Flag Flat')]")
	public WebElement flagflatCb;
	
	@FindBy(xpath = "//label[@class='customCheckBox grayText ng-binding'][contains(.,'Flag Hour')]")
	public WebElement flagHourCb;
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
public  Map<Integer, List<String>> employeeTaxGridData()
{
    Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

	try {
		List<WebElement> taxType=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')]/td[@class='grayText lead ng-binding']"));
		List<String> taxTypeValue=new ArrayList<String>();
       List<String> systemValue=new ArrayList<String>();
       List<String> adjustedValue=new ArrayList<String>();
       List<String> ytdTaxableValue=new ArrayList<String>();
       List<String> coStateTaxValue=new ArrayList<String>();
       List<String> coglendadeTaxValue=new ArrayList<String>();


       String dollor="$ ";
		for(int i=0;i<taxType.size();i++)
        {
        	taxTypeValue.add(taxType.get(i).getText().toString());
        	
        }
		List<WebElement> fitData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][1]/td//div/input"));
		List<WebElement> ficaData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][2]/td//div/input"));
		List<WebElement> medicareData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][3]/td//div/input"));
		List<WebElement> coStateTaxData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][5]/td//div/input"));
		List<WebElement> coglendadeStateTaxData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][6]/td//div/input"));

		for(int i=0;i<fitData.size();i++)
		{
			systemValue.add(dollor+fitData.get(i).getAttribute("value").toString());
			
		}
		systemValue.add(0, taxTypeValue.get(0));
		for(int i=0;i<ficaData.size();i++)
		{
			adjustedValue.add(dollor+ficaData.get(i).getAttribute("value").toString());
			
		}
		adjustedValue.add(0, taxTypeValue.get(1));
		for(int i=0;i<medicareData.size();i++)
		{
			ytdTaxableValue.add(dollor+medicareData.get(i).getAttribute("value").toString());
			
		}
		ytdTaxableValue.add(0, taxTypeValue.get(2));
		
		for(int i=0;i<coStateTaxData.size();i++)
		{
			coStateTaxValue.add(dollor+coStateTaxData.get(i).getAttribute("value").toString());
			
		}
		coStateTaxValue.add(0, taxTypeValue.get(3));
		
		for(int i=0;i<coglendadeStateTaxData.size();i++)
		{
			coglendadeTaxValue.add(dollor+coglendadeStateTaxData.get(i).getAttribute("value").toString());
			
		}
		coglendadeTaxValue.add(0, taxTypeValue.get(4));
		
		
	
		
		map.put(1, systemValue);
		map.put(2, adjustedValue);
		map.put(3, ytdTaxableValue);
		map.put(4, coStateTaxValue);
		map.put(5, coglendadeTaxValue);
		
		System.out.println(map);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return map;

}

public  Map<Integer, List<String>> employerTaxGridData()
{
    Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

	try {
		List<WebElement> taxType=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employerTax')]/td[@class='grayText lead ng-binding']"));
		List<String> taxTypeValue=new ArrayList<String>();
       List<String> systemValue=new ArrayList<String>();
       List<String> adjustedValue=new ArrayList<String>();
       List<String> ytdTaxableValue=new ArrayList<String>();
       List<String> coStateTaxValue=new ArrayList<String>();
       List<String> coglendadeTaxValue=new ArrayList<String>();


       String dollor="$ ";
		for(int i=0;i<taxType.size();i++)
        {
        	taxTypeValue.add(taxType.get(i).getText().toString());
        	
        }
		List<WebElement> fitData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employerTax')][1]/td//div/input"));
		List<WebElement> ficaData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employerTax')][2]/td//div/input"));
		List<WebElement> medicareData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employerTax')][3]/td//div/input"));
		List<WebElement> coStateTaxData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employerTax')][4]/td//div/input"));
		List<WebElement> coglendadeStateTaxData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employerTax')][5]/td//div/input"));

		for(int i=0;i<fitData.size();i++)
		{
			systemValue.add(dollor+fitData.get(i).getAttribute("value").toString());
			
		}
		systemValue.add(0, taxTypeValue.get(0));
		for(int i=0;i<ficaData.size();i++)
		{
			adjustedValue.add(dollor+ficaData.get(i).getAttribute("value").toString());
			
		}
		adjustedValue.add(0, taxTypeValue.get(1));
		for(int i=0;i<medicareData.size();i++)
		{
			ytdTaxableValue.add(dollor+medicareData.get(i).getAttribute("value").toString());
			
		}
		ytdTaxableValue.add(0, taxTypeValue.get(2));
		
		for(int i=0;i<coStateTaxData.size();i++)
		{
			coStateTaxValue.add(dollor+coStateTaxData.get(i).getAttribute("value").toString());
			
		}
		coStateTaxValue.add(0, taxTypeValue.get(3));
		
		for(int i=0;i<coglendadeStateTaxData.size();i++)
		{
			coglendadeTaxValue.add(dollor+coglendadeStateTaxData.get(i).getAttribute("value").toString());
			
		}
		coglendadeTaxValue.add(0, taxTypeValue.get(4));
		
		
	
		
		map.put(1, systemValue);
		map.put(2, adjustedValue);
		map.put(3, ytdTaxableValue);
		map.put(4, coStateTaxValue);
		map.put(5, coglendadeTaxValue);
		
		System.out.println(map);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return map;

}

public  Map<Integer, List<String>> employeeTaxGridDataMonthly()
{
    Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

	try {
		List<WebElement> taxType=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')]/td[@class='grayText lead ng-binding']"));
		List<String> taxTypeValue=new ArrayList<String>();
       List<String> systemValue=new ArrayList<String>();
       List<String> adjustedValue=new ArrayList<String>();
       List<String> ytdTaxableValue=new ArrayList<String>();
       List<String> coTaxValue=new ArrayList<String>();
       List<String> cocityaxValue=new ArrayList<String>();


       String dollor="$ ";
		for(int i=0;i<taxType.size();i++)
        {
        	taxTypeValue.add(taxType.get(i).getText().toString());
        	
        }
		List<WebElement> fitData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][1]/td//div/input"));
		List<WebElement> ficaData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][2]/td//div/input"));
		List<WebElement> medicareData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][3]/td//div/input"));
		List<WebElement> coStateTaxData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][4]/td//div/input"));
		List<WebElement> cocityTaxData=driver.findElements(By.xpath("//tbody/tr[contains(@ng-repeat,'employeeTax')][5]/td//div/input"));


		for(int i=0;i<fitData.size();i++)
		{
			systemValue.add(dollor+fitData.get(i).getAttribute("value").toString());
			
		}
		systemValue.add(0, taxTypeValue.get(0));
		for(int i=0;i<ficaData.size();i++)
		{
			adjustedValue.add(dollor+ficaData.get(i).getAttribute("value").toString());
			
		}
		adjustedValue.add(0, taxTypeValue.get(1));
		for(int i=0;i<medicareData.size();i++)
		{
			ytdTaxableValue.add(dollor+medicareData.get(i).getAttribute("value").toString());
			
		}
		ytdTaxableValue.add(0, taxTypeValue.get(2));
		
		for(int i=0;i<coStateTaxData.size();i++)
		{
			coTaxValue.add(dollor+coStateTaxData.get(i).getAttribute("value").toString());
			
		}
		coTaxValue.add(0, taxTypeValue.get(3));
		
		for(int i=0;i<coStateTaxData.size();i++)
		{
			cocityaxValue.add(dollor+cocityTaxData.get(i).getAttribute("value").toString());
			
		}
		cocityaxValue.add(0, taxTypeValue.get(4));
		
		
	
		
		map.put(1, systemValue);
		map.put(2, adjustedValue);
		map.put(3, ytdTaxableValue);
		map.put(4, coTaxValue);
		map.put(5, cocityaxValue);
		
		System.out.println(map);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return map;

}
	public void clickOnPayrollMainMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
	}
	
	
	public void clickOnemployeeTaxLink()
	{
		function.clickUsingJavascript(employeeTaxLink, "Employee Tax Link");
	}
	
	
	public void clickOneditEESummaryLink()
	{
		function.clickUsingJavascript(editEESummaryLink, "Edit Employee Summary Link");
	}
	
	
	public void deslectAllHeaderCheckbox()
	{
		try {
			Thread.sleep(3000);
			function.clickUsingJavascript(selectAllHeadercb, "SelectAll header checkbox");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void selectEmployeeCheckbox(String empName)
	{
		try {
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//tbody/tr[td[contains(text(),'"+empName.split(" ")[0].toString()+"')]]/td/div[@class='checkbox']/label)[2]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on checkbox for "+empName+" ", ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To clicked on checkbox for "+empName+" ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	
	public void selectEmployee5Checkbox(String empName)
	{
		try {
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//tbody/tr[td[contains(text(),'"+empName.split(" ")[0].toString()+"')]]/td/div[@class='checkbox']/label)[2]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on checkbox for "+empName+" ", ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To clicked on checkbox for "+empName+" ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	
	
	
	public void modifyEmployee5RegularPayType()
	{
		
		try {
			Actions action=new Actions(driver);
			 WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[4]/td[5]//input"));
	         element.click();
	         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
	         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
	         element.sendKeys("35300");
	         action.click(element).sendKeys(Keys.TAB).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully entered data 35300 for Regular Pay type", ExtentColor.GREEN));

			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Enter Regular PayType Data For Employee ", ExtentColor.RED));

			e.printStackTrace();
			
		}
		
	}
	
	
	public boolean individuallEE5gridverification(String paydate,List<String> calendarData )
	{
		boolean flag=false;
		PayrollRunIndividualEECOPage page=new PayrollRunIndividualEECOPage();
		try {
			if(calendarData.contains(paydate))
			{
				Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationCO", "Second Pay Alexander Ind_Month");
		 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
		 
		         
				Map<Integer, List<String>> hourAndEarning=page.hourAndEarningUIData();
				List<String> list1=hourAndEarning.get(1);
				
				Map<Integer, List<String>> hourAndearningfooter=page.hourAndearningFooter();
				List<String> list2=hourAndearningfooter.get(1);
				Map<Integer, List<String>> taxesUI=page.taxesUIData();
				List<String> list5=taxesUI.get(1);
				List<String> list12=taxesUI.get(2);
				List<String> list13=taxesUI.get(3);
				
				Map<Integer, List<String>> taxesfooter=page.taxesUIFooterData();
				List<String> list6=taxesfooter.get(1);
				Map<Integer, List<String>> netPayUI=page.netPayDistribution();
				List<String> list7=netPayUI.get(1);
				List<String> list8=netPayUI.get(2);
				List<String> list9=netPayUI.get(3);
				
				Map<Integer, List<String>> ertaxesUI=page.erTaxesUIData();
				List<String> list10=ertaxesUI.get(1);
				List<String> list14=ertaxesUI.get(2);
				Map<Integer, List<String>> ertaxesfooter=page.erTaxesUIFooterData();
				List<String> list11=ertaxesfooter.get(1);
				
		         list8.remove(0);
		         list9.remove(0);
				

				List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
		                .flatMap(Collection::stream)
		                .collect(Collectors.toList()); 
				List<String> row2=Stream.of(list12,list14)
		                .flatMap(Collection::stream)
		                .collect(Collectors.toList()); 
				uiMap.put(1, row1);
				uiMap.put(2, row2);
				uiMap.put(3, list13);
				
				 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
				    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
				 	

				    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
			            	taxesUI.size()==3 && taxesfooter.size()==1 && netPayUI.size()==3 &&
			            	ertaxesUI.size()==2 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
			            		 
			            		)		
			        {
			        	flag=false;
			        }
				
				
		        flag=uiMap.equals(data);
		        System.out.println(data);
		        System.out.println(uiMap);	
			}
			else
			{
				Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationCO", "Second Pay Alexander Ind Grid");
		 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
		 
		         
				Map<Integer, List<String>> hourAndEarning=page.hourAndEarningUIData();
				List<String> list1=hourAndEarning.get(1);
				
				Map<Integer, List<String>> hourAndearningfooter=page.hourAndearningFooter();
				List<String> list2=hourAndearningfooter.get(1);
				Map<Integer, List<String>> taxesUI=page.taxesUIData();
				List<String> list5=taxesUI.get(1);
				List<String> list12=taxesUI.get(2);
				
				Map<Integer, List<String>> taxesfooter=page.taxesUIFooterData();
				List<String> list6=taxesfooter.get(1);
				Map<Integer, List<String>> netPayUI=page.netPayDistribution();
				List<String> list7=netPayUI.get(1);
				List<String> list8=netPayUI.get(2);
				List<String> list9=netPayUI.get(3);
				
				Map<Integer, List<String>> ertaxesUI=page.erTaxesUIData();
				List<String> list10=ertaxesUI.get(1);
				Map<Integer, List<String>> ertaxesfooter=page.erTaxesUIFooterData();
				List<String> list11=ertaxesfooter.get(1);
				
		         list8.remove(0);
		         list9.remove(0);
				

				List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
		                .flatMap(Collection::stream)
		                .collect(Collectors.toList()); 
				List<String> row2=Stream.of(list12)
		                .flatMap(Collection::stream)
		                .collect(Collectors.toList()); 
				uiMap.put(1, row1);
				uiMap.put(2, row2);
				
				 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
				    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
				 	

				    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
			            	taxesUI.size()==2 && taxesfooter.size()==1 && netPayUI.size()==3 &&
			            	ertaxesUI.size()==1 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
			            		 
			            		)		
			        {
			        	flag=false;
			        }
				
				
		        flag=uiMap.equals(data);
		        System.out.println(data);
		        System.out.println(uiMap);
			}
		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void clickOnEmployeeLink(String empName)
	{
		try {
			driver.findElement(By.xpath("//tr/td[contains(.,'"+empName.split(" ")[0].toString()+"')]/a")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on Link for "+empName+" ", ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To clicked on Link for "+empName+" ", ExtentColor.RED));

			e.printStackTrace();
		}
		
	}
	
	public String getPayCheckIdentfier()
	{
		String paycheckidentidierValue="";
		try {
			String url=driver.getCurrentUrl();
			String urlData[]=url.split("editEmployeeSummaryDetails");
			String paycheck[]=urlData[1].split("/");
			paycheckidentidierValue=paycheck[1];
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return paycheckidentidierValue;
		
	}
	
	public String getEmployeeCode()
	{
		String employeeCodeValue="";
		try {
			String url=driver.getCurrentUrl();
			String urlData[]=url.split("editEmployeeSummaryDetails");
			String paycheck[]=urlData[1].split("/");
			employeeCodeValue=paycheck[2];
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employeeCodeValue;
		
	}
	

	public void clickOndollorSymbolButton()
	{
		function.clickUsingJavascript(dollorSymbolBtn, "dollor Symbol Button");
	}

	public void selectFlagFlatCheckbox()
	{
		function.clickUsingJavascript(flagflatCb, "select FlagFlat Checkbox");
	}

	public void selectFlagHourCheckbox()
	{
		function.clickUsingJavascript(flagHourCb, "select Flag Hour Checkbox");
	}
	
	public String getDBDataTaxablWageAndAfterLimit(String DBUrl,String DBport,String DBSID,String DBUserName,String DBPassword,String paycheckIdentifier,String employeecode,String columnName)
	{
		String data="";
		try {
			
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			data=DBUtils.FetchColumnValue("select pft.* from UPS_EMPLOYER_PAYCHECK_DETAIL epd\r\n" + 
					"join ups_paycheck_detail pd on pd.EMP_PAYCHECK_ID = epd.id\r\n" + 
					"join EMPLOYER_ORGANIZATION eo on eo.ein = epd.EMPLOYER_ORG_EIN\r\n" + 
					"join UPS_PAYCHECK_FEDERAL_TAX pft on pft.PAYCHECK_ID = pd.id\r\n" + 
					"where epd.EMP_PAYCHECK_IDENTIFIER = '"+paycheckIdentifier+"'\r\n" + 
					"and pft.tax_type = 'FEDERAL_INCOME_TAX'\r\n" + 
					"and pft.EMPLOYEE_CODE= '"+employeecode+"' \r\n" + 
					"and epd.DELETED = 0 and pd.DELETED = 0 order by 1 desc", columnName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
		
		
	}
	
	
	
}
