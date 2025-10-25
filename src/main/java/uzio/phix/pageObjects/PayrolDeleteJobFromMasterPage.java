package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrolDeleteJobFromMasterPage extends BaseTestClass {



	@FindBy(xpath = "//select[@id='switchEmp']/following-sibling::span/span[1]")
	public WebElement switcherLink;


	@FindBy(xpath = "//a[contains(@href,'account/companyInformation')]")
	public WebElement companyinformationLink;


	@FindBy(xpath = "//a[span[contains(text(),'Master')]]")
	public WebElement companyMasterLink;


	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;

	@FindBy(id="jobcode")
	public WebElement jobcodetxtbox;


	@FindBy(id="jobname")
	public WebElement jobnametxtbox;

	@FindBy(xpath = "//button[contains(.,'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//i[@class='icn-switch']")
	public WebElement iconswitchlink;

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	public void deleteJob(String erName,String jobName)
	{

		try {
            Thread.sleep(7000);
			function.moveToElement(iconswitchlink, "move to ER Switch Link");
			function.clickUsingJavascript(switcherLink, "Company Switch Link");
			WebElement selectER=driver.findElement(By.xpath("//li[@class='ui-menu-item']/div[contains(.,'"+erName+"')]"));
			function.clickUsingwait(selectER, "Select ER "+erName+" link");
			Thread.sleep(10000);
			
			NewUIUXPayrollPage uipage=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			uipage.clickonProjectAndJOb();
			//function.clickUsingJavascript(companyinformationLink, "Company Information");
			//function.clickUsingJavascript(companyMasterLink, "Company Master Link");
			WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+jobName+"')]]//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
			WebElement deletebutton=driver.findElement(By.xpath("//tr/td[contains(text(),'"+jobName+"')]/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
			function.clickUsingJavascript(deletebutton, "Delete button");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(7000);

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void editJob(String erName,String jobName,String updatejobcode,String updatejobName)
	{

		try {
			function.moveToElement(iconswitchlink, "move to ER Switch Link");
			function.clickUsingJavascript(switcherLink, "Company Switch Link");
			WebElement selectER=driver.findElement(By.xpath("//li[@class='ui-menu-item']/div[contains(.,'"+erName+"')]"));
			function.clickUsingwait(selectER, "Select ER "+erName+" link");
			Thread.sleep(20000);
			function.moveToElement(iconswitchlink, "Project And JObs link");
			function.clickUsingJavascript(projectandjobsLink, "Project and Job");
			Thread.sleep(5000);
			function.clickUsingJavascript(jobsLink, "JObs Link");
		
			WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+jobName+"')]]//button[@class='hc-three-dots']"));
			function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
			WebElement editbutton=driver.findElement(By.xpath("//tr/td[contains(text(),'"+jobName+"')]/following-sibling::td/div/ul/li/button[contains(.,'Edit')]"));
			function.clickUsingJavascript(editbutton, "Edit button");
			function.enterDataUsingwait(jobcodetxtbox, updatejobcode, updatejobcode);
			function.enterDataUsingwait(jobnametxtbox, updatejobName, updatejobName);
			function.clickUsingJavascript(savebutton, "Save button");
			Thread.sleep(7000);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	/**
	 * child 1 -- delete 1 job(By UI)
	 */

	public void deletechild1JobforSceanrio4(String Environment)
	{
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String erName= map.get("Email").get(4).replace("uzioemployer", "").replace("@mailinator.com", "");

		String jobName=map.get("jobName").get(4);
		deleteJob(erName, jobName);

	}


	/**
	 * Parent --> 1 job deleted (Not common)
	 */


	public void deleteParentJobSceanrio4(String Environment)
	{

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String erName= map.get("Email").get(0).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=map.get("jobName").get(1);
		deleteJob(erName, jobName);

	}


	/**
	 * child 1 -- delete 1 job(By UI)
	 */

	public void deletechild1JobforSceanrio5(String Environment)
	{
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String erName= map.get("Email").get(4).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=map.get("jobName").get(5);
		deleteJob(erName, jobName);

	}


	/**
	 * Parent --> 1 job deleted (Not common)
	 */


	public void deleteParentJobSceanrio5(String Environment)
	{

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String erName= map.get("Email").get(0).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=map.get("jobName").get(2);
		deleteJob(erName, jobName);

	}
	
	/**
	 * child 1 -- delete 1 job(By UI)
	 */

	public void deletechild1JobforSceanrio3(String Environment)
	{
		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String erName= map.get("Email").get(4).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=map.get("jobName").get(5);
		deleteJob(erName, jobName);

	}


	/**
	 * Parent --> 1 job deleted (Not common)
	 */


	public void deleteParentJobSceanrio3(String Environment)
	{

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String erName= map.get("Email").get(0).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=map.get("jobName").get(2);
		deleteJob(erName, jobName);

	}


	/**
	 * Modify One Job from Parent Job
	 */
	public void editParentJobsforSceanrio5(String Environment)
	{

		Map<String, List<String>> postmap=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
		String erName= map.get("Email").get(0).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=postmap.get("jobName").get(0);
		String newjobcode= map.get("jobCode_Updated").get(0);
		String newjobName=map.get("jobName_Updated").get(0);
		editJob(erName, jobName, newjobcode, newjobName);

	}

	/**
	 * Modify One Job from Child1 Job
	 */
	public void editChild1JobsForScenario5(String Environment)
	{
		Map<String, List<String>> postmap=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsforScn5Master");
		String erName= map.get("Email").get(3).replace("uzioemployer", "").replace("@mailinator.com", "");
		String jobName=postmap.get("jobName").get(3);
		String newjobcode= map.get("jobCode_Updated").get(3);
		String newjobName=map.get("jobName_Updated").get(3);
		editJob(erName, jobName, newjobcode, newjobName);



	}

	public void cleanupAllJobsData(String Environment)
	{

		Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","POSTJobsinMaster");
		String parentERName= map.get("Email").get(0).replace("uzioemployer", "").replace("@mailinator.com", "");
		String childERName= map.get("Email").get(3).replace("uzioemployer", "").replace("@mailinator.com", "");

		deleteallParentJobs(Environment, parentERName);
		deleteallChildJobs(Environment, childERName);

	}
	@FindBy(xpath = "//li/a/span[contains(text(),'Projects and Jobs')]")
	public WebElement projectandjobsLink;
	@FindBy(xpath = "//a[contains(text(),'Jobs')]")
	public WebElement jobsLink;

	public void deleteallParentJobs(String Environment,String erName)
	{

		try {

			
			function.moveToElement(iconswitchlink, "move to ER Switch Link");
			function.clickUsingJavascript(switcherLink, "Company Switch Link");
			WebElement selectER=driver.findElement(By.xpath("//li[@class='ui-menu-item']/div[contains(.,'"+erName+"')]"));
			function.clickUsingwait(selectER, "Select ER "+erName+" link");
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","cleanupScriptData");
			function.moveToElement(iconswitchlink, "Project And JObs link");
			function.clickUsingJavascript(projectandjobsLink, "Project and Job");
			function.clickUsingJavascript(jobsLink, "JObs Link");
			for(int i=0;i<3;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+jobName+"')]]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[contains(text(),'"+jobName+"')]/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	
	public void deleteallChildJobs(String Environment,String erName)
	{

		try {

			
			function.moveToElement(iconswitchlink, "move to ER Switch Link");
			function.clickUsingJavascript(switcherLink, "Company Switch Link");
			WebElement selectER=driver.findElement(By.xpath("//li[@class='ui-menu-item']/div[contains(.,'"+erName+"')]"));
			function.clickUsingwait(selectER, "Select ER "+erName+" link");
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"PayrollGETAndPOSTJOBS","cleanupScriptData");
			function.moveToElement(iconswitchlink, "Project And JObs link");
			function.clickUsingJavascript(projectandjobsLink, "Project and Job");
			function.clickUsingJavascript(jobsLink, "JObs Link");
		
			for(int i=3;i<6;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[contains(text(),'"+jobName+"')]]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[contains(text(),'"+jobName+"')]/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	public void deleteJobsForDuplicateSc1(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"MasterDupicateGETAndPOSTJOBS","deleteJob");

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.clickonProjectAndJOb();
			for(int i=0;i<1;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	public void deleteJobsForDuplicateSc2(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"MasterDupicateGETAndPOSTJOBS","deleteJob");

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.clickonProjectAndJOb();
			for(int i=1;i<2;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	public void deleteJobsForDuplicateSc3(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"MasterDupicateGETAndPOSTJOBS","deleteJob");

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.clickonProjectAndJOb();
			for(int i=2;i<3;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	

	public void editJobsForDuplicateSc4(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"MasterDupicateGETAndPOSTJOBS","deleteJob");

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.clickonProjectAndJOb();
			for(int i=3;i<4;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement editbutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Edit')]"));
				function.clickUsingJavascript(editbutton, "Edit button");
				function.enterDataUsingwait(jobnametxtbox, "Job Name1", "Job Name1");
				function.clickUsingJavascript(savebutton, "Save button");
				Thread.sleep(3000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	public void deleteJobsFromMasterSc2(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","deleteJob");

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.clickonProjectAndJOb();
			
			for(int i=0;i<1;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	
	public void deleteJobsFromMasterSc5(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","deleteJob");

			NewUIUXPayrollPage page=PageFactory.initElements(driver, NewUIUXPayrollPage.class);
			page.clickonProjectAndJOb();
			for(int i=1;i<2;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//td/a[contains(@ng-click,'Employee')]")
	public WebElement eenamelink;
	
	@FindBy(xpath = "//span[contains(.,'Additional Jobs')]")
	public WebElement additionaljobslink;
	public void deleteJobsFromMasterEESc3(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","deleteJob");
           AddEmployeeByCensusUploadPage eepage=PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
			function.clickUsingJavascript(eepage.eemainMenuLink, "Employee Link");
			function.clickUsingJavascript(eenamelink, "Employee Name Link");
			function.clickUsingJavascript(additionaljobslink, "Additional Jobs Link");
			for(int i=0;i<1;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement deletebutton=driver.findElement(By.xpath("//tr/td[text()='"+jobName+"']/following-sibling::td/div/ul/li/button[contains(.,'Delete')]"));
				function.clickUsingJavascript(deletebutton, "Delete button");
				Thread.sleep(3000);
				function.clickUsingJavascript(yesbutton, "Yes button");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	
	@FindBy(name="hourly_rate_1")
   public WebElement hourlyratetxtbox;	
	
	@FindBy(xpath = "//button[contains(.,'Update')]")
	public WebElement updatebutton;
	public void changeHoursForEEJob(String Environment)
	{

		try {

			
			Thread.sleep(10000);
			Map<String, List<String>> map=ExcelUtils.getMultipleRowsFromAPIExcel(Environment,"EELevelGETAndPOSTJOBS","deleteJob");
           AddEmployeeByCensusUploadPage eepage=PageFactory.initElements(driver, AddEmployeeByCensusUploadPage.class);
			function.clickUsingJavascript(eepage.eemainMenuLink, "Employee Link");
			function.clickUsingJavascript(eenamelink, "Employee Name Link");
			function.clickUsingJavascript(additionaljobslink, "Additional Jobs Link");
			for(int i=1;i<2;i++)
			{
				String jobName=map.get("jobName").get(i);
				WebElement jobthreedotLink=driver.findElement(By.xpath("//tr[td/div[text()='"+jobName+"']]//button[@class='hc-three-dots']"));
				function.clickUsingJavascript(jobthreedotLink, "Job "+jobName+" three dot link");
				WebElement editbutton=driver.findElement(By.xpath("//tr/td/div[text()='"+jobName+"']/../following-sibling::td/div/ul/li/button[contains(.,'Edit')]"));
				function.clickUsingJavascript(editbutton, "Edit button");
				function.enterDataUsingwait(hourlyratetxtbox, "11.36", "11.36");
				Thread.sleep(3000);
				function.clickUsingJavascript(updatebutton, "Update button");
				
				WebElement element=driver.findElement(By.xpath("//tr[td[contains(.,'JC5')]][td/div[contains(.,'Job Name5')]][td[contains(.,'11.36')]]"));
				function.isElementPresent(element, "Updated Job");
				Thread.sleep(7000);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}
	
	


}

