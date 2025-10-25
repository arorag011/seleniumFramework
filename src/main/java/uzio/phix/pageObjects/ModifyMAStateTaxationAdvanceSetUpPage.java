package uzio.phix.pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;

public class ModifyMAStateTaxationAdvanceSetUpPage extends BaseTestClass {
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//h4[contains(.,'massachusetts')]/button[contains(.,'Edit')]")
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
	public WebElement editMAicon;
	
	
	@FindBy(xpath = "//span[@id='MA_Q0-button']/span[1]")
	public WebElement employeesexempt_arrow;
	
	@FindBy(xpath = "//span[@id='MA_Q1-button']/span[1]")
	public WebElement employershare_arrow;
	
	@FindBy(xpath = "//span[@id='MA_Q2-button']/span[1]")
	public WebElement employeepremium_arrow;
			
	
	@FindBy(xpath = "//input[@id='MA_Q3_1']")
	public WebElement employeepremium_txtbox;

	@FindBy(xpath = "(//div[span[contains(.,'massachusetts')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right'])[1]")
	public WebElement stateMAarrowLink;
	
	@FindBy(xpath = "(//div[span[contains(.,'massachusetts')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right'])[1]")
	public WebElement stateMATaxSetuparrowLink;
	
	@FindBy(xpath = "//ul[@id='MA_Q0-menu']/li[contains(.,'Yes')]")
	public WebElement employeesexempt_yesvalue;

	@FindBy(xpath = "//ul[@id='MA_Q1-menu']/li[contains(.,'Yes')]")
	public WebElement employershare_yesvalue;

	@FindBy(xpath = "//ul[@id='MA_Q2-menu']/li[contains(.,'Yes')]")
	public WebElement employeepremium_yesvalue;

	@FindBy(xpath = "//ul[@id='MA_Q0-menu']/li[contains(.,'No')]")
	public WebElement employeesexempt_Novalue;

	@FindBy(xpath = "//ul[@id='MA_Q1-menu']/li[contains(.,'No')]")
	public WebElement employershare_Novalue;

	@FindBy(xpath = "//ul[@id='MA_Q2-menu']/li[contains(.,'No')]")
	public WebElement employeepremium_Novalue;
	
	@FindBy(id="MA_Q3_1")
	public WebElement ercontrforfamilyleave_txtbox;
	
	  @FindBy(xpath = "(//button[contains(.,'Update')])[1]")
	    public WebElement updatebtn;
	  
	  @FindBy(xpath = "(//button[contains(.,'Save')])[1]")
	    public WebElement savebtn;
	  
	  @FindBy(xpath = "(//button[contains(@ng-click,'submitTaxSetupForState')]/span[contains(text(),'Update')])[2]")
	    public WebElement waupdatebtn;
	
	  
	  @FindBy(xpath = "//select[@id='MAsutaExemption1']")
	  public WebElement waAdminFunddd;
	  
	 
	  
	  @FindBy(id="MA_Q4_1")
	  public WebElement ercontrformedicalleave_txtbox;
	  
	  
	  @FindBy(xpath = "(//div/span[contains(.,'The Employer Contribution amount must be equal to or between 60% and 100%.')])[2]")
	  public WebElement ercontributionerrormessage;
	  
	  @FindBy(xpath = "(//div/span[contains(.,'The Employer Contribution amount must be equal to or between 0% and 40%.')])[2]")
	  public WebElement ercontributionegreaterthan40rrormessage;
	  
	  
	  @FindBy(id="MA_EE_MEDICAL_1")
	  public WebElement eecontrformedicalleave_value;
	  
	  @FindBy(id="MA_EE_FL_1")
	  public WebElement eecontrforfamilyleave_value;
	  
	  @FindBy(id="MA_EffDt_0")
	  public WebElement maeffectivedatedd;
		
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	
	
	
//No Yes Yes
   public void modifyAdvanceSetUpForFirstPaycheck()
   {
	   
	   try {
		   
		 
		   
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");
		   Thread.sleep(3000);
		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_yesvalue, "Yes Selected");
		   Thread.sleep(3000);
		   
		   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		   function.clickUsingwait(employeepremium_yesvalue, "Yes Selected");
		   //function.clickUsingJavascript(savebtn, "Save button");
		   Thread.sleep(3000);
		  
		   
		   


		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   //NO yes Yes
   public void modifyAdvanceSetUpForSecondPaycheck()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   function.clickUsingJavascript(stateMAarrowLink, "Massachusetts Arrow Link");
		   Thread.sleep(5000);

		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");
           function.scrollIntoElement(employeepremium_arrow, "Scrolling page down");
		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_yesvalue, "Yes Selected");
     
		   
		   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		   function.clickUsingwait(employeepremium_yesvalue, "Yes Selected");
		   function.clickUsingJavascript(ercontrforfamilyleave_txtbox, "Employer contribution for employee's premium");

		   function.enterData(ercontrforfamilyleave_txtbox, "50", "Data entered for Employer contribution for employee's premium");

		   function.isElementPresent(ercontributionerrormessage, "The Employer Contribution amount must be equal to or between 60% and 100%.");
		
		   function.enterData(ercontrforfamilyleave_txtbox, "70", "Data entered for Employer contribution for employee's premium");

		   function.clickUsingJavascript(ercontrformedicalleave_txtbox, "Employer contribution for Family Leave");
		   
		   function.enterData(ercontrformedicalleave_txtbox, "50", "Data entered for Employer contribution for Family Leave");
		   
		   String medicalcontrValue=eecontrformedicalleave_value.getAttribute("value");
		   String familycontrValue=  eecontrforfamilyleave_value.getAttribute("value");
		   
		   SoftAssert assert1=new SoftAssert();
		   assert1.assertEquals(medicalcontrValue, "30");
		   assert1.assertEquals(familycontrValue, "50");
		   function.selectDropDownbyIndex(maeffectivedatedd, 2, "Effective date selected");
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
		   
		   function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(stateMAarrowLink, "Massachusetts Arrow Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		   function.clickUsingwait(employeepremium_yesvalue, "Yes Selected");
		   
		   function.enterData(ercontrforfamilyleave_txtbox, "70", "Data entered for Employer contribution for employee's premium");

		   function.isElementPresent(ercontributionegreaterthan40rrormessage, "The Employer Contribution amount must be equal to or between 0% and 40%.");
		
		   function.enterData(ercontrforfamilyleave_txtbox, "40", "Data entered for Employer contribution for employee's premium");

		   function.clickUsingJavascript(ercontrformedicalleave_txtbox, "Employer contribution for Family Leave");
		   
		   function.enterData(ercontrformedicalleave_txtbox, "50", "Data entered for Employer contribution for Family Leave");
		   
		   String medicalcontrValue=eecontrformedicalleave_value.getAttribute("value");
		   String familycontrValue=  eecontrforfamilyleave_value.getAttribute("value");
		   
		   SoftAssert assert1=new SoftAssert();
		   assert1.assertEquals(medicalcontrValue, "60");
		   assert1.assertEquals(familycontrValue, "50");
		   function.selectDropDownbyIndex(maeffectivedatedd, 2, "Effective date selected");

		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(5000);

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
 //NO NO NO
   public void modifyAdvanceSetUpForFourthPaycheck()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(stateMAarrowLink, "Massachusetts Arrow Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employershare_arrow, "Are you required to pay the 36.67% of the employer share for PFML?");
		   function.clickUsingwait(employershare_Novalue, "No Selected");

		   
		   function.clickUsingJavascript(employeepremium_arrow, "Do you want to pay a portion of your employee's premium?");
		   function.clickUsingwait(employeepremium_Novalue, "NO Selected");
		   
		  
		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(5000);

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   //Yes
   public void modifyAdvanceSetUpForFifthPaycheck()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(statetaxinfoLink, "State Taxation Information Link");
		   Thread.sleep(5000);
		   function.clickUsingJavascript(stateMAarrowLink, "Massachusetts Arrow Link");
		   Thread.sleep(5000);

		   function.clickUsingJavascript(editiconLink, "Edit icon Link");
		   
		   function.clickUsingJavascript(employeesexempt_arrow, "Is your company and all employees exempt from paying PFML? arrow Link");
		   function.clickUsingwait(employeesexempt_yesvalue, "Yes Selected");
		   Thread.sleep(3000);
		   function.clickUsingJavascript(updatebtn, "Update button");
		   Thread.sleep(5000);
		   

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   
   
 
   
   
   
   
  
	
	
}
