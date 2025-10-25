package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollERLevelExemptionSCPage extends BaseTestClass {
	
	
	

	 
	   @FindBy(xpath = "//button[contains(.,'Update')]")
	   public WebElement updateBtn;
	 

	   @FindBy(xpath = "//span[contains(.,'State Tax Withholding')]")
	    public WebElement stateTaxwithholdingLink;
	 
	    @FindBy(xpath = "//label[@for='worklocationSUTAExemptNo']")
	    public WebElement taxStateNoRb;
	 
	    @FindBy(xpath = "//button[contains(.,'State Tax Withholding Set up')]")
	    public WebElement stateTaxEditIcon;
	    
	    @FindBy(xpath = "//button[contains(.,'Edit Federal Tax Withholding')]")
	    public WebElement federalTaxEditIcon;
	 

	     @FindBy(xpath = "//button[contains(.,'Edit')]")
	     public WebElement editPencilIcon;

	     @FindBy(xpath = "//li/a[span[contains(.,'Employees')]]")
	     public WebElement employeesMainmenuLink;
		 
		 @FindBy(xpath = "//li/a[span[contains(.,'Payroll')]]")
		 public WebElement payrollMainmenuLink;
		 
		 
		 @FindBy(xpath = "//a[contains(.,'Federal Taxation')]")
		 public WebElement federaltaxationLink;
		 
		 @FindBy(xpath = "//button[@title='Edit']")
		 public WebElement erLeveleditpencilIcon;
		 
		 @FindBy(xpath = "//a[contains(.,'State Taxation')]")
		 public WebElement statetaxationLink;
		 
		 @FindBy(xpath = "//div[label[contains(.,'FUTA Exempt')]]//span[@class='ui-icon ui-icon-triangle-1-s']")
		 public WebElement futaexemptarrow;
		 
		 @FindBy(xpath = "//ul[@id='futaExempted-menu']/li[contains(.,'Yes')]")
		 public WebElement futayesddValue;
		 
		 @FindBy(xpath = "//ul[@id='federalWithholdingExemtion-menu']/li[contains(.,'Yes')]")
		 public WebElement fityesddValue;
		 
		 @FindBy(xpath = "//div[label[contains(.,'Medicare Tax Exempt')]]//span[@class='ui-icon ui-icon-triangle-1-s']")
		 public WebElement medicareexemptarrow;
		 
		 @FindBy(xpath = "//ul[@id='medicareExempted-menu']/li[contains(.,'Yes')]")
		 public WebElement medicareyesddValue;
		 
		 @FindBy(xpath = "//div[label[contains(.,'Social Security Tax Exempt')]]//span[@class='ui-icon ui-icon-triangle-1-s']")
		 public WebElement sstaexemptArrow;
		 
		 @FindBy(xpath = "//ul[@id='sstExxempted-menu']/li[contains(.,'Yes')]")
		 public WebElement sstayesddValue;
		 
		 @FindBy(id="TXsutaExemption0")
		 public WebElement sutaexmptdd;
		 
		 @FindBy(xpath = "//a[contains(.,'Payroll')][@ng-click='selectTab(tab)']")
		 public WebElement payrollTabLink;
		 
		 @FindBy(xpath = "//span[@id='federalWithholdingExemtion-button']/span[1]")
		 public WebElement federaltaxexemptarrow;
		 
		 @FindBy(id = "SCsutaExemption0")
		 public WebElement sutamainexmptdd;
	
		 @FindBy(id = "SCsutaExemption1")
		 public WebElement scsuisutamainexmptdd;
	
		 
         @FindBy(xpath = "//select[@id='federalWithholdingExemtion']/following-sibling::span/span[1]")
         public WebElement fitarrowLink;
         
         @FindBy(xpath = "//div[contains(text(),'Yes')]")
         public WebElement fityesdd;
         
         @FindBy(xpath = "//div//h4[contains(.,'south carolina')]//button[contains(.,'Edit')]")
         public WebElement stateSCTaxEditIcon;
         
         @FindBy(xpath = "//div[span[contains(.,'south carolina')]]/i[@class='pull-left glyphicon offsetR10 glyphicon-triangle-right']")
     	public WebElement stateSCarrowLink;
     	
     	@FindBy(xpath = "//div//button[contains(.,'Update')][not(contains(@disabled,'disabled'))]")
     	public WebElement scupdateBtn;
     	
     	@FindBy(xpath = "//select[@name='SCsutaTaxEffectiveDate0']")
    	public WebElement scsutaeffectivedate;
     	
     	@FindBy(xpath = "//select[@name='SCsutaTaxEffectiveDate1']")
     	public WebElement scsuisutataxeffectivedate;
     	
     	@FindBy(xpath = "//button[contains(.,'Yes')]")
     	public WebElement yesbutton;
		 
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void ChangeSutaAsExempt()
	{
		
		try {
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.mouseOverOnPayrollSetup();
			function.clickUsingJavascript(statetaxationLink, "State Taxation Link");
			function.clickUsingJavascript(stateSCarrowLink, "SC State expand Arrow Link");
			Thread.sleep(5000);
			function.clickUsingJavascript(stateSCTaxEditIcon, "Edit Pencil Icon");
			uipage.changesutaexemptandEffectiveDate();
			
			function.selectDropDownValue(scsuisutamainexmptdd, "Yes", "ForSC SUI Admin Contingency  SUTA Exempt Yes selected from Drop down");
			function.selectDropDownbyIndex(scsuisutataxeffectivedate, 1, "For SUTA Exempt selected 2nd index effective date");
			Thread.sleep(5000);
			function.clickUsingJavascript(updateBtn, "clicked on Update button");

			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void changeERStateTax(String userName) {
		
		
		try {
			
			Thread.sleep(5000);  
			function.clickUsingJavascript(employeesMainmenuLink, "Employees Main Menu Link");
			driver.findElement(By.xpath("//a[contains(.,'"+userName+"')]")).click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on link for "+userName+"", ExtentColor.GREEN));
            function.clickUsingJavascript(payrollTabLink, "clicked on Payroll Tab Link");
            function.clickUsingJavascript(federalTaxEditIcon, "Edit Pencil Icon");
            Thread.sleep(3000);
            function.clickUsingwait(fitarrowLink, "Federal Income Tax Withholding Exempt arrow Link");
            Thread.sleep(5000);
            function.clickUsingwait(fityesdd, "Yes Value from Drop down");
			function.clickUsingwait(updateBtn, "Update Button");
			Thread.sleep(3000);
			PayrollERLevelExemptionTXPage statetaxpage = PageFactory.initElements(driver, PayrollERLevelExemptionTXPage.class);

			function.clickUsingJavascript(statetaxpage.taxexemptionsLink, "Tax Exemption Link");
            function.clickUsingJavascript(statetaxpage.edittaxexemptionbutton, "Edit Tax Exemptions button");
            function.clickUsingJavascript(statetaxpage.sutaarrowdd, "State Unemployment Tax arrow");
            function.clickUsingwait(statetaxpage.notexemptLink, "Select Not Exempt for SUTA");
			Thread.sleep(3000);
			function.clickUsingwait(updateBtn, "Update Button");
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	} 	
	
	
	
	
}
