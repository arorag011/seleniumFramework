package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class PayrollApproveForFifthPayCheckMAPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//button[contains(text(),'Back')]")
	public WebElement backBtn;
	
	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startRegularPayrollBtn;
	
	@FindBy(xpath = "//div/div[starts-with(.,'MA Employer Paid Family Leave')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement maemployerpaidfamiltleavetxt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'MA Medical Assistance Contrib.')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement mamedicalassistancecontr_txt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'MA State Unemployment Tax')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement mastateunemploymenttax_txt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'MA Workforce Training Fund')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement maworkforcetrainingfund_txt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'MA State Income Tax')]/following-sibling::div[2][contains(.,'$1,174.90')]")
	public WebElement maeestateincometax_txt;
	
	@FindBy(xpath = "//div/div[starts-with(.,'MA Paid FMLY and Medical Leave')]/following-sibling::div[2][contains(.,'$0.00')]")
	public WebElement maeepaidfmlyandmedicalleave_txt;
	
	
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void clickOnBackButton()
	{
		function.clickUsingJavascript(backBtn, "clicked on Back button");
	}
	
	 public boolean verifyOnlyMATax()
	   {
		 boolean flag=false;
		   try {
			   
			 boolean flag1=function.isElementPresent(maemployerpaidfamiltleavetxt, "Verify MA Employer Paid Family Leave"); 
			 boolean flag2= function.isElementPresent(mamedicalassistancecontr_txt, "Verify MA Medical Assistance Contrib."); 
			 boolean flag3= function.isElementPresent(mastateunemploymenttax_txt, "verify MA State Unemployment Tax"); 
			 boolean flag4= function.isElementPresent(maworkforcetrainingfund_txt, "verify MA Workforce Training Fund"); 
			 boolean flag5= function.isElementPresent(maeestateincometax_txt, "verify MA State Incomet Tax"); 
			 boolean flag6= function.isElementPresent(maworkforcetrainingfund_txt, "verify MA Paid FMLY and Medical Leave"); 

			 if(flag1 && flag2 && flag3 && flag4 && flag5 && flag6)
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
