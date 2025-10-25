package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ExcelUtils;

public class PayrollEmployeeAddEarningPageObject extends CommonPageObjects {

	public PayrollEmployeeAddEarningPageObject(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(how = How.XPATH, using = "//*[@id='earningName']/following-sibling::span")
	WebElement earningNameSelector;

	@FindBy(how = How.XPATH, using = "//input[@name='amount_1']")
	WebElement amountPerPay;

	@FindBy(how = How.ID, using = "effectiveStartDate")
	WebElement effectiveStartDate;

	@FindBy(how = How.ID, using = "effectiveEndDate")
	WebElement effectiveEndDate;

	@FindBy(how = How.XPATH, using = "//button[text()='Save']")
	WebElement saveBtn;

	public void addEarning(String employeeName, int index) {
		Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
		map = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "EmployeeEarnings");
		(new WebDriverWait(this.driver, Duration.ofSeconds(60))).until(ExpectedConditions.visibilityOf(earningNameSelector));
		(new WebDriverWait(this.driver,Duration.ofSeconds(60))).until(ExpectedConditions.elementToBeClickable(earningNameSelector)).click();
		this.driver.findElement(By.xpath("//li[text()='"+map.get("Earning Name").get(index)+"']")).click();
		amountPerPay.sendKeys(map.get(employeeName).get(index));
		effectiveStartDate.click();
		effectiveStartDate.sendKeys("12/31/2019");
		effectiveEndDate.click();
		effectiveEndDate.sendKeys("12/31/2026");
		saveBtn.click();
	}
}
