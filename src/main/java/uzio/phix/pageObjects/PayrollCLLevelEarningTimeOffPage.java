package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class PayrollCLLevelEarningTimeOffPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(@href,'Earning')]")
	public WebElement companyearningLink;

	@FindBy(xpath = "//a[contains(.,'Add Earning')]")
	public WebElement addearningBtn;

	@FindBy(id="earningType")
	public WebElement earningTypedd;

	@FindBy(name="earningName")
	public WebElement earningNametxtbox;

	@FindBy(name="displayOrder")
	public WebElement displayOrderTxtbox;


	@FindBy(xpath = "//div[label[contains(.,'Rate')]]//input[@type='text']")
	public WebElement rateTxtbox;

	@FindBy(xpath = "//label[@for='Yes_disposable']")
	public WebElement yesdisposableRb;

	@FindBy(xpath = "//label[@for='No_disposable']")
	public WebElement nodisposableRb;

	@FindBy(name="taxabilityType")
	public WebElement taxableTypedd;

	@FindBy(xpath = "//button[contains(.,'Save & Exit')]")
	public WebElement saveexitbtn;

	@FindBy(xpath = "//span[@id='earningType-button']/span[1]")
	public WebElement earningtpearrowLink;

	@FindBy(xpath = "//span[starts-with(.,'Job')]")
	public WebElement jobLink;
	
	@FindBy(xpath = "//button[@title='Edit Employee']")
	public WebElement editeeLink;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;
	
	@FindBy(name="employee.hireDate")
     public WebElement dohtxtbox; 
	
	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebutton;
	
	@FindBy(xpath = "//button[contains(.,'Cancel')]")
	public WebElement cancelbutton;

	@FindBy(name="employee.contactDetails.emailOfficial")
	public WebElement emailidtxtbox;
	
	@FindBy(xpath = "//span[contains(.,'Personal')]")
   public WebElement personallink;

	ApplicationCommonFunction function=new ApplicationCommonFunction();

	public boolean addEarningCLLevel() {

		
		boolean flag=false;
		try {

			//Adding Deduction at EE level
			Thread.sleep(7000);
			function.clickUsingJavascript(payrollMainMenuLink,"Payroll Top Menu Link");
			Thread.sleep(7000);
			function.clickUsingwait(companyearningLink,"Company EarningLink Side Menu Link");
			function.clickUsingwait(addearningBtn,"add earning Button");
			
			function.clickUsingJavascript(earningtpearrowLink, "Earning Type dropdown");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//ul[@id='earningType-menu'][@aria-hidden='false']/li[starts-with(.,'Vacation')]")).click();
			function.enterData(displayOrderTxtbox, "111", "Display Order Textbox");
			function.clickUsingwait(saveexitbtn, "Save And exit button");
			Thread.sleep(3000);
			
			
            function.clickUsingwait(addearningBtn,"add earning Button");
			
			function.clickUsingJavascript(earningtpearrowLink, "Earning Type dropdown");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//ul[@id='earningType-menu'][@aria-hidden='false']/li[starts-with(.,'Holiday')]")).click();
			function.enterData(displayOrderTxtbox, "333", "Display Order Textbox");
			function.clickUsingwait(saveexitbtn, "Save And exit button");
			Thread.sleep(3000);
			
			flag=true;


		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;


	} 
	
	
	
	
	public void changeEEDOH()
	{
		
		
		
		try {
			
	  function.clickUsingJavascript(eemainMenuLink, "Employee main menu link");
	  List<WebElement> employeeLink=driver.findElements(By.xpath("//td[contains(@class,'ng-scope sorting')]/a"));
	 
	  for(int i=0;i<employeeLink.size();i++)
	  {
		  
		  List<WebElement> employeeUpdatedLink=driver.findElements(By.xpath("//td[contains(@class,'ng-scope sorting')]/a"));
  
		  employeeUpdatedLink.get(i).click();
		  Thread.sleep(5000);
		  jobLink.click();
		  Thread.sleep(5000);
		  editeeLink.click();
		  yesbutton.click();
		  Thread.sleep(5000);
		  dohtxtbox.click();
		  String date=ApplicationCommonFunction.getCurrentSystemDate();
		  function.enterDataUsingwait(dohtxtbox, date, "current Date");
		  
		  function.clickUsingJavascript(updatebutton, "Update button");
		  Thread.sleep(5000);
		  function.clickUsingJavascript(cancelbutton, "Cancel Button");
		  Thread.sleep(5000);
		
		  
	  }
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
		
	
	public void sendRegisterLink()
	{
		
		
		try {
			
			List<WebElement> threedotLink=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));

			for(int i=0;i<threedotLink.size();i++)
			{
				List<WebElement> updatedthreedotLink=driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
				List<WebElement> sendregistrationLink=driver.findElements(By.xpath("//button[contains(.,'Send Registration Link')]"));

				updatedthreedotLink.get(i).click();
				sendregistrationLink.get(i).click();
				yesbutton.click();
				Thread.sleep(5000);
			  }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
		public void createRandomEmailId()
		{
			
			try {
				
				List<String> employeelist1 = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior_PA").get("Employee Name");
				
				for(int i=0;i<employeelist1.size();i++)
				{
				String employeeList=employeelist1.get(i);
				int randomnumber=function.generateRandomNumber();
				String finalemailid=employeeList+String.valueOf(randomnumber)+"@test.com";
				  ExcelUtils.setExcelSingleCellValue("TimeOffTestData", "EEData",i+1, 0, finalemailid);

				
				}
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			
		}
		
	public void registerAllEmployee(String Environment)
	{
		
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData","EEData");
			NewERCreationPage newpage = PageFactory.initElements(driver, NewERCreationPage.class);

			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			int emailidCount=map.get("EmailId").size();
			for(int i=3;i<emailidCount;i++)
			{
			String emailid=map.get("EmailId").get(i).toLowerCase();
			System.out.println(emailid);
			newpage.getNewregisterEmployeeURL(DBUrl, DBport, DBSID, DBUserName, DBPassword, "TEST", emailid,Environment);
			}
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
		
		
		
	}
		
		
		
		
		
		
		
		
	




}
