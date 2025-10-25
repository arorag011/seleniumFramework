package uzio.phix.pageObjects;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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


public class ProductionPayrollRegularRunPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	@FindBy(xpath = "//a[@class='next']")
	public WebElement nextBtn;
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startRegularPayrollBtn;
	
	@FindBy(xpath = "//label[@class='customCheckBox customPayrollCheckBox active']")
	public WebElement selectaallcb;
	
	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continueBtn;
	
	
	@FindBy(xpath = "//a[contains(.,'Cancel')]")
	public WebElement cancelLink;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelsecondLink;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;
	
	
	@FindBy(xpath = "//div[contains(@ng-bind-html,'dashboardPayrollData.lastPayroll.grossPay')]")
	public WebElement Grosspaytxt;
	
	@FindBy(xpath = "//div[contains(@ng-bind-html,'dashboardPayrollData.lastPayroll.netPay')]")
	public WebElement netpaytxt;
	

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void lastPayrollRun()
	{
		
		
		try {
			Thread.sleep(5000);
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","Last Payroll");
			String gross=Grosspaytxt.getText();
			String net=netpaytxt.getText();
			
			if(xlsmap.get(2).get(0).toString().equals(gross) && xlsmap.get(2).get(0).toString().equals(net))
			{
				
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Grid  for Payroll Gross and Net Pay after PayrollRun ", ExtentColor.GREEN));
			}
				 else {
					childTest.log(Status.INFO, MarkupHelper.createLabel("Payroll Gross and Net Pay after  PayrollRun ", ExtentColor.GREEN));

				}
			getScreenshot("1");
			
		} catch (Exception e) {
			e.printStackTrace();
			childTest.log(Status.INFO, MarkupHelper.createLabel("Failed to Verify  Grid  for Payroll Gross and Net Pay after  PayrollRun ", ExtentColor.RED));

		}
		
	}
	public void cancelPayrollAndverifyPage()
	{
		
		try {
			
			function.scrollIntoElement(cancelLink, "");
			function.clickUsingJavascript(cancelLink, "Cancel Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(7000);
			function.isElementPresent(startRegularPayrollBtn, "Start Regular Payroll");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}
	public void cancelLastPayrollAndverifyPage()
	{
		
		try {
			
			function.scrollIntoElement(cancelsecondLink, "");
			function.clickUsingJavascript(cancelsecondLink, "Cancel Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(7000);
			function.isElementPresent(startRegularPayrollBtn, "Start Regular Payroll");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}
	
	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	
	public void clickOnStartRegularPayroll()
	{
		function.clickUsingwait(startRegularPayrollBtn, "StartRegularPayroll");
	}
	
	
	
	   
	public boolean verifyCapturedGridBeforePayrollRun()
	{
		boolean flag=false;
		
		try {
			Thread.sleep(7000);
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowDataWithoutHeader("ProductionPayrollGridVerification","Payroll Grid Before Change");                                                                            
			NewUIUXPayrollPage mainpage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			Map<Integer, List<String>> uiMap=mainpage.readgridEarningUiData();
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
	
	public void clickOnContinueButton()
	{
		try {
			 Thread.sleep(12000);
			 function.clickUsingJavascript(continueBtn, "Continue button");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public boolean verifyCapturedGridafterGridValueChanged()
	{
		boolean flag=false;
		
		try {
			
			Thread.sleep(7000);
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowDataWithoutHeader("ProductionPayrollGridVerification","PayrollGridData");                                                                            
	   		Map<Integer, List<String>> uiMap=captureGriddataBeforePayrollRun();
	   		if (uiMap.equals(xlsmap)) {
	   			flag=true;
				
			} 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
		
	}
	
	
	
	public boolean verifyCapturedHeaderGridBeforePayrollRun()
	{
		boolean flag=false;
		
		try {
			
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","GridHeader");                                                                            
			
	   		Map<Integer, List<String>> uiMap=allheaderCollection();
	   		
	   		if (uiMap.equals(xlsmap)) {
	   			flag=true;
				
			} 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
		
	}
	
	
	public boolean verifyGridAfterPayrollRun()
	{
		boolean flag=false;
		
		try {
			
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","Payroll Run Data");                                                                            
			
	   		Map<Integer, List<String>> uiMap=capturegridAfterPayrollRun();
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
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","All Taxes");                                                                            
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
	
	
	public boolean verifyDebitAndPayrollCost()
	{
		boolean flag=false;

		try {
			String debitTotal=driver.findElement(By.xpath("//div[@ng-bind-html='costToCompanyTotal()']")).getText();
			String liablitiesTotal=driver.findElement(By.xpath("//div[@ng-bind-html='getLiabilityTotal()']")).getText();
			
			String payrollcost=driver.findElement(By.xpath("//span[@ng-bind-html='payrollCost()']")).getText();
			double debitTotalValue=Double.parseDouble(debitTotal.replace("$","").replace(",", ""));
			double liablitiesTotalValue=Double.parseDouble(liablitiesTotal.replace("$","").replace(",", ""));
			double payrollCostValue=Double.parseDouble(payrollcost.replace("$","").replace(",", ""));
			
			
            //int size=driver.findElements(By.xpath("//tfoot/tr/th")).size();
            //int updatedvalue=size-1;
			String netPay=driver.findElement(By.xpath("//span[@ng-bind-html='directDeposits()']")).getText();
			String debitamount=driver.findElement(By.xpath("//span[@ng-bind-html='directDeposits()']")).getText();
			double netPayValue=Double.parseDouble(netPay.replace("$","").replace(",", ""));
			double debitamountValue=Double.parseDouble(debitamount.replace("$","").replace(",", ""));
			
			double firstResult=debitTotalValue+liablitiesTotalValue;
			DecimalFormat df = new DecimalFormat("0.00");
			String firstResultUpdated=df.format(firstResult);
			String payrollCostValueUpdated=df.format(payrollCostValue);
			if(String.valueOf(firstResultUpdated).equals(String.valueOf(payrollCostValueUpdated)) && String.valueOf(netPayValue).equals(String.valueOf(debitamountValue)))
			{
				flag=true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	}
	
	
	
	public boolean verifyPayrollTotal()
	{
		boolean flag=false;
		
		try {
			
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","Payroll Total");                                                                            
			
	   		List<String> uiMap=capturePayrollTotal();
	   		int count=0;
	   		
	   		for(Map.Entry<Integer, List<String>> m1:xlsmap.entrySet())
	   		{
	   			
	   			if(m1.getValue().get(0).toString().equals(uiMap.get(count).toString()))
	   			{
	   				flag=true;
	   				count++;
	   			}
	   			
	   			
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
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","Debit");                                                                            
			
	   		Map<Integer, List<String>> uiMap=debitAmountCalculate();
	   		
	   		if (uiMap.equals(xlsmap)) {
	   			flag=true;
				
			} 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
		
	}
	
	public boolean verifyamountLiabilities()
	{
		boolean flag=false;
		
		try {
			
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("ProductionPayrollGridVerification","Liabilities");                                                                            
			
	   		Map<Integer, List<String>> uiMap=amountLiabilities();
	   		
	   		if (uiMap.equals(xlsmap)) {
	   			flag=true;
				
			} 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	public Map<Integer, List<String>> captureGriddataBeforePayrollRun() {
		
		Map<Integer, List<String>> gridMap=new LinkedHashMap<Integer, List<String>>();

		try {
			
			int empCount=driver.findElements(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr")).size();
			
			for(int i=1;i<=empCount;i++)
			{
				List<String> rowData=new ArrayList<String>();
				String empName="";
				int emprowCount=driver.findElements(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td")).size();
				
				
				for (int j = 1; j <= emprowCount; j++) {
					
					
					if(j==1)
					{
						
						String empCheckbox=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/label")).getAttribute("class");
						rowData.add(empCheckbox);
						
					}
					if(j==2)
					{
						
				empName=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]")).getText();
				String empvalue[]=empName.split("\n");
				rowData.add(empvalue[0].toString().trim()+" "+empvalue[1].toString().trim());
					}
					
					if(j==4)
					{
						String regularHour = driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input")).getAttribute("value");
						rowData.add(regularHour);
					}
					
					if(j>=5 && j<=6 || j>=10 && j<=12)
					{
						
			String dollorValue=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/div")).getText();
			
			String inputValue=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/input")).getAttribute("value");
			
			rowData.add(dollorValue+inputValue.trim());
			
					}
				
		
					if(j>=7 && j<=9 || j>=13 && j<=15)
					{
						
					
						String inputValue=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input")).getAttribute("value");
						if(!(inputValue.equals("")))
						{
						rowData.add(inputValue.trim());
						}
					}
					
					if(j==16)
					{
						String inputValue=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div")).getText();
						rowData.add(inputValue.trim());
						
					}
					
					gridMap.put(i, rowData);
					
				}
				
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return gridMap;
		
		
	} 	
	
	
     public void modifyGridData() {
 		

 		try {
 			
 	         Actions action = new Actions(driver); 
 			 JavascriptExecutor js = (JavascriptExecutor) driver;
              Thread.sleep(7000);
 			for(int i=1;i<2;i++)
 			{
 				int emprowCount=driver.findElements(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td")).size();
 				
 				for (int j = 1; j <= emprowCount; j++) {
 					
 					
 					if(j==8)
 					{
 						 js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/input")));
 				         WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/input"));
 				         element.click();
 				         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
 				         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
 				         element.sendKeys("100.00");
 						
 					}
 					if(j==14)
 					{
  
 				         js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/input")));
 				         WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/div/input"));
 				         element.click();
 				         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
 				         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
 				         element.sendKeys("1000.00");
 				         
 				         
 					}
 					
 						
 					if(j==16)
 					{
 						 js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input")));
 				         WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input"));
 				         element.click();
 				         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
 				         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
 				         element.sendKeys("1");
 				         
 					}
 				
 		
 					if(j==17)
 					{
 					
 						Thread.sleep(3000);
 						js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input")));
 				         WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input"));
 				         element.click();
 				         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
 				         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
 				         element.sendKeys("2");
 				         
 					}
 					
 					if(j==18)
 					{
 						 Thread.sleep(3000);
 				         js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input")));
 				         WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr["+i+"]/td["+j+"]/input"));
 				         element.click();
 				         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
 				         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
 				         element.sendKeys("2.5");
 					
 					}
 					
 					
 				}
 				
 			}
 			
 			 js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[3]/td[1]")));
 	         WebElement element=driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[2]/td[3]/input"));
 	         element.click();
 	         action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
 	         action.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE)).build().perform();
 	         element.sendKeys("70");
 	         action.click(element).sendKeys(Keys.TAB).build().perform();			
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 		
 		
 	} 	
	
	
	public Map<Integer, List<String>> capturegridAfterPayrollRun()
	{
		
		
		Map<Integer, List<String>> gridMap=new LinkedHashMap<Integer, List<String>>();
		try {
		Thread.sleep(10000);
		int rowSize=driver.findElements(By.xpath("//tbody/tr")).size();
		List<WebElement> allheader=driver.findElements(By.xpath("//thead/tr/th[contains(@class,'sorting')]"));
		List<String> listHeader=new ArrayList<String>();
		
		for(int k=0;k<allheader.size();k++)
		{
			
			if(k!=1)
			{
			listHeader.add(allheader.get(k).getText());
			}
		}
		System.out.println(listHeader);
		gridMap.put(1, listHeader);
		for(int i=1;i<=rowSize;i++)
		{
		List<String> cellData=new ArrayList<String>();
		
			Thread.sleep(3000);
		int cellCount=driver.findElements(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,'disabled'))][not(contains(@data-handler,'selectDay'))]")).size();
		
		for(int j=1;j<=cellCount;j++)
		{
			if(j==1)
			{
			String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,'disabled'))][not(contains(@data-handler,'selectDay'))]["+j+"]/a")).getText();
			cellData.add(gridValue);
			}
			else if(j>2)
			{
			String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,'disabled'))][not(contains(@data-handler,'selectDay'))]["+j+"]")).getText();
			cellData.add(gridValue);

			}
			
			
		}
		gridMap.put(i+1, cellData);
		}
		
			Thread.sleep(3000);
			function.clickUsingJavascript(nextBtn, "next button");
			Thread.sleep(3000);
			for(int i=1;i<=rowSize;i++)
			{
			List<String> cellData=new ArrayList<String>();
			int cellCount=driver.findElements(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,'disabled'))][not(contains(@data-handler,'selectDay'))]")).size();
			
			for(int j=1;j<=cellCount;j++)
			{
				if(j==1)
				{
				String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,'disabled'))][not(contains(@data-handler,'selectDay'))]["+j+"]/a")).getText();
				cellData.add(gridValue);
				}
				else if(j>2)
				{
				Thread.sleep(3000);
				String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,'disabled'))][not(contains(@data-handler,'selectDay'))]["+j+"]")).getText();
				cellData.add(gridValue);

				}
				
			}
			
			gridMap.put(i+6, cellData);
			
		}
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return gridMap;
		
		
	}
	
	public  List<String> capturePayrollTotal()
	{
		List<String> list=new ArrayList<String>();
		try {
			
		    int rowsize=driver.findElements(By.xpath("//tfoot/tr/th")).size();
			for(int i=1;i<=rowsize;i++)
			{
				String text=driver.findElement(By.xpath("//tfoot/tr/th["+i+"]")).getText();
				list.add(text);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
		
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
	
	
	
	
	public Map<Integer, List<String>> allheaderCollection()
	{
		
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		try {
			
			List<WebElement> headerList=driver.findElements(By.xpath("//thead/tr/th/div/span[1]"));
            List<String> mainHeaderValue=new ArrayList<String>();
            JavascriptExecutor js = (JavascriptExecutor) driver;
			for(int p=0;p<headerList.size()-1;p++)
			{
				
			
			if(p==0)
			{
	            js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("(//thead/tr/th/div/span[1])["+p+1+"]")));
				String headerValue=headerList.get(p).getText();
				 mainHeaderValue.add(headerValue);
				
			}
			if(p>=1 && p<=16)
			{
				int value=p+1;
	            js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("(//thead/tr/th/div/span[1])["+value+"]")));
				String headerValue=headerList.get(p).getText();
				String headerValuesplit[]=headerValue.split("\n");
				mainHeaderValue.add(headerValuesplit[0].toString().trim()+" "+headerValuesplit[1].toString().trim());

			}
			if(p==17)
			{
                String additionalText="Total Earning";
				mainHeaderValue.add(additionalText+" "+"($)");

				
			}
			
			}
			map.put(1, mainHeaderValue);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
	}
	
	
	

	

	

	
}
