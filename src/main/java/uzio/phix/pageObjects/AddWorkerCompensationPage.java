package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;

public class AddWorkerCompensationPage extends BaseTestClass {
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//li/a[contains(text(),'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "(//a[contains(@href,'workerCompensation')])[1]")
	public WebElement workercompensationLink;
	
	@FindBy(xpath = "(//a[contains(@href,'workerCompensation')])[2]")
	public WebElement workercompensationeeLink;
	
	
	@FindBy(xpath = "//button[contains(.,'Add Code')]")
	public WebElement addCodeButton;
	
		
    @FindBy(xpath = "//select[@id='compensation_state']/following-sibling::span/span[1]")
    public WebElement selectstatedd;
    
    
    @FindBy(xpath = "//li[contains(.,'WA')]")
    public WebElement wastatelink;
    
    @FindBy(id="compensation_code")
    public WebElement compensationCode_txtbox;
    
    @FindBy(id="compensation_desc")
    public WebElement compensationdesc_txtbox;
    
    @FindBy(name="employerHourlyRate_1")
    public WebElement employerhourlyRate_txtbox;
    
    @FindBy(name="employeeHourlyRate_1")
    public WebElement employeehourlyRate_txtbox;
    
    @FindBy(xpath = "//button[contains(.,'Save & Exit')]")
    public WebElement saveandexitButton;
    
    @FindBy(xpath = "//button[@title='Edit']")
    public WebElement editButton;
    
    @FindBy(xpath = "//label[@for='isEmployeeCoveredInWorkCompYes']")
    public WebElement employeeworkerradioyesButton;
    
    @FindBy(xpath = "//label[@for='isExecutiveEmployeeYes']")
    public WebElement ownerradioyesButton;
    
    @FindBy(xpath = "//button[contains(.,'Save')]")
    public WebElement savebtn;
    
    @FindBy(xpath = "//select[@id='workerCode']/following-sibling::span")
    public WebElement workercomdd;
    
	
    @FindBy(id="employerRatePercent_1")
    public WebElement employerRate_txtbox;
    
    @FindBy(id="effectiveDate")
    public WebElement effectivedate;
    
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

   public void addWorkerCompCode()
   {
	   
	   try {
		   NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		   Thread.sleep(10000);
		   uipage.payrollSetup();
		   Thread.sleep(5000);
		   function.scrollIntoElement(workercompensationLink, "Worker Compensation side Menu Link");
		   function.moveToElement(workercompensationLink, "Worker Compensation side Menu Link");
		   function.clickUsingJavascript(workercompensationLink, "Worker Compensation side Menu Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(addCodeButton, "Add code button");
		   function.clickUsingJavascript(selectstatedd,  "WA state selected");
		   function.clickUsingwait(wastatelink, "Select WA state");
		   function.enterDataUsingwait(compensationCode_txtbox, "WA001", "Workers' Compensation Code");
		   function.enterDataUsingwait(compensationdesc_txtbox, "WA Compensation Description", "Workers' Compensation Description");
		   function.enterDataUsingwait(employerhourlyRate_txtbox, "2.2", "Employer hourly Rate");
		   function.enterDataUsingwait(employeehourlyRate_txtbox, "2.5", "Employee hourly Rate");
		   String date=ApplicationCommonFunction.getCurrentSystemDate();
		   function.enterDataUsingwait(effectivedate, date, " "+date+"");

		   function.clickUsingJavascript(saveandexitButton, "Save And Exit button");

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   public void addworkerCompForEEAdam(String Environment)
   {
	   try {
		   Thread.sleep(15000);
		   WebElement elementee=driver.findElement(By.xpath("//li/a/span[contains(.,'Employees')]/.."));
		   function.clickUsingJavascript(elementee, "Employees Main Menu Link");
		   Thread.sleep(3000);
		   String userName=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
		   WebElement eeparoll=driver.findElement(By.xpath("//a[contains(.,'"+userName+"')]"));
		   function.clickUsingJavascript(eeparoll, "");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(workercompensationeeLink, "Worker Compensation side Menu Link");
		   Thread.sleep(3000);
		   int element=driver.findElements(By.xpath(" //button[@title='Edit'][@ng-disabled='isDisabled']")).size();
		   if(element>0)
		   {
		   function.clickUsingJavascript(driver.findElement(By.xpath(" //button[@title='Edit'][@ng-disabled='isDisabled']")), "Edit Icon");
		   }
		
		   function.clickUsingJavascript(employeeworkerradioyesButton, "Yes Radio button for Is employee covered by Workers' Compensation");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(workercomdd, "Worker compensation code drop down");
		   driver.findElement(By.xpath("//div[contains(text(),'WA001')]")).click();;
		  // function.clickUsingJavascript(ownerradioyesButton, "Yes Radio button Is employee an owner/corporate officer/executive");
		   String date=ApplicationCommonFunction.getCurrentSystemDate();
		   function.enterDataUsingwait(effectivedate, date, " "+date+"");
		   function.clickUsingJavascript(savebtn, "Save Button");
		   Thread.sleep(3000);


		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
	   
   }
   
   
   
   
   public void addWorkerCompCodeForPayrollDraft()
   {
	   
	   try {
		   Thread.sleep(10000);
		   function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(workercompensationLink, "Worker Compensation side Menu Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(addCodeButton, "Add code button");
		   function.selectDropDownValue(selectstatedd, "AZ", "AZ state selected");
		   function.enterDataUsingwait(compensationCode_txtbox, "WA003", "Workers' Compensation Code");
		   function.enterDataUsingwait(compensationdesc_txtbox, "WA Compensation Description", "Workers' Compensation Description");
		   function.enterDataUsingwait(employerRate_txtbox, "1", "Employer hourly Rate");
		   function.clickUsingJavascript(saveandexitButton, "Save And Exit button");

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   public void addworkerCompForEEAiken(String Environment)
   {
	   try {
		   Thread.sleep(3000);
		   function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
		   Thread.sleep(3000);
		   String userName=Reusables.DevPropReader("EEUSERNAME_SECOND", Environment);
		   driver.findElement(By.xpath("//a[contains(.,'"+userName+"')]")).click();
		   Thread.sleep(3000);
		   function.clickUsingJavascript(payrollMenuforEElink,"Payroll Menu Link For EE");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(workercompensationLink, "Worker Compensation side Menu Link");
		   Thread.sleep(3000);
		   int element=driver.findElements(By.xpath(" //button[@title='Edit'][@ng-disabled='isDisabled']")).size();
		   if(element>0)
		   {
		   function.clickUsingJavascript(driver.findElement(By.xpath(" //button[@title='Edit'][@ng-disabled='isDisabled']")), "Edit Icon");
		   }
		
		   function.clickUsingJavascript(employeeworkerradioyesButton, "Yes Radio button for Is employee covered by Workers' Compensation");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(workercomdd, "Worker compensation code drop down");
		   driver.findElement(By.xpath("//li[contains(.,'WA003')]")).click();;
		   function.clickUsingJavascript(ownerradioyesButton, "Yes Radio button Is employee an owner/corporate officer/executive");
		   String date=ApplicationCommonFunction.getCurrentSystemDate();
		   function.enterDataUsingwait(effectivedate, date, " "+date+"");
		   function.clickUsingJavascript(savebtn, "Save Button");
		   Thread.sleep(3000);


		
	} catch (Exception e) {
		e.printStackTrace();
	}
	
	
   }
}
