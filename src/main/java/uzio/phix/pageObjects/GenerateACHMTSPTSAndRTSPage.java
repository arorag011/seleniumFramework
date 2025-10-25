package uzio.phix.pageObjects;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class GenerateACHMTSPTSAndRTSPage extends BaseTestClass {



	@FindBy(xpath = "//div[contains(text(),'Payroll Management')]")
	public WebElement payrollmanagementLink;


	@FindBy(xpath = "(//button[contains(@ng-click,'search')]/label/span[2])[1]")
	public WebElement searchimageLink;



	@FindBy(xpath = "(//input[contains(@id,'search')])[1]")
	public WebElement searchtxtbox;

	@FindBy(xpath = "(//label[contains(@id,'selectAllHeader')])[1]")
	public WebElement selectallcb;


	@FindBy(xpath = "(//button[contains(.,'Generate ACH File')])[1]")
	public WebElement generateachfile;


	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement yesbutton;


	@FindBy(xpath = "//a[contains(.,'Generated Files')]")
	public WebElement generatedfileslink;


	@FindBy(xpath = "(//button[contains(@ng-click,'search')]/label/span[2])[2]")
	public WebElement searchgeneratedfiles;

	@FindBy(xpath = "(//button[contains(@ng-click,'search')]/label/span[2])[1]")
	public WebElement search1generatedfiles;

	@FindBy(xpath = "(//input[contains(@id,'search')])[2]")
	public WebElement search2txtbox;

	@FindBy(xpath = "(//input[contains(@id,'search')])[1]")
	public WebElement search3txtbox;


	@FindBy(xpath = "//a[contains(.,'Master Tax')]")
	public WebElement mastertaxlink;

	@FindBy(xpath = "//a[contains(.,'PTS File')]")
	public WebElement ptsfilelink;

	@FindBy(xpath = "//button[contains(.,'Create PTS File')]")
	public WebElement createPTSfilebutton;

	@FindBy(xpath = "//a[contains(.,'MTS File')]")
	public WebElement mtsfilelink;

	@FindBy(xpath = "//select[@id='calendarYear']/following-sibling::span/span[1]")
	public WebElement calendayyeararrowlink;

	@FindBy(xpath = "//select[@id='month']/following-sibling::span/span[1]")
	public WebElement selectmontharrowlink;

	@FindBy(xpath = "//select[@id='selectEmployers']/following-sibling::div/button/div")
	public WebElement searchemployeruparrowlink;

	@FindBy(xpath = "//div[@class='ms-search']/input")
	public WebElement searchemployertxtbox;

	@FindBy(xpath = "//select[@id='selectEmployers']/following-sibling::div/button/div")
	public WebElement searchemployerdownarrowlink;

	@FindBy(xpath = "//button[contains(.,'Create MTS File')]")
	public WebElement createmtsfilebutton;


	@FindBy(xpath = "//a[contains(.,'RTS')]")
	public WebElement rtslink;

	@FindBy(xpath = "//select[@id='qtr']/following-sibling::span/span[1]")
	public WebElement qtrarrowLink;

	@FindBy(xpath = "//button[contains(.,'RTS File')]")
	public WebElement createRTSfilebutton;

	ApplicationCommonFunction function=new ApplicationCommonFunction();		
	public void generateACHFile(String clientName)
	{


		try {

			function.clickUsingJavascript(payrollmanagementLink, "Payroll Management Link");
			function.clickUsingJavascript(searchimageLink, "search image Link");
			function.enterAndPressEnterUsingAction(searchtxtbox, clientName,"client name searched ");
			function.clickUsingJavascript(selectallcb, "deslect All checkbox");
			WebElement employercb=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+clientName+"')]]/td/div/label)[1]"));
			function.clickUsingJavascript(employercb, "selected check box for employer");
			function.clickUsingJavascript(generateachfile, "Generated ACH file link");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(9000);
			function.clickUsingJavascript(generatedfileslink, "Generated files Link");

			function.clickUsingJavascript(search1generatedfiles, "search arrow link");
			Thread.sleep(7000);
			function.enterAndPressEnterUsingAction(search3txtbox, clientName,"client name searched ");
			Thread.sleep(9000);
			getScreenshot("ACH");
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement searchedemployer=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+clientName+"')]][td[contains(.,'"+date+"')]]/td/a)[1]"));
			function.isElementPresent(searchedemployer, "serached employer sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on ACH file link");
			Thread.sleep(10000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "ACH");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			if(downloadFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated ACH file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate ACH file ", ExtentColor.RED));


			}

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download ACH file ", ExtentColor.RED));
			e.printStackTrace();
		}


	}


	public void generateAndValidateACHFileForZOHO(String clientName)
	{


		try {

			function.clickUsingJavascript(payrollmanagementLink, "Payroll Management Link");
			Thread.sleep(15000);
			function.clickUsingJavascript(searchimageLink, "search image Link");
			function.enterAndPressEnterUsingAction(searchtxtbox, clientName,"client name searched ");
			function.clickUsingJavascript(selectallcb, "deslect All checkbox");
			WebElement employercb=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+clientName+"')]]/td/div/label)[1]"));
			function.clickUsingJavascript(employercb, "selected check box for employer");
			function.clickUsingJavascript(generateachfile, "Generated ACH file link");
			function.clickUsingJavascript(yesbutton, "Yes button");
			Thread.sleep(9000);
			function.clickUsingJavascript(generatedfileslink, "Generated files Link");
			function.clickUsingJavascript(search1generatedfiles, "search arrow link");
			Thread.sleep(7000);
			function.enterAndPressEnterUsingAction(search3txtbox, clientName,"client name searched ");
			Thread.sleep(9000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement searchedemployer=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+clientName+"')]][td[contains(.,'"+date+"')]]/td/a)[1]"));
			function.isElementPresent(searchedemployer, "serached employer sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on ACH file link");
			Thread.sleep(10000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "ACH");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
			String expectedFileFullPath=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\ACH.txt";
			String actualdata=function.readTextFiles(downloadFileFullPath);
			String expectedData=function.readTextFiles(expectedFileFullPath);

			if(actualdata.equals(expectedData))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated ACH file "+actualdata+" == and expected "+expectedData, ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate ACH file from "+actualdata+" and expected data "+expectedData, ExtentColor.RED));


			}

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void ptsgeneratedFiles(String clientName)
	{

		try {



			function.clickUsingJavascript(mastertaxlink, "Master Tax Link");
			function.clickUsingJavascript(ptsfilelink, "PTS file link");
			function.clickUsingJavascript(searchimageLink, "search image Link");
			function.enterAndPressEnterUsingAction(searchtxtbox, clientName,"client name searched ");
			function.clickUsingJavascript(selectallcb, "deslect All checkbox");
			WebElement employercb=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+clientName+"')]]/td/div/label)[1]"));
			function.clickUsingJavascript(employercb, "selected check box for employer");
			function.clickUsingJavascript(createPTSfilebutton, "create PTS file link");

			function.clickUsingJavascript(generatedfileslink, "Generated files Link");

			function.clickUsingJavascript(searchimageLink, "search image Link");
			Thread.sleep(5000);
			function.enterAndPressEnterUsingAction(searchtxtbox, clientName,"client name searched ");
			Thread.sleep(7000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			getScreenshot("PTS");
			WebElement searchedemployer=driver.findElement(By.xpath("//tr[td[contains(text(),'PTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+clientName+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(searchedemployer, "validated PTS file sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on PTS file three dot link");
			Thread.sleep(10000);
			WebElement downloadfileLink=driver.findElement(By.xpath("//tr[td[contains(text(),'PTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+clientName+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Download File')]"));
			function.clickUsingJavascript(downloadfileLink, "download file link");
			Thread.sleep(7000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "PTS");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			if(downloadFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated PTS file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate PTS file ", ExtentColor.RED));


			}

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download PTS file ", ExtentColor.RED));

			e.printStackTrace();
		}


	}


	public void generateptsAndValidatesFiles(String clientName)
	{

		try {



			function.clickUsingJavascript(mastertaxlink, "Master Tax Link");
			function.clickUsingJavascript(ptsfilelink, "PTS file link");
			function.clickUsingJavascript(searchimageLink, "search image Link");
			function.enterAndPressEnterUsingAction(searchtxtbox, clientName,"client name searched ");
			function.clickUsingJavascript(selectallcb, "deslect All checkbox");
			WebElement employercb=driver.findElement(By.xpath("(//tr[td[contains(text(),'"+clientName+"')]]/td/div/label)[1]"));
			function.clickUsingJavascript(employercb, "selected check box for employer");
			function.clickUsingJavascript(createPTSfilebutton, "create PTS file link");

			function.clickUsingJavascript(generatedfileslink, "Generated files Link");

			function.clickUsingJavascript(searchimageLink, "search image Link");
			Thread.sleep(5000);
			function.enterAndPressEnterUsingAction(searchtxtbox, clientName,"client name searched ");
			Thread.sleep(7000);
			WebElement searchedemployer=driver.findElement(By.xpath("//tr[td[contains(text(),'PTS')]][td[contains(text(),'"+clientName+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(searchedemployer, "validated PTS file sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on PTS file three dot link");
			Thread.sleep(10000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement downloadfileLink=driver.findElement(By.xpath("//tr[td[contains(text(),'PTS')]][td[contains(text(),'"+clientName+"')]][td[contains(text(),'Completed')]][td[contains(.,'"+date+"')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Download File')]"));
			function.clickUsingJavascript(downloadfileLink, "download file link");
			Thread.sleep(7000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "PTS");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			String expectedFileFullPath=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\PTS.txt";
			String actualdata=function.readTextFiles(downloadFileFullPath);
			String expectedData=function.readTextFiles(expectedFileFullPath);

			if(actualdata.equals(expectedData))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated PTS file "+actualdata+" == and expected "+expectedData, ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate PTS file from "+actualdata+" and expected data "+expectedData, ExtentColor.RED));


			}
		} catch (Exception e) {
			e.printStackTrace();
		}


	}






	public void generateMTSfile(String client)
	{

		try {


			function.clickUsingJavascript(mtsfilelink, "MTS file Link");
			Thread.sleep(12000);
			function.clickUsingJavascript(calendayyeararrowlink, "Calendar Year arrow link");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("//li/div[contains(text(),'"+year+"')]"));
			function.clickUsingwait(yearelement, ""+year+" selected ");
			String month=function.getcurrentMonth().toLowerCase();
			month= month.substring(0,1).toUpperCase() + month.substring(1).toLowerCase();

			function.clickUsingJavascript(selectmontharrowlink, "month arrow link");
			WebElement monthelement=driver.findElement(By.xpath("//li/div[contains(text(),'"+month+"')]"));
			function.clickUsingwait(monthelement, ""+month+" selected");

			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.enterDataUsingwait(searchemployertxtbox, client,""+client+" name searched");
			WebElement employercb=driver.findElement(By.xpath(" //label[@class='customCheckBox'][contains(.,'"+client+"')]"));
			function.clickUsingJavascript(employercb, " check box selected for "+client+"");
			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.clickUsingJavascript(createmtsfilebutton, "create MTS file button");


			function.clickUsingJavascript(generatedfileslink, "Generated files Link");

			function.clickUsingJavascript(searchimageLink, "search image Link");
			Thread.sleep(5000);
			function.enterAndPressEnterUsingAction(searchtxtbox, client,"client name searched ");
			Thread.sleep(12000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			getScreenshot("MTS");
			WebElement searchedemployer=driver.findElement(By.xpath("//tr[td[contains(text(),'MTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(searchedemployer, "validated MTS file sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on MTS file three dot link");

			WebElement downloadfileLink=driver.findElement(By.xpath("//tr[td[contains(text(),'MTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Download File')]"));
			function.clickUsingJavascript(downloadfileLink, "download file link");

			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "MTS");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			if(downloadFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated MTS file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate MTS file ", ExtentColor.RED));


			}


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download MTS file ", ExtentColor.RED));
			e.printStackTrace();
		}



	}



	public void generateRTSfile(String client)
	{

		try {

			function.clickUsingJavascript(rtslink, "RTS link");
			Thread.sleep(12000);
			function.clickUsingJavascript(calendayyeararrowlink, "Calendar Year arrow link");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("  //li/div[contains(text(),'"+year+"')]"));
			function.clickUsingwait(yearelement, ""+year+" selected ");
			String month=function.getcurrentMonth().toLowerCase();
			month= month.substring(0,1).toUpperCase() + month.substring(1).toLowerCase();

			String quarter="";
			if(month.equals("January") || month.equals("February") || month.equals("March"))
			{

				quarter="Q1";
			}

			else if(month.equals("April") || month.equals("May") || month.equals("June"))
			{
				quarter="Q2";
			}

			else if(month.equals("July") || month.equals("August") || month.equals("September"))
			{

				quarter="Q3";
			}

			else if(month.equals("October") || month.equals("November") || month.equals("December"))
			{
				quarter="Q4";	
			}
			function.clickUsingJavascript(qtrarrowLink, "Quarter arrow link");
			WebElement quarterelement=driver.findElement(By.xpath("  //li/div[contains(text(),'"+quarter+"')]"));
			function.clickUsingwait(quarterelement, ""+quarter+" selected");

			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.enterDataUsingwait(searchemployertxtbox, client,""+client+" name searched");
			WebElement employercb=driver.findElement(By.xpath(" //label[@class='customCheckBox'][contains(.,'"+client+"')]"));
			function.clickUsingJavascript(employercb, " check box selected for "+client+"");
			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.clickUsingJavascript(createRTSfilebutton, "create RTS file button");


			function.clickUsingJavascript(generatedfileslink, "Generated files Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(searchimageLink, "search image Link");
			Thread.sleep(5000);
			function.enterAndPressEnterUsingAction(searchtxtbox, client,"client name searched ");
			Thread.sleep(10000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			getScreenshot("RTS");
			WebElement searchedemployer=driver.findElement(By.xpath("//tr[td[contains(text(),'RTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(searchedemployer, "validated RTS file sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on RTS file three dot link");

			WebElement downloadfileLink=driver.findElement(By.xpath("//tr[td[contains(text(),'RTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Download File')]"));
			function.clickUsingJavascript(downloadfileLink, "download file link");
			Thread.sleep(9000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "MTS");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			if(downloadFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated RTS file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate RTS file ", ExtentColor.RED));


			}

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download RTS file ", ExtentColor.RED));

			e.printStackTrace();
		}

	}


	public void generateRTSAndValidatefile(String client)
	{

		try {

			function.clickUsingJavascript(rtslink, "RTS link");
			Thread.sleep(12000);
			function.clickUsingJavascript(calendayyeararrowlink, "Calendar Year arrow link");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("  //li/div[contains(text(),'"+year+"')]"));
			function.clickUsingwait(yearelement, ""+year+" selected ");
			String month=function.getcurrentMonth().toLowerCase();
			month= month.substring(0,1).toUpperCase() + month.substring(1).toLowerCase();

			String quarter="";
			if(month.equals("January") || month.equals("February") || month.equals("March"))
			{

				quarter="Q1";
			}

			else if(month.equals("April") || month.equals("May") || month.equals("June"))
			{
				quarter="Q2";
			}

			else if(month.equals("July") || month.equals("August") || month.equals("September"))
			{

				quarter="Q3";
			}

			else if(month.equals("October") || month.equals("November") || month.equals("December"))
			{
				quarter="Q4";	
			}
			function.clickUsingJavascript(qtrarrowLink, "Quarter arrow link");
			WebElement quarterelement=driver.findElement(By.xpath("  //li/div[contains(text(),'"+quarter+"')]"));
			function.clickUsingwait(quarterelement, ""+quarter+" selected");

			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.enterDataUsingwait(searchemployertxtbox, client,""+client+" name searched");
			WebElement employercb=driver.findElement(By.xpath(" //label[@class='customCheckBox'][contains(.,'"+client+"')]"));
			function.clickUsingJavascript(employercb, " check box selected for "+client+"");
			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.clickUsingJavascript(createRTSfilebutton, "create RTS file button");


			function.clickUsingJavascript(generatedfileslink, "Generated files Link");
			Thread.sleep(7000);
			function.clickUsingJavascript(searchimageLink, "search image Link");
			Thread.sleep(5000);
			function.enterAndPressEnterUsingAction(searchtxtbox, client,"client name searched ");
			Thread.sleep(10000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			WebElement searchedemployer=driver.findElement(By.xpath("//tr[td[contains(text(),'RTS')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(searchedemployer, "validated RTS file sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on RTS file three dot link");

			WebElement downloadfileLink=driver.findElement(By.xpath("//tr[td[contains(text(),'RTS')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Download File')]"));
			function.clickUsingJavascript(downloadfileLink, "download file link");
			Thread.sleep(9000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "MTS");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;
			String expectedFileFullPath=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\RTS.txt";
			String actualdata=function.readTextFiles(downloadFileFullPath);
			String expectedData=function.readTextFiles(expectedFileFullPath);

			if(actualdata.equals(expectedData))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated RTS file "+actualdata+" == and expected "+expectedData, ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate RTS file from "+actualdata+" and expected data "+expectedData, ExtentColor.RED));


			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	@FindBy(xpath = "//a[contains(.,'W-2 File')]")
	public WebElement w2filelink;


	@FindBy(xpath = "//button[contains(.,'W-2 File')]")
	public WebElement createw2filebutton;




	public void generatew2file(String client)
	{

		try {

			function.clickUsingJavascript(w2filelink, "W2 file link");
			Thread.sleep(12000);
			function.clickUsingJavascript(calendayyeararrowlink, "Calendar Year arrow link");
			int year=function.getcurrentYear();
			WebElement yearelement=driver.findElement(By.xpath("//li/div[contains(text(),'"+year+"')]"));
			function.clickUsingwait(yearelement, ""+year+" selected ");

			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.enterDataUsingwait(searchemployertxtbox, client,""+client+" name searched");
			WebElement employercb=driver.findElement(By.xpath(" //label[@class='customCheckBox'][contains(.,'"+client+"')]"));
			function.clickUsingJavascript(employercb, " check box selected for "+client+"");
			function.clickUsingJavascript(searchemployeruparrowlink, "search employer arrow link");
			function.clickUsingJavascript(createw2filebutton, "create W2 file button");
			Thread.sleep(37000);

			function.clickUsingJavascript(generatedfileslink, "Generated files Link");

			function.clickUsingJavascript(searchimageLink, "search image Link");

			function.enterAndPressEnterUsingAction(searchtxtbox, client,"client name searched ");
			Thread.sleep(12000);
			String date=ApplicationCommonFunction.getCurrentSystemDate();
			getScreenshot("W2");
			WebElement searchedemployer=driver.findElement(By.xpath("//tr[td[contains(text(),'W2-File')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']"));
			function.isElementPresent(searchedemployer, "validated W2-File file sucessfully");
			function.clickUsingJavascript(searchedemployer, "clicked on W2-File file three dot link");

			WebElement downloadfileLink=driver.findElement(By.xpath("//tr[td[contains(text(),'W2-File')]][td[contains(.,'"+date+"')]][td[contains(text(),'"+client+"')]][td[contains(text(),'Completed')]]/td/div/button[@class='hc-three-dots']/following-sibling::ul/li/button[contains(text(),'Download File')]"));
			function.clickUsingJavascript(downloadfileLink, "download file link");
			Thread.sleep(12000);
			String path=System.getProperty("user.dir");
			String downloadedFile=function.readFileName(path+"\\downloadFolder", "W2");
			String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


			if(downloadFileFullPath.length()>0 )
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated W2-File file ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate W2-File file ", ExtentColor.RED));


			}

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to download W2 file ", ExtentColor.RED));

			e.printStackTrace();
		}

	}



	public String loginBasedOnEnv(String Enviornment)
	{
		String username="";

		try {


			Map<String, List<String>> maptestData=ExcelUtils.getMultipleRowsFromExcel("ACHMTSRTS", "LoginData");


			if(Enviornment.toLowerCase().equalsIgnoreCase("teamadmin"))

			{
				username=maptestData.get("teamadmin").get(0);
			}

			if(Enviornment.toLowerCase().equalsIgnoreCase("phix1301"))

			{
				username=maptestData.get("phix1301").get(0);
			}


			if(Enviornment.toLowerCase().equalsIgnoreCase("uat"))

			{
				username=maptestData.get("uat").get(0);
			}


		} catch (Exception e) {

			e.printStackTrace();
		}
		return username;

	}








}


