package uzio.phix.pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;

public class ModifyStateTaxationAdvanceSetUpPage extends BaseTestClass {
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//h4[contains(.,'washington')]/button[contains(.,'Edit')]")
	public WebElement editiconLink;
	
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//a[contains(.,'State Taxation')]")
	public WebElement statetaxinfoLink;
	
	@FindBy(xpath = "//span[contains(.,'Advance Set Up')]")
	public WebElement advancesetupLink;
	
	@FindBy(xpath = "//a/span[contains(.,'Tax Set Up')]")
	public WebElement taxsetupLink;
	
	@FindBy(xpath = "(//button[contains(text(),'Edit')][@class='icon-new-editv3 ng-scope'])[4]")
	public WebElement editicon;
	
	@FindBy(xpath = "(//button[contains(text(),'Edit')][@class='icon-new-editv3 ng-scope'])[2]")
	public WebElement editWAicon;
	
	
	@FindBy(xpath = "//span[@id='WA_Q0-button']/span[1]")
	public WebElement employeesexempt_arrow;
	
	@FindBy(xpath = "//span[@id='WA_Q1-button']/span[1]")
	public WebElement employershare_arrow;
	
	@FindBy(xpath = "//span[@id='WA_Q2-button']/span[1]")
	public WebElement employeepremium_arrow;
			
	
	@FindBy(xpath = "//input[@id='WA_Q3_1']")
	public WebElement employeepremium_txtbox;

	@FindBy(xpath = "(//div[span[contains(.,'washington')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right'])[1]")
	public WebElement stateWAarrowLink;
	
	@FindBy(xpath = "(//div[span[contains(.,'washington')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right'])[1]")
	public WebElement stateWATaxSetuparrowLink;
	
	@FindBy(xpath = "//ul[@id='WA_Q0-menu']/li[contains(.,'Yes')]")
	public WebElement employeesexempt_yesvalue;

	@FindBy(xpath = "//ul[@id='WA_Q1-menu']/li[contains(.,'Yes')]")
	public WebElement employershare_yesvalue;

	@FindBy(xpath = "//ul[@id='WA_Q2-menu']/li[contains(.,'Yes')]")
	public WebElement employeepremium_yesvalue;

	@FindBy(xpath = "//ul[@id='WA_Q0-menu']/li[contains(.,'No')]")
	public WebElement employeesexempt_Novalue;

	@FindBy(xpath = "//ul[@id='WA_Q1-menu']/li[contains(.,'No')]")
	public WebElement employershare_Novalue;

	@FindBy(xpath = "//ul[@id='WA_Q2-menu']/li[contains(.,'No')]")
	public WebElement employeepremium_Novalue;
	
	@FindBy(id="WA_Q3_1")
	public WebElement employercontribution_txtbox;
	
	  @FindBy(xpath = "(//button[contains(.,'Update')])[2]")
	    public WebElement updatebtn;
	  
	  @FindBy(xpath = "(//button[contains(@ng-click,'submitTaxSetupForState')]/span[contains(text(),'Update')])[2]")
	    public WebElement waupdatebtn;
	
	  
	  @FindBy(xpath = "//select[@id='WAsutaExemption1']")
	  public WebElement waAdminFunddd;
		
	  
	  @FindBy(xpath = "//button[contains(.,'Yes')]")
	  public WebElement yesbutton;
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	
	
	
//No Yes No
   public void modifyAdvanceSetUpForFirstPaycheck()
   {
	   
	   try {
		   NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		   uipage.payrollSetup();
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   function.clickUsingJavascript(stateWAarrowLink, "Washington Arrow Link");
		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_yesvalue, "Yes Selected");

		   
		//   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		 //  function.clickUsingwait(employeepremium_Novalue, "No Selected");
		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(3000);
		  
		   
		   


		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   //NO yes Yes
   public void modifyAdvanceSetUpForSecondPaycheck()
   {
	   
	   try {
		   
		  NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
		  uipage.payrollSetup();
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   function.clickUsingJavascript(stateWAarrowLink, "Washington Arrow Link");
		   Thread.sleep(5000);

		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");
           function.scrollIntoElement(employeepremium_arrow, "Scrolling page down");
		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_yesvalue, "Yes Selected");
     
		   
		   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		   function.clickUsingwait(employeepremium_yesvalue, "Yes Selected");
		   function.clickUsingJavascript(employercontribution_txtbox, "Employer contribution for employee's premium");

		   function.enterData(employercontribution_txtbox, "50", "Data entered for Employer contribution for employee's premium");

		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(5000);

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   } 
   
   //NO NO Yes
   public void modifyAdvanceSetUpForThirdPaycheck()
   {
	   
	   try {
		   
		   NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			  uipage.payrollSetup();
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(stateWAarrowLink, "Washington Arrow Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		   function.clickUsingwait(employeepremium_yesvalue, "Yes Selected");
		   
		   function.enterData(employercontribution_txtbox, "50", "Data entered for Employer contribution for employee's premium");

		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(5000);

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   //Yes
   public void modifyAdvanceSetUpForFourthPaycheck()
   {
	   
	   try {
		   
		   NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			  uipage.payrollSetup();
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(stateWAarrowLink, "Washington Arrow Link");
		   Thread.sleep(5000);

		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_yesvalue, "Yes Selected");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(15000);
		   //function.clickUsingJavascript(taxsetupLink, "Tax Set up link");
		   function.clickUsingJavascript(stateWATaxSetuparrowLink, "WA state arrow link");
		   function.clickUsingJavascript(editiconLink, "WA state Edit link");
		   function.selectDropDownValue(waAdminFunddd, "Yes", "WA Employment Admin Fund");
		   function.clickUsingJavascript(waupdatebtn, "Update button");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(yesbutton, "Update button");
		   Thread.sleep(5000);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   
   
   public void fouthPaycheckTaxSetup()
   {
	   
	   try {
		   NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			  uipage.payrollSetup();
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(stateWATaxSetuparrowLink, "Washington Arrow Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(editWAicon, "Edit icon Link");
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_yesvalue, "Yes Selected");
		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(3000);
		   
		
	} catch (Exception e) {
		e.printStackTrace();
	}
   }
   
   
   
   
   
  
	
	
}
