package uzio.phix.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class NetToGrossWithSpecialPayrollPage extends BaseTestClass {




	@FindBy(xpath = "//p[contains(text(),'Gross-Up Net')]")
	public WebElement grossupnetLink;


	@FindBy(xpath = "//label[@for='applyNetToGrossYes']")
	public WebElement applynettogrossrb;


	@FindBy(xpath = "//select[@id='earningForNetToGross']")
	public WebElement earnningnettogrossdd;


	@FindBy(xpath = "//button[contains(text(),'Save')]")
	public WebElement savebutton;

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void navigateGrossupNet()
	{

		try {
			function.clickUsingJavascript(grossupnetLink, "GrossupNet Link");
			function.clickUsingJavascript(applynettogrossrb, " Gross-Up Net radio button");
			function.selectDropDownValue(earnningnettogrossdd,"Bonus", "Bonus");
			function.clickUsingJavascript(savebutton, "Save button");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void addGrossupNet()
	{

		try {
			Actions action=new Actions(driver);

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			function.clickUsingJavascript(page.columnlink, "column link");
			function.clickUsingwait(page.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(page.selectallcolumnlink, "Select All column link");


			
			for(int j=0;j<9;j++)
			{
				List<WebElement> grossupnet=driver.findElements(By.xpath("//div[@col-id='earnings-amount-net-to-gross']/span"));
				int size=grossupnet.size();
			for(int i=0;i<grossupnet.size()-1;i++)
			{
				Thread.sleep(6000);
				action.doubleClick(grossupnet.get(i)).build().perform();
				Thread.sleep(12000);
				WebElement inputbox=driver.findElement(By.xpath("//div[@col-id='earnings-amount-net-to-gross']/input"));
				inputbox.clear();
				inputbox.sendKeys("500");
				Thread.sleep(200);
				if(i==size-2)
				{
					List<WebElement> grossupnetupdated=driver.findElements(By.xpath("//div[@col-id='earnings-amount-net-to-gross']/span"));

					action.click(grossupnetupdated.get(0)).build().perform();
					Thread.sleep(5000);
					WebElement nextbutton=driver.findElement(By.xpath("//span[@class='ag-icon ag-icon-next']"));
                    function.clickUsingJavascript(nextbutton, "Next button");
                    Thread.sleep(7000);
				}
			}
			}



		} catch (Exception e) {
			e.printStackTrace();

		}




	}





	public void addBonus(String amount)
	{

		try {
			Thread.sleep(7000);
			Actions action=new Actions(driver);

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			function.clickUsingJavascript(page.columnlink, "column link");
			function.clickUsingwait(page.selectallcolumnlink, "Select All column link");
			function.clickUsingwait(page.selectallcolumnlink, "Select All column link");
			
			function.enterDataUsingwait(page.filtercolumnsearchinputbox,"Bonus", "");
			Thread.sleep(3000);
			WebElement columndatacb=driver.findElement(By.xpath("//div[span[text()='Bonus']]/div/div/input/.."));
			function.clickUsingwait(columndatacb, "");


			
			for(int j=0;j<9;j++)
			{
				List<WebElement> grossupnet=driver.findElements(By.xpath("//div[contains(@col-id,'earnings-amount')][not(contains(@col-id,'net-to-gross'))]/span"));
				int size=grossupnet.size();
			for(int i=0;i<grossupnet.size()-1;i++)
			{
				Thread.sleep(8000);
				function.moveToElement(grossupnet.get(i), "");
				action.click(grossupnet.get(i)).build().perform();
				Thread.sleep(7000);
				action.doubleClick(grossupnet.get(i)).build().perform();
				Thread.sleep(7000);
				WebElement inputbox=driver.findElement(By.xpath("//div[contains(@col-id,'earnings-amount')][not(contains(@col-id,'net-to-gross'))]/input"));
				inputbox.clear();
				inputbox.sendKeys(amount);
				Thread.sleep(200);
				if(i==size-2)
				{
					List<WebElement> grossupnetupdated=driver.findElements(By.xpath("//div[@col-id='earnings-amount-net-to-gross']/span"));

					action.click(grossupnetupdated.get(0)).build().perform();
					Thread.sleep(5000);
					WebElement nextbutton=driver.findElement(By.xpath("//span[@class='ag-icon ag-icon-next']"));
                    function.clickUsingJavascript(nextbutton, "Next button");
                    Thread.sleep(7000);
				}
			}
			}



		} catch (Exception e) {
			e.printStackTrace();

		}




	}



	



}
