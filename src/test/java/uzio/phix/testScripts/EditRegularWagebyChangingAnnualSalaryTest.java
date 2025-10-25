package uzio.phix.testScripts;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.pageObjects.EditRegularEarningPage;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.Reusables;


public class EditRegularWagebyChangingAnnualSalaryTest extends BaseTestClass {

	@Parameters("Environment")
	@Test(priority =1 , description = "Execution For edit Regular Earning Completed")
	public void editRegularEarning(String Environment) throws InterruptedException   {
		createNode("New Hire Payroll Saving");
		try {
			EmployerLogin(Environment);
		}catch(InterruptedException e) {
			getScreenshot("EmployerLogin");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Employer cannot login", ExtentColor.RED));
			return;
		}
		EditRegularEarningPage page = PageFactory.initElements(driver, EditRegularEarningPage.class);

			try {
				page.clickOnEmployeesMenu();
				
				String ee1=Reusables.DevPropReader("EEUSERNAME_SECOND", Environment);
				String ee2=Reusables.DevPropReader("EEUSERNAME_THIRD", Environment);
				List<String> emprecord=new ArrayList<String>();
				emprecord.add(ee1);
				emprecord.add(ee2);
				page.clickOnEmployeesMenu();
				for(int i=0;i<emprecord.size();i++)
				{
				page.clickOnEmployeesMenu();
				page.editRegularWageByChangingWageSalary(emprecord.get(i), i);
				}
				
				
				
				
				
			}catch(Exception e) {
				getScreenshot("editRegularEarning");
				childTest.log(Status.WARNING, MarkupHelper.createLabel("Unable to  edit Regular Earning ", ExtentColor.RED));

			}
		}
		


	
}