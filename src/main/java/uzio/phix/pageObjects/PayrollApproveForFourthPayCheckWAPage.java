package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollApproveForFourthPayCheckWAPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//button[contains(text(),'Back')]")
	public WebElement backBtn;
	
	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startRegularPayrollBtn;
	
	@FindBy(xpath = "//div/div[starts-with(.,'WA Paid Family & Medical Leave')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement waPaidFamilyMedicalLeave_txt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'WA Employment Admin Fund')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement waEmploymentAdminFund_txt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'WA Employer Paid Family Leave')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement waEmployerPaidFamilyLeave_txt;
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void clickOnBackButton()
	{
		function.clickUsingJavascript(backBtn, "clicked on Back button");
	}
	
	 public boolean verifyFLITax()
	   {
		 boolean flag=false;
		   try {
			   
			 boolean flag1=function.isElementPresent(waPaidFamilyMedicalLeave_txt, "Verify WA Paid Family & Medical Leave"); 
			 boolean flag2= function.isElementPresent(waEmploymentAdminFund_txt, "Verify WA Employment Admin Fund"); 
			 boolean flag3= function.isElementPresent(waEmployerPaidFamilyLeave_txt, "verify WA Employer Paid Family Leave"); 
			 
			 if(flag1 && flag2 && flag3)
			 {
				 flag=true;
				 
			 }
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		   
	   }
	
	public void clickonStartRegularPayrollButton()
	{
		function.clickUsingJavascript(startRegularPayrollBtn, "Start Regular Button");
	}
	
		 
   public void clickonFourthUserLink(String userName)
   {
	   try {
		   driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0]+"')]")).click();
		 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on link for "+userName+"", ExtentColor.GREEN));
       
	} catch (Exception e) {
		 childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to click on link for "+userName+"", ExtentColor.RED));
		e.printStackTrace();
	}
   }
		 
   
 
	
	
	
}
