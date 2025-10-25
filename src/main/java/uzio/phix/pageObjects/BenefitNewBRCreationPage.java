package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class BenefitNewBRCreationPage extends BaseTestClass {
	
	@FindBy(id="addBrokerFirstName")
	public WebElement brokerfirstName;
	
	@FindBy(id="addBrokerMiddleName")
	public WebElement brokermiddleName;
	
	@FindBy(id="addBrokerLastName")
	public WebElement brokerlastName;
	
	@FindBy(name="npnLicense")
	public WebElement npnlicense;
	
	@FindBy(name="agencyTaxId")
	public WebElement agencytaxid;
	
	
	@FindBy(name="address.zip")
	public WebElement ziptxtbox;
	
	@FindBy(name="email")
	public WebElement emailtxtbox;
	
	@FindBy(name="address.phone0")
	public WebElement phone1txtbox;
	
	@FindBy(name="address.phone1")
	public WebElement phone2txtbox;
	
	@FindBy(name="address.phone2")
	public WebElement phone3txtbox;
	

	@FindBy(xpath = "//a[contains(.,'Save')]")
	public WebElement saveButton;
	
	@FindBy(xpath = "//button[contains(.,'Add Broker')]")
	public WebElement addbroker;
	
	
	@FindBy(xpath = "//div[contains(.,'Search by')]/span")
	public WebElement searchIcon;
	
	@FindBy(id="npn")
	public WebElement npnrb;
	
	
	@FindBy(name="brokerSearchKeyword")
	public WebElement brokersearchtxtbox;
	
	
	@FindBy(xpath = "//button[span[contains(@class,'icon-searchBTN')]]")
	public WebElement searchButton;
	
	@FindBy(xpath = "//a[contains(@href,'clients')]")
	public WebElement clientsLink;
	
	
	@FindBy(id="resendClientYes")
	public WebElement yesbtn;
	
	@FindBy(xpath = "(//tbody[@role='alert'])[1]/tr[1]/td[5]")
	public WebElement agencyTaxId;
	
	@FindBy(xpath = "//button[@title='Sign Out']")
	public WebElement signoutLink;
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	
	

	
	public void searchAndImpersonateBroker(String npn)
	{
		
		try {
			
			function.clickUsingwait(searchIcon, "Search Broker Icon");
			function.clickUsingwait(npnrb, "Select NPN radio button");
			function.enterDataUsingwait(brokersearchtxtbox, npn, "NPN");
			function.clickUsingwait(searchButton, "Search Button");
			Thread.sleep(5000);
			WebElement element=driver.findElement(By.xpath("//tr[td[contains(.,'"+npn+"')]]/td/a[contains(@onclick,'impersonateLink')]"));
			function.clickUsingwait(element, "Impersonate Broker Link");
             Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	
	public void creatingNewBroker(String emailid,int number)
	{
		try {
			
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "BrokerData");
           
           
  		   ExcelUtils.setExcelSingleCellValue("BenefitTestData", "BrokerData",1, 0, emailid);
  		   ExcelUtils.setExcelSingleCellValue("BenefitTestData", "BrokerData",1, 12, String.valueOf(number));

			function.clickUsingJavascript(addbroker, "Add Broker");
			function.enterData(brokerfirstName, "uzio", "Broker first Name");
			function.enterData(brokerlastName, "employer"+number, "Broker Last Name");
	  		   ExcelUtils.setExcelSingleCellValue("BenefitTestData", "BrokerData",1, 17, "employer"+number);
			function.enterData(npnlicense,  String.valueOf(number), "Broker NPN License");
			function.enterData(agencytaxid,  agencyTaxId.getText().toString(), "Agency Tax Id");
			function.enterData(ziptxtbox,  map.get("Zip Code").get(0), "Zip code");
			function.enterData(emailtxtbox,  emailid, "email id");
			function.enterData(phone1txtbox,  map.get("Phone1").get(0), "phone part1");
			function.enterData(phone2txtbox,  map.get("Phone2").get(0), "Phone Part2");
			function.enterData(phone3txtbox,  map.get("Phone3").get(0), "Phone Part3");
			function.clickUsingJavascript(saveButton, "Save Button");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void sendRegistrationBrokerLink()
	{
		
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData", "BrokerData");

			WebElement element=driver.findElement(By.xpath("//tr[td[starts-with(.,'"+map.get("NPN").get(0)+"')]]/td/a[contains(.,'registration link')]"));
			function.clickUsingwait(element, "Send Registartion Link");
			
			function.clickUsingwait(yesbtn, "Yes button");
			Thread.sleep(5000);
			function.clickUsingwait(signoutLink, "Yes button");
	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
}
