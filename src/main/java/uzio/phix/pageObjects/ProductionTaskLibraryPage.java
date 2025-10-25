package uzio.phix.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;


public class ProductionTaskLibraryPage extends BaseTestClass {



	@FindBy(xpath = "//a[contains(text(),'Task Library')]")
	public WebElement tasklibraryLink;

	@FindBy(xpath = "//a[contains(text(),'Employees Task')]")
	public WebElement employeestakLink;

	@FindBy(xpath = "//span[contains(text(),'Tasks')]")
	public WebElement tasksLink;

	@FindBy(xpath = "//a[span[contains(text(),'Tasks')]]")
	public WebElement taskshoverlink;


	@FindBy(xpath = "//li/a[contains(text(),'Ongoing')]")
	public WebElement ongoingLink;

	@FindBy(xpath = "//button[contains(text(),'Add Category')]")
	public WebElement addcategoryLink;

	@FindBy(xpath = "//input[@id='categoryName']")
	public WebElement categoryNametxtbox;

	@FindBy(xpath = "//select[@name='category']")
	public WebElement tasktypedd;

	@FindBy(xpath = "//button[contains(text(),'Save')]")
	public WebElement savebutton;

	@FindBy(xpath = "//a[contains(text(),'+ Add Task')]")
	public WebElement addTaskLink;

	@FindBy(id="summary")
	public WebElement taskNametxtbox;

	@FindBy(name="description")
	public WebElement taskdescriptiontxtbox;

	@FindBy(xpath = "//label[@for='documentRequired']")
	public WebElement asssignfilecb;

	@FindBy(xpath = "//button[contains(text(),'Add Task')]")
	public WebElement addTaskbutton;


	@FindBy(xpath = "//div[@id='category-0']")
	public WebElement categorycollapseLink;


	@FindBy(xpath = "//button[@class='hc-three-dots']")
	public WebElement threedottaskLink;

	@FindBy(xpath = "//a[contains(text(),'Assign to Employee(s)')]")
	public WebElement assigntoEmployeesLink;


	@FindBy(name="dueDate")
	public WebElement duedatetxtbox;


	@FindBy(xpath = "//button[contains(text(),'Assign')]")
	public WebElement assignbutton;














	@FindBy(xpath = "//li/a[contains(text(),'Onboarding')]")
	public WebElement onboardingLink;



	@FindBy(xpath = "//li/a[contains(text(),'Offboarding')]")
	public WebElement offboardingLink;



	@FindBy(xpath = "//span[@id='select2-assignee-container']")
	public WebElement defaultassigneeddLink;


	@FindBy(xpath = "(//input[@class='select2-search__field'])[3]")
	public WebElement searchfieldtxtbox;


	@FindBy(xpath = "//li[contains(text(),'Adam Bar')]")
	public WebElement adambareeLink;



	ApplicationCommonFunction function=new ApplicationCommonFunction();


	public void reachTaskLibrary()
	{


		try {
			function.moveToElement(taskshoverlink, "Tasks Link");
			function.clickUsingJavascript(tasksLink, "Tasks Link");
			function.clickUsingJavascript(tasklibraryLink, "");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}
	
	public void reachEmployeeTask()
	{


		try {
			function.moveToElement(taskshoverlink, "Tasks Link");
			function.clickUsingJavascript(tasksLink, "Tasks Link");
			function.clickUsingJavascript(employeestakLink, "Employee Task Link");

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));
			e.printStackTrace();
		}
	}

	
	@FindBy(xpath = "//tr/td/div[contains(text(),'Pending')]")
	public List<WebElement> pendingdatarow;
	
	
	public void validateAssignedTask()
	{
		try {
			
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			
			function.clickUsingJavascript(searchforongoingcategoryarrow, "Search for Task Arrow");
			function.enterAndPressEnterUsingAction(searchforongoingtasktxtbox, "Automation Ongoing TaskName "+date+"", "Automation Ongoing TaskName "+date+"");
			Thread.sleep(5000);
			function.scrollDown();
			
			
			WebElement collapseOngoingTaskLink=driver.findElement(By.xpath("//div[@class='uzAccordContainer']/div[@data-toggle='collapse'][contains(.,'Automation Ongoing Category "+date+"')]"));
			
			function.clickUsingJavascript(collapseOngoingTaskLink, "");
			
			
			WebElement taskNameLink=driver.findElement(By.xpath("//a[contains(text(),'Automation Ongoing TaskName "+date+"')]"));
			function.clickUsingJavascript(taskNameLink, "Automation Ongoing TaskName "+date+"");
			
			Thread.sleep(2000);
			getScreenshot("1");
			WebElement completedadamdata=driver.findElement(By.xpath("//tr[td/div[contains(text(),'Adam')]]/td/div[contains(text(),'Completed')]"));
			function.isElementPresent(completedadamdata, "Adam Bar with Completed data");
			
			if(pendingdatarow.size()==11)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified one Completed and other Pending count ", ExtentColor.GREEN));

			}
			else
			{
				
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Pending EE Count Mismatch", ExtentColor.RED));
				
			}
			
			
			
			
			
			
			
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed ", ExtentColor.RED));

			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	
	
	

	public void createOnGoingTask()
	{

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			function.clickUsingJavascript(addcategoryLink, "Add Category Link");
			function.selectDropDownValue(tasktypedd, "Ongoing Task", "Ongoing Task");
			function.enterData(categoryNametxtbox, "Automation Ongoing Category "+date, "Automation Ongoing Category "+date);
			function.clickUsingJavascript(savebutton, "Save button");


			WebElement addmaintasksLink=driver.findElement(By.xpath("//div[span[contains(text(),'Automation Ongoing Category "+date+"')]]/span/a[contains(text(),'+ Add Task')]"));
			function.clickUsingJavascript(addmaintasksLink, "Add Task button");
			function.enterData(taskNametxtbox, "Automation Ongoing TaskName "+date, "Automation Ongoing TaskName "+date);
			function.enterData(taskdescriptiontxtbox, "Automation Ongoing Task Description "+date, "Automation Ongoing Task Description"+date);
			function.clickUsingJavascript(asssignfilecb, "Assign File checkbox");
			function.clickUsingJavascript(addTaskbutton, "Add Task button");

			WebElement collapsetaskLink=driver.findElement(By.xpath("//div[contains(@id,'category')][span[contains(text(),'Automation Ongoing Category "+date+"')]]"));
			function.clickUsingJavascript(collapsetaskLink, "Category Collapse Link");


			WebElement threedotTaskLink=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Ongoing TaskName "+date+"')]]/following-sibling::div/button[@class='hc-three-dots']"));

			function.clickUsingJavascript(threedotTaskLink, "Three dot link");

			WebElement assigneesLink=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Ongoing TaskName "+date+"')]]/following-sibling::div/button[@class='hc-three-dots']/following-sibling::ul//a[contains(text(),'Assign to Employee(s)')]"));
			function.clickUsingJavascript(assigneesLink, "Assign to EEs ");
			String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
			Thread.sleep(3000);
			duedatetxtbox.click();
			Thread.sleep(2000);
			function.enterOnlyData(duedatetxtbox, todayDate, todayDate);
			function.clickUsingJavascript(assignbutton, "Assign button ");
			Thread.sleep(7000);
			WebElement addedTask=driver.findElement(By.xpath("//div/div[contains(text(),'Automation Ongoing TaskName "+date+"')]/../../div[contains(.,'Automation Ongoing Task Description "+date+"')]"));
			function.isElementPresent(addedTask, "Added Task Present");
			getScreenshot("1");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed", ExtentColor.RED));

			e.printStackTrace();
		}




	}

	public void createOnBoardingTask()
	{

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();

			function.clickUsingJavascript(onboardingLink, "On Boarding Link");
			function.clickUsingJavascript(addcategoryLink, "Add Category Link");
			function.selectDropDownValue(tasktypedd, "Onboarding Task", "Onboarding Task");
			function.enterData(categoryNametxtbox, "Automation Onboarding Category "+date, "Automation Onboarding Category "+date);
			function.clickUsingJavascript(savebutton, "Save button");


			WebElement addmaintasksLink=driver.findElement(By.xpath("//div[span[contains(text(),'Automation Onboarding Category "+date+"')]]/span/a[contains(text(),'+ Add Task')]"));
			function.clickUsingJavascript(addmaintasksLink, "Add Task button");

			function.enterData(taskNametxtbox, "Automation Onboarding TaskName "+date, "Automation Onboarding TaskName "+date);
			function.enterData(taskdescriptiontxtbox, "Automation Onboarding Task Description "+date, "Automation Onboarding Task Description"+date);
			function.clickUsingJavascript(asssignfilecb, "Assign File checkbox");

			function.clickUsingwait(defaultassigneeddLink, "Default assignee link");
			function.enterOnlyData(searchfieldtxtbox, "Adam", "Adam");

			function.clickUsingwait(adambareeLink, "Adam Bar link");
			function.clickUsingJavascript(addTaskbutton, "Add Task button");
			WebElement collapsetaskLink=driver.findElement(By.xpath("//div[contains(@id,'category')][span[contains(text(),'Automation Onboarding Category "+date+"')]]"));
			function.clickUsingJavascript(collapsetaskLink, "Category Collapse Link");
			Thread.sleep(7000);
			WebElement addedTask=driver.findElement(By.xpath("//div/div[contains(text(),'Automation Onboarding TaskName "+date+"')]/../../div[contains(.,'Automation Onboarding Task Description "+date+"')]"));
			function.isElementPresent(addedTask, "Added Task Present");
			getScreenshot("1");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed", ExtentColor.RED));

			e.printStackTrace();
		}




	}

	public void createOffBoardingTask()
	{

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			function.clickUsingJavascript(offboardingLink, "Off Boarding Link");
			function.clickUsingJavascript(addcategoryLink, "Add Category Link");
			function.selectDropDownValue(tasktypedd, "Offboarding Task", "Offboarding Task");
			function.enterData(categoryNametxtbox, "Automation Offboarding Category "+date, "Automation Offboarding Category "+date);
			function.clickUsingJavascript(savebutton, "Save button");


			WebElement addmaintasksLink=driver.findElement(By.xpath("//div[span[contains(text(),'Automation Offboarding Category "+date+"')]]/span/a[contains(text(),'+ Add Task')]"));
			function.clickUsingJavascript(addmaintasksLink, "Add Task button");

			function.enterData(taskNametxtbox, "Automation Offboarding TaskName "+date, "Automation Offboarding TaskName "+date);
			function.enterData(taskdescriptiontxtbox, "Automation Offboarding Task Description "+date, "Automation Offboarding Task Description"+date);
			function.clickUsingJavascript(asssignfilecb, "Assign File checkbox");
			function.clickUsingwait(defaultassigneeddLink, "Default assignee link");
			function.enterOnlyData(searchfieldtxtbox, "Adam", "Adam");
			function.clickUsingwait(adambareeLink, "Adam Bar link");
			function.clickUsingJavascript(addTaskbutton, "Add Task button");

			WebElement collapsetaskLink=driver.findElement(By.xpath("//div[contains(@id,'category')][span[contains(text(),'Automation Offboarding Category "+date+"')]]"));
			function.clickUsingJavascript(collapsetaskLink, "Category Collapse Link");
			Thread.sleep(7000);
			WebElement addedTask=driver.findElement(By.xpath("//div/div[contains(text(),'Automation Offboarding TaskName "+date+"')]/../../div[contains(.,'Automation Offboarding Task Description "+date+"')]"));
			function.isElementPresent(addedTask, "Added Task Present");
			getScreenshot("1");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed", ExtentColor.RED));

			e.printStackTrace();
		}


	}






	@FindBy(name="formDTOList[0].name")
	public WebElement documentNametxtbox;


	@FindBy(name="formDTOList[0].description")
	public WebElement documentDescriptiontxtbox;


	@FindBy(xpath = "//input[@name='formDTOList[0].pdfTemplateStream']")
	public WebElement uploadFilebrowserLink;



	@FindBy(xpath = "//button[contains(text(),'Upload')]")
	public WebElement uploadbutton;

	@FindBy(xpath = "//button[contains(text(),'Mark Complete')]")
	public WebElement markcompletebutton;

	@FindBy(xpath = "//a[contains(text(),'Completed')]")
	public WebElement completedtab;


	@FindBy(xpath = "//a[contains(text(),'Pending')]")
	public WebElement pendingtab;

	@FindBy(xpath = "//button[contains(@ng-click,'COMPLETED')]/label[@for='searchForTask']")
	public WebElement searchforTaskarrow;


	@FindBy(id="searchForTask")
	public WebElement searchfortasktxtbox;
	
	@FindBy(id="searchForNDC")
	public WebElement searchforongoingtasktxtbox;

	@FindBy(xpath = "//p[contains(.,'task')]/a[contains(text(),'here')]")
	public WebElement hereLink;

	@FindBy(xpath = "//button[contains(@ng-click,'search')]/label[@for='searchForNDC']")
	public WebElement searchforongoingcategoryarrow;


	public void uploaddoumentAndCompleteFile()
	{

		try {
			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\uziologo.png";
			function.clickUsingJavascript(hereLink, "Here Link");

			
			WebElement uploadongoingdocumentLink=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Offboarding TaskName "+date+"')]]/div/a[contains(text(),'Upload Document')]"));

			function.clickUsingJavascript(uploadongoingdocumentLink, "Upload Document Link");
			function.enterData(documentNametxtbox, "Automation Upload Document Name "+date+"", "");
			function.enterData(documentDescriptiontxtbox, "Automation Upload Description Name "+date+"", "");
			uploadFilebrowserLink.sendKeys(path);
			function.clickUsingJavascript(uploadbutton, "Upload button");
			function.clickUsingJavascript(markcompletebutton, "Mark Complete button");
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(completedtab, "Completed Tab");
			function.clickUsingJavascript(searchforTaskarrow, "Search for Task Arrow");
			function.enterAndPressEnterUsingAction(searchfortasktxtbox, "Automation Offboarding TaskName "+date+"", "Automation Ongoing TaskName "+date+"");
			Thread.sleep(5000);
			function.scrollDown();
			WebElement searchTask=driver.findElement(By.xpath("(//div[//div[contains(text(),'Adam')]][div[contains(text(),'Automation Offboarding TaskName "+date+"')]]/..)/div/div/span[contains(text(),'Completed')]"));
			function.isElementPresent(searchTask, "Automation Offboarding TaskName "+date+" with Completed status ");
			getScreenshot("1");
			Thread.sleep(5000);
			function.clickUsingJavascript(pendingtab, "Pending Tab");

			WebElement uploadonboardingdocumentLink=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Onboarding TaskName "+date+"')]]/div/a[contains(text(),'Upload Document')]"));
			function.clickUsingJavascript(uploadonboardingdocumentLink, "Upload Document Link");
			function.enterData(documentNametxtbox, "Automation Upload Document Name "+date+"", "");
			function.enterData(documentDescriptiontxtbox, "Automation Upload Description Name "+date+"", "");
			uploadFilebrowserLink.sendKeys(path);
			function.clickUsingJavascript(uploadbutton, "Upload button");
			Thread.sleep(7000);
			WebElement onbardingcompletebutton=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Onboarding TaskName "+date+"')]]/following-sibling::div//button[contains(text(),'Mark Complete')]"));
			
			function.clickUsingJavascript(onbardingcompletebutton, "Mark Complete button");
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(completedtab, "Completed Tab");
			function.clickUsingJavascript(searchforTaskarrow, "Search for Task Arrow");
			function.enterAndPressEnterUsingAction(searchfortasktxtbox, "Automation Onboarding TaskName "+date+"", "Automation Onboarding TaskName "+date+"");
			Thread.sleep(5000);
			function.scrollDown();
			WebElement searchonboardingTask=driver.findElement(By.xpath("(//div[//div[contains(text(),'Adam')]][div[contains(text(),'Automation Onboarding TaskName "+date+"')]]/..)/div/div/span[contains(text(),'Completed')]"));
			function.isElementPresent(searchonboardingTask, "Automation Onboarding TaskName "+date+" with Completed status ");
			getScreenshot("1");
			Thread.sleep(5000);
			function.clickUsingJavascript(pendingtab, "Pending Tab");

			WebElement uploadoffboardingdocumentLink=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Ongoing TaskName "+date+"')]]/div/a[contains(text(),'Upload Document')]"));

			function.clickUsingJavascript(uploadoffboardingdocumentLink, "Upload Document Link");
			function.enterData(documentNametxtbox, "Automation Upload Document Name "+date+"", "");
			function.enterData(documentDescriptiontxtbox, "Automation Upload Description Name "+date+"", "");
			uploadFilebrowserLink.sendKeys(path);
			function.clickUsingJavascript(uploadbutton, "Upload button");
			Thread.sleep(7000);
			WebElement offbardingcompletebutton=driver.findElement(By.xpath("//div[div[contains(text(),'Automation Ongoing TaskName "+date+"')]]/following-sibling::div//button[contains(text(),'Mark Complete')]"));

			function.clickUsingJavascript(offbardingcompletebutton, "Mark Complete button");
			function.clickUsingJavascript(savebutton, "Save button");
			function.clickUsingJavascript(completedtab, "Completed Tab");
			function.clickUsingJavascript(searchforTaskarrow, "Search for Task Arrow");
			function.enterAndPressEnterUsingAction(searchfortasktxtbox, "Automation Ongoing TaskName "+date+"", "Automation Ongoing TaskName "+date+"");
			Thread.sleep(5000);
			function.scrollDown();
			WebElement searchoffboardingTask=driver.findElement(By.xpath("(//div[//div[contains(text(),'Adam')]][div[contains(text(),'Automation Ongoing TaskName "+date+"')]]/..)/div/div/span[contains(text(),'Completed')]"));
			function.isElementPresent(searchoffboardingTask, "Automation Offboarding TaskName "+date+" with Completed status ");
			getScreenshot("1");

		} catch (Exception e) {

			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed", ExtentColor.RED));

			e.printStackTrace();
		}


	}

	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Adam Bar')]")
	public WebElement adambarLink;

	@FindBy(xpath = "//a[contains(text(),'Tasks')]")
	public WebElement tasksTab;

	@FindBy(xpath = "//span[contains(text(),'Onboarding Tasks')]")
	public WebElement onboardingtasksLink;

	@FindBy(xpath = "//span[contains(text(),'Offboarding Tasks')]")
	public WebElement offboardingtasksLink;

	@FindBy(xpath = "//button[contains(text(),'Assign Onboarding Tasks')]")
	public WebElement assignOnbaordingTasksLink;

	@FindBy(xpath = "//button[contains(text(),'Assign Offboarding Tasks')]")
	public WebElement assignOffbaordingTasksLink;

	@FindBy(xpath = "(//input[contains(@name,'Date')][@ng-model='task.dueDate'])[2]")
	public WebElement duedatetasktxtbox;

	@FindBy(xpath = "//button[contains(text(),'Assign')][@ng-click='assignTasks(assignTaskForm)']")
	public WebElement assigntasksbutton;


	public void assignOnBaordingAndOffBoadingTask()
	{

		try {

			String date=ApplicationCommonFunction.getcurrentDatewithMonthName();
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			function.clickUsingJavascript(adambarLink, "Adam Bar Link");
			function.clickUsingJavascript(tasksTab, "Tasks Tab");
			WebElement ongoingTaskLink=driver.findElement(By.xpath("//span[contains(text(),'Automation Ongoing Category "+date+"')]"));
			function.isElementPresent(ongoingTaskLink, "Automation Ongoing Category "+date+"");
			function.clickUsingJavascript(onboardingtasksLink, "OnBoarding Side Menu Link"); 
			function.clickUsingJavascript(assignOnbaordingTasksLink, "Assign OnBoarding Task"); 

			WebElement onboardingTaskNameLink=driver.findElement(By.xpath("//span[contains(text(),'Automation Onboarding Category "+date+"')]"));
			function.clickUsingJavascript(onboardingTaskNameLink, "Onboarding Task Name Link");

			WebElement onbardingtaskcb=driver.findElement(By.xpath("//tr[td/div[contains(text(),'Automation Onboarding TaskName "+date+"')]]/td/div/label"));
			function.clickUsingJavascript(onbardingtaskcb, "Onarding Task Name checkbox");
			String todayDate=ApplicationCommonFunction.getCurrentSystemDate();
			Thread.sleep(5000);
			
			
			WebElement duedate=driver.findElement(By.xpath("//tr/td[div[contains(text(),'Automation Onboarding TaskName "+date+"')]]/following-sibling::td//input"));
			
			duedate.click();
			function.enterOnlyData(duedate, todayDate, todayDate);
			function.clickUsingJavascript(assigntasksbutton, "Assign Tasks button");

			WebElement onboardingTaskLink=driver.findElement(By.xpath("//span[contains(text(),'Automation Onboarding Category "+date+"')]"));
			function.isElementPresent(onboardingTaskLink, "Automation OnBoarding Category "+date+"");
			getScreenshot("1");
			function.clickUsingJavascript(offboardingtasksLink, "OffBoarding Side Menu Link"); 

			function.clickUsingJavascript(assignOffbaordingTasksLink, "Assign OffBoarding Task"); 

			WebElement offboardingTaskNameLink=driver.findElement(By.xpath("//span[contains(text(),'Automation Offboarding Category "+date+"')]"));
			function.clickUsingJavascript(offboardingTaskNameLink, "Offboarding Task Name Link");

			WebElement offbardingtaskcb=driver.findElement(By.xpath("//tr[td/div[contains(text(),'Automation Offboarding TaskName "+date+"')]]/td/div/label"));
			function.clickUsingJavascript(offbardingtaskcb, "Offboarding Task Name checkbox");
			
			WebElement duedateoffboarding=driver.findElement(By.xpath("//tr/td[div[contains(text(),'Automation Offboarding TaskName "+date+"')]]/following-sibling::td//input"));

			duedateoffboarding.click();
			function.enterOnlyData(duedateoffboarding, todayDate, todayDate);
			function.clickUsingJavascript(assigntasksbutton, "Assign Tasks button");

			WebElement offboardingTaskLink=driver.findElement(By.xpath("//span[contains(text(),'Automation Offboarding Category "+date+"')]"));
			function.isElementPresent(offboardingTaskLink, "Automation OffBoarding Category "+date+"");

			getScreenshot("1");
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed", ExtentColor.RED));
			e.printStackTrace();

		}






	}












}
