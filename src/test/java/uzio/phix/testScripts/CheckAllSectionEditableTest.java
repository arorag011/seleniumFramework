package uzio.phix.testScripts;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.BaseTestClass;


public class CheckAllSectionEditableTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Check All section is Editable is Completed")
	public void EditableAllSection(String Environment) throws InterruptedException   {
		createNode("EditableAllSection");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		//CheckAllSectionEditPage page = PageFactory.initElements(driver, CheckAllSectionEditPage.class);
		
			try {
				//button[@title='Edit']
				//p[starts-with(.,'One or more regular payrolls are initiated. Please either')]
				//a[contains(@href,'payrollCompanyInfo')]
				//a[contains(@href,'federalCompanySetup')]
				//a[contains(@href,'stateTaxInfo')]
				//a[contains(@href,'companyBankInfo')]
				//a[contains(@href,'companyEarning')]
				//a[contains(@href,'companyDeductionsListing')]
				//a[contains(@href,'companyContributionsListing')]
				//a[contains(.,'Calendar')]
				//a[contains(.,'Employees Payroll')]
				//a[contains(.,'General Ledger')]
				//button[@class='ovIcon-delete-payroll'][@disabled='disabled']
			}catch(Exception e) {
				getScreenshot("EditableAllSection");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to Enter Data for Worker Compensation Page", ExtentColor.RED));

			}
		}
		


	
}