package uzio.phix.testScripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.NetToGrossWithSpecialPayrollPage;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollApproveAndLastPayrollPage;
import uzio.phix.pageObjects.SpecialPayrollRunPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class NetToGrossTest extends BaseTestClass {
	

	
	
	

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For  Setting up Bonus amount and validate Net To Gross Data Completed")
	public void addBonusandValidateNetToGross(String Environment)   {
		createNode("netToGrossDataSetup");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","Login");

			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		
			
			SpecialPayrollRunPage page = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			NetToGrossWithSpecialPayrollPage nettogrosspage = PageFactory.initElements(driver, NetToGrossWithSpecialPayrollPage.class);


			
				uipage.payrollDashboard();
				page.specialPayrollRun();	
				nettogrosspage.navigateGrossupNet();
				nettogrosspage.addBonus("500");
				page.clickOnContinueButton();
				Thread.sleep(15000);
				uipage.validateEEBonusAndGroupsNetDataforSpecialPayroll("ER_Bonus");
				PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
				lastpage.clickonApprovePayroll();
			    lastpage.clickonYesButton();
				page.clickOnSkipNowButton();
			}catch(Exception e) {
				getScreenshot("NettoGross");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to run Net to gross", ExtentColor.RED));

			}
		
		
	}
	
	
	
	@Parameters("Environment")
	@Test(priority =2 , description = "Execution For  Setting up Bonus amount and validate Net To Gross Data from Resume Payroll Completed")
	public void addBonusandValidateNetToGrossFromResumePayroll(String Environment)   {
		createNode("addBonusandValidateNetToGrossFromResumePayroll");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","Login");

			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		
			
			SpecialPayrollRunPage page = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			NetToGrossWithSpecialPayrollPage nettogrosspage = PageFactory.initElements(driver, NetToGrossWithSpecialPayrollPage.class);


			
				uipage.payrollDashboard();
				page.specialPayrollRun();	
				
				nettogrosspage.navigateGrossupNet();
				nettogrosspage.addBonus("500");
				page.clickOnContinueButton();
				Thread.sleep(9000);
				uipage.payrollDashboard();
				uipage.resumeSpecialPayroll();
				Thread.sleep(15000);
				page.clickOnContinueButton();
				Thread.sleep(9000);
				uipage.validateEEBonusAndGroupsNetDataforSpecialPayroll("ER_Bonus");
				PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
				lastpage.clickonApprovePayroll();
			    lastpage.clickonYesButton();
				
			}catch(Exception e) {
				getScreenshot("addBonusandValidateNetToGrossFromResumePayroll");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Validate Net to gross", ExtentColor.RED));

			}
		
		
	}
	
	
	
	
	@Parameters("Environment")
	@Test(priority =3 , description = "Execution For  Setting up Bonus amount  Completed")
	public void addBonusByER(String Environment)   {
		createNode("addBonusByER");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","Login");

			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		
			
			SpecialPayrollRunPage page = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			NetToGrossWithSpecialPayrollPage nettogrosspage = PageFactory.initElements(driver, NetToGrossWithSpecialPayrollPage.class);


			
				uipage.payrollDashboard();
				page.specialPayrollRun();	
				nettogrosspage.navigateGrossupNet();
				nettogrosspage.addBonus("500");
			}catch(Exception e) {
				getScreenshot("NettoGross");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add bonus amount for Net to gross", ExtentColor.RED));

			}
		
		
	}
	
	
	@Parameters("Environment")
	@Test(priority =4 , description = "Execution For  Edit  Bonus amount By CSR  Completed")
	public void editBonusByCSR(String Environment)   {
		createNode("editBonusByCSR");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","Login");

			try {
			String userName=map.get("EmailId").get(0);
		
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			NetToGrossWithSpecialPayrollPage nettogrosspage = PageFactory.initElements(driver, NetToGrossWithSpecialPayrollPage.class);


			
			    uipage.moveCSRToERonPayrollPage(Environment, userName);
				uipage.resumeSpecialPayroll();
				nettogrosspage.addBonus("1000");
			}catch(Exception e) {
				getScreenshot("NettoGross");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to add bonus amount for Net to gross", ExtentColor.RED));

			}
		
		
	}
	
	@Parameters("Environment")
	@Test(priority =5 , description = "Execution For  validating Net to gross By ER t  Completed")
	public void validateGrossupNet(String Environment)   {
		createNode("validateGrossupNet");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","Login");

			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		
			
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);


			
				uipage.payrollDashboard();
				uipage.resumeSpecialPayroll();
				Thread.sleep(15000);
				uipage.clickonContinuebutton();
				Thread.sleep(9000);
				uipage.validateEEBonusAndGroupsNetDataforSpecialPayroll("CSR_Bonus");
				PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
				lastpage.clickonApprovePayroll();
			    lastpage.clickonYesButton();
			}catch(Exception e) {
				getScreenshot("NettoGross");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Validate Net to gross", ExtentColor.RED));

			}
		
		
	}
	
	@Parameters("Environment")
	@Test(priority =6 , description = "Execution For  Setting up grossupnet amount and validate Net To Gross Data Completed")
	public void addGrossupNetValidateNetToGross(String Environment)   {
		createNode("netToGrossDataSetup");
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromExcel("NetToGross","Login");

			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);
			try {
			eepage.openemployerLoginPage(Environment);
			String userName=map.get("EmailId").get(0);
			String password=map.get("Password").get(0);
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
		
			
			SpecialPayrollRunPage page = PageFactory.initElements(driver, SpecialPayrollRunPage.class);
			NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			NetToGrossWithSpecialPayrollPage nettogrosspage = PageFactory.initElements(driver, NetToGrossWithSpecialPayrollPage.class);


			
				uipage.payrollDashboard();
				page.specialPayrollRun();	
				
				nettogrosspage.navigateGrossupNet();
				nettogrosspage.addGrossupNet();
				page.clickOnContinueButton();
				Thread.sleep(15000);
				uipage.validateEEGroupsNetDataforSpecialPayroll("Data");
				PayrollApproveAndLastPayrollPage lastpage = PageFactory.initElements(driver, PayrollApproveAndLastPayrollPage.class);
				lastpage.clickonApprovePayroll();
			    lastpage.clickonYesButton();
			}catch(Exception e) {
				getScreenshot("NettoGross");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Validate Net to gross", ExtentColor.RED));

			}
		
		
	}
	
	
	
	
	
	
	
}