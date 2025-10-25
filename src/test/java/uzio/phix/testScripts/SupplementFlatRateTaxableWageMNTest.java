package uzio.phix.testScripts;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.BrokerClientListingPageObjects;
import uzio.phix.pageObjects.BrokerHomePageObjects;
import uzio.phix.pageObjects.CSRAgencyListingPageObjects;
import uzio.phix.pageObjects.CSRExchangePageObjects;
import uzio.phix.pageObjects.CSRHomePageObjects;
import uzio.phix.pageObjects.CSRLoginPageObjects;
import uzio.phix.pageObjects.NewUIUXPayrollPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationMNPage;
import uzio.phix.pageObjects.PayrollRunGridVerificationPage;
import uzio.phix.pageObjects.SupplementFlatRateTaxableWageMNPage;
import uzio.phix.pageObjects.SupplementFlatRateTaxableWageMainPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class SupplementFlatRateTaxableWageMNTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Suplement Flat rate > Taxable wage And Validation (impact FIT and SIT) Completed")
	public void SupplementFlatRate(String Environment) throws InterruptedException   {
		createNode("Supplement Flat Rate TaxableWage Test");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		
		SupplementFlatRateTaxableWageMNPage page = PageFactory.initElements(driver, SupplementFlatRateTaxableWageMNPage.class);
		SoftAssert assertion=new SoftAssert();
			try {
				PayrollRunGridVerificationPage gridPage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
				CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
				
				String agencyName=Reusables.DevPropReader("BRUserId", Environment);
				String empName=Reusables.DevPropReader("EmployerUserName", Environment);
				String employeeNameData=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);


				try {
					CSRLogin.openLoginPage(Environment);
					CSRLogin.CSRLogin(Environment);
					String csrName=Reusables.DevPropReader("CSRUserId", Environment);
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Logged In With CSR "+csrName+"", ExtentColor.GREEN));

				}catch(Exception e) {
					getScreenshot("EmployerLogin");
					childTest.log(Status.FAIL, MarkupHelper.createLabel("CSR cannot login", ExtentColor.RED));
					return;
				}
				CSRHomePageObjects CSRHome = PageFactory.initElements(driver, CSRHomePageObjects.class);
				CSRHome.enterExchange(Environment);
				CSRExchangePageObjects CSRExchage = PageFactory.initElements(driver, CSRExchangePageObjects.class);

				CSRExchage.navigateToAgencyListing();
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Naviagated Agency Page", ExtentColor.GREEN));

				CSRAgencyListingPageObjects CSRagencyList = PageFactory.initElements(driver, CSRAgencyListingPageObjects.class);
				CSRagencyList.searchAgency(Environment);
				CSRagencyList.impersonatAgency();
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Impersonated Agency "+agencyName+"", ExtentColor.GREEN));

				BrokerHomePageObjects BR_Home = PageFactory.initElements(driver, BrokerHomePageObjects.class);
				PayrollRunGridVerificationMNPage pagenew = PageFactory.initElements(driver, PayrollRunGridVerificationMNPage.class);

				BR_Home.navigateToEmployersPage();
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucesfully Navigated to Employee Page", ExtentColor.GREEN));

				BrokerClientListingPageObjects BR_Clients = PageFactory.initElements(driver, BrokerClientListingPageObjects.class);
				BR_Clients.SearchforClient(Reusables.DevPropReader("EmployerUserName", Environment));
				BR_Clients.brokerImpersonatingEmployer();
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Employer Impersonated "+empName+"", ExtentColor.GREEN));
				NewUIUXPayrollPage uipage = PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			    
			 uipage.payrollDashboard();
			  gridPage.clickOnStartRegularPayroll();
			  uipage.modifySecondPaycheckgrid();
			    String employeeNameData2=Reusables.DevPropReader("EEUSERNAME_EIGHT", Environment);
				gridPage.clickOnContinueButton();
				gridPage.clickOnContinueButton();
				Thread.sleep(5000);
				//page.searchEE(employeeNameData2);
				page.clickOnEmployeeLink(employeeNameData2);
				Thread.sleep(5000);
			    String paycheckIdentifier_new=page.getPayCheckIdentfierEE();
				String employeeCode_new=page.getEmployeeCodeEE();
				String taxable_wage_new=page.getDBDataTaxablWageAndAfterLimit(DBUrl, DBport, DBSID, DBUserName, DBPassword, paycheckIdentifier_new,employeeCode_new, "TAXABLE_WAGE");
				String taxable_wage_afterlimit_new=page.getDBDataTaxablWageAndAfterLimit(DBUrl, DBport, DBSID, DBUserName, DBPassword, paycheckIdentifier_new,employeeCode_new, "TAXABLE_WAGE_AFTER_LIMIT");
				  Map<Integer, List<String>> dbData_new=new LinkedHashMap<Integer, List<String>>();
				  List<String> data_new=new ArrayList<String>();
				  data_new.add(taxable_wage_new);
				  data_new.add(taxable_wage_afterlimit_new);
				  System.out.println("Taxable wage"+data_new);
				  dbData_new.put(1, data_new);
			   Map<Integer, List<String>> taxData_new=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationMN", "TaxableWageAndAfterLimit");
               
			   boolean flagdbData_new=function.compareTwoMapData(taxData_new, dbData_new);
			   if (flagdbData_new) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Chrish Jordan Employee Taxable Wage "+taxable_wage_new+" and Taxable Wage After Limit "+taxable_wage_afterlimit_new+" Data From DataBase ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Verified Chrish Jordan Employee Taxable Wage "+taxable_wage_new+" and Taxable Wage After Limit "+taxable_wage_afterlimit_new+" Data From DataBase ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagdbData_new,"");
			    
			   
			 page.clickOnBackButton();
			 Thread.sleep(5000);
			 page.clickOncancelButton();
			 Thread.sleep(5000);
			 page.clickOnYesButton();
			 Thread.sleep(9000);
			  gridPage.clickOnStartRegularPayroll();
			    
			    pagenew.modifyGridData();
				page.clickOndollorSymbolButton();
				page.selectFlagFlatCheckbox();
				page.selectFlagHourCheckbox();
                page.deslectAllHeaderCheckbox();
				page.selectEmployeeCheckbox(employeeNameData);
				gridPage.clickOnContinueButton();
				gridPage.clickOnContinueButton();
				page.clickOnEmployeeLink(employeeNameData);
				page.clickOneditEESummaryLink();
				page.clickOnemployeeTaxLink();
				String paycheckIdentifier=page.getPayCheckIdentfier();
				String employeeCode=page.getEmployeeCode();
				String taxable_wage=page.getDBDataTaxablWageAndAfterLimit(DBUrl, DBport, DBSID, DBUserName, DBPassword, paycheckIdentifier,employeeCode, "TAXABLE_WAGE");
				String taxable_wage_afterlimit=page.getDBDataTaxablWageAndAfterLimit(DBUrl, DBport, DBSID, DBUserName, DBPassword, paycheckIdentifier,employeeCode, "TAXABLE_WAGE_AFTER_LIMIT");
				  Map<Integer, List<String>> dbData=new LinkedHashMap<Integer, List<String>>();
				  List<String> data=new ArrayList<String>();
				  data.add(taxable_wage);
				  data.add(taxable_wage_afterlimit);
				  System.out.println("Taxable wage"+data);
				  dbData.put(1, data);
			   Map<Integer, List<String>> taxData=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationMN", "EE Adam Tax DB Data");
               
			   boolean flagdbData=function.compareTwoMapData(taxData, dbData);
			   if (flagdbData) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Adam Employee Taxable Wage "+taxable_wage+" and Taxable Wage After Limit "+taxable_wage_afterlimit+" Data From DataBase ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Verified Adam Employee Taxable Wage "+taxable_wage+" and Taxable Wage After Limit "+taxable_wage_afterlimit+" Data From DataBase ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagdbData,"");
			    
			   
			   
			   
			    Map<Integer, List<String>> xlsmap=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationMN", "Adam Employee Tax");
			    SupplementFlatRateTaxableWageMainPage supplimentPage = PageFactory.initElements(driver, SupplementFlatRateTaxableWageMainPage.class);

			    Map<Integer, List<String>> uiMap= supplimentPage.employeeTaxGridData();
			   boolean flag=function.compareTwoMapData(xlsmap, uiMap);
			   if (flag) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Adam Employee Tax Grid", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Adam Employee Tax Grid ", ExtentColor.RED));

				}
				SupplementFlatRateTaxableWageMainPage mainpage = PageFactory.initElements(driver, SupplementFlatRateTaxableWageMainPage.class);

			    assertion.assertTrue(flag,"");
			    
                           mainpage.clickOnemployerTaxLink();
			    
			    Map<Integer, List<String>> xlsermap=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationMN", "Employer Tax");
 			    Map<Integer, List<String>> uierMap= mainpage.employerTaxGridData();
			   boolean erflag=function.compareTwoMapData(xlsermap, uierMap);
			   if (erflag) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified  Employer Tax Grid", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Employer Tax Grid ", ExtentColor.RED));

				}
			    assertion.assertTrue(flag,"");
			    
			    
			}catch(Exception e) {
				getScreenshot("SupplementFlatRate");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed  to verify Supplement Flat Rate TaxableWage Test ", ExtentColor.RED));

			}
		}
		


	
}