package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;


public class SupplementFlatRateTaxableWageMAPage extends BaseTestClass {
	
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
		List<WebElement> taxType=driver.findElements(By.xpath("//div[@class='leftFixed']/div[contains(@ng-repeat,'employeeTax')]"));
		List<String> taxTypeValue=new ArrayList<String>();
       List<String> systemValue=new ArrayList<String>();
       List<String> adjustedValue=new ArrayList<String>();
       List<String> ytdTaxableValue=new ArrayList<String>();
       List<String> MAStateincomeTaxValue=new ArrayList<String>();
       List<String> MApaidfamilyleaveTaxValue=new ArrayList<String>();
       List<String> MAmedicalTaxValue=new ArrayList<String>();
       List<String> additionalmedicareTaxValue=new ArrayList<String>();


       String dollor="$ ";
		for(int i=0;i<taxType.size();i++)
        {
        	taxTypeValue.add(taxType.get(i).getText().toString());
        	
        }
		List<WebElement> fitData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[1]/div//input[not(contains(@type,'hidden'))]"));
		List<WebElement> ficaData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[2]/div//input[not(contains(@type,'hidden'))]"));
		List<WebElement> medicareData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[3]/div//input[not(contains(@type,'hidden'))]"));
		List<WebElement> maStateincomeTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[4]/div//input[not(contains(@type,'hidden'))]"));
		List<WebElement> mapaidfamilyleaveTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[5]/div//input[not(contains(@type,'hidden'))]"));
		List<WebElement> mamedicalTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[6]/div//input[not(contains(@type,'hidden'))]"));
		List<WebElement> additionalmedicareTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employeeTax')])[7]/div//input[not(contains(@type,'hidden'))]"));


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
		
		for(int i=0;i<maStateincomeTaxData.size();i++)
		{
			MAStateincomeTaxValue.add(dollor+maStateincomeTaxData.get(i).getAttribute("value").toString());
			
		}
		MAStateincomeTaxValue.add(0, taxTypeValue.get(3));
		
		
		for(int i=0;i<mapaidfamilyleaveTaxData.size();i++)
		{
			MApaidfamilyleaveTaxValue.add(dollor+mapaidfamilyleaveTaxData.get(i).getAttribute("value").toString());
			
		}
		MApaidfamilyleaveTaxValue.add(0, taxTypeValue.get(4));
		
		
		for(int i=0;i<mamedicalTaxData.size();i++)
		{
			MAmedicalTaxValue.add(dollor+mamedicalTaxData.get(i).getAttribute("value").toString());
			
		}
		MAmedicalTaxValue.add(0, taxTypeValue.get(5));
		
		for(int i=0;i<additionalmedicareTaxData.size();i++)
		{
			additionalmedicareTaxValue.add(dollor+additionalmedicareTaxData.get(i).getAttribute("value").toString());
			
		}
		additionalmedicareTaxValue.add(0, taxTypeValue.get(6));
		
		
		map.put(1, systemValue);
		map.put(2, adjustedValue);
		map.put(3, ytdTaxableValue);
		map.put(4, MAStateincomeTaxValue);
		map.put(5, MApaidfamilyleaveTaxValue);
		map.put(6, MAmedicalTaxValue);
		map.put(7, additionalmedicareTaxValue);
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
	List<WebElement> taxType=driver.findElements(By.xpath("//div[@class='leftFixed']/div[contains(@ng-repeat,'employerTax')]"));
	List<String> taxTypeValue=new ArrayList<String>();
   List<String> systemValue=new ArrayList<String>();
   List<String> adjustedValue=new ArrayList<String>();
   List<String> ytdTaxableValue=new ArrayList<String>();
   List<String> MAStateincomeTaxValue=new ArrayList<String>();
   List<String> MApaidfamilyleaveTaxValue=new ArrayList<String>();
   List<String> MAmedicalTaxValue=new ArrayList<String>();
   
   List<String> MAcovidTaxValue=new ArrayList<String>();
   List<String> MAsutaTaxValue=new ArrayList<String>();
   List<String> MAworktrainingTaxValue=new ArrayList<String>();



   String dollor="$ ";
	for(int i=0;i<taxType.size();i++)
    {
    	taxTypeValue.add(taxType.get(i).getText().toString());
    	
    }
	List<WebElement> fitData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[1]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> ficaData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[2]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> medicareData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[3]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> maStateincomeTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[4]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> mapaidfamilyleaveTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[5]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> mamedicalTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[6]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> macovidTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[7]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> masutaTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[8]/div//input[not(contains(@type,'hidden'))]"));
	List<WebElement> maworktrainingTaxData=driver.findElements(By.xpath("(//div[@class='scrollable']/div[contains(@ng-repeat,'employerTax')])[9]/div//input[not(contains(@type,'hidden'))]"));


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
	
	for(int i=0;i<maStateincomeTaxData.size();i++)
	{
		MAStateincomeTaxValue.add(dollor+maStateincomeTaxData.get(i).getAttribute("value").toString());
		
	}
	MAStateincomeTaxValue.add(0, taxTypeValue.get(3));
	
	
	for(int i=0;i<mapaidfamilyleaveTaxData.size();i++)
	{
		MApaidfamilyleaveTaxValue.add(dollor+mapaidfamilyleaveTaxData.get(i).getAttribute("value").toString());
		
	}
	MApaidfamilyleaveTaxValue.add(0, taxTypeValue.get(4));
	
	
	for(int i=0;i<mamedicalTaxData.size();i++)
	{
		MAmedicalTaxValue.add(dollor+mamedicalTaxData.get(i).getAttribute("value").toString());
		
	}
	MAmedicalTaxValue.add(0, taxTypeValue.get(5));
	
	for(int i=0;i<macovidTaxData.size();i++)
	{
		MAcovidTaxValue.add(dollor+macovidTaxData.get(i).getAttribute("value").toString());
		
	}
	MAcovidTaxValue.add(0, taxTypeValue.get(6));
	
	
	for(int i=0;i<masutaTaxData.size();i++)
	{
		MAsutaTaxValue.add(dollor+masutaTaxData.get(i).getAttribute("value").toString());
		
	}
	MAsutaTaxValue.add(0, taxTypeValue.get(7));
	
	
	for(int i=0;i<maworktrainingTaxData.size();i++)
	{
		MAworktrainingTaxValue.add(dollor+maworktrainingTaxData.get(i).getAttribute("value").toString());
		
	}
	MAworktrainingTaxValue.add(0, taxTypeValue.get(8));
	
	
	
	map.put(1, systemValue);
	map.put(2, adjustedValue);
	map.put(3, ytdTaxableValue);
	map.put(4, MAStateincomeTaxValue);
	map.put(5, MApaidfamilyleaveTaxValue);
	map.put(6, MAmedicalTaxValue);
	map.put(7, MAcovidTaxValue);
	map.put(8, MAsutaTaxValue);
	map.put(9, MAworktrainingTaxValue);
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
