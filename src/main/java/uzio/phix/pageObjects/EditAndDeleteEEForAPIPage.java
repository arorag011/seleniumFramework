package uzio.phix.pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;

public class EditAndDeleteEEForAPIPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
	@FindBy(xpath = "//a[contains(text(),'Employees')]")
	public WebElement eesidemenuLink;
	
	@FindBy(xpath = "//a[contains(@ng-click,'EmployeeProfile')]")
	public WebElement eeLink;
	
	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;
	
	@FindBy(xpath = "//button[contains(.,'Delete')]")
	public WebElement deletebutton;
	
	@FindBy(xpath = "//button[@title='Edit Personal']")
	public WebElement editpersonldetailsLink;
	
	@FindBy(xpath = "(//span[@id='maritalstatus-button']/span)[1]")
	public WebElement maritalstatusbutton;
	
	@FindBy(xpath = "//div[contains(text(),'Married')]")
	public WebElement marriedLink;
	
	@FindBy(xpath = "//button/span[contains(text(),'Update')]")
	public WebElement updatebutton;
	
	
	
	
	
	
	
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

   public void editEEDetails()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
		   Thread.sleep(7000);
           function.clickUsingwait(eeLink, "EE Link");
           function.clickUsingJavascript(editpersonldetailsLink, "Edit Link");
           Thread.sleep(7000);
           function.clickUsingJavascript(maritalstatusbutton, "Marital status Link");
           function.clickUsingwait(marriedLink, "Married Link");
           function.clickUsingJavascript(updatebutton, "Update button");
           Thread.sleep(7000);
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   @FindBy(xpath = "//button[contains(text(),'Confirm')]")
   public WebElement confirmbutton;
   
   @FindBy(xpath = "//button[contains(text(),'Yes')]")
   public WebElement yesbutton;
  
   public void deleteEEDetails()
   {
	   
	   try {
		   
		   function.clickUsingJavascript(eemainMenuLink, "Employees Main Menu Link");
		   Thread.sleep(7000);
		   function.clickUsingwait(threedotLink, "Three dot Link");
		   function.clickUsingwait(deletebutton, "Delete button");
		   function.clickUsingwait(yesbutton, "Yes button");
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	   
   }
   
   
  
	
}
