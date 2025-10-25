package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class CPProductionSanityPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	@FindBy(xpath = "//a[@class='next']")
	public WebElement nextBtn;

	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;

	@FindBy(xpath = "//button[contains(.,'Support')]")
	public WebElement supportButton;

	@FindBy(xpath = "//button[contains(.,'Leave us a message')]")
	public WebElement leaveamessagebutton;

	@FindBy(xpath = "//img[@src='https://uzio-images.s3.amazonaws.com/images/uzio-branding-login.png']")
	public WebElement uzioimage;

	@FindBy(xpath = "//input[@data-garden-id='forms.media_input']")
	public WebElement supportInputtxtbox;

	@FindBy(xpath = "//button[@data-garden-id='buttons.icon_button']")
	public WebElement supportminimizebutton;

	@FindBy(xpath = "//a[contains(.,'What')][contains(.,'New')]")
	public WebElement whatsNewLink;

	@FindBy(xpath = "//h1[contains(.,'Product News & Updates')]")
	public WebElement productnewsupdateheader;

	@FindBy(xpath = "//a[contains(.,'Sign in')]")
	public WebElement signInLink;

	@FindBy(xpath = "//a[contains(.,'Submit a request')]")
	public WebElement submitarequestLink;

	@FindBy(xpath = "//a[contains(.,'Privacy Policy')]")
	public WebElement privacypolicyLink;

	@FindBy(xpath = "//h2[contains(.,'PRIVACY POLICY')]")
	public WebElement privacypolicyheader;


	@FindBy(xpath = "//a[contains(.,'Terms of Use')]")
	public WebElement termsofuseLink;

	@FindBy(xpath = "//h2[@class='headingText'][contains(text(),'TERMS')]")
	public WebElement termsAndConditionsheader;
	
	@FindBy(xpath = "//p[contains(text(),'Uzio Technology, Inc. ©')][contains(text(),'. All Rights Reserved.')]")
	public WebElement uziotechbottomheadertxt;

	@FindBy(xpath = "//a[contains(text(),'support@uzio.com')]")
	public WebElement supportlink;

	@FindBy(xpath = "//a[contains(.,'Help')]")
	public WebElement helplink;;




	@FindBy(xpath = "//div[@id='marketingCarousel']")
	public WebElement marketingwrapperlink;

	@FindBy(xpath = "//a[contains(@href,'referral')]/img[contains(@src,'wp-content')]")
	public WebElement markettingrefferalwrapperLink;

	@FindBy(id="btn-linkedin")
	public WebElement linkedinSignInLink;

	@FindBy(id="username")
	public WebElement linkedinusernametxtbox;;

	@FindBy(id="password")
	public WebElement linkedinpasswordtxtbox;;

	@FindBy(xpath = "//button[contains(.,'Sign in')]")
	public WebElement signinlinkedinbutton; 


	@FindBy(id="btn-google")
	public WebElement googlesigninLink;


	@FindBy(id="identifierId")
	public WebElement googleusernametxtbox;

	@FindBy(xpath = "//button[contains(.,'Next')]")
	public WebElement nextbutton;

	@FindBy(name="password")
	public WebElement googlepasswordtxtbox;


	@FindBy(id="btn-login-enterprise")
	public WebElement linkwithgoogleLink;

	@FindBy(xpath = "//a[contains(.,'Forgot Password')]")
	public WebElement forgotpasswordLink;
	
	@FindBy(xpath = "//a[contains(text(),'Need help logging in?')]")
	public WebElement needhelplogginginLink;

	@FindBy(id="email")
	WebElement authBaseduserEmail;

	@FindBy(xpath = "//div[contains(text(),'Wrong email or password.')]")
	public WebElement wrongemailpasstxt;

	@FindBy(xpath = "//div[contains(text(),'Enter a valid email address.')]")
	public WebElement entervalidEmailaddresstxt;

	@FindBy(xpath = "//a[b[@class='caret']]")
	public WebElement brprofilearrowLink;

	@FindBy(xpath = "(//a[@data-toggle='dropdown'])[2]")
	public WebElement erprofilearrowLink;

	@FindBy(xpath = "(//a[@data-toggle='dropdown'])[1]")
	public WebElement eeprofilearrowLink;

	@FindBy(xpath = "//a[contains(.,'Account Information')]")
	public WebElement myprofileLink;

	@FindBy(xpath = "//a[contains(.,'Change Username')]")
	public WebElement changeUserNameLink;

	@FindBy(name="username")
	public WebElement usernametxtbox;

	@FindBy(xpath="//input[@value='Submit']")
	public WebElement submitbtn;


	@FindBy(xpath = "//a[contains(.,'Change Password')]")
	public WebElement changePasswordLink;

	@FindBy(name="password")
	public WebElement passwordtxtbox;

	@FindBy(name="confirmPassword")
	public WebElement confirmpasswordtxtbox;

	@FindBy(name="emailId")
	public WebElement usernameEmailtxtbox;

	@FindBy(xpath = "//a[contains(.,'Account Information')]")
	public WebElement accountinformation;

	@FindBy(xpath = "//p[contains(.,'An email has been sent on email address which you use as your username.')]")
	public WebElement emailchangetxt;

	@FindBy(id="inbox-name")
	public WebElement emailinputbox;

	@FindBy(id="getinbox")
	public WebElement emailsearchLink;

	@FindBy(xpath ="(//div[contains(text(),'Forgot Password')])[1]")
	public WebElement changeforgotpasswordLink;

	@FindBy(xpath ="//a[contains(text(),'here')]")
	public WebElement hereLink;

	@FindBy(name="currentPassword")
	public WebElement currentpasstxtbox;

	ApplicationCommonFunction function=new ApplicationCommonFunction();


	@FindBy(xpath = "//a[contains(.,'Login Accounts')]")
	public WebElement loginaccountsLink;

	@FindBy(xpath = "//button[contains(.,'Change Username')]")
	public WebElement changeusernamebutton;

	@FindBy(xpath = "//input[@name='username']")
	public WebElement updatedusernametxtbox;



	@FindBy(name="pin")
	public WebElement pintxtbox;


	@FindBy(id="email-pin-submit-button")
	public WebElement submitbutton;



	@FindBy(xpath = "//button[contains(.,'Change Password')]")
	public WebElement changepasswordbutton;

	@FindBy(xpath = "//input[@name='currentPassword']")
	public WebElement currentpasswordtxtbox;	

	@FindBy(xpath = "//input[@name='password']")
	public WebElement newpasstxtbox;

	@FindBy(xpath = "//input[@name='confirmPassword']")
	public WebElement confirmpasstxtbox;

	@FindBy(id="btn-microsoft")
	public WebElement microfoftLoginbutton;

	@FindBy(name="loginfmt")
	public WebElement microsoftusernametxtbox;


	@FindBy(xpath="//input[@type='submit']")
	public WebElement microsoftnextbutton;

	@FindBy(name="passwd")
	public WebElement microsoftpasswordtxtbox;



	public void microsoftLogin(String username,String password,String userNameData)
	{
		try {

			function.clickUsingJavascript(microfoftLoginbutton, "Microsoft Login");
			function.enterDataUsingwait(microsoftusernametxtbox, username, " "+username+" enetered");
			function.clickUsingJavascript(microsoftnextbutton, "Next Button");
			Thread.sleep(7000);
			function.enterDataUsingwait(microsoftpasswordtxtbox, password, " "+password+" enetered");
			function.clickUsingJavascript(microsoftnextbutton, "Sign in button");

			int size=driver.findElements(By.xpath("//input[@class='win-button button_primary button ext-button primary ext-primary']")).size();
			if(size>0)
			{
				WebElement element=driver.findElement(By.xpath("//input[@class='win-button button_primary button ext-button primary ext-primary']"));
				function.clickUsingJavascript(element, "");
			} 
			Thread.sleep(7000);
			WebElement userData=driver.findElement(By.xpath("//span[contains(.,'Welcome')][contains(.,'"+userNameData+"')]"));			
			function.isElementPresent(userData, ""+userNameData+"");
		}	
		catch (Exception e) {
			getScreenshot("screenshot");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}


	}


	public void changeBRUserName(String username,String password)
	{

		try {
			function.clickUsingJavascript(brprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(myprofileLink, "My Profile  Link");

			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");

			function.clickUsingJavascript(changeusernamebutton, "Change User name  Link");
			function.enterDataUsingwait(passwordusertxtbox, password, " "+password+" entered");

			function.enterDataUsingwait(updatedusernametxtbox, username, " "+username+" entered");
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}


	public void changeBRPassword(int cellNumber,String oldpass)
	{

		try {
			int number=function.generateRandomNumber();
			String updatedpassword="Testing@"+String.valueOf(number);
			function.clickUsingJavascript(brprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(myprofileLink, "My Profile  Link");
			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");
			function.clickUsingJavascript(changepasswordbutton, "Change Password  Link");
			function.enterDataUsingwait(currentpasstxtbox, oldpass, " "+oldpass+" entered");
			function.enterDataUsingwait(newpasstxtbox, updatedpassword, " "+updatedpassword+" entered");
			function.enterDataUsingwait(confirmpasstxtbox, updatedpassword, " "+updatedpassword+" entered");

			ExcelUtils.setExcelSingleCellValue("CPProductionSanity", "LoginData",1, cellNumber, updatedpassword);
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}

	public void changeCafepayBRPassword(int cellNumber,String oldpass,String xlsName,String subsheetName)
	{

		try {
			int number=function.generateRandomNumber();
			String updatedpassword="Testing@"+String.valueOf(number);
			function.clickUsingJavascript(brprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(myprofileLink, "My Profile  Link");
			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");
			function.clickUsingJavascript(changepasswordbutton, "Change Password  Link");
			function.enterDataUsingwait(currentpasstxtbox, oldpass, " "+oldpass+" entered");
			function.enterDataUsingwait(newpasstxtbox, updatedpassword, " "+updatedpassword+" entered");
			function.enterDataUsingwait(confirmpasstxtbox, updatedpassword, " "+updatedpassword+" entered");

			ExcelUtils.setExcelSingleCellValue(xlsName, subsheetName,1, cellNumber, updatedpassword);
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}




	public void changeERUserName(String username,String password)
	{

		try {
			Thread.sleep(17000);
			function.clickUsingJavascript(erprofilearrowLink, "Profile Arrow Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(accountinformation, "Account Information  Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");

			function.clickUsingJavascript(changeusernamebutton, "Change User name  Link");
			function.enterDataUsingwait(passwordusertxtbox, password, " "+password+" entered");

			function.enterDataUsingwait(updatedusernametxtbox, username, " "+username+" entered");
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}


	@FindBy(id="password")
	public WebElement passwordusertxtbox;

	public void changeEEUserName(String username,String password)
	{

		try {
			Thread.sleep(7000);
			function.clickUsingJavascript(eeprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(accountinformation, "My Profile  Link");
			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");

			function.clickUsingJavascript(changeusernamebutton, "Change User name  Link");
			function.enterDataUsingwait(passwordusertxtbox, password, " "+password+" entered");

			function.enterDataUsingwait(updatedusernametxtbox, username, " "+username+" entered");
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}

	public void changeERPassword(int cellNumber,String oldpass)
	{

		try {
			int number=function.generateRandomNumber();
			String password="Testing@"+String.valueOf(number);

			function.clickUsingJavascript(erprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(accountinformation, "Account Information  Link");

			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");
			function.clickUsingJavascript(changepasswordbutton, "Change Password  Link");
			function.enterDataUsingwait(currentpasstxtbox, oldpass, " "+oldpass+" entered");
			function.enterDataUsingwait(newpasstxtbox, password, " "+password+" entered");
			function.enterDataUsingwait(confirmpasstxtbox, password, " "+password+" entered");

			ExcelUtils.setExcelSingleCellValue("CPProductionSanity", "LoginData",1, cellNumber,password);

			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}


	public void changeCafePayERPassword(int cellNumber,String oldpass,String xlsName,String subSheetName)
	{

		try {
			int number=function.generateRandomNumber();
			String password="Testing@"+String.valueOf(number);

			function.clickUsingJavascript(erprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(accountinformation, "Account Information  Link");

			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");
			function.clickUsingJavascript(changepasswordbutton, "Change Password  Link");
			function.enterDataUsingwait(currentpasstxtbox, oldpass, " "+oldpass+" entered");
			function.enterDataUsingwait(newpasstxtbox, password, " "+password+" entered");
			function.enterDataUsingwait(confirmpasstxtbox, password, " "+password+" entered");

			ExcelUtils.setExcelSingleCellValue(xlsName, subSheetName,1, cellNumber,password);

			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}

	public void changeEEPassword(int cellNumber,String oldpass)
	{

		try {
			Thread.sleep(7000);
			int number=function.generateRandomNumber();
			String password="Testing@"+String.valueOf(number);

			function.clickUsingJavascript(eeprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(accountinformation, "Account Information  Link");

			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");
			function.clickUsingJavascript(changepasswordbutton, "Change Password  Link");
			function.enterDataUsingwait(currentpasstxtbox, oldpass, " "+oldpass+" entered");
			function.enterDataUsingwait(newpasstxtbox, password, " "+password+" entered");
			function.enterDataUsingwait(confirmpasstxtbox, password, " "+password+" entered");

			ExcelUtils.setExcelSingleCellValue("CPProductionSanity", "LoginData",1, cellNumber,password);

			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}



	public void changeCafePayEEPassword(int cellNumber,String oldpass,String xlsName,String subSheetName)
	{

		try {
			Thread.sleep(7000);
			int number=function.generateRandomNumber();
			String password="Testing@"+String.valueOf(number);

			function.clickUsingJavascript(eeprofilearrowLink, "Profile Arrow Link");
			function.clickUsingJavascript(accountinformation, "Account Information  Link");

			function.clickUsingJavascript(loginaccountsLink, "Login Accounts Link");
			function.clickUsingJavascript(changepasswordbutton, "Change Password  Link");
			function.enterDataUsingwait(currentpasstxtbox, oldpass, " "+oldpass+" entered");
			function.enterDataUsingwait(newpasstxtbox, password, " "+password+" entered");
			function.enterDataUsingwait(confirmpasstxtbox, password, " "+password+" entered");

			ExcelUtils.setExcelSingleCellValue(xlsName, subSheetName,1, cellNumber,password);

			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}



	@FindBy(name="search")
	public WebElement searchtxtbox;

	@FindBy(xpath = "//button[contains(.,'GO')]")
	public WebElement gobutton;

	@FindBy(xpath = "(//td[contains(.,'Team Uzio')])[1]")
	public WebElement teamuzioLink;

	@FindBy(xpath = "//a[contains(.,'here')]")
	public WebElement hereclickLink;
	
	@FindBy(xpath = "//a[contains(.,'link')]")
	public WebElement linkclickLink;



	public void loginmailinatormailEmailAndChangePassword(String email,int cellNumber)
	{
		try {
			Thread.sleep(60000);

			driver.get("https://www.mailinator.com/");
			int number=function.generateRandomNumber();
			String password="Testing@"+String.valueOf(number);
			ExcelUtils.setExcelSingleCellValue("CPProductionSanity", "LoginData",1, cellNumber, password);
			function.enterDataUsingwait(searchtxtbox, email.trim(), ""+email+" entered");
			function.clickUsingJavascript(gobutton, "Go Button");
			function.clickUsingJavascript(teamuzioLink, "Team uzio link");
			Thread.sleep(7000);
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			function.clickUsingJavascript(hereclickLink, "Here  link");
			function.moveToNewWindow();
			function.enterDataUsingwait(passwordtxtbox, password, " "+password+" entered");
			function.enterDataUsingwait(confirmpasswordtxtbox, password, " "+password+" entered");
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}



	}	
	public void loginharakirimailEmailAndChangePassword(String email,int cellNumber)
	{

		try {

			Thread.sleep(60000);

			driver.get("https://harakirimail.com/");
			int number=function.generateRandomNumber();
			String password="Testing@"+String.valueOf(number);
			ExcelUtils.setExcelSingleCellValue("CPProductionSanity", "LoginData",1, cellNumber, password);
			function.enterDataUsingwait(emailinputbox, email.trim(), ""+email+" entered");
			function.clickUsingJavascript(emailsearchLink, "Email Search Link");
			function.clickUsingJavascript(changeforgotpasswordLink, "Forgot password Link");
			Thread.sleep(9000);
			int framesize=driver.findElements(By.xpath("(//iframe[contains(@id,'aswift')])[4]")).size();
			Thread.sleep(9000);
			if (framesize>0) {
				driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[contains(@id,'aswift')])[4]")));
				List<WebElement> listclose1 = driver.findElements(By.xpath("//span[contains(.,'Close')]"));
				if (listclose1.size() > 0) {

					driver.findElement(By.xpath("//div/span[contains(.,'Close')]")).click();
				} 
				List<WebElement> list = driver.findElements(By.xpath("//div[@id='dismiss-button']"));
				if (list.size() > 0) {

					driver.findElement(By.xpath("//div[@id='dismiss-button']")).click();
				}
				else
				{
					Actions action=new Actions(driver);
					action.sendKeys(Keys.ESCAPE).build().perform();
					List<WebElement> listclose = driver.findElements(By.xpath("//span[contains(.,'Close')]"));
					if (listclose.size() > 0) {

						driver.findElement(By.xpath("//div/span[contains(.,'Close')]")).click();
					} 
				}
			}
			Thread.sleep(7000);
			int frame2size=driver.findElements(By.xpath("//div[@id='creative']/iframe")).size();

			if (frame2size>0) {
				driver.switchTo().frame(driver.findElement(By.xpath("//div[@id='creative']/iframe")));
				List<WebElement> listclose = driver.findElements(By.xpath("//div/span[contains(.,'Close')]"));
				if (listclose.size() > 0) {

					driver.findElement(By.xpath("//span[contains(.,'Close')]")).click();
				} 

				else
				{
					Actions action=new Actions(driver);
					action.sendKeys(Keys.ESCAPE).build().perform();
					List<WebElement> listclose2 = driver.findElements(By.xpath("//span[contains(.,'Close')]"));
					if (listclose2.size() > 0) {

						driver.findElement(By.xpath("//div/span[contains(.,'Close')]")).click();
					} 
				}
			}
			driver.switchTo().defaultContent();
			function.clickUsingJavascript(hereLink, "Here Link");
			function.moveToNewWindow();
			function.enterDataUsingwait(passwordtxtbox, password, " "+password+" entered");
			function.enterDataUsingwait(confirmpasswordtxtbox, password, " "+password+" entered");
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);



		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}


	}




	public void changeForgotPassword(String username)
	{

		try {


			function.clickUsingJavascript(forgotpasswordLink, "Forgot Password Link");
			function.enterDataUsingwait(usernameEmailtxtbox, username.trim(), ""+username+" entered");
			function.clickUsingJavascript(submitbtn, "Submit button");
			Thread.sleep(7000);

			function.isElementPresent(emailchangetxt, "An email has been sent to the email address you use as your username. Check your email and follow the instructions. ");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}



	}





	public void validateloggedInUserWithoutCredential()
	{

		try {

			function.isElementPresent(entervalidEmailaddresstxt, "Enter a valid email address.");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}	

	}

	public void validateInvalidCredentialloggedInUser()
	{

		try {

			function.isElementPresent(wrongemailpasstxt, "Wrong email or password");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}	

	}

	public void enterUserNameAndPressTabKey(String username)
	{


		try {


			Actions ac=new Actions(driver);
			ac.moveToElement(authBaseduserEmail).sendKeys(username).sendKeys(Keys.TAB).build().perform();

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}




	}


	public void validateForgotpasswordLink()
	{

		try {

			function.isElementPresent(forgotpasswordLink, "Forgot password Link");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}


	}
	
	public void validateNeedHelpLogginginLink()
	{

		try {

			function.isElementPresent(needhelplogginginLink, "need help logging in? Link");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}


	}

	public void validateUserName(String userName)
	{

		try {
			Thread.sleep(7000);
			WebElement element=driver.findElement(By.xpath("//a[span[contains(.,'Welcome')]][span[contains(.,'"+userName+"')]]"));
			function.isElementPresent(element, "Validated Logged in User "+userName+" ");
			Thread.sleep(3000);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify Element in UI ", ExtentColor.RED));
			e.printStackTrace();
		}

	}


	@FindBy(xpath = "//button[contains(text(),'Add Employer')]")
	public WebElement addEmployerButton;

	@FindBy(xpath = "//div[p[contains(text(),'Upload multiple employer')]]/button[contains(text(),'Upload Template')]")
	public WebElement uploadTemplatebutton;

	@FindBy(xpath = "//input[@name='employerList']")
	public WebElement fileInputLink;

	@FindBy(xpath = "//button[contains(text(),'Start upload')]")
	public WebElement startUploadBtn;

	@FindBy(xpath = "//a[contains(text(),'Clients')]")
	public WebElement clientsLink;
	
	@FindBy(id="searchEmployers")
	public WebElement searchemployerstextbox;
	
	@FindBy(xpath = "//button[span[@class='glyphicon glyphicon-search']]")
	public WebElement searchbutton;
	
	

	public void uploadERFromBroker(String fileName)
	{


		try {
			long time=System.currentTimeMillis();
			String timeupdated=String.valueOf(time).substring(0, 9);
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\"+fileName;
			String emailid="uzioemployer"+timeupdated+"@mailinator.com";
			String firstname="uziofName"+timeupdated;
			String lastname="uzioLName"+timeupdated;
			String companyname="uzio Company"+timeupdated;
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employer Details",4, 0, companyname);
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employer Details",4, 2, timeupdated);
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employer Details",4, 9, emailid);
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employer Details",4, 5, firstname);
			ExcelUtils.setExcelSinglTemplateeCellValue(path, "Employer Details",4, 7, lastname);
			function.clickUsingJavascript(clientsLink, "Clients Link");
			function.clickUsingJavascript(addEmployerButton, "Add Employer button");
			function.clickUsingJavascript(uploadTemplatebutton, "Upload Template Button");
			Thread.sleep(5000);
			function.enterOnlyData(fileInputLink, Reusables.root+"/src/main/resources/Assets/"+fileName+"", "File Uploaded Succesfully");
			Thread.sleep(7000);
			function.clickUsingwait(startUploadBtn, "Start Upload Button");
			Thread.sleep(35000);
			searchemployerstextbox.sendKeys(companyname);
			searchbutton.click();
			Thread.sleep(5000);
           WebElement data=driver.findElement(By.xpath("//tr[td/a/span[contains(text(),'"+companyname+"')]]/td/a[contains(text(),'"+emailid+"')]"));
           function.isElementPresent(data, ""+companyname+" with email id "+emailid+"");
           getScreenshot("uploadbroker");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify Element in UI ", ExtentColor.RED));

			e.printStackTrace();

		}


	}


	public void validateERUserName(String userName)
	{

		try {
			Thread.sleep(12000);
			WebElement arrowLink=driver.findElement(By.xpath("(//a[@data-toggle='dropdown'])[2]"));
			function.clickUsingJavascript(arrowLink, "");
			WebElement element=driver.findElement(By.xpath("//div[@class='name'][contains(.,'"+userName+"')]"));
			function.isElementPresent(element, "Validated Logged in User "+userName+" ");
			Thread.sleep(3000);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify Element in UI ", ExtentColor.RED));
			e.printStackTrace();
		}

	}

	public void validateImage()
	{
		function.isElementPresent(uzioimage, "Uzio Image");
	}
	public void validateSupportButton()
	{


		try {

			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='launcher']")));
			function.clickUsingJavascript(supportButton, "Support Button");
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='webWidget']")));
			//function.isElementPresent(leaveamessagebutton, "Leave Message button");
			function.isElementPresent(supportInputtxtbox, "Support input box");
			function.clickUsingwait(supportminimizebutton, "Support minimize Button");
			driver.switchTo().defaultContent();

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}



	}

	public void ValidateBeforeloginPageHelpAndTermAndPrivacyLink()
	{

		try {
			/*
			String helpLink=helplink.getAttribute("href");

			if(helpLink.equals("mailto:support@uzio.com"))
			{
				 childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Help Link ", ExtentColor.GREEN));

			}
			else
			{
				 childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Help Link ", ExtentColor.RED));


			}
			 */
			String oldwindow=function.getCurrentWindowHandle();

			function.clickUsingJavascript(privacypolicyLink, "Privacy Policy Link");
			function.moveToNewWindow();
			function.isElementPresent(privacypolicyheader, "Verifying header PRIVACY POLICY");

			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);

			function.clickUsingJavascript(termsofuseLink, "Terms Of Use Link");
			function.moveToNewWindow();
			function.isElementPresent(termsAndConditionsheader, "Verifying header TERMS AND CONDITIONS");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified All Data", ExtentColor.GREEN));




		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}





	}


	public void ValidateAfterloginPageHelpAndTermAndPrivacyLinkForBRAndER()
	{

		try {


			String oldwindow=function.getCurrentWindowHandle();
			/*
			function.clickUsingJavascript(whatsNewLink, "What's New Link");
			function.moveToNewWindow();
			function.isElementPresent(productnewsupdateheader, "Verifying header Product News & Updates");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);
			 */
			function.clickUsingJavascript(privacypolicyLink, "Privacy Policy Link");
			function.moveToNewWindow();
			function.isElementPresent(privacypolicyheader, "Verifying header PRIVACY POLICY");

			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);

			function.clickUsingJavascript(termsofuseLink, "Terms Of Use Link");
			function.moveToNewWindow();
			function.isElementPresent(termsAndConditionsheader, "Verifying header TERMS AND CONDITIONS");
			function.closeCurrentWindow();
			//function.moveToMainWindow(oldwindow);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}

	}

	public void ValidateAfterloginPageHelpAndTermAndPrivacyLinkForER()
	{

		try {


			String oldwindow=function.getCurrentWindowHandle();
			/*
			function.moveToElement(whatsNewLink, "What's New Link");

			function.clickUsingJavascript(whatsNewLink, "What's New Link");
			function.moveToNewWindow();
			function.isElementPresent(productnewsupdateheader, "Verifying header Product News & Updates");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);
			 */
			function.clickUsingJavascript(privacypolicyLink, "Privacy Policy Link");
			function.moveToNewWindow();
			function.isElementPresent(privacypolicyheader, "Verifying header PRIVACY POLICY");

			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);

			function.clickUsingJavascript(termsofuseLink, "Terms Of Use Link");
			function.moveToNewWindow();
			function.isElementPresent(termsAndConditionsheader, "Verifying header TERMS AND CONDITIONS");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}

	}


	public void ValidateAfterloginPageHelpAndTermAndPrivacyLinkForEE()
	{

		try {


			String oldwindow=function.getCurrentWindowHandle();
			function.clickUsingJavascript(privacypolicyLink, "Privacy Policy Link");
			function.moveToNewWindow();
			function.isElementPresent(privacypolicyheader, "Verifying header PRIVACY POLICY");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);
			function.clickUsingJavascript(termsofuseLink, "Terms Of Use Link");
			function.moveToNewWindow();
			function.isElementPresent(termsAndConditionsheader, "Verifying header TERMS AND CONDITIONS");
			function.closeCurrentWindow();
			//function.moveToMainWindow(oldwindow);

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}

	}









	public void validateMarketingLink()
	{


		try {


			function.isElementPresent(marketingwrapperlink, "Win $50 Amazon Gift Card full image with text");
			Thread.sleep(3000);
			function.isElementPresent(markettingrefferalwrapperLink, "Referral image for UZio Benefit image");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}



	}

	public void linkedinSignInByPortal(String username,String password)
	{
		try {

			function.clickUsingwait(linkedinSignInLink, "Sign In Link for Linkedin");
			function.enterDataUsingwait(linkedinusernametxtbox, username, "user name");
			function.enterDataUsingwait(linkedinpasswordtxtbox, password, "Password");
			function.clickUsingwait(signinlinkedinbutton, "Sign In button for Linkedin");



		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}	

	}



	public void googleSignInByPortal(String username,String password)
	{
		try {


			function.clickUsingwait(googlesigninLink, "Google Sign In Link");
			function.enterDataUsingwait(googleusernametxtbox,username, "user name");
			function.clickUsingwait(nextbutton, "Next button");
			function.enterDataUsingwait(googlepasswordtxtbox, password, "Password");
			function.clickUsingwait(nextbutton, "Next button");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}	

	}


	public void loginEnterpriseApplication()
	{

		try {

			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");

			function.clickUsingwait(linkwithgoogleLink, "Link with Google");

			function.enterDataUsingwait(googleusernametxtbox, map.get("Enterprise_ER").get(0), "user name");
			function.clickUsingwait(nextbutton, "Next button");
			function.enterDataUsingwait(googlepasswordtxtbox, map.get("Enterprise_password").get(0), "Password");
			function.clickUsingwait(nextbutton, "Next button");


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}




	}



	public void getOTP(String username,String password)
	{

		try {

			String oldwindow=driver.getWindowHandle();

			((JavascriptExecutor)driver).executeScript("window.open('about:blank','_blank');");
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			function.moveToNewWindow();
			driver.get("https://www.google.com/intl/en-GB/gmail/about/");
			driver.findElement(By.xpath("//a[contains(.,'Sign in')]")).click();
			driver.findElement(By.name("identifier")).click();
			driver.findElement(By.name("identifier")).sendKeys(username);
			driver.findElement(By.xpath("//span[contains(.,'Next')]")).click();
			driver.findElement(By.name("password")).click();
			driver.findElement(By.name("password")).sendKeys(password);
			driver.findElement(By.xpath("//span[contains(.,'Next')]")).click();
			Thread.sleep(7000);
			driver.findElement(By.xpath("(//span[contains(text(),'regression, here') and(contains(text(),'your PIN'))])[2]")).click();

			String text=driver.findElement(By.xpath("//p[contains(.,'Please use this verification code to complete your sign in: ')]/strong")).getText();

			driver.close();
			driver.switchTo().window(oldwindow);
			System.out.println(text);


			function.enterDataUsingwait(pintxtbox, text, ""+text+" entered ");
			function.clickUsingJavascript(submitbutton, "submit button");



		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();

		}


	}


	public void linkedinSignInByBRPortal()
	{
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");

			function.clickUsingwait(linkedinSignInLink, "Sign In Link for Linkedin");
			function.enterDataUsingwait(linkedinusernametxtbox, map.get("Linkedin_BR").get(0), "user name");
			function.enterDataUsingwait(linkedinpasswordtxtbox, map.get("Linkedin_BR_Password").get(0), "Password");
			function.clickUsingwait(signinlinkedinbutton, "Sign In button for Linkedin");



		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}	

	}



	public void googleSignInByBRPortal()
	{
		try {
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("CPProductionSanity","LoginData");


			function.clickUsingwait(googlesigninLink, "Google Sign In Link");
			function.enterDataUsingwait(googleusernametxtbox, map.get("Google_BR").get(0), "user name");
			function.clickUsingwait(nextbutton, "Next button");
			function.enterDataUsingwait(googlepasswordtxtbox, map.get("Linkedin_BR_Password").get(0), "Password");
			function.clickUsingwait(nextbutton, "Next button");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}	

	}


	public void ValidateEmailloginPageAndTermAndPrivacyLink()
	{

		try {
			String oldwindow=function.getCurrentWindowHandle();

			function.clickUsingJavascript(privacypolicyLink, "Privacy Policy Link");
			function.moveToNewWindow();
			function.isElementPresent(privacypolicyheader, "Verifying header PRIVACY POLICY");

			function.closeCurrentWindow();
			Thread.sleep(5000);
			function.moveToMainWindow(oldwindow);
			Thread.sleep(3000);
			driver.switchTo().defaultContent();
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='html_msg_body']")));
			Thread.sleep(7000);
			function.isElementPresent(supportlink, "Support Link");
			Thread.sleep(7000);
			getScreenshot("1");
			function.moveToElement(uziotechbottomheadertxt, "");
			function.isElementPresent(uziotechbottomheadertxt, "Uzio Technology, Inc. © 2023. All Rights Reserved.");
			getScreenshot("2");
			function.clickUsingJavascript(termsofuseLink, "Terms Of Use Link");
			function.moveToNewWindow();
			function.isElementPresent(termsAndConditionsheader, "Verifying header TERMS AND CONDITIONS");
			function.closeCurrentWindow();
			function.moveToMainWindow(oldwindow);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified All Data", ExtentColor.GREEN));




		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}





	}




}
