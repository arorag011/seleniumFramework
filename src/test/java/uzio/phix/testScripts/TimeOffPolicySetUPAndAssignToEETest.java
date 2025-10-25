package uzio.phix.testScripts;

import java.util.Set;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EmployeeLoginPageObjects;
import uzio.phix.pageObjects.ProductionTimeOffPage;
import uzio.phix.pageObjects.ProductionTimeTrackingPage;
import uzio.phix.pageObjects.TimeOffPolicySetUPAndAssignToEEPage;
import uzio.phix.pageObjects.TimeTrackingFunctionalPage;
import uzio.phix.utilities.BaseTestClass;
import org.openqa.selenium.Cookie;

public class TimeOffPolicySetUPAndAssignToEETest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Set up Policy Completed")
	public void timeoffPolicySetup(String Environment) throws InterruptedException   {
		createNode("timeoffPolicySetup");
		try {
			EmployeeLoginPageObjects eepage = PageFactory.initElements(driver, EmployeeLoginPageObjects.class);

			String userName="uzioperformancett1000ee@mailinator.com";
			String password="Testing@123";
			//eepage.openemployerLoginPage(Environment);
			driver.get("https://phixlb1.internal.hcphix.com/employer");
			eepage.employeeOREmployerLoginUsingTestData(userName, password);
			//String userName="uzioperformancemuser1000er@mailinator.com";
			//String password="Testing@123";
			//eepage.openemployerLoginPage(Environment);
			//driver.get("https://phixlb1.internal.hcphix.com/employer");
			//eepage.employeeOREmployerLoginUsingTestData(userName, password);
		}catch(Exception e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		
		
			try {
				ProductionTimeOffPage ttpage = PageFactory.initElements(driver, ProductionTimeOffPage.class);
				  //ttpage.applyLeaveforperf1();
				TimeTrackingFunctionalPage tmpage = PageFactory.initElements(driver, TimeTrackingFunctionalPage.class);
                 tmpage.addTimeEntryForPerf();
				//page.applytimeOffperformance();

				//page.setupAllPolicy();
				//page.policyIdentifier();
				//page.assignPolicyToEE();
				//Map<String, List<String>> policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData", "PolicyData");
              // String PolicyIdentifier=policymap.get("Policy Identifier").get(1);
				//page.executequeryForLeaveBalance(PolicyIdentifier,Environment);
				//page.checkLeaveBalanceAndApplyLeaveByER(0);
			}
				
			catch(Exception e) {
				getScreenshot("timeoffPolicySetup");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to SetUp Policy", ExtentColor.RED));

			}
		}
		

		/*
		 * @Parameters("Environment")
		 * 
		 * @Test(priority =2 , description = "Execution For Set up Policy Completed")
		 * public void timeoffPolicySetup2(String Environment) throws
		 * InterruptedException { createNode("timeoffPolicySetup"); try {
		 * EmployeeLoginPageObjects eepage = PageFactory.initElements(driver,
		 * EmployeeLoginPageObjects.class);
		 * 
		 * String userName="uzioperformancett1000ee@mailinator.com"; String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * eepage.employeeOREmployerLoginUsingTestData(userName, password); //String
		 * userName="uzioperformancemuser1000er@mailinator.com"; //String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * //driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * //eepage.employeeOREmployerLoginUsingTestData(userName, password);
		 * }catch(Exception e) { getScreenshot("EmployerLogin");
		 * childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login",
		 * ExtentColor.RED)); return; } TimeOffPolicySetUPAndAssignToEEPage page =
		 * PageFactory.initElements(driver, TimeOffPolicySetUPAndAssignToEEPage.class);
		 * 
		 * try { ProductionTimeOffPage ttpage = PageFactory.initElements(driver,
		 * ProductionTimeOffPage.class); ttpage.applyLeaveforperf2();
		 * //page.applytimeOffperformance();
		 * 
		 * //page.setupAllPolicy(); //page.policyIdentifier();
		 * //page.assignPolicyToEE(); //Map<String, List<String>>
		 * policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData",
		 * "PolicyData"); // String
		 * PolicyIdentifier=policymap.get("Policy Identifier").get(1);
		 * //page.executequeryForLeaveBalance(PolicyIdentifier,Environment);
		 * //page.checkLeaveBalanceAndApplyLeaveByER(0); }
		 * 
		 * catch(Exception e) { getScreenshot("timeoffPolicySetup");
		 * childTest.log(Status.WARNING,
		 * MarkupHelper.createLabel("Unable to SetUp Policy", ExtentColor.RED));
		 * 
		 * } }
		 * 
		 * 
		 * @Parameters("Environment")
		 * 
		 * @Test(priority =3, description = "Execution For Set up Policy Completed")
		 * public void timeoffPolicySetup3(String Environment) throws
		 * InterruptedException { createNode("timeoffPolicySetup"); try {
		 * EmployeeLoginPageObjects eepage = PageFactory.initElements(driver,
		 * EmployeeLoginPageObjects.class);
		 * 
		 * String userName="uzioperformancett1000ee@mailinator.com"; String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * eepage.employeeOREmployerLoginUsingTestData(userName, password); //String
		 * userName="uzioperformancemuser1000er@mailinator.com"; //String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * //driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * //eepage.employeeOREmployerLoginUsingTestData(userName, password);
		 * }catch(Exception e) { getScreenshot("EmployerLogin");
		 * childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login",
		 * ExtentColor.RED)); return; } TimeOffPolicySetUPAndAssignToEEPage page =
		 * PageFactory.initElements(driver, TimeOffPolicySetUPAndAssignToEEPage.class);
		 * 
		 * try { ProductionTimeOffPage ttpage = PageFactory.initElements(driver,
		 * ProductionTimeOffPage.class); ttpage.applyLeaveforperf3();
		 * //page.applytimeOffperformance();
		 * 
		 * //page.setupAllPolicy(); //page.policyIdentifier();
		 * //page.assignPolicyToEE(); //Map<String, List<String>>
		 * policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData",
		 * "PolicyData"); // String
		 * PolicyIdentifier=policymap.get("Policy Identifier").get(1);
		 * //page.executequeryForLeaveBalance(PolicyIdentifier,Environment);
		 * //page.checkLeaveBalanceAndApplyLeaveByER(0); }
		 * 
		 * catch(Exception e) { getScreenshot("timeoffPolicySetup");
		 * childTest.log(Status.WARNING,
		 * MarkupHelper.createLabel("Unable to SetUp Policy", ExtentColor.RED));
		 * 
		 * } }
		 * 
		 * 
		 * @Parameters("Environment")
		 * 
		 * @Test(priority =4 , description = "Execution For Set up Policy Completed")
		 * public void timeoffPolicySetup4(String Environment) throws
		 * InterruptedException { createNode("timeoffPolicySetup"); try {
		 * EmployeeLoginPageObjects eepage = PageFactory.initElements(driver,
		 * EmployeeLoginPageObjects.class);
		 * 
		 * String userName="uzioperformancett1000ee@mailinator.com"; String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * eepage.employeeOREmployerLoginUsingTestData(userName, password); //String
		 * userName="uzioperformancemuser1000er@mailinator.com"; //String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * //driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * //eepage.employeeOREmployerLoginUsingTestData(userName, password);
		 * }catch(Exception e) { getScreenshot("EmployerLogin");
		 * childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login",
		 * ExtentColor.RED)); return; } TimeOffPolicySetUPAndAssignToEEPage page =
		 * PageFactory.initElements(driver, TimeOffPolicySetUPAndAssignToEEPage.class);
		 * 
		 * try { ProductionTimeOffPage ttpage = PageFactory.initElements(driver,
		 * ProductionTimeOffPage.class); ttpage.applyLeaveforperf4();
		 * //page.applytimeOffperformance();
		 * 
		 * //page.setupAllPolicy(); //page.policyIdentifier();
		 * //page.assignPolicyToEE(); //Map<String, List<String>>
		 * policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData",
		 * "PolicyData"); // String
		 * PolicyIdentifier=policymap.get("Policy Identifier").get(1);
		 * //page.executequeryForLeaveBalance(PolicyIdentifier,Environment);
		 * //page.checkLeaveBalanceAndApplyLeaveByER(0); }
		 * 
		 * catch(Exception e) { getScreenshot("timeoffPolicySetup");
		 * childTest.log(Status.WARNING,
		 * MarkupHelper.createLabel("Unable to SetUp Policy", ExtentColor.RED));
		 * 
		 * } }
		 * 
		 * @Parameters("Environment")
		 * 
		 * @Test(priority =5 , description = "Execution For Set up Policy Completed")
		 * public void timeoffPolicySetup5(String Environment) throws
		 * InterruptedException { createNode("timeoffPolicySetup"); try {
		 * EmployeeLoginPageObjects eepage = PageFactory.initElements(driver,
		 * EmployeeLoginPageObjects.class);
		 * 
		 * String userName="uzioperformancett1000ee@mailinator.com"; String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * eepage.employeeOREmployerLoginUsingTestData(userName, password); //String
		 * userName="uzioperformancemuser1000er@mailinator.com"; //String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * //driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * //eepage.employeeOREmployerLoginUsingTestData(userName, password);
		 * }catch(Exception e) { getScreenshot("EmployerLogin");
		 * childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login",
		 * ExtentColor.RED)); return; } TimeOffPolicySetUPAndAssignToEEPage page =
		 * PageFactory.initElements(driver, TimeOffPolicySetUPAndAssignToEEPage.class);
		 * 
		 * try { ProductionTimeOffPage ttpage = PageFactory.initElements(driver,
		 * ProductionTimeOffPage.class); ttpage.applyLeaveforperf5();
		 * //page.applytimeOffperformance();
		 * 
		 * //page.setupAllPolicy(); //page.policyIdentifier();
		 * //page.assignPolicyToEE(); //Map<String, List<String>>
		 * policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData",
		 * "PolicyData"); // String
		 * PolicyIdentifier=policymap.get("Policy Identifier").get(1);
		 * //page.executequeryForLeaveBalance(PolicyIdentifier,Environment);
		 * //page.checkLeaveBalanceAndApplyLeaveByER(0); }
		 * 
		 * catch(Exception e) { getScreenshot("timeoffPolicySetup");
		 * childTest.log(Status.WARNING,
		 * MarkupHelper.createLabel("Unable to SetUp Policy", ExtentColor.RED));
		 * 
		 * } }
		 * 
		 * 
		 * @Parameters("Environment")
		 * 
		 * @Test(priority =6 , description = "Execution For Set up Policy Completed")
		 * public void timeoffPolicySetup6(String Environment) throws
		 * InterruptedException { createNode("timeoffPolicySetup"); try {
		 * EmployeeLoginPageObjects eepage = PageFactory.initElements(driver,
		 * EmployeeLoginPageObjects.class);
		 * 
		 * String userName="uzioperformancett1000ee@mailinator.com"; String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * eepage.employeeOREmployerLoginUsingTestData(userName, password); //String
		 * userName="uzioperformancemuser1000er@mailinator.com"; //String
		 * password="Testing@123"; //eepage.openemployerLoginPage(Environment);
		 * //driver.get("https://phixlb1.internal.hcphix.com/employer");
		 * //eepage.employeeOREmployerLoginUsingTestData(userName, password);
		 * }catch(Exception e) { getScreenshot("EmployerLogin");
		 * childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login",
		 * ExtentColor.RED)); return; } TimeOffPolicySetUPAndAssignToEEPage page =
		 * PageFactory.initElements(driver, TimeOffPolicySetUPAndAssignToEEPage.class);
		 * 
		 * try { ProductionTimeOffPage ttpage = PageFactory.initElements(driver,
		 * ProductionTimeOffPage.class); ttpage.applyLeaveforperf6();
		 * //page.applytimeOffperformance();
		 * 
		 * //page.setupAllPolicy(); //page.policyIdentifier();
		 * //page.assignPolicyToEE(); //Map<String, List<String>>
		 * policymap=ExcelUtils.getMultipleRowsFromExcel("TimeOffTestData",
		 * "PolicyData"); // String
		 * PolicyIdentifier=policymap.get("Policy Identifier").get(1);
		 * //page.executequeryForLeaveBalance(PolicyIdentifier,Environment);
		 * //page.checkLeaveBalanceAndApplyLeaveByER(0); }
		 * 
		 * catch(Exception e) { getScreenshot("timeoffPolicySetup");
		 * childTest.log(Status.WARNING,
		 * MarkupHelper.createLabel("Unable to SetUp Policy", ExtentColor.RED));
		 * 
		 * } }
		 * 
		 * 
		 * 
		 * 
		 */
}