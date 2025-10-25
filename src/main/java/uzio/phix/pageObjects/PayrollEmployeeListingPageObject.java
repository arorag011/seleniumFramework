package uzio.phix.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PayrollEmployeeListingPageObject extends CommonPageObjects {

	public PayrollEmployeeListingPageObject(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(how = How.XPATH, using = "//table[@role ='grid']")
	WebElement employeeList;
	
	@FindBy(how = How.XPATH, using = "//a[contains(@href ,'payrollSetup')]")
	WebElement backButton;
	
	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedotLink;
	
	@FindBy(xpath = "//button[text()= 'Payroll Set Up']")
	public WebElement payrollsetupLink;

	public void setupEmployeePayroll(String employeeName ) {
		
		try {
			Thread.sleep(7000);
			this.driver.findElement(By.xpath("//td[contains(text(), '"+employeeName.split(" ")[0].toString()+"')]/following-sibling::td[contains(@class , 'actionIcon')]//button[@class = 'hc-three-dots']")).click();
			Thread.sleep(1000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[contains(text(), '"+employeeName+"')]/following-sibling::td[contains(@class , 'actionIcon')]//button[text()= 'Payroll Set Up']")));
			this.driver.findElement(By.xpath("//td[contains(text(), '"+employeeName+"')]/following-sibling::td[contains(@class , 'actionIcon')]//button[text()= 'Payroll Set Up']")).click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	
	
	
	}
	
public void setupEmployeePayrollWithLastName(String employeeName ) {
		
		try {
			Thread.sleep(7000);
			this.driver.findElement(By.xpath("//td[contains(text(), '"+employeeName.replace("@test.com", "").replace("uzio", "").toString()+"')]/following-sibling::td[contains(@class , 'actionIcon')]//button[@class = 'hc-three-dots']")).click();
			Thread.sleep(1000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[contains(text(), '"+employeeName.replace("@test.com", "").replace("uzio", "").toString()+"')]/following-sibling::td[contains(@class , 'actionIcon')]//button[text()= 'Payroll Set Up']")));
			this.driver.findElement(By.xpath("//td[contains(text(), '"+employeeName.replace("@test.com", "").replace("uzio", "").toString()+"')]/following-sibling::td[contains(@class , 'actionIcon')]//button[text()= 'Payroll Set Up']")).click();
			Thread.sleep(3000);

		} catch (Exception e) {
			e.printStackTrace();
		}
	
	
	
	}
	
	public void navigateBackToPayrollSetup() {
		try {
			Thread.sleep(3000);
			(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(backButton));
			backButton.click();
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
}
