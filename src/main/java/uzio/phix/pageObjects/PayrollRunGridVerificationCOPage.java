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

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class PayrollRunGridVerificationCOPage extends BaseTestClass {

	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//a[@class='previous']")
	public WebElement backBtn;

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

	@FindBy(xpath = "//div[h4/strong[contains(.,'Payroll')]]//div[strong[contains(text(),'Pay Date')]]/following-sibling::div")
	public WebElement payDatetxt;

	ApplicationCommonFunction function = new ApplicationCommonFunction();

	public String currentPayDate() {
		String date = "";
		date = payDatetxt.getText();
		return date;

	}

	public void clickOnpayrollMenu() {
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}

	public void clickOnStartRegularPayroll() {

		function.clickUsingwait(startRegularPayrollBtn, "StartRegularPayroll");
	}

	public boolean verifyCapturedGridBeforePayrollRun() {
		boolean flag = false;

		try {
			Thread.sleep(7000);
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationCO",
					"Payroll Grid Before Change");
			NewUIUXPayrollPage mainpage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			Map<Integer, List<String>> uiMap = mainpage.readgridEarningUiData();
			System.out.println(uiMap);
			System.out.println(xlsmap);
			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

	public void clickOnContinueButton() {
		try {
			Thread.sleep(12000);
			function.clickUsingJavascript(continueBtn, "Continue button");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public boolean verifyCapturedGridafterGridValueChanged() {
		boolean flag = false;

		try {

			Thread.sleep(7000);
			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationCO", "PayrollGridData");
			NewUIUXPayrollPage mainpage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);

			Map<Integer, List<String>> uiMap = mainpage.readgridEarningUiData();
			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	public boolean verifyCapturedHeaderGridBeforePayrollRun() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "GridHeader");
			PayrollRunGridVerificationMainPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationMainPage.class);

			Map<Integer, List<String>> uiMap = mainpage.allheaderCollection();

			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

	public boolean verifyGridAfterPayrollRun() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Payroll Run Data");

			PayrollRunGridVerificationCOPage mainpage = PageFactory.initElements(driver, PayrollRunGridVerificationCOPage.class);
	   		Map<Integer, List<String>> uiMap=mainpage.capturegridAfterPayrollRun();
			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}
	
	public boolean verifyMonthlyGridAfterPayrollRun() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Payroll Run Data Monthly");

			Map<Integer, List<String>> uiMap = capturegridAfterPayrollRun();
			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

	public boolean verifyAllTaxes(String payDate, List<String> calendarpayDate) {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "All Taxes");
			System.out.println(xlsmap);
			// Monthly Tax is not cond.
			/*
			 * if(!(calendarpayDate.contains(payDate))) {
			 * 
			 * String citytax1=xlsmap.get(2).get(6).toString().replace("$", "").replace(",",
			 * ""); String citytax2=xlsmap.get(2).get(7).toString().replace("$",
			 * "").replace(",", ""); String
			 * total=xlsmap.get(2).get(9).toString().replace("$",
			 * "").toString().replace(",", ""); double
			 * totalcitytax=Double.parseDouble(total)-(Double.parseDouble(citytax1)+Double.
			 * parseDouble(citytax2)); String
			 * updatedcitytax[]=String.valueOf(totalcitytax).split("\\."); String
			 * totaltax=ApplicationCommonFunction.addCommasToNumericString(updatedcitytax[0]
			 * .toString()); totaltax="$"+totaltax+"."+updatedcitytax[1].toString();
			 * xlsmap.get(2).set(9, totaltax); xlsmap.remove(1,xlsmap.get(1).remove(6));
			 * xlsmap.remove(1,xlsmap.get(1).remove(6));
			 * xlsmap.remove(2,xlsmap.get(2).remove(6));
			 * xlsmap.remove(2,xlsmap.get(2).remove(6));
			 * 
			 * 
			 * }
			 */

			System.out.println(xlsmap);
			Map<Integer, List<String>> uiMap = AllTaxes();
			System.out.println(uiMap);
			System.out.println(xlsmap);
			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}
	public boolean verifyMonthlyAllTaxes(String payDate, List<String> calendarpayDate) {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "All Taxes_Monthly");
			System.out.println(xlsmap);

			System.out.println(xlsmap);
			Map<Integer, List<String>> uiMap = AllTaxes();
			System.out.println(uiMap);
			System.out.println(xlsmap);
			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

	public boolean verifyDebitAndPayrollCost() {
		boolean flag = false;

		try {
			String debitTotal = driver.findElement(By.xpath("//div[@ng-bind-html='costToCompanyTotal()']")).getText();
			String liablitiesTotal = driver.findElement(By.xpath("//div[@ng-bind-html='getLiabilityTotal()']"))
					.getText();

			String payrollcost = driver.findElement(By.xpath("//span[@ng-bind-html='payrollCost()']")).getText();
			double debitTotalValue = Double.parseDouble(debitTotal.replace("$", "").replace(",", ""));
			double liablitiesTotalValue = Double.parseDouble(liablitiesTotal.replace("$", "").replace(",", ""));
			double payrollCostValue = Double.parseDouble(payrollcost.replace("$", "").replace(",", ""));

			int size = driver.findElements(By.xpath("//tfoot/tr/th")).size();
			int updatedvalue = size - 1;
			String netPay = driver.findElement(By.xpath("(//tfoot/tr/th)[" + updatedvalue + "]")).getText();
			String debitamount = driver.findElement(By.xpath("//span[@ng-bind-html='directDeposits()']")).getText();
			double netPayValue = Double.parseDouble(netPay.replace("$", "").replace(",", ""));
			double debitamountValue = Double.parseDouble(debitamount.replace("$", "").replace(",", ""));

			double firstResult = debitTotalValue + liablitiesTotalValue;
			DecimalFormat df = new DecimalFormat("0.00");
			String firstResultUpdated = df.format(firstResult);
			String payrollcostValueUpdated = df.format(payrollCostValue);
			if (String.valueOf(firstResultUpdated).equals(String.valueOf(payrollcostValueUpdated))
					&& String.valueOf(netPayValue).equals(String.valueOf(debitamountValue))) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

		public boolean verifyPayrollTotal() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Payroll Total");

			List<String> uiMap = capturePayrollTotal();
			int count = 0;

			for (Map.Entry<Integer, List<String>> m1 : xlsmap.entrySet()) {

				if (m1.getValue().get(0).toString().equals(uiMap.get(count).toString())) {
					flag = true;
					count++;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	public boolean verifyMonthlyPayrollTotal() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Payroll Total_Monthly");

			List<String> uiMap = capturePayrollTotal();
			int count = 0;

			for (Map.Entry<Integer, List<String>> m1 : xlsmap.entrySet()) {

				if (m1.getValue().get(0).toString().equals(uiMap.get(count).toString())) {
					flag = true;
					count++;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	public boolean verifydebitAmountCalculated() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Debit");

			Map<Integer, List<String>> uiMap = debitAmountCalculate();

			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	public boolean verifyMonthlydebitAmountCalculated() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Debit");

			Map<Integer, List<String>> uiMap = debitAmountCalculate();

			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	public boolean verifyamountLiabilities() {
		boolean flag = false;

		try {

			Map<Integer, List<String>> xlsmap = new LinkedHashMap<Integer, List<String>>();
			xlsmap = ExcelUtils.readxlsAllrowData("EmployeePayrollGridVerificationCO", "Liabilities");

			Map<Integer, List<String>> uiMap = amountLiabilities();

			if (uiMap.equals(xlsmap)) {
				flag = true;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

	public Map<Integer, List<String>> captureGriddataBeforePayrollRun() {

		Map<Integer, List<String>> gridMap = new LinkedHashMap<Integer, List<String>>();

		try {

			int empCount = driver.findElements(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr")).size();

			for (int i = 1; i <= empCount; i++) {
				List<String> rowData = new ArrayList<String>();
				String empName = "";
				int emprowCount = driver
						.findElements(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td")).size();

				for (int j = 1; j <= emprowCount; j++) {

					if (j == 1) {

						String empCheckbox = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/label"))
								.getAttribute("class");
						rowData.add(empCheckbox);

					}
					if (j == 2) {

						empName = driver
								.findElement(By.xpath(
										"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]"))
								.getText();
						String empvalue[] = empName.split("\n");
						rowData.add(empvalue[0].toString().trim() + " " + empvalue[1].toString().trim());
					}

					if (j == 4) {
						String regularHour = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input"))
								.getAttribute("value");
						rowData.add(regularHour);
					}

					if (j >= 5 && j <= 16) {

						String dollorValue = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/div"))
								.getText();
						String inputValue = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/input"))
								.getAttribute("value");
						rowData.add(dollorValue + inputValue);

					}

					if (j >= 17 && j <= 19) {
						Thread.sleep(3000);
						String inputValue = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input"))
								.getAttribute("value");
						rowData.add(inputValue);

					}

					if (j == 20) {
						String inputValue = driver
								.findElement(By.xpath(
										"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div"))
								.getText();
						rowData.add(inputValue);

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
			for (int i = 1; i < 2; i++) {
				int emprowCount = driver
						.findElements(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td")).size();

				for (int j = 1; j <= emprowCount; j++) {

					if (j == 9) {
						js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/input")));
						WebElement element = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/input"));
						element.click();
						action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
						action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
						element.sendKeys("100.00");

					}
					if (j == 15) {

						js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/input")));
						WebElement element = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/div/input"));
						element.click();
						action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
						action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
						element.sendKeys("1000.00");

					}

					if (j == 17) {
						js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input")));
						WebElement element = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input"));
						element.click();
						action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
						action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
						element.sendKeys("1");

					}

					if (j == 18) {

						Thread.sleep(3000);
						js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input")));
						WebElement element = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input"));
						element.click();
						action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
						action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
						element.sendKeys("2");

					}

					if (j == 19) {
						Thread.sleep(3000);
						js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input")));
						WebElement element = driver.findElement(By.xpath(
								"//div[@class='dataTables_scrollBody']//tbody/tr[" + i + "]/td[" + j + "]/input"));
						element.click();
						action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
						action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
						element.sendKeys("2.5");

					}

				}

			}

			js.executeScript("arguments[0].scrollIntoView();",
					driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[3]/td[1]")));
			WebElement element = driver
					.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[2]/td[4]/input"));
			element.click();
			action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
			action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).build().perform();
			element.sendKeys("70");
			action.click(element).sendKeys(Keys.TAB).build().perform();

			/*
			js.executeScript("arguments[0].scrollIntoView();",
					driver.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[6]/td[5]")));
			WebElement inputbox = driver
					.findElement(By.xpath("//div[@class='dataTables_scrollBody']//tbody/tr[6]/td[5]/div/input"));
			inputbox.click();
			action.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
			action.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).sendKeys("300").build().perform();
			action.click(inputbox).sendKeys(Keys.TAB).build().perform();
			*/

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public Map<Integer, List<String>> capturegridAfterPayrollRun() {
		
		
		Map<Integer, List<String>> gridMap=new LinkedHashMap<Integer, List<String>>();
		int count=0;
		try {
			
		int rowSize=driver.findElements(By.xpath("//tbody/tr[td[not(starts-with(@class,' '))]]")).size();
		
		List<WebElement> allheader=driver.findElements(By.xpath("//thead/tr/th[not(contains(@scope,'col'))]"));
		List<String> listHeader=new ArrayList<String>();
		for(int k=0;k<allheader.size();k++)
		{
			if(k!=1)
			{
			listHeader.add(allheader.get(k).getText());
			}
		}
		gridMap.put(1, listHeader);
		for(int i=1;i<=rowSize;i++)
		{
		List<String> cellData=new ArrayList<String>();
		int cellCount=driver.findElements(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,' ui-datepicker-other-month ui-datepicker-unselectable'))][not(starts-with(@class,' '))]")).size();
		for(int j=1;j<=cellCount;j++)
		{
			if(j==1)
			{
			String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td["+j+"]/a")).getText();
			cellData.add(gridValue);
			}
			if(j>1 && j!=2)
			{
			String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td["+j+"]")).getText();
			cellData.add(gridValue);

			}
			
			
		}
		++count;
		gridMap.put(i+1, cellData);
			
			
			
		}
			
			
		function.clickUsingJavascript(nextBtn, "next button");
		Thread.sleep(3000);
		int rowSize2=driver.findElements(By.xpath("//tbody/tr[td[not(starts-with(@class,' '))]]")).size();
		
		
		for(int i=1;i<=rowSize2;i++)
		{
		List<String> cellData=new ArrayList<String>();
		int cellCount=driver.findElements(By.xpath("//tbody/tr["+i+"]/td[not(contains(@class,' ui-datepicker-other-month ui-datepicker-unselectable'))][not(starts-with(@class,' '))]")).size();
		for(int j=1;j<=cellCount;j++)
		{
			if(j==1)
			{
			String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td["+j+"]/a")).getText();
			cellData.add(gridValue);
			}
			if(j>1 && j!=2)
			{
			String gridValue=driver.findElement(By.xpath("//tbody/tr["+i+"]/td["+j+"]")).getText();
			cellData.add(gridValue);

			}
			
			
		}
		count=count+2;
		gridMap.put(count, cellData);
	
		}
		function.clickUsingJavascript(backBtn, "Back button");
		Thread.sleep(3000);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		

		return gridMap;
		
		
	}

	public List<String> capturePayrollTotal() {
		List<String> list = new ArrayList<String>();
		try {

			int rowsize = driver.findElements(By.xpath("//tfoot/tr/th")).size();
			for (int i = 1; i <= rowsize; i++) {
				String text = driver.findElement(By.xpath("//tfoot/tr/th[" + i + "]")).getText();
				list.add(text);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	public Map<Integer, List<String>> AllTaxes() {
		Map<Integer, List<String>> map = new LinkedHashMap<Integer, List<String>>();

		try {
			int size = driver
					.findElements(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[1]/div"))
					.size();

			List<String> headerTextValue = new ArrayList<String>();
			List<String> headerValue = new ArrayList<String>();

			for (int i = 1; i <= size; i++) {
				String headerText = driver.findElement(By.xpath(
						"(//div[contains(@class,'payroll-tax-details-box-content')])[1]/div[" + i + "]/div[1]/h5"))
						.getText();
				headerTextValue.add(headerText);
			}
			String totalheadertext = driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')])[1]"))
					.getText();
			headerTextValue.add(totalheadertext);
			for (int i = 1; i <= size; i++) {
				String value = driver.findElement(By.xpath(
						"(//div[contains(@class,'payroll-tax-details-box-content')])[1]/div[" + i + "]/div[2]/h5/div"))
						.getText();
				headerValue.add(value);
			}
			String totalValue = driver
					.findElement(By.xpath(
							"(//div/div/h5/strong[contains(.,'Total')]/../../following-sibling::div/h5/strong/div)[1]"))
					.getText();
			headerValue.add(totalValue);
			map.put(1, headerTextValue);
			map.put(2, headerValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> debitAmountCalculate() {
		Map<Integer, List<String>> map = new LinkedHashMap<Integer, List<String>>();

		try {
			int size = driver
					.findElements(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[2]/div"))
					.size();

			List<String> headerTextValue = new ArrayList<String>();
			List<String> headerValue = new ArrayList<String>();

			for (int i = 1; i <= size; i++) {
				String headerText = driver.findElement(By.xpath(
						"(//div[contains(@class,'payroll-tax-details-box-content')])[2]/div[" + i + "]/div[1]/h5"))
						.getText();
				headerTextValue.add(headerText);
			}
			String totalheadertext = driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')])[2]"))
					.getText();
			headerTextValue.add(totalheadertext);
			for (int i = 1; i <= size; i++) {
				String value = driver.findElement(By.xpath(
						"(//div[contains(@class,'payroll-tax-details-box-content')])[2]/div[" + i + "]/div[2]/h5/div"))
						.getText();

				headerValue.add(value);
			}
			String totalValue = driver
					.findElement(By.xpath(
							"(//div/div/h5/strong[contains(.,'Total')]/../../following-sibling::div/h5/strong/div)[2]"))
					.getText();
			headerValue.add(totalValue);
			map.put(1, headerTextValue);
			map.put(2, headerValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> amountLiabilities() {
		Map<Integer, List<String>> map = new LinkedHashMap<Integer, List<String>>();

		try {
			int size = driver
					.findElements(By.xpath("(//div[contains(@class,'payroll-tax-details-box-content')])[3]/div"))
					.size();
			List<String> headerTextValue = new ArrayList<String>();
			List<String> headerValue = new ArrayList<String>();

			for (int i = 1; i <= size; i++) {
				String headerText = driver.findElement(By.xpath(
						"(//div[contains(@class,'payroll-tax-details-box-content')])[3]/div[" + i + "]/div[1]/h5"))
						.getText();
				headerTextValue.add(headerText);

			}
			String totalheadertext = driver.findElement(By.xpath("(//div/div/h5/strong[contains(.,'Total')])[3]"))
					.getText();
			headerTextValue.add(totalheadertext);

			for (int i = 1; i <= size; i++) {
				String value = driver.findElement(By.xpath(
						"(//div[contains(@class,'payroll-tax-details-box-content')])[3]/div[" + i + "]/div[2]/h5/div"))
						.getText();
				headerValue.add(value);

			}
			String totalValue = driver
					.findElement(By.xpath(
							"(//div/div/h5/strong[contains(.,'Total')]/../../following-sibling::div/h5/strong/div)[3]"))
					.getText();
			headerValue.add(totalValue);
			map.put(1, headerTextValue);
			map.put(2, headerValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> allheaderCollection() {

		Map<Integer, List<String>> map = new LinkedHashMap<Integer, List<String>>();
		try {

			List<WebElement> headerList = driver.findElements(By.xpath("//thead/tr/th/div/span[1]"));
			List<String> mainHeaderValue = new ArrayList<String>();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			for (int p = 0; p < headerList.size() - 1; p++) {

				if (p == 0) {
					js.executeScript("arguments[0].scrollIntoView();",
							driver.findElement(By.xpath("(//thead/tr/th/div/span[1])[" + p + 1 + "]")));
					String headerValue = headerList.get(p).getText();
					mainHeaderValue.add(headerValue);

				}
				if (p >= 2 && p <= 17) {
					int value = p + 1;
					js.executeScript("arguments[0].scrollIntoView();",
							driver.findElement(By.xpath("(//thead/tr/th/div/span[1])[" + value + "]")));
					String headerValue = headerList.get(p).getText();
					String headerValuesplit[] = headerValue.split("\n");
					mainHeaderValue
							.add(headerValuesplit[0].toString().trim() + " " + headerValuesplit[1].toString().trim());

				}
				if (p == 18) {
					String additionalText = "Total Earning";
					mainHeaderValue.add(additionalText + " " + "($)");

				}

			}
			map.put(1, mainHeaderValue);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
	}

}
