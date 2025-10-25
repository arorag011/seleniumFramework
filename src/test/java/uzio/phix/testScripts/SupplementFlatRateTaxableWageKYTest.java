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
import uzio.phix.pageObjects.PayrollRunGridVerificationPage;
import uzio.phix.pageObjects.SupplementFlatRateTaxableWageKYPage;
import uzio.phix.pageObjects.SupplementFlatRateTaxableWageMainPage;
import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;
import uzio.phix.utilities.Reusables;


public class SupplementFlatRateTaxableWageKYTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For Suplement Flat rate > Taxable wage And Validation (impact FIT and SIT) Completed")
	public void SupplementFlatRate(String Environment) throws InterruptedException   {
		createNode("Supplement Flat Rate TaxableWage Test");
		ApplicationCommonFunction function=new ApplicationCommonFunction();
		
		SupplementFlatRateTaxableWageKYPage page = PageFactory.initElements(driver, SupplementFlatRateTaxableWageKYPage.class);

		SoftAssert assertion=new SoftAssert();
			try {
				PayrollRunGridVerificationPage gridPage = PageFactory.initElements(driver, PayrollRunGridVerificationPage.class);
				CSRLoginPageObjects CSRLogin = PageFactory.initElements(driver, CSRLoginPageObjects.class);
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
				String agencyName=Reusables.DevPropReader("BRUserId", Environment);
				String empName=Reusables.DevPropReader("EmployerUserName", Environment);
				String employeeNameData=Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
				
				String DBUrl=Reusables.DevPropReader("DBURL", Environment);
				String DBport=Reusables.DevPropReader("port", Environment);
				String DBSID=Reusables.DevPropReader("SID", Environment);
				String DBUserName=Reusables.DevPropReader("UserName", Environment);
				String DBPassword=Reusables.DevPropReader("Password", Environment);


				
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
				String employee5NameData=Reusables.DevPropReader("EEUSERNAME_FIFTH", Environment);
				page.selectEmployee5Checkbox(employee5NameData);
				page.modifyEmployee5RegularPayType();
				gridPage.clickOnContinueButton();
				Thread.sleep(5000);
				gridPage.clickOnContinueButton();
				
				/*
				page.clickOnEmployeeLink(employee5NameData);
				
				 boolean flagEE5=page.individuallEE5gridverification();
				    
				    if (flagEE5) {
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Captured Grid After PayrollRun For "+employee5NameData+" EE ", ExtentColor.GREEN));

					} else {
						childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Verify Captured Grid After PayrollRun For "+employee5NameData+" EE  ", ExtentColor.RED));

					}
				    assertion.assertTrue(flagEE5, "");
				    payrollindividualpage.clickonBackButton();
				    */
				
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
			   Map<Integer, List<String>> taxData=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationKY", "EE Adam Tax DB Data");
               
			   boolean flagdbData=function.compareTwoMapData(taxData, dbData);
			   if (flagdbData) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Adam Employee Taxable Wage "+taxable_wage+" and Taxable Wage After Limit "+taxable_wage_afterlimit+" Data From DataBase ", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Verified Adam Employee Taxable Wage "+taxable_wage+" and Taxable Wage After Limit "+taxable_wage_afterlimit+" Data From DataBase ", ExtentColor.RED));

				}
			    assertion.assertTrue(flagdbData,"");
			    
			   
			   
			   
			    Map<Integer, List<String>> xlsmap=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationKY", "Adam Employee Tax");
			    Map<Integer, List<String>> uiMap= page.employeeTaxGridData();
			   boolean flag=function.compareTwoMapData(xlsmap, uiMap);
			   if (flag) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified Adam Employee Tax Grid", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify Adam Employee Tax Grid ", ExtentColor.RED));

				}
			    assertion.assertTrue(flag,"");
			    
			    
			    
			    
			    
				SupplementFlatRateTaxableWageMainPage mainpage = PageFactory.initElements(driver, SupplementFlatRateTaxableWageMainPage.class);

			    mainpage.clickOnemployerTaxLink();
			    Map<Integer, List<String>> xlsermap=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationKY", "Employer Tax");
			    Map<Integer, List<String>> uierMap= mainpage.employerTaxGridData();
			   boolean erflag=function.compareTwoMapData(xlsermap, uierMap);
			   if (erflag) {
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified  Employer Tax Grid", ExtentColor.GREEN));

				} else {
					childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to Verify  Employer Tax Grid ", ExtentColor.RED));

				}
			    assertion.assertTrue(erflag,"");
			    
			    
			    
			    
			    
			    
			    
			    
			}catch(Exception e) {
				getScreenshot("SupplementFlatRate");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Failed  to verify Supplement Flat Rate TaxableWage Test ", ExtentColor.RED));

			}
		}
		


	
}