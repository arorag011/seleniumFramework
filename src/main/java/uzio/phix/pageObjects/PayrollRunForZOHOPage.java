package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class PayrollRunForZOHOPage extends BaseTestClass{




	@FindBy(xpath = "//span[contains(text(),'Bi weekly')]")
	public WebElement biweeklyLink;



	@FindBy(xpath = "//span[starts-with(text(),'Weekly')]")
	public WebElement weeklyLink;

	@FindBy(xpath = "//div[input[@ref='eInput'][@aria-label='Press Space to toggle all rows selection (checked)']]/input")
	public WebElement eeallnamecb;

	@FindBy(xpath = "//input[@aria-label='Employee Name Filter Input']")
	public WebElement eenamefilterinputbox;
	
	@FindBy(xpath = "//div/input[@ref='eInput'][@aria-label='Press Space to toggle row selection (unchecked)']/..")
	public WebElement selectsingleeecb;

     @FindBy(xpath = "(//button[@ng-click='cancel()'])[2]")
     public WebElement skipfornowbutton;


	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	public void clickonskipfornow()
	{
		function.clickUsingJavascript(skipfornowbutton, "Skip for now button");
		
	}

	public void clickonBiWeeklyLink()
	{
		function.clickUsingJavascript(biweeklyLink, "Bi-Weekly Link");
	}

	public void clickonWeeklyLink()
	{
		function.clickUsingJavascript(weeklyLink, "Weekly Link");
	}

	public void selectBiWeeklyEE()
	{

		try {

		WebElement element=driver.findElement(By.xpath("//div[input[@ref='eInput'][@aria-label='Press Space to toggle all rows selection (checked)']]/input/.."));
		function.clickUsingwait(element, "Deselect All checkbox");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			
			for(int i=0;i<map.get("Mobile").size();i++)
			{

				if(map.get("Pay Frequency").get(i).toString().equals("Bi-Weekly") || map.get("Pay Frequency").get(i).toString().equals("None"))
				{

					eenamefilterinputbox.click();
					eenamefilterinputbox.clear();
					function.enterDataAndPressEnterkey(eenamefilterinputbox, map.get("Last Name").get(i).toString(), map.get("Last Name").get(i).toString());

                   Thread.sleep(7000);
                   function.clickUsingwait(selectsingleeecb, ""+ map.get("Last Name").get(i).toString()+" check box");
				}


			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void selectWeeklyEE()
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("ZOHO","All Data Set");
			WebElement element=driver.findElement(By.xpath("//div[input[@ref='eInput'][@aria-label='Press Space to toggle all rows selection (checked)']]/input/.."));
			function.clickUsingwait(element, "Deselect All checkbox");
			for(int i=0;i<map.get("Mobile").size();i++)
			{

				if(map.get("Pay Frequency").get(i).toString().equals("Weekly"))
				{

					eenamefilterinputbox.click();
					eenamefilterinputbox.clear();
					function.enterDataAndPressEnterkey(eenamefilterinputbox, map.get("Last Name").get(i).toString(), map.get("Last Name").toString());

                   Thread.sleep(7000);
                   function.clickUsingwait(selectsingleeecb, ""+ map.get("Last Name").get(i).toString()+" check box");
				}


			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}




















}
