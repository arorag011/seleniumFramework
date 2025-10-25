package uzio.phix.pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;

public class CheckAllSectionEditPage extends BaseTestClass {
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;
	
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	

    
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

   public void addWorkerCompCode()
   {
	   
	   try {
		   Thread.sleep(10000);
		   function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu Link");
		  

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
 
   
   
   
   
}
