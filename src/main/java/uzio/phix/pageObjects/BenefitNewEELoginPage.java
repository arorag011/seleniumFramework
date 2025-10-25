package uzio.phix.pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;

public class BenefitNewEELoginPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//a[span[contains(.,'Employees')]]")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a[contains(.,'Settings')]")
	public WebElement settinglink;
	
	@FindBy(xpath = "//a[contains(.,'Manage Users')]")
	public WebElement manageuserlink;
	
	@FindBy(xpath = "(//button[contains(.,'View User Role')])[3]")
	public WebElement viewuserrolelink;
	
	@FindBy(xpath = "//button[contains(.,'Edit User')]")
	public WebElement edituserdatalink;
	
	
	@FindBy(xpath = "//select[@id='role']/following-sibling::span/span[1]")
	public WebElement rolearrowlink;
	
	@FindBy(xpath = "//select[@id='fein']/following-sibling::div[1]/button/div")
	public WebElement accessarrowlink;
	
	@FindBy(xpath = "//label[input[@name='selectAllfein']]")
	public WebElement selectallcompanyaccesscb;
	
	@FindBy(xpath = "//label[input[@name='selectAlllocationAccess']]")
	public WebElement selectallWLccesscb;
	
	@FindBy(xpath = "//li[contains(.,'Benefit Manager')]")
	public WebElement benefitMangerLink;
	
	
	@FindBy(xpath = "//button/div[@class='open']")
	public WebElement opencompanyaccessLink;
	
	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;
	
	
	
	@FindBy(xpath = "//li[contains(.,'Payroll Manager')]")
	public WebElement payrollManagerLink;
	
	@FindBy(xpath = "//li[contains(.,'Payroll Support')]")
	public WebElement payrollsupportLink;
	
	@FindBy(xpath = "//li[contains(.,'HR Manager')]")
	public WebElement hrmanagerLink;
	
	@FindBy(xpath = "//li[contains(.,'HR and Benefit Support')]")
	public WebElement hrandBenefitsupportLink;
	
	@FindBy(xpath = "//select[@id='switchEmp']/following-sibling::span/span[1]")
	public WebElement switchcomanyarrowLink;
	
	@FindBy(xpath = "//a[contains(.,'Add New User')]")
	public WebElement addnewuserbutton;
	
	@FindBy(name="user")
	public WebElement usernametxtbox;
	
	
	@FindBy(xpath = "//select[@id='locationAccess']/following-sibling::div[1]/button/div")
	public WebElement locationaccessarrowLink;
	
	@FindBy(xpath = "//button/div[@class='open']")
	public WebElement closeWLAcessdd;
	
	@FindBy(xpath = "//label[contains(.,'Select All')]")
	public WebElement selectAllcb;
	
	@FindBy(xpath = "(//label[input[@name='selectItemlocationAccess']])[2]")
	public WebElement wlAccessLink;
	
	@FindBy(xpath = "//button[contains(.,'Confirm')]")
	public WebElement confirmbtn;
	
	@FindBy(xpath = "//span[@id='switchEmp-button']/span[1]")
	public WebElement switchComanyarrowLink;
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();

	

	
	public void navigateToUserSetting()
	{
		
		try {
		
			function.clickUsingJavascript(settinglink, "Settings Link");
			function.clickUsingJavascript(manageuserlink, "Manage User Link");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void ChangeRoleAsBenefitManager(String eeName,String WL)
	{
		
		try {
			
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(benefitMangerLink, "Benefit Manager Link");
			function.clickUsingJavascript(accessarrowlink, "Company Access Link");
			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));
			function.clickUsingJavascript(comanyAccess, "Company Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			
			
			function.clickUsingJavascript(locationaccessarrowLink, "Company Access Link");
			function.clickUsingJavascript(wlAccessLink, "Location Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");

			
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	public void ChangeRoleAsPayrollManager(String eeName,String WL)
	{
		
		try {
			
			
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payrollManagerLink, "Payroll Manager Link");
			function.clickUsingJavascript(accessarrowlink, "Company Access Link");
			WebElement companyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));
			function.clickUsingJavascript(companyAccess, "Company Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			
			


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsPayrollSupport(String eeName,String WL)
	{
		
		try {
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payrollsupportLink, "Payroll Support Link");
			function.clickUsingJavascript(accessarrowlink, "Company Access Link");
			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));
			function.clickUsingJavascript(comanyAccess, "Company Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			
			


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsHRManager(String eeName,String WL)
	{
		
		try {

			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(hrmanagerLink, "HR Manager Link");
			function.clickUsingJavascript(accessarrowlink, "Company Access Link");
			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));
			function.clickUsingJavascript(comanyAccess, "Company Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			
			function.clickUsingJavascript(locationaccessarrowLink, "Location Access Link");
			function.clickUsingJavascript(wlAccessLink, "Location Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsHRAndBenefitSupport(String eeName,String WL)
	{
		
		try {
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(hrandBenefitsupportLink, "HR And Benefit Support Link");
			function.clickUsingJavascript(accessarrowlink, "Company Access Link");
			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));
			function.clickUsingJavascript(comanyAccess, "Company Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			
			function.clickUsingJavascript(locationaccessarrowLink, "Location Access Link");
			function.clickUsingJavascript(wlAccessLink, "Location Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void verifyEmployerMultiFEIN()
	{
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData","MultiFEINCensusParentEmployer");
			String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
		
			WebElement parentcompanyName=driver.findElement(By.xpath("//span[contains(.,'"+companyName+"')]/span[2]"));
			
			function.isElementPresent(parentcompanyName, ""+companyName+" Present as Parent company");
			
			function.clickUsingJavascript(switchcomanyarrowLink, "switch comany arrow Link");
			
			String child1companyName=map.get("Child1Employer").get(0).replace("employer", "").replace("@mailinator.com", "");
			String child2companyName=map.get("Child2Employer").get(0).replace("employer", "").replace("@mailinator.com", "");

			String mainParentCompany=map.get("EIN").get(0)+" - "+companyName;
			WebElement parentcomany=driver.findElement(By.xpath("//li[contains(.,'"+mainParentCompany+"')]"));
			WebElement child1comany=driver.findElement(By.xpath("//li[contains(.,'"+child1companyName+"')]"));
			WebElement child2comany=driver.findElement(By.xpath("//li[contains(.,'"+child2companyName+"')]"));
			function.isElementPresent(parentcomany, ""+mainParentCompany+" Present as Parent company");
			function.isElementPresent(child1comany, ""+child1companyName+" Present as child1 company");
			function.isElementPresent(child2comany, ""+child2companyName+" Present as child2 company");
			function.clickUsingJavascript(switchcomanyarrowLink, "switch comany arrow Link");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void verifyMultiEntitybyERLogin(String email)
	{
		try {
			function.clickUsingJavascript(eemainMenuLink, "Employees main Menu link");
			Thread.sleep(3000);	
			String Emailid=email.replace("@mailinator.com", "").replace("uzio", "uzio ");
			
				WebElement element=driver.findElement(By.xpath("//tr[td[contains(.,'"+Emailid+"')]]/td/span[@class='icon-multi-comp']"));
				function.isElementPresent(element, "verified employee "+email+" multientity");
				
				WebElement threedotelement=driver.findElement(By.xpath("//tr[td/a[contains(.,'"+Emailid+"')]]/td/div/button[@class='hc-three-dots']"));
			    function.clickUsingJavascript(threedotelement, "Three dot for Employee "+Emailid+"");
			    WebElement actOnBehalfOfEmployee=driver.findElement(By.xpath("//button[contains(@ng-click,'"+Emailid.replace("uzio ", "")+"')][contains(.,'Act on behalf of the employee')]"));
			   function.clickUsingJavascript(actOnBehalfOfEmployee, "Act On The Behalf Of Employee");
			   function.clickUsingJavascript(confirmbtn, "Confirm button");
				Thread.sleep(5000);	
              verifyEmployerMultiFEIN();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void checkedLoggedInEmployee(String employee,String sheetName)
	{
		
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("BenefitTestData",sheetName);
			String companyName=map.get("ParentEmployer").get(0).replace("employer", "").replace("@mailinator.com", "");
		
			String mainParentCompany=map.get("EIN").get(0)+" - "+companyName;
			function.clickUsingJavascript(switchComanyarrowLink, "Clicked On Parent Company");

			WebElement parentcomany=driver.findElement(By.xpath("//li[contains(.,'"+mainParentCompany+"')]"));
			
			function.clickUsingJavascript(parentcomany, "Clicked On Parent Company");
			WebElement element=driver.findElement(By.xpath("//span[contains(.,'Welcome')][contains(.,'"+employee.replace("uzio", "uzio ").replace("@mailinator.com", "")+"')]"));
			function.isElementPresent(element, "Validated Logged in employee");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void ChangeRoleAsBenefitManagerForAllAccess(String eeName)
	{
		
		try {
			
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(benefitMangerLink, "Benefit Manager Link");
			
			
			function.clickUsingJavascript(locationaccessarrowLink, "Location Access Link");
			function.clickUsingJavascript(selectallWLccesscb, "Select All CB");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");

			
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	public void ChangeRoleAsPayrollManagerForAllAccess(String eeName)
	{
		
		try {
			
			
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payrollManagerLink, "Payroll Manager Link");
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsPayrollSupportForAllAccess(String eeName)
	{
		
		try {
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payrollsupportLink, "Payroll Support Link");
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsHRManagerForAllAccess(String eeName)
	{
		
		try {

			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(hrmanagerLink, "HR Manager Link");
			function.clickUsingJavascript(locationaccessarrowLink, "Location Access Link");
			function.clickUsingJavascript(selectallWLccesscb, "Select All CB");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsHRAndBenefitSupportForAllAccess(String eeName)
	{
		
		try {
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(hrandBenefitsupportLink, "HR And Benefit Support Link");
			
			function.clickUsingJavascript(locationaccessarrowLink, "Location Access Link");
			function.clickUsingJavascript(selectallWLccesscb, "Select All CB");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
	
	public void ChangeRoleAsBenefitManagerWithLimitedAccess(String eeName,String WL)
	{
		
		try {
			
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(benefitMangerLink, "Benefit Manager Link");
			function.clickUsingJavascript(locationaccessarrowLink, "WL Access Link");

			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));

			function.clickUsingJavascript(comanyAccess, "Location Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");

			
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	public void ChangeRoleAsPayrollManagerWithLimitedAccess(String eeName)
	{
		
		try {
			
			
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payrollManagerLink, "Payroll Manager Link");
			


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsPayrollSupportWithLimitedAccess(String eeName)
	{
		
		try {
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(payrollsupportLink, "Payroll Support Link");
			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsHRManagerWithLimitedAccess(String eeName,String WL)
	{
		
		try {

			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(hrmanagerLink, "HR Manager Link");
			function.clickUsingJavascript(locationaccessarrowLink, "WL Access Link");

			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));

			function.clickUsingJavascript(comanyAccess, "Location Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(3000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	public void ChangeRoleAsHRAndBenefitSupportWithLimitedAccess(String eeName,String WL)
	{
		
		try {
			function.clickUsingJavascript(addnewuserbutton, "Add New User Link");
			Thread.sleep(3000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(usernametxtbox));
            function.enterAndPressEnterUsingAction(usernametxtbox, eeName, ""+eeName+" Entered");
            Thread.sleep(3000);
			function.clickUsingwait(rolearrowlink, "Role Arrow Link");
			Thread.sleep(3000);
			function.clickUsingwait(hrandBenefitsupportLink, "HR And Benefit Support Link");
			function.clickUsingJavascript(locationaccessarrowLink, "Location Access Link");
			WebElement comanyAccess=driver.findElement(By.xpath("//label[contains(.,'"+WL+"')]"));

			function.clickUsingJavascript(comanyAccess, "Location Acess Headquarters Link");
			function.clickUsingJavascript(closeWLAcessdd, "Close WL Access dropdown");


			function.clickUsingJavascript(savebutton, "save button");
			Thread.sleep(5000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
