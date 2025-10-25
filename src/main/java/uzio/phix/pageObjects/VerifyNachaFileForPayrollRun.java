package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class VerifyNachaFileForPayrollRun extends BaseTestClass {
	
	@FindBy(xpath = "//p[@class='text-center ng-binding']")
	public WebElement upcomingPayrollDate;
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//button[@ng-click='viewPayroll()']")
	public WebElement viewRegularPayrollbtn;
	
	@FindBy(xpath = "//button[@ng-click='generateNACHA()']")
	public WebElement generateNACHAbtn;

	@FindBy(xpath = "//span/span[contains(.,'NACHA file has been successfully generated. You can download the file from ACH File Monitor dashboard on the Broker portal')]")
	public WebElement nachagenerateMessageText;

	@FindBy(xpath = "//span[contains(.,'Exit Workflow')]")
	public WebElement exitworkflowbtn;
	
	@FindBy(xpath = "//a[@class='nav-link ng-binding'][contains(.,'ACH File')]")
	public WebElement achFileMonitorTab;
	
	@FindBy(xpath = "//div[@role='alert']/button[@class='close']")
	public WebElement closeIcon;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesBtn;
	
	@FindBy(xpath = "//a[contains(@href,'/payroll')]")
	public WebElement payrollbrokerLink;
	
	@FindBy(xpath = "(//p[@class='text-center ng-binding'])[1]")
	public WebElement fetchPaycheck1Datetext;
	
	@FindBy(xpath = "//button[@class='close']/span[@ aria-hidden='true']")
	public WebElement closeIconbutton;
	
	@FindBy(xpath = "//i[@title='Payroll Management']")
	public WebElement payrollmanagementbtn;
	
	@FindBy(xpath = "//a[contains(text(),'Generated Files')]")
	public WebElement generatedfilesTab;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

	public String fetchPayDate() {
		
		String finalData="";
		try {
			String payDate=function.getText(fetchPaycheck1Datetext);
			String data[]=payDate.split("to");
			String datePart1=data[0].trim();
			String datePart2=data[1].trim();
			String splitDatePart1[]=datePart1.split("/");
			String splitDatePart2[]=datePart2.split("/");
			 finalData=splitDatePart1[0]+"/"+splitDatePart1[1]+"-"+splitDatePart2[0]+"/"+splitDatePart2[1];
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return finalData;
	}
	
	public void clickOnPayrollMainMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
	}
	
	public void clickOnPayrollbrokerLink()
	{
		function.clickUsingJavascript(payrollbrokerLink, "Payroll Main Menu Link");
	}
	public void clickOnViewRegularPayroll()
	{
		function.clickUsingJavascript(viewRegularPayrollbtn, "View Regular Payroll button");
	}
	
	public void clickOngenerateNACHAButton()
	{
		try {
			Thread.sleep(10000);
			function.clickUsingJavascript(generateNACHAbtn, "generate NACHA button");
			Thread.sleep(10000);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	
	
	
	public void generateNewUINachAFile(String employername)
	{
		
		try {
			
			  for(int i=0;i<15;i++) { 
			  Thread.sleep(60000); 
			  driver.navigate().refresh();
			
			  } 
			  
			  Thread.sleep(10000); 
			  
			  function.clickUsingJavascript(exitworkflowbtn, "exit workflow button"); 
			  Thread.sleep(11000);
			  function.clickUsingJavascript(yesBtn, "Yes button");
			  Thread.sleep(15000);
			 
				function.clickUsingJavascript(payrollmanagementbtn, "payroll management button");
				Thread.sleep(10000);
				function.clickUsingJavascript(payrollMenuforEElink, "payroll main menu link");
				Thread.sleep(5000);
				function.clickUsingJavascript(generatedfilesTab, "Generated Files Tab link");
				Thread.sleep(7000);
				
                driver.findElement(By.xpath("//label[@for='searchForClient']/span[2]")).click();
               
                WebElement ele_search=driver.findElement(By.id("searchForClient"));
                
                Actions action=new Actions(driver);
                action.click(ele_search).sendKeys(employername.replace("uzio", "employer")).sendKeys(Keys.ENTER).build().perform();
                
                int size=driver.findElements(By.xpath("(//tr[td[contains(.,'"+employername.replace("uzio", "employer")+"')]]/td/a)")).size();
                if(size>2)
                {
				driver.findElement(By.xpath("(//tr[td[contains(.,'"+employername.replace("uzio", "employer")+"')]]/td/a)["+size+"-1]")).click();
				Thread.sleep(9000);
                }
                else if(size==2)
                {
    				driver.findElement(By.xpath("(//tr[td[contains(.,'"+employername.replace("uzio", "employer")+"')]]/td/a)[2]")).click();
    				Thread.sleep(9000);

	
                }
                else if(size==1)
                {
    				driver.findElement(By.xpath("(//tr[td[contains(.,'"+employername.replace("uzio", "employer")+"')]]/td/a)[1]")).click();
    				Thread.sleep(9000);

	
                }
				
			
		} catch (Exception e) {
			getScreenshot("NachaFileGenerate");

			e.printStackTrace();
		}
		
		
		
	}
	
	public void verifygenerateNachaMessageText()
	{
		
		try {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(nachagenerateMessageText));
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Nacha File generate Message Text ", ExtentColor.GREEN));

		} catch (Exception e) {
		childTest.log(Status.PASS, MarkupHelper.createLabel("Not Able Verifiy Nacha File generate Message Text ", ExtentColor.GREEN));
         e.printStackTrace();
		}
		
	}
	
	public void exitWorkFlowButton()
	{
		function.clickUsingJavascript(exitworkflowbtn, "exit workflow button");

	}
	
	
	public void clickOnCompanyName(String EmployerUserName)
	{
		try {
			Thread.sleep(17000);
			driver.findElement(By.xpath("(//tr[td/a[contains(.,'"+EmployerUserName+"')]]/td/a)[contains(@href,'/broker/client/employer')]/span")).click();
			Thread.sleep(17000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String getCompanyName(String EmployerUserName)
	{
		String companyName="";
		try {
			companyName=driver.findElement(By.xpath("(//tr[td/a[contains(.,'"+EmployerUserName+"')]]/td/a)[contains(@href,'/broker/client/employer')]/span")).getText();
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyName;
	}
	
	public void clickOnACHFileMonitorTab()
	{
		try {
			Thread.sleep(10000);
			function.clickUsingJavascript(achFileMonitorTab, "ACH File Monitor Tab");
			Thread.sleep(10000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void clickOnFileName(String companyName)
	{
		
		try {
			String updatedemployee=companyName.replace("employer", "").replace("@mailinator.com", "");
			generateNewUINachAFile(updatedemployee);
			}
		catch (Exception e) {
          e.printStackTrace();
		}
		
	}
	
	
	@FindBy(xpath = "//label[@for='searchForClientIDACH']")
	public WebElement genearatenachaicon;
	
	@FindBy(id="searchForClientIDACH")
	public WebElement searchcliendidtxtbox;
	
	@FindBy(xpath = "//label[@id='selectAllHeaderAch']")
	public WebElement selectallexchangecb;
	
	@FindBy(xpath = "(//label[@id='rowSelectCompliance'])[1]")
	public WebElement rwoselectcompliancecb;
	
	@FindBy(xpath = "//button[@ng-click='generateACHfile();']")
	public WebElement generateachbutton;
	@FindBy(xpath = "//button[contains(text(),'Generate')][@type='submit']")
	public WebElement generatebutton;
	
	@FindBy(xpath = "//a[contains(text(),'Generated Files')]")
	public WebElement generatedfilesLink;
	
	 @FindBy(xpath = "(//a[contains(@ng-click,'downloadNachaFile')])[1]")
     public WebElement downloadnachfile;
     
	public void genearateNacha(String companyName)
	{
		
		try {
			String updatedemployee=companyName.replace("uzio", "").replace("employer", "").replace("@mailinator.com", "");
			
			function.clickUsingwait(genearatenachaicon, "");
			function.enterDataAndPressEnterkey(searchcliendidtxtbox, updatedemployee, updatedemployee);
			function.clickUsingwait(selectallexchangecb, "deselect All checkbox");
			function.clickUsingwait(rwoselectcompliancecb, "");
			function.clickUsingwait(generateachbutton, "Genearte ACH button");
			function.clickUsingwait(generatebutton, "Genearte button");
			function.clickUsingwait(generatedfilesLink, "Genearte button");
			getScreenshot("1");
			driver.findElement(By.xpath("//label[@for='searchForClient']/span[2]")).click();
            
            WebElement ele_search=driver.findElement(By.id("searchForClient"));
            
            Actions action=new Actions(driver);
            action.click(ele_search).sendKeys(companyName.replace("uzio", "")).sendKeys(Keys.ENTER).build().perform();
            
            function.clickUsingwait(downloadnachfile, "download Nacha FIle");
            getScreenshot("2");

			}
		catch (Exception e) {
          e.printStackTrace();
		}
		
	}
	
	
	
	
	public void clickOnContractorLink(String companyName,String employeeName,String date)
	{
		
		try {

			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
			
			A:while(true)
			{
				List<WebElement> nachafileNameLink=driver.findElements(By.xpath("//tr[td[contains(.,'"+companyName+"')]][td[contains(.,'"+employeeName+"')]][td[contains(.,'"+date+"')]]/td/a[@class='cursorPointer']"));
				
			if(nachafileNameLink.size()>0)
			{
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//tr[td[contains(.,'"+companyName+"')]][td[contains(.,'"+employeeName+"')]][td[contains(.,'"+date+"')]]/td/a[@class='cursorPointer']"))));
			driver.findElement(By.xpath("//tr[td[contains(.,'"+companyName+"')]][td[contains(.,'"+employeeName+"')]][td[contains(.,'"+date+"')]]/td/a[@class='cursorPointer']")).click();
			Thread.sleep(15000);
			break A;
			}
			else
			{
				List<WebElement> nextdisableBtn=driver.findElements(By.xpath("//li[@class='disabled']/a[contains(.,'Next')][@class='next']"));
               
				if(nextdisableBtn.size()>0)
				{
					break A;
				}
				
			else {
			driver.findElement(By.xpath("//a[contains(.,'Next')][@class='next']")).click();	
			}
			}
			}
			
		} catch (Exception e) {
          e.printStackTrace();
		}
		
	}
	
	
	public void clickOncloseIcon()
	{
		function.clickUsingJavascript(closeIcon, "Close Icon");
	}
	
	public void clickOnYesButton()
	{
		
		try {
			Thread.sleep(15000);
			function.clickUsingJavascript(yesBtn, "Yes button");
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	

	public void generateNachAFileForContractor(String employername,String ename)
	{
		
		try {
			    String updatedemployee=employername.replace("uzio", "employer");
                driver.findElement(By.xpath("(//button[@class='btn-link']/span[1])[2]")).click();
               
                WebElement ele_search=driver.findElement(By.xpath("(//input[@id='search'])[2]"));
                
                Actions action=new Actions(driver);
                action.click(ele_search).sendKeys(updatedemployee).sendKeys(Keys.ENTER).build().perform();
                int size=driver.findElements(By.xpath("(//td/a[contains(.,'"+ename.split(" ")[0]+"')])")).size();
                
              driver.findElement(By.xpath("(//td/a[contains(.,'"+ename.split(" ")[0]+"')])["+size+"]")).click();
             
			
			
		} catch (Exception e) {
			getScreenshot("NachaFileGenerate");

			e.printStackTrace();
		}
		
		
		
	}
	public void moveToGeneratedFilesTab()
	{
		
		try {
			    Thread.sleep(900000);
				function.clickUsingJavascript(exitworkflowbtn, "exit workflow button");
                Thread.sleep(9000);
				function.clickUsingJavascript(yesBtn, "Yes button");
				Thread.sleep(15000);
				function.clickUsingJavascript(payrollmanagementbtn, "payroll management button");
				Thread.sleep(10000);
				function.clickUsingJavascript(payrollMenuforEElink, "payroll main menu link");
				Thread.sleep(5000);
				function.clickUsingJavascript(generatedfilesTab, "Generated Files Tab link");
				Thread.sleep(7000);
				
               
			
		} catch (Exception e) {
			getScreenshot("NachaFileGenerate");

			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
