package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class ValidateDraftTestScenarioPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(name="oneTimeDedAmount3")
	public WebElement onetimedeductiontxtbox;
	
	@FindBy(xpath = "//a[contains(.,'Save')]")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//i[@class='fa fa-exclamation-triangle green offsetT2']")
	public WebElement triangleIcon;
	
	@FindBy(xpath = "//div[contains(text(),'$3,846.15')]")
	public WebElement regularearningaikentxt;
	
	@FindBy(xpath = "(//div[contains(text(),'$3,846.40')])[1]")
	public WebElement regularearningaldarichtxt;
		
	@FindBy(xpath = "(//span[starts-with(.,'Bonus_Draft')])[1]")
	public WebElement bonusdrafttxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Bonus_Draft')]/span[contains(.,'($)')])[2]")
	public WebElement bonusdraftvaluetxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Commision_Draft')])[1]")
	public WebElement Commision_Drafttxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Commision_Draft')]/span[contains(.,'($)')])[2]")
	public WebElement Commision_Draftvaluetxt;
	
	
	@FindBy(xpath = "(//span[starts-with(.,'Sign On Bonus_Draft')])[1]")
	public WebElement signOnBonus_Drafttxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Sign On Bonus_Draft')]/span[contains(.,'($)')])[2]")
	public WebElement signOnBonus_Draftvaluetxt;
	
	
	@FindBy(xpath = "(//span[starts-with(.,'Waiver Subs_Draft')])[1]")
	public WebElement waiverSubs_Drafttxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Waiver Subs_Draft')]/span[contains(.,'($)')])[2]")
	public WebElement waiver_Subs_Draftvaluetxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Reimbursement_Draft')])[1]")
	public WebElement Reimbursement_Drafttxt;
	
	@FindBy(xpath = "(//span[starts-with(.,'Reimbursement_Draft')]/span[contains(.,'($)')])[2]")
	public WebElement Reimbursement_Draftvaluetxt;
	
	@FindBy(xpath = "(//div[div[contains(text(),'Group Term Life Insurance')]]/div[contains(.,'$100.00')])[1]")
    public WebElement verifygrouptermlifeinsuranceValuetxt;
    
	@FindBy(xpath = "(//div[div[contains(text(),'Contribution - Percent of Gross Pay')]]/div[contains(.,'$405.00')])[1]")
    public WebElement verifycontributionContributionPercentofGrossPayValuetxt;		
	
	
	@FindBy(xpath = "(//div[div[contains(text(),'401k')]]/div[contains(.,'$405.00')])[1]")
    public WebElement verifydeduction401kValuetxt;	
	
	
	@FindBy(xpath = "(//div[div[contains(text(),'401k_Draft')]]/div[contains(.,'$10.00')])[1]")
    public WebElement verifydeduction401kDraftValuetxt;	
	
	@FindBy(xpath = "(//div[div[contains(text(),'401k_Draft')]]/div[contains(.,'$81.00')])[1]")
    public WebElement verifycontribution401kDraftValuetxt;	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
		public void verifyRegularWageForAdamEE()
		{
			try {
				
				function.isElementPresent(regularearningaikentxt, "Regular Earning Amout 3846.15 is retained ");
				int size=driver.findElements(By.xpath("(//div[contains(text(),'$3,846.40')])")).size();
				if(size==3)
				{
				function.isElementPresent(regularearningaldarichtxt, "Regular Earning Amout 3846.40 is retained ");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
			
			
			
			public void verifyNewAddedEarning()
			{
				try {
					NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
					function.clickUsingJavascript(uipage.columnlink, "");
					function.scrollIntoElement(Reimbursement_Drafttxt, "");
					function.isElementPresent(bonusdrafttxt, "Bonus_Draft earning Added");
					function.isElementPresent(bonusdraftvaluetxt, "Bonus_Draft earning Added with 0 value");
					function.isElementPresent(Commision_Drafttxt, "Commision_Draft earning Added");
					function.isElementPresent(Commision_Draftvaluetxt, "Commision_Draft earning Added with 0 value");
					function.isElementPresent(signOnBonus_Drafttxt, "Sign On Bonus_Draft earning Added");
					function.isElementPresent(signOnBonus_Draftvaluetxt, "Sign On Bonus_Draft earning Added with 0 value");
					function.isElementPresent(waiverSubs_Drafttxt, "Waiver Subs_Draft earning Added");
					function.isElementPresent(waiver_Subs_Draftvaluetxt, "Waiver Subs_Draft earning Added with 0 value");
					function.isElementPresent(Reimbursement_Drafttxt, "Reimbursement_Draft earning Added");
					function.isElementPresent(Reimbursement_Draftvaluetxt, "Reimbursement_Draft earning Added with 0 value");
					
				} catch (Exception e) {
					e.printStackTrace();
				}
		
			
		}
					
			
			
			public void validateEditedEEEarinngDeductionAndContribution()
			{
				
				try {
					
					//validate Earning
					function.isElementPresent(verifygrouptermlifeinsuranceValuetxt, "Group Term Life Insurance is displaying with Amount $100.00");
					
					
					//validate Deduction
					
					function.isElementPresent(verifydeduction401kValuetxt, "401k deduction is displaying with Amount $405.00");
	
					//validate Contribution
					function.isElementPresent(verifycontributionContributionPercentofGrossPayValuetxt, "Contribution - Percent of Gross Pay is displaying with Amount $500.00");
	
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				
				
			}
	
			
			
			public void validateAddedDraftDeductionAndContribution()
			{
				
				try {
					
					//validate Deduction
					
					function.isElementPresent(verifydeduction401kDraftValuetxt, "401k deduction is displaying with Amount $10.00");
	
					//validate Contribution
					function.isElementPresent(verifycontribution401kDraftValuetxt, "Contribution - Percent of Gross Pay is displaying with Amount $10.00");
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				
				
			}
	
	



}
