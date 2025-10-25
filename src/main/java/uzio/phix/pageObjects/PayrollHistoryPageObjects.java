package uzio.phix.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import uzio.phix.utilities.ApplicationCommonFunction;

public class PayrollHistoryPageObjects extends CommonPageObjects{
	
	 public PayrollHistoryPageObjects(WebDriver driver)
	 {
		 this.driver = driver;
	 }
	 @FindBy(how = How.XPATH, using = "//div[contains(@class, 'switch-id-radio2')]")
	 WebElement toggleBtn;
	 
	 @FindBy(how = How.XPATH, using = "//button[text()='Continue']")
	 WebElement continueBtn;
	 
	 @FindBy(how = How.XPATH, using = "//button[contains (@ng-click, 'backFromEmployeeListing')]")
	 WebElement backFromEmployeeListing;
	 
	 @FindBy(how = How.XPATH, using= "//button[contains (@ng-click, 'backPayrollSetup')]")
	 WebElement backToPayrollSetup;
	 
	 @FindBy(how = How.XPATH, using = "//button[text()='Submit']")
	 WebElement submitBtn;
	 
	 public void submit() {
		 try {
			 Thread.sleep(6000);
			//(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(submitBtn));
			 ApplicationCommonFunction function=new ApplicationCommonFunction();
			 function.clickUsingJavascript(submitBtn, "");
			 Thread.sleep(12000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	 }
	 
	
	 public void makeAllPriorNotRequired() {
			try {
				
				Thread.sleep(7000);
				int size=driver.findElements(By.xpath("//button[text()='Submit']")).size();
				if(size>0)
				{
					submitBtn.click();
				}
				Thread.sleep(17000);
				/*
				 * // (new WebDriverWait(this.driver,
				 * Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(toggleBtn));
				 * Thread.sleep(2000); toggleBtn.click(); Thread.sleep(2000); (new
				 * WebDriverWait(this.driver,
				 * Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(continueBtn));
				 * continueBtn.click(); (new WebDriverWait(this.driver,
				 * Duration.ofSeconds(60))).until(ExpectedConditions.
				 * visibilityOfAllElementsLocatedBy(By.xpath("//button[@class='hc-three-dots']")
				 * ));
				 * 
				 * List<WebElement> li = new ArrayList<WebElement>();
				 * 
				 * li = this.driver.findElements(By.xpath("//button[@class='hc-three-dots']"));
				 * 
				 * for (int i = 1 ;i<=li.size();i++) {
				 * this.driver.findElement(By.xpath("(//button[@class='hc-three-dots'])["+i+"]")
				 * ).click(); (new WebDriverWait(this.driver,
				 * Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(this.driver.
				 * findElement(By.xpath("(//button[text()='Not Required'])[1]"))));
				 * this.driver.findElement(By.xpath("(//button[text()='Not Required'])[1]")).
				 * click(); Thread.sleep(3000); } backFromEmployeeListing.click();
				 * 
				 * (new WebDriverWait(this.driver,
				 * Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(
				 * backToPayrollSetup)); backToPayrollSetup.click(); Thread.sleep(12000);
				 */}catch(Exception e) {
			e.printStackTrace();


		 }
	 }
}
