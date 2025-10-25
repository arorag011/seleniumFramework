package uzio.phix.utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;

import org.apache.commons.configuration.PropertiesConfiguration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;


public class ApplicationCommonFunction extends BaseTestClass{




	/**
	 * This method is used to generate 3 digit random Number.
	 * @return
	 */
	public int generateRandomNumber()
	{
		int number=0;
		try {

			number=	(int) (Math.random()*100000);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return number;

	}

	/**
	 * This method is used to generate 3 digit random Number.
	 * @return
	 */
	public int generateFourDigitRandomNumber()
	{
		int number=0;
		try {

			number=	(int) (Math.random()*10000);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return number;

	}

	/**
	 * This method is used to generate user with Random Number and modify UserName And Password @ Run Time
	 * @param Environment
	 */

	public void createUserDetailsAndUpdatePropertyFile(String Environment,int number)
	{

		try {

			if(Environment.trim().equalsIgnoreCase("Dev01")) {
				PropertiesConfiguration properties = new PropertiesConfiguration(root+"/src/main/resources/Environments/DEV01.properties");
				String employerUserName="uzioemployer"+number+"@mailinator.com";
				String employerPassword="Testing@123";
				properties.setProperty("EmployerUserName", employerUserName);
				properties.setProperty("EmployerPassword",employerPassword);
				properties.save();
				String url= Reusables.DevPropReader("URL", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("URl ==> "+url, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer UserName ==> "+employerUserName, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer Login Password ==> "+employerPassword, ExtentColor.GREEN));

			}else if(Environment.trim().equalsIgnoreCase("qa05")) {
				PropertiesConfiguration properties = new PropertiesConfiguration(root+"/src/main/resources/Environments/QA05.properties");
				String employerUserName="uzioemployer"+number+"@mailinator.com";
				String employerPassword="Testing@123";
				properties.setProperty("EmployerUserName", employerUserName);
				properties.setProperty("EmployerPassword",employerPassword);
				properties.save();
				String url= Reusables.DevPropReader("URL", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("URl ==> "+url, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer UserName ==> "+employerUserName, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer Login Password ==> "+employerPassword, ExtentColor.GREEN));

			}
			else if(Environment.trim().equalsIgnoreCase("UAT")) {
				PropertiesConfiguration properties = new PropertiesConfiguration(root+"/src/main/resources/Environments/UAT.properties");
				String employerUserName="uzioemployer"+number+"@mailinator.com";
				String employerPassword="Testing@123";
				properties.setProperty("EmployerUserName", employerUserName);
				properties.setProperty("EmployerPassword",employerPassword);
				properties.save();
				String url= Reusables.DevPropReader("URL", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("URl ==> "+url, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer UserName ==> "+employerUserName, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer Login Password ==> "+employerPassword, ExtentColor.GREEN));

			}


			else if(Environment.trim().equalsIgnoreCase("PHIX1301")) {
				PropertiesConfiguration properties = new PropertiesConfiguration(root+"/src/main/resources/Environments/PHIX1301.properties");
				String employerUserName="uzioemployer"+number+"@mailinator.com";
				String employerPassword="Testing@123";
				properties.setProperty("EmployerUserName", employerUserName);
				properties.setProperty("EmployerPassword",employerPassword);
				properties.save();
				String url= Reusables.DevPropReader("URL", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("URl ==> "+url, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer UserName ==> "+employerUserName, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer Login Password ==> "+employerPassword, ExtentColor.GREEN));

			}
			else if(Environment.trim().equalsIgnoreCase("teamadmin")) {
				PropertiesConfiguration properties = new PropertiesConfiguration(root+"/src/main/resources/Environments/TeamAdmin.properties");
				String employerUserName="uzioemployer"+number+"@mailinator.com";
				String employerPassword="Testing@123";
				properties.setProperty("EmployerUserName", employerUserName);
				properties.setProperty("EmployerPassword",employerPassword);
				properties.save();
				String url= Reusables.DevPropReader("URL", Environment);
				childTest.log(Status.PASS, MarkupHelper.createLabel("URl ==> "+url, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer UserName ==> "+employerUserName, ExtentColor.GREEN));
				childTest.log(Status.PASS, MarkupHelper.createLabel("Employer Login Password ==> "+employerPassword, ExtentColor.GREEN));

			}

		} catch (Exception e) {

		}


	}

	/**
	 * Purpose : Its used to click on Any element using click method
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==> indicate in which Element you are performing Action i.e(Back button)
	 */

	public void clickUsingwait(WebElement element,String data)
	{
		try {


			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.click();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+data, ExtentColor.GREEN));
			ApplicationCommonFunction.waitForElement(1);

		} catch (Exception e) {
			getScreenshot("1");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+data, ExtentColor.RED));
			e.printStackTrace();

		}

	}

	/**
	 * Purpose : Its used to click on Any element using Action class
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==> indicate in which Element you are performing Action i.e(Back button)
	 */

	public void clickUsingAction(WebElement element,String data)
	{
		try {

			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			Actions action=new Actions(driver);
			action.moveToElement(element).click(element).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+data, ExtentColor.GREEN));

		} catch (Exception e) {
			getScreenshot("1");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+data, ExtentColor.RED));
			e.printStackTrace();

		}

	}
	public void clickandMoveUsingAction(WebElement element,String data)
	{
		try {

			Actions action=new Actions(driver);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
			action.moveToElement(element).sendKeys(Keys.ENTER).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+data, ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+data, ExtentColor.RED));

			e.printStackTrace();

		}

	}
	/**
	 * Purpose : Its used to click on Any element using Action class
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==>
	 */

	public void clickUsingEnterKey(WebElement element,String data)
	{
		try {

			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			Actions action=new Actions(driver);
			action.moveToElement(element).sendKeys(Keys.ENTER).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+data, ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+data, ExtentColor.RED));
			getScreenshot("1");
			e.printStackTrace();

		}

	}
	/**
	 * 
	 * @param element
	 * @param data
	 */
	public void moveToelementAndclickUsingAction(WebElement moveelement,WebElement clickelement,String data)
	{
		try {


			Actions action=new Actions(driver);
			action.moveToElement(moveelement).build().perform();
			action.moveToElement(moveelement).click(clickelement).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+data, ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+data, ExtentColor.RED));

			e.printStackTrace();

		}

	}

	/**
	 * Purpose : Its used to move cursor on any element
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==> indicate in which Element you are performing Action i.e(Back button)
	 */

	public void moveToElement(WebElement element,String data)
	{
		try {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			Actions action=new Actions(driver);
			action.moveToElement(element).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Moved on "+data, ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Move on "+data, ExtentColor.RED));

			e.printStackTrace();

		}

	}

	/**
	 * Purpose : Its used to move cursor on any element
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==> indicate in which Element you are performing Action i.e(Back button)
	 */

	public void moveToElementbyreset(WebElement element,String data)
	{
		try {
			Actions action=new Actions(driver);
			action.moveByOffset(0, 0).moveToElement(element).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Moved on "+data, ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Move on "+data, ExtentColor.RED));

			e.printStackTrace();

		}

	}
	/**
	 * Scroll the page till element
	 * @param element
	 * @param data
	 */

	public void scrollIntoElement(WebElement element,String data)
	{
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView();", element);

		} catch (Exception e) {
			e.printStackTrace();
		}


	}



	public void scrollDown()
	{

		try {
			((JavascriptExecutor) driver).executeScript("window.scrollBy(0,250)", "");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Purpose : Its used to enter Data And Press enter button
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==> indicate in which Element you are performing Action i.e(Back button)
	 */

	public void  enterAndPressEnterUsingAction(WebElement element,String data,String message)
	{

		try {
			Actions action=new Actions(driver);
			ApplicationCommonFunction.waitForElement(5);
			action.moveToElement(element).click(element).sendKeys(data).build().perform();
			ApplicationCommonFunction.waitForElement(5);
			action.moveToElement(element).click(element).sendKeys(Keys.ENTER).build().perform();
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+message, ExtentColor.GREEN));

		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+message, ExtentColor.RED));
			getScreenshot("1");
			e.printStackTrace();

		}

	}

	public void  enterDataAndPressEnterkey(WebElement element,String data,String message)
	{
		try {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			Actions action=new Actions(driver);
			action.moveToElement(element).click(element).sendKeys(data).sendKeys(Keys.ENTER).build().perform();
			ApplicationCommonFunction.waitForElement(7);
			action.sendKeys(Keys.ENTER).build().perform();
			ApplicationCommonFunction.waitForElement(2);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+message, ExtentColor.GREEN));

		} catch (Exception e) {
			getScreenshot("1");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+message, ExtentColor.RED));

			e.printStackTrace();

		}

	}

	/**
	 * Purpose : Its used to click on Any element using JavascriptExecutor interface
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data ==> indicate in which Element you are performing Action i.e(Back button)
	 */

	public void clickUsingJavascript(WebElement element,String data)
	{
		try {

			ApplicationCommonFunction.waitForElement(3);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			((JavascriptExecutor)driver).executeScript("arguments[0].click()", element);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on "+data, ExtentColor.GREEN));
			ApplicationCommonFunction.waitForElement(1);

		} catch (Exception e) {
			getScreenshot("1");
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To click on "+data, ExtentColor.RED));

			e.printStackTrace();

		}

	}


	/**
	 * Purpose: This method is used to enter data with click and clear both Action.
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data is the value that's you want to enter
	 * @param message  indicate in which Element you are performing Action i.e(date textbox)
	 */

	public void enterDataUsingwait(WebElement element,String data,String message)
	{
		try {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
			element.click();
			ApplicationCommonFunction.waitForElement(1);
			element.sendKeys(data);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Entered data for "+message+" and Value "+data, ExtentColor.GREEN));


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To enter data for "+message+" "+data, ExtentColor.RED));
			getScreenshot("1");
			e.printStackTrace();

		}

	}

	/**
	 * Purpose: This method is used to enter data with clear  Action.
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data is the value that's you want to enter
	 * @param message  indicate in which Element you are performing Action i.e(date textbox)
	 */

	public void enterData(WebElement element,String data,String message)
	{
		try {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
			ApplicationCommonFunction.waitForElement(1);
			element.sendKeys(data);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Entered data for "+message+" and Value "+data, ExtentColor.GREEN));


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To enter data for "+message+" "+data, ExtentColor.RED));
			getScreenshot("1");
			e.printStackTrace();

		}

	}

	/**
	 * Purpose: This method is used to enter data.
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data is the value that's you want to enter
	 * @param message  indicate in which Element you are performing Action i.e(date textbox)
	 */

	public void enterOnlyData(WebElement element,String data,String message)
	{
		try {
			element.sendKeys(data);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Entered data for "+message+" and Value "+data, ExtentColor.GREEN));


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To enter data for "+message+" "+data, ExtentColor.RED));
			getScreenshot("1");
			e.printStackTrace();

		}

	}

	/**
	 * Purpose: This method is used to enter data.
	 * @author Anil
	 * @param element is the webElement where you have to perform Action
	 * @param data is the value that's you want to enter
	 * @param message  indicate in which Element you are performing Action i.e(date textbox)
	 */

	public void enterDataWithClick(WebElement element,String data,String message)
	{
		try {
			element.click();
			element.sendKeys(data);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Entered data for "+message+" and Value "+data, ExtentColor.GREEN));


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To enter data for "+message+" "+data, ExtentColor.RED));
			getScreenshot("1");
			e.printStackTrace();

		}

	}

	/**
	 * Purpose: This method is used to select dropdown value
	 * @author Anil
	 * @param element  is the webElement where you have to perform Action
	 * @param data which i have to select from dropdown by visible dropdown value
	 * @param message indicate in which Element you are performing Action i.e(date textbox)
	 */

	public void selectDropDownValue(WebElement element,String data,String message)
	{

		try {

			Select select=new Select(element);
			select.selectByVisibleText(data);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Data Selected for drop down"+message+" and Value "+data, ExtentColor.GREEN));


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Not Able to select data for drop down"+message+" and Value "+data, ExtentColor.RED));

			e.printStackTrace();
		}
	}

	/**
	 * Purpose: This method is used to select dropdown value
	 * @author Anil
	 * @param element  is the webElement where you have to perform Action
	 * @param data which i have to select from dropdown by visible dropdown value
	 * @param message indicate in which Element you are performing Action i.e(date textbox)
	 */

	public void selectDropDownbyIndex(WebElement element,int index,String message)
	{

		try {
			ApplicationCommonFunction.waitForElement(5);
			Select select=new Select(element);
			select.selectByIndex(index);
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Data Selected for drop down"+message+" and Value "+index, ExtentColor.GREEN));


		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Not Able to select data for drop down"+message+" and Value "+index, ExtentColor.RED));

			e.printStackTrace();
		}
	}



	/**
	 * Purpose: THis method is used to change the date to forward 16 days.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */


	public  String changedDateForBiWeekly(String date) {
		String data="";
		try {

			String fulldata[]=date.split("/");
			System.out.println(fulldata[2]);

			int number=Integer.parseInt(fulldata[1]);
			int updatedday=number+16;
			int day=0;
			int month = 0;
			int year=0;
			String updatedmonthValue="";
			String updateddayValue="";

			LocalDate currentdate = LocalDate.now();
			Month currentMonth = currentdate.getMonth();

			if(currentMonth.toString().equals("DECEMBER")) {

				if(updatedday>30)
				{

					day=updatedday-30+1;
					month=1;
					year=Integer.parseInt(fulldata[2].trim())+1;

				}
				else if(updatedday<=30) 
				{
					day=updatedday;
					month=Integer.parseInt(fulldata[0]);
					year=Integer.parseInt(fulldata[2].trim());
				}
			}
			else if(currentMonth.toString().equals("FEBRUARY"))
			{
				if(updatedday>=28)
				{

					day=updatedday-28+1;
					month=Integer.parseInt(fulldata[0])+1;
					year=Integer.parseInt(fulldata[2].trim());

				}
				else if(updatedday<28) 
				{
					day=updatedday;
					month=Integer.parseInt(fulldata[0]);
					year=Integer.parseInt(fulldata[2].trim());
				}

			}

			else
			{

				if(updatedday>30)
				{

					day=updatedday-30+1;
					month=Integer.parseInt(fulldata[0])+1;
					if(month>12)
					{
						month= month-12;
						year=Integer.valueOf(fulldata[2].trim())+1;
					}
					else
					{
						year=Integer.valueOf(fulldata[2].trim());
					}

				}
				else if(updatedday<=30) 
				{
					month=Integer.parseInt(fulldata[0]);
					if(month==2)
					{
						day=25; 
					}
					else
					{
						day=updatedday;
					}
					year=Integer.parseInt(fulldata[2].trim());
				}


			}
			if(month<10)
			{
				updatedmonthValue="0"+String.valueOf(month);
			}
			else
			{
				updatedmonthValue=String.valueOf(month);
			}
			if(day<10)
			{
				updateddayValue="0"+String.valueOf(day);
			}
			else
			{
				updateddayValue=String.valueOf(day);
			}
			System.out.println(month+" ==>"+day+" ==> "+year);
			data=updatedmonthValue+"/"+updateddayValue+"/"+String.valueOf(year);
			System.out.println("==> "+data);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}





	/**
	 * Purpose: THis method is used to change the date to forward 6 month.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */



	public String changeDateSixMonthBack(String inputDate)
	{
		String maindate="";
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			LocalDate givenDate = LocalDate.parse(inputDate, formatter);

			// Subtract 6 months from the given date
			LocalDate sixMonthsBack = givenDate.minus(6, ChronoUnit.MONTHS);

			// Format the result back to the same pattern
			maindate = sixMonthsBack.format(formatter);

			System.out.println("Given Date: " + inputDate);
			System.out.println("Date 6 Months Back: " + maindate);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return maindate;


	}
	/**
	 * Purpose: THis method is used to change the date to backward 6 month.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */
	public String changeDateSixMonthForward(String inputDate)
	{
		String maindate="";
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			LocalDate date = LocalDate.parse(inputDate, formatter);

			// Add 6 months to the date
			LocalDate sixMonthsForward = date.plusMonths(6);

			// Format the resulting date back to MM/dd/yyyy
			maindate = sixMonthsForward.format(formatter);

			// Print the result
			System.out.println("Original Date: " + inputDate);
			System.out.println("Date After 6 Months: " + maindate);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return maindate;



	}


	/**
	 * Purpose: THis method is used to change the date to backward 1 days.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */

	public String changedDate1DayBack(String dateStr)
	{
		String data="";
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

			Date date = dateFormat.parse(dateStr);

			// Use Calendar to subtract one day
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.DAY_OF_MONTH, -1);
			data=dateFormat.format(calendar.getTime());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;


	}

	/**
	 * Purpose: THis method is used to change the date to forward 1 days.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */
	public  String changedonedayForwardDate(String inputDate) {
		String data="";
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			sdf.setLenient(false); // Ensure strict parsing
			Date date = sdf.parse(inputDate);

			// Use Calendar to add one day
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.DAY_OF_YEAR, 1);

			// Format the new date back to MM/dd/yyyy
			return sdf.format(calendar.getTime());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	/**
	 * Purpose: THis method is used to change the date to backward 2 days.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */
	public String changedDate2DayBack(String dateStr)
	{
		String data="";
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

			Date date = dateFormat.parse(dateStr);

			// Use Calendar to subtract one day
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.DAY_OF_MONTH, -2);
			data=dateFormat.format(calendar.getTime());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;


	}

	/**
	 * Purpose: THis method is used to change the date to backward 2 days.
	 * @author Anil
	 * @param date :Pass the date which you want to change
	 * @return
	 */
	public String changedDate7DayBack(String dateStr)
	{


		String data="";
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

			Date date = dateFormat.parse(dateStr);

			// Use Calendar to subtract one day
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.DAY_OF_MONTH, -7);
			data=dateFormat.format(calendar.getTime());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;




	}
	/**
	 * @description : THis method is used to upload file in System
	 * @author Anil
	 * @param fileName Pass File Name as parameter
	 */
	public void uploadFileUsingAutoIt(String fileName)
	{

		try {
			//	  String filesMainpath=System.getProperty("user.dir")+"\\src\\main\\resources\\Assets\\"+fileName+"";
			String path=System.getProperty("user.dir")+"\\src\\main\\resources\\Drivers\\";
			Runtime.getRuntime().exec(path+"\\FileUpload.exe"+" "+fileName);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	/**
	 * Purpose : This Method is used to verify Element is present in The UI or not.
	 * @author anil.mishra
	 * @param element
	 * @param message here you can pass the name of element which you want to verify
	 * @return
	 */

	public boolean isElementPresent(WebElement element,String message)
	{
		boolean flag=false;
		try {
			flag=element.isDisplayed();
			if(flag) {
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Verified and Element Found in UI "+message, ExtentColor.GREEN));
			}
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Verify Element in UI "+element+" "+message, ExtentColor.RED));
			e.printStackTrace();

		}
		return flag;


	}

	/**
	 * @description : This Method is used to compare Two Text File Data Line By Line
	 * @author anil.mishra
	 * @param firstFilePath ==> Fully Qualified path with file Name and extension.
	 * @param secondFilePath ==> Fully Qualified path with file Name and extension.
	 */
	public  boolean compareTwoTextFileData(String firstFilePath,String secondFilePath) {

		boolean flag=false;
		try {
			BufferedReader reader1 = new BufferedReader(new FileReader(firstFilePath));

			BufferedReader reader2 = new BufferedReader(new FileReader(secondFilePath));

			String line1 = reader1.readLine();

			String line2 = reader2.readLine();

			boolean areEqual = true;

			int lineNum = 1;

			while (line1 != null || line2 != null)
			{
				if(line1 == null || line2 == null)
				{
					areEqual = false;

					break;
				}
				else if(! line1.equalsIgnoreCase(line2))
				{
					areEqual = false;

					break;
				}

				line1 = reader1.readLine();

				line2 = reader2.readLine();

				lineNum++;
			}

			if(areEqual)
			{
				flag=true;
				childTest.log(Status.PASS, MarkupHelper.createLabel("Two files have same content.", ExtentColor.GREEN));

			}
			else
			{
				flag=false;
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Two files have different content. They differ at line "+lineNum+"", ExtentColor.RED));
				childTest.log(Status.FAIL, MarkupHelper.createLabel(" File1 has "+line1+" and File2 has "+line2+" at line "+lineNum+" ", ExtentColor.RED));

			}

			reader1.close();

			reader2.close();
		} catch (Exception e) {
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed To Comapre Two Files", ExtentColor.RED));

			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * @description : This Method is used to read fileName from folder.
	 * but pass partial fileName as parameter which you have to read.
	 * @author anil.mishra
	 * @param folderName ==> folder path from where you have to read fileName
	 * @param filePartialName ==>  pass partial fileName as parameter which you have to read.
	 * @return
	 */

	public  String readFileName(String folderName,String filePartialName) {
		String mainFileName="";	
		try {
			File folder = new File(folderName);
			File[] listOfFiles = folder.listFiles();

			for (int i = 0; i < listOfFiles.length; i++) {
				if (listOfFiles[i].isFile()) {
					System.out.println("File " + listOfFiles[i].getName());
					/* if(listOfFiles[i].getName().contains(filePartialName))
					 {*/
					mainFileName=listOfFiles[i].getName();
					childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully downloaded File "+mainFileName, ExtentColor.GREEN));

					// }

				} else if (listOfFiles[i].isDirectory()) {
					System.out.println("Directory " + listOfFiles[i].getName());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mainFileName;
	}

	/**
	 * @description : This Method is used to read fileName from folder.
	 * but pass partial fileName as parameter which you have to read.
	 * @author anil.mishra
	 * @param folderName ==> folder path from where you have to read fileName
	 * @param filePartialName ==>  pass partial fileName as parameter which you have to read.
	 * @return
	 */

	public  boolean checkDownloadedFile(String folderName,String filePartialName) {
		String mainFileName="";	
		boolean flag=false;
		try {
			File folder = new File(folderName);
			File[] listOfFiles = folder.listFiles();

			for (int i = 0; i < listOfFiles.length; i++) {
				if (listOfFiles[i].isFile()) {

					if(listOfFiles[i].getName().contains(filePartialName))
					{
						mainFileName=listOfFiles[i].getName();
						childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Payment Downloaded For Employee"+filePartialName.split("_")[1]+" and File Name:: "+mainFileName+"", ExtentColor.GREEN));

						System.out.println("File Name : "+mainFileName);
					}

				} else if (listOfFiles[i].isDirectory()) {
					System.out.println("Directory " + listOfFiles[i].getName());
				}
			}
			if(mainFileName.length()>0)
			{
				flag=true;

			}
			else
			{
				flag=false; 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}


	/**
	 * @author anil.mishra
	 * @description : This method is used to compare Two Map data if matched its return true
	 * @param xlsmap
	 * @param uiMap
	 * @return
	 */
	public boolean compareTwoMapData(Map<Integer, List<String>> xlsmap,Map<Integer, List<String>> uiMap)
	{
		boolean flag=false;

		try {

			System.out.println(uiMap);
			System.out.println(xlsmap);
			if (uiMap.equals(xlsmap)) {
				flag=true;
			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	/**
	 * @author anil.mishra
	 * @description : This method is used to compare Two Map data if matched its return true
	 * @param xlsmap
	 * @param uiMap
	 * @return
	 */
	public boolean compareTwoStringMapData(Map<String, String> xlsmap,Map<String, String> uiMap)
	{
		boolean flag=false;

		try {

			System.out.println(uiMap);
			System.out.println(xlsmap);
			if (uiMap.equals(xlsmap)) {
				flag=true;
			} 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * @description This Method is used To Get Current System Date
	 * @author anil.mishra
	 * @return
	 */

	public static String getCurrentSystemDate() {
		SimpleDateFormat formatter = null;
		Date date = null;

		formatter = new SimpleDateFormat("MM/dd/yyyy");  
		date = new Date();

		return(formatter.format(date).toString());
	}


	public static String getCurrentSystemAMPM() {
		SimpleDateFormat formatter = null;
		Date date = null;

		formatter = new SimpleDateFormat("a");  
		date = new Date();

		return(formatter.format(date).toString());
	}


	/**
	 * @author anil.mishra
	 * @description: Its used to Read second Line of Text file.This method is specially used for NACHA file.
	 * 
	 */
	public  String fetchDateText(String fileName) {
		String mainline="";
		try  
		{  
			File file=new File(fileName);     
			FileReader fr=new FileReader(file);    
			BufferedReader br=new BufferedReader(fr);    
			StringBuffer sb=new StringBuffer();     
			String line;  
			int count=0;

			while((line=br.readLine())!=null)  
			{  
				if(count==1)
				{
					mainline=line;
				}
				sb.append(line);     
				sb.append("\n");    
				count++;
			}  
			fr.close();    
		}  
		catch(IOException e)  
		{  
			e.printStackTrace();  
		}
		return mainline;
	}  

	/**
	 * @author anil.mishra
	 * This method is used to get OldPayDate from NACHA File
	 * @param fileName
	 * @return
	 */
	public String fetcholdPayDateFromNACHAFile(String fileName)
	{
		String oldPayDate="";
		try {


			String data=fetchDateText(fileName);  
			String lineData[]=data.split(" ");
			for(int i=0;i<lineData.length;i++)
			{
				if(lineData[i].contains("-") && lineData[i].contains("/"))
				{
					oldPayDate=lineData[i];
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return oldPayDate;
	}

	/**
	 * This method is used to modify any text file data @ Run time.
	 * @param filePath
	 * @param oldString
	 * @param newString
	 */
	public void modifyTextFile(String filePath, String oldString, String newString)
	{
		File fileToBeModified = new File(filePath);

		String oldContent = "";

		BufferedReader reader = null;

		FileWriter writer = null;

		try
		{
			reader = new BufferedReader(new FileReader(fileToBeModified));

			//Reading all the lines of input text file into oldContent

			String line = reader.readLine();
			System.out.println(line);

			while (line != null) 
			{
				oldContent = oldContent + line + System.lineSeparator();

				line = reader.readLine();
			}

			//Replacing oldString with newString in the oldContent

			String newContent = oldContent.replaceAll(oldString, newString);

			//Rewriting the input text file with newContent

			writer = new FileWriter(fileToBeModified);

			writer.write(newContent);
			reader.close();
			writer.close();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}

	}


	/**
	 * @description this method is used to fetch text of webelement
	 * @param element
	 * @return
	 */
	public String getText(WebElement element)
	{
		String text="";
		try {

			text=element.getText();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return text;
	}

	/**
	 * @author anil.mishra
	 * @description: This method is used to Read NACHA file data for All Employee and Legal Advisor.
	 * @param path
	 * @param Environment
	 * @return
	 */
	public  Map<String, String> readNACHAFileData(String path,String Environment) {
		Map<String, String> map=new TreeMap<String, String>();
		try  
		{  

			FileInputStream fis=new FileInputStream(path);       
			Scanner sc=new Scanner(fis);    //file to be scanned  
			//returns true if there is another line to read  
			List<String> list=new ArrayList<String>();
			String username1= Reusables.DevPropReader("EEUSERNAME_FIRST", Environment);
			String username2= Reusables.DevPropReader("EEUSERNAME_SECOND", Environment);
			String username3= Reusables.DevPropReader("EEUSERNAME_THIRD", Environment);
			String username4= Reusables.DevPropReader("EEUSERNAME_FOURTH", Environment);
			String username5= Reusables.DevPropReader("EEUSERNAME_FIFTH", Environment);
			String username6= "Legal Advisor";

			list.add(username1);
			list.add(username2);
			list.add(username3);
			list.add(username4);
			list.add(username5);
			list.add(username6);

			int i=0;
			while(sc.hasNextLine())  
			{  
				String lineData=sc.nextLine();
				if(i>1 && i<=7)
				{
					for(int j=0;j<list.size();j++)
					{
						if(lineData.contains(list.get(j).toString()))
						{
							map.put(list.get(j).toString(), lineData);

						}
					}
				}
				System.out.println(lineData);   
				i++;
			}  
			System.out.println("*****************************************************");
			System.out.println(map);
			sc.close();     //closes the scanner  
		}  
		catch(IOException e)  
		{  
			e.printStackTrace();  
		}
		return map;
	}


	/**
	 * @author anil.mishra
	 * @description: This method is used to Read NACHA file data for All Employee and Legal Advisor.
	 * @param path
	 * @param Environment
	 * @return
	 */
	public  Map<String, String> readContractorNACHAFileData(String path,String Environment,String username1) {
		Map<String, String> map=new TreeMap<String, String>();
		try  
		{  

			FileInputStream fis=new FileInputStream(path);       
			Scanner sc=new Scanner(fis);    //file to be scanned  
			//returns true if there is another line to read  
			List<String> list=new ArrayList<String>();
			String username2= "Legal Advisor";

			list.add(username1);
			list.add(username2);

			int i=0;
			while(sc.hasNextLine())  
			{  
				String lineData=sc.nextLine();
				if(i>1 && i<=7)
				{
					for(int j=0;j<list.size();j++)
					{
						if(lineData.contains(list.get(j).toString()))
						{
							map.put(list.get(j).toString(), lineData);

						}
					}
				}
				System.out.println(lineData);   
				i++;
			}  
			System.out.println("*****************************************************");
			System.out.println(map);
			sc.close();     //closes the scanner  
		}  
		catch(IOException e)  
		{  
			e.printStackTrace();  
		}
		return map;
	}


	/**
	 * This code is used for check quarterly tax.
	 * @param element
	 * @param payDate
	 */
	public static boolean checkQuarterlyTax(String payDate)
	{
		boolean flag=false;
		String marchQuarter="";
		String juneQuarter="";
		String septemberQuarter="";
		String decemberQuarter="";

		String marchPayDate="";
		String junePayDate="";
		String septemberPayDate="";
		String decemberPayDate="";
		try {

			List<WebElement> listDate=driver.findElements(By.xpath("//p[@class='ng-binding']"));
			List<WebElement> currentpayDate=driver.findElements(By.xpath("//input[contains(@name,'paydate')]"));

			int j = 0,k=0,l=0;
			for(int i=0;i<listDate.size();i++)
			{

				String date=listDate.get(i).getText();
				String uidate[]=date.split("/");
				String month=uidate[0];

				if(month.equals("03"))
				{
					if(j==0)
					{
						marchQuarter=listDate.get(i).getText();
						marchPayDate=currentpayDate.get(i).getAttribute("value");

					}
					else if(j==1)
					{
						marchQuarter=listDate.get(i).getText();
						marchPayDate=currentpayDate.get(i).getAttribute("value");
					}
					j++;

				}
				if(month.equals("06"))
				{

					if(k==0)
					{
						juneQuarter=listDate.get(i).getText();
						junePayDate=currentpayDate.get(i).getAttribute("value");

					}
					else if(k==1)
					{
						juneQuarter=listDate.get(i).getText();
						junePayDate=currentpayDate.get(i).getAttribute("value");
					}
					k++;
				}
				if(month.equals("09"))
				{

					if(l==0)
					{
						septemberQuarter=listDate.get(i).getText();
						septemberPayDate=currentpayDate.get(i).getAttribute("value");

					}
					else if(l==1)
					{
						septemberQuarter=listDate.get(i).getText();
						septemberPayDate=currentpayDate.get(i).getAttribute("value");
					}
					l++;
				}
				if(i==listDate.size()-1)
				{

					decemberQuarter=listDate.get(i).getText();
					decemberPayDate=currentpayDate.get(i).getAttribute("value");
				}

			}


			LocalDate currentdate = LocalDate.now();
			Month currentMonth = currentdate.getMonth();

			if(currentMonth.toString().equals("MARCH")) {


				System.out.println(marchQuarter+" "+marchPayDate);
				if(payDate.equals(marchPayDate))
				{
					flag=true;
				}


			}
			if(currentMonth.toString().equals("JUNE")) {

				System.out.println(juneQuarter+" "+junePayDate);

				if(payDate.equals(junePayDate))
				{
					flag=true;
				}


			}

			if(currentMonth.toString().equals("SEPTEMBER")) {

				System.out.println(septemberQuarter+" "+septemberPayDate);
				if(payDate.equals(septemberPayDate))
				{
					flag=true;
				}

			}
			if(currentMonth.toString().equals("DECEMBER")) {

				System.out.println(decemberQuarter+" "+decemberPayDate);
				if(payDate.equals(decemberPayDate))
				{
					flag=true;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;





	}

	public static String addCommasToNumericString(String digits) {
		String result = "";
		for (int i=1; i <= digits.length(); ++i) {
			char ch = digits.charAt(digits.length() - i);
			if (i % 3 == 1 && i > 1) {
				result = "," + result;
			}
			result = ch + result;
		}

		return result;
	}

	public static List<String> getMonthlyTaxCalendar()
	{
		List<String> payData = null;
		try {
			ApplicationCommonFunction.waitForElement(7);
			driver.findElement(By.xpath("//a[contains(.,'Calendar')]")).click();
			ApplicationCommonFunction.waitForElement(15);
			driver.findElement(By.xpath("(//a[contains(.,'Bi-Weekly')])[2]")).click();
			ApplicationCommonFunction.waitForElement(15);

			List<WebElement> listAllDate=driver.findElements(By.xpath("//input[contains(@name,'paydate')]"));

			String date=listAllDate.get(0).getAttribute("value");

			//01/12/2021

			String splitdate[]=date.split("/");

			String month=splitdate[0].toString();

			payData = new ArrayList<String>();

			for(int i=1;i<listAllDate.size();i++)
			{


				String dateUpdated=listAllDate.get(i).getAttribute("value");

				//01/12/2021
				//01/26/2021

				String splitdateUpdated[]=dateUpdated.split("/");

				String monthNext=splitdateUpdated[0].toString();


				if(!(month.equals(monthNext)))
				{

					month=monthNext;
					payData.add(listAllDate.get(i-1).getAttribute("value"));
				}

				else
				{
					if(i==listAllDate.size()-1) {

						payData.add(listAllDate.get(i).getAttribute("value"));

					}
					else
					{
						month=monthNext;
					}
				}


			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return payData;
	}






	public String cuurrentDateExcludingWeeknds()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			LocalDate date = LocalDate.now();
			DayOfWeek day = DayOfWeek.of(date.get(ChronoField.DAY_OF_WEEK));
			String daymain=String.valueOf(day);
			if(daymain.equals("SATURDAY") || daymain.equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 2);  
				dateToday = sdf.format(cal.getTime());  
				int dayofweek= cal.get(Calendar.DAY_OF_WEEK);

				if(dayofweek==1)
				{
					cal.add(Calendar.DAY_OF_MONTH, 1);  
					dateToday = sdf.format(cal.getTime());   
				}
				if(dayofweek==7)
				{

					cal.add(Calendar.DAY_OF_MONTH, 2);  
					dateToday = sdf.format(cal.getTime());   
				}


				System.out.println("Date after Addition: "+dateToday);

			} 

			else
			{

				dateToday=sdf.format(cal.getTime());

			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}


	public String cuurrentDatePlusOneExcludingWeeknds()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			LocalDate date = LocalDate.now();
			DayOfWeek day = DayOfWeek.of(date.get(ChronoField.DAY_OF_WEEK));
			String daymain=String.valueOf(day);
			if(daymain.equals("SATURDAY") || daymain.equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 3);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
				int dayofweek= cal.get(Calendar.DAY_OF_WEEK);

				if(dayofweek==1)
				{
					cal.add(Calendar.DAY_OF_MONTH, 2);  
					dateToday = sdf.format(cal.getTime());   
				}
				if(dayofweek==7)
				{

					cal.add(Calendar.DAY_OF_MONTH, 3);  
					dateToday = sdf.format(cal.getTime());   
				}

			} 

			else
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 1);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
				int dayofweek= cal.get(Calendar.DAY_OF_WEEK);

				if(dayofweek==1)
				{
					cal.add(Calendar.DAY_OF_MONTH, 1);  
					dateToday = sdf.format(cal.getTime());   
				}
				if(dayofweek==7)
				{

					cal.add(Calendar.DAY_OF_MONTH, 2);  
					dateToday = sdf.format(cal.getTime());   
				}
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}




	public String cuurrentDatePlus2ExcludingWeeknds()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			LocalDate date = LocalDate.now();
			DayOfWeek day = DayOfWeek.of(date.get(ChronoField.DAY_OF_WEEK));
			String daymain=String.valueOf(day);
			if(daymain.equals("SATURDAY") || daymain.equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 4);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
				int dayofweek= cal.get(Calendar.DAY_OF_WEEK);

				if(dayofweek==1)
				{
					cal.add(Calendar.DAY_OF_MONTH, 3);  
					dateToday = sdf.format(cal.getTime());   
				}
				if(dayofweek==7)
				{

					cal.add(Calendar.DAY_OF_MONTH, 4);  
					dateToday = sdf.format(cal.getTime());   
				}

			} 

			else
			{
				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 2);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
				int dayofweek= cal.get(Calendar.DAY_OF_WEEK);

				if(dayofweek==1)
				{
					cal.add(Calendar.DAY_OF_MONTH, 3);  
					dateToday = sdf.format(cal.getTime());   
				}
				if(dayofweek==7)
				{

					cal.add(Calendar.DAY_OF_MONTH, 4);  
					dateToday = sdf.format(cal.getTime());   
				}
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}

	public String cuurrentDatePlusSevenDays()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));
			cal.add(Calendar.DAY_OF_MONTH, 7);  
			dateToday = sdf.format(cal.getTime());  
			System.out.println("Date after Addition: "+dateToday);



		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}


	public String cuurrentDatePlusEightDays()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));
			cal.add(Calendar.DAY_OF_MONTH, 15);  
			dateToday = sdf.format(cal.getTime());  
			System.out.println("Date after Addition: "+dateToday);



		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}

	public String cuurrentDatePlusMonth(int days)
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));
			cal.add(Calendar.DAY_OF_MONTH, days);  
			dateToday = sdf.format(cal.getTime());  
			System.out.println("Date after Addition: "+dateToday);



		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}

	public void moveToNewWindow()
	{

		try {

			String parent=driver.getWindowHandle();

			Set<String> s=driver.getWindowHandles();


			Iterator<String> I1= s.iterator();
			while(I1.hasNext())
			{

				String child_window=I1.next();


				if(!parent.equals(child_window))
				{
					driver.switchTo().window(child_window);

				}

			}


		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public String getCurrentWindowHandle()
	{

		String parent="";
		try {
			parent=driver.getWindowHandle();


		} catch (Exception e) {
			e.printStackTrace();
		}
		return parent;



	}

	public void closeCurrentWindow()
	{

		try {
			driver.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void moveToMainWindow(String oldwindow)
	{

		try {

			driver.switchTo().window(oldwindow);

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void acceptAlertMessage()
	{

		try {

			Alert al=driver.switchTo().alert();
			al.accept();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String oneDayBackAnyDate(String calDate)
	{

		String prevDate="";
		try {


			// Millseconds in a day
			final long ONE_DAY_MILLI_SECONDS = 24 * 60 * 60 * 1000;

			// date format
			final String DATE_FORMAT = "mm/dd/yyyy";

			// Date in string format as "YYYY-MM-DD"
			String dateInString = calDate;

			// Simple date formatter
			SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);
			Date date = dateFormat.parse(dateInString);

			// Getting the next day and formatting into 'YYYY-MM-DD'
			long nextDayMilliSeconds = date.getTime() + ONE_DAY_MILLI_SECONDS;
			Date nextDate = new Date(nextDayMilliSeconds);
			String nextDateStr = dateFormat.format(nextDate);

			// Getting the previous day and formatting into 'YYYY-MM-DD'
			long previousDayMilliSeconds = date.getTime() - ONE_DAY_MILLI_SECONDS;
			Date previousDate = new Date(previousDayMilliSeconds);
			String previousDateStr = dateFormat.format(previousDate);

			// printing the input, tomorrow and yesterday's date as strings. 
			System.out.println("Given Date : " + dateInString);
			System.out.println("Next Date : " + nextDateStr);
			System.out.println("Previous Date : " + previousDateStr);

			prevDate=previousDateStr;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return prevDate;


	}



	public String getCurrentDay()
	{

		String day="";
		try {


			SimpleDateFormat sdf = new SimpleDateFormat("EEEE");
			Date d = new Date();
			day = sdf.format(d);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return day;



	}
	/**
	 * YYYY-MM-DD
	 * @return
	 */
	public String firstDayOfMonth()
	{
		String firstdayofMonth="";
		String updateDated="";
		try {
			LocalDate localDate = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
			LocalDate day = localDate.with(TemporalAdjusters.firstDayOfMonth());
			firstdayofMonth=day.toString();
			String date[]=firstdayofMonth.split("-");
			updateDated=date[1]+"/"+date[2]+"/"+date[0];
			System.out.println("First day of month = "+day);
		} catch (Exception e) {
			e.printStackTrace();;
		}
		return updateDated;


	}

	public String lastDayOfYear()
	{
		String lastdayOfYear="";
		String updateDated="";
		try {
			LocalDate localDate = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
			LocalDate day = localDate.with(TemporalAdjusters.firstDayOfMonth());
			day = localDate.with(TemporalAdjusters.lastDayOfYear());
			lastdayOfYear=day.toString();
			String date[]=lastdayOfYear.split("-");

			updateDated=date[1]+"/"+date[2]+"/"+date[0];
			System.out.println("Last day of year = "+day);
		} catch (Exception e) {
			e.printStackTrace();;
		}
		return updateDated;


	}

	public String cuurrentDatePlusOneDays()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));


			LocalDate date = LocalDate.now();
			DayOfWeek day = DayOfWeek.of(date.get(ChronoField.DAY_OF_WEEK));
			String daymain=String.valueOf(day);
			if(daymain.equals("SATURDAY") )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 3);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else if(daymain.equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 2);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else
			{
				cal.add(Calendar.DAY_OF_MONTH, 1);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
			}






		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}

	public String cuurrentDatePlusthreeDays()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));

			cal.add(Calendar.DAY_OF_MONTH, 3);  
			dateToday = sdf.format(cal.getTime());  
			System.out.println("Date after Addition: "+dateToday);


		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}


	public String cuurrentDateExclusingweeknds()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));


			LocalDate date = LocalDate.now();
			DayOfWeek day = DayOfWeek.of(date.get(ChronoField.DAY_OF_WEEK));
			String daymain=String.valueOf(day);
			if(daymain.equals("SATURDAY") )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 3);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else if(daymain.equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, 2);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else
			{
				cal.add(Calendar.DAY_OF_MONTH, 0);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
			}






		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}
	public String cuurrentDateMinusOneDays()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));
			LocalDate date = LocalDate.now();
			LocalDate yesterday = date.minusDays(1); 

			String dayold=String.valueOf(yesterday);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			//convert String to LocalDate
			LocalDate oldDate = LocalDate.parse(dayold, formatter);
			DayOfWeek daymain = DayOfWeek.of(oldDate.get(ChronoField.DAY_OF_WEEK));
			if(daymain.toString().equals("SATURDAY") )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, -2);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else if(daymain.toString().equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, -3);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else
			{
				cal.add(Calendar.DAY_OF_MONTH, -1);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
			}

		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}
	public String cuurrentDateMinussevenDays()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));
			LocalDate date = LocalDate.now();
			LocalDate yesterday = date.minusDays(1); 

			String dayold=String.valueOf(yesterday);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			//convert String to LocalDate
			LocalDate oldDate = LocalDate.parse(dayold, formatter);
			DayOfWeek daymain = DayOfWeek.of(oldDate.get(ChronoField.DAY_OF_WEEK));
			if(daymain.toString().equals("SATURDAY") )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, -7);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else if(daymain.toString().equals("SUNDAY")  )
			{

				System.out.println("Current Date: "+sdf.format(cal.getTime()));
				cal.add(Calendar.DAY_OF_MONTH, -7);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);

			} 
			else
			{
				cal.add(Calendar.DAY_OF_MONTH, -7);  
				dateToday = sdf.format(cal.getTime());  
				System.out.println("Date after Addition: "+dateToday);
			}

		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}
	public static String getCurrentUtcTime() {
		SimpleDateFormat formatter = null;
		Date date = null;

		formatter = new SimpleDateFormat("MM/dd/yyyy");  
		formatter.setTimeZone(TimeZone.getTimeZone("UTC"));
		date = new Date();

		return(formatter.format(date).toString());
	}


	public static String getCurrentSystemTime() {
		SimpleDateFormat formatter = null;
		Date date = null;

		formatter = new SimpleDateFormat("HH:mm z");  
		date = new Date();

		return(formatter.format(date).toString());
	}


	public static List<String> getCurrentUtcDateTime() {
		List<String> list=new ArrayList<String>();
		try {
			LocalDateTime currentUtcTime = LocalDateTime.now(ZoneOffset.UTC);
			LocalDateTime oneHourBack = currentUtcTime.minusHours(1);
			String arr[]=( oneHourBack.toString()).split("T");
			String arr1[]=arr[1].split(":");
			list.add(arr[0]);
			list.add(arr1[0]);
			list.add(arr1[1]);
			list.add(arr1[2]);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return list;
	}


	public static String cuurrentDateMinusOneDaysExcludingWeeknds()
	{
		String dateToday="";
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			Calendar cal = Calendar.getInstance();
			System.out.println("Current Date: "+sdf.format(cal.getTime()));


			System.out.println("Current Date: "+sdf.format(cal.getTime()));
			cal.add(Calendar.DATE, -1);  
			dateToday = sdf.format(cal.getTime());  
			System.out.println("Date after Addition: "+dateToday);

		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return dateToday;

	}


	public String getcurrentMonth()
	{
		String month="";
		try {

			LocalDate currentdate = LocalDate.now();
			Month currentMonth = currentdate.getMonth();
			month=String.valueOf(currentMonth);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return month;

	}

	public int getcurrentYear()
	{
		int month=0;
		try {

			LocalDate currentdate = LocalDate.now();
			month = currentdate.getYear();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return month;

	}


	public static String getcurrentDatewithMonthName()
	{
		SimpleDateFormat formatter = null;
		Date date = null;

		formatter = new SimpleDateFormat("d MMMM yyyy");  
		date = new Date();

		return(formatter.format(date).toString());
	}

	public void signatureUsingActions(WebElement element)
	{


		try {

			Actions action=new Actions(driver);

			action.click(element)                       
			.clickAndHold()
			.moveToElement(element,20,-50)
			.moveByOffset(50, 50)
			.moveByOffset(80,-50)
			.moveByOffset(100,50)
			.release(element)
			.build().perform();

		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void signaturewithActions(WebElement element)
	{


		try { JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

		// Replace this JavaScript code with a more sophisticated signature drawing logic
		String script = "var canvas = arguments[0];" +
				"var ctx = canvas.getContext('2d');" +
				"ctx.beginPath();" +
				"ctx.moveTo(10, 10);" +
				"ctx.lineTo(50, 50);" +
				"ctx.stroke();";

		// Execute the JavaScript to draw the signature
		jsExecutor.executeScript(script, element);
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

	public void dragAndDropElement(WebElement source,WebElement destination)
	{

		try {

			Actions action=new Actions(driver);
			action.moveToElement(source).dragAndDrop(source, destination).build().perform();

		} catch (Exception e) {
			e.printStackTrace();
		}


	}


	public void compareListGridData(List<List<String>> uiList,List<List<String>> baseList,String message)
	{
		boolean flag=false;
		try {

			if(uiList.equals(baseList))
			{

				flag=true;
			}

			if(flag)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated Data on Grid for Column "+message+" ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Failed to validate data for column "+message+"  "+uiList+" to "+baseList+" ", ExtentColor.GREEN));

			}


		} catch (Exception e) {
			childTest.log(Status.PASS, MarkupHelper.createLabel("Exception Occured "+e, ExtentColor.GREEN));


			e.printStackTrace();
		}


	}

	public void compareTwoNumber(String actual,String expected,String message)
	{

		try {

			if(actual.equals(expected))
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully  validated data for "+message+"  "+actual+" to "+expected+" ", ExtentColor.GREEN));

			}

			else
			{

				childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to validate data for  "+message+"  "+actual+" to "+expected+" ", ExtentColor.RED));

			}


		} catch (Exception e) {

			childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to validate data", ExtentColor.RED));


		}


	}

	public static int generateNineDigitRandomNumber() {
		int finalSeed = 0;
		try {
			long timeSeed = System.nanoTime(); 

			double randSeed = Math.random() * 1000;

			long midSeed = (long) (timeSeed * randSeed); 

			String s = midSeed + "";
			String subStr = s.substring(0, 9);

			finalSeed = Integer.parseInt(subStr);  

			System.out.println(finalSeed);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return finalSeed;
	}  





	public String getValue(WebElement element,String message)
	{


		String text=element.getAttribute("value");
		return text;


	}



	public void validateFieldValue(String actual,String expected)
	{


		if(actual.equals(expected))
		{
			childTest.log(Status.PASS, MarkupHelper.createLabel("SuccessFully Validated "+actual+" to "+expected+"", ExtentColor.GREEN));

		}

		else
		{
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate "+actual+" to "+expected+"", ExtentColor.RED));

		}


	}

	public String firstDateOfCurrentMonth()
	{
		String currentdate="";
		try {

			Calendar cal = Calendar.getInstance();
			int res = cal.getActualMaximum(Calendar.DATE);
			System.out.println("Today's Date = " + cal.getTime());
			System.out.println("Last Date of the current month = " + res);
			Calendar localCalendar =  Calendar.getInstance(TimeZone.getDefault());

			String currentDay ="01";
			int currentMonth = localCalendar.get(Calendar.MONTH) + 1;
			int currentYear =  localCalendar.get(Calendar.YEAR);
			String month=String.valueOf(currentMonth);
			if(month.length()==1)
			{
				month="0"+month;
			}
			currentdate=month+"/"+currentDay+"/"+currentYear;
			System.out.println(currentdate);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return currentdate;
	}

	public String lastDateOfCurrentMonth()
	{
		String monthenddate="";
		try {

			Calendar cal = Calendar.getInstance();
			int res = cal.getActualMaximum(Calendar.DATE);
			System.out.println("Today's Date = " + cal.getTime());
			System.out.println("Last Date of the current month = " + res);
			Calendar localCalendar =  Calendar.getInstance(TimeZone.getDefault());

			int currentDay = localCalendar.get(Calendar.DATE);
			int currentMonth = localCalendar.get(Calendar.MONTH) + 1;
			int currentYear = localCalendar.get(Calendar.YEAR);
			String month=String.valueOf(currentMonth);
			if(month.length()==1)
			{
				month="0"+month;
			}
			String currentdate=month+"/"+currentDay+"/"+currentYear;
			monthenddate=month+"/"+res+"/"+currentYear;
			System.out.println(currentdate);
			System.out.println(monthenddate);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return monthenddate;
	}


	public String readTextFiles(String pathwithFileName)
	{
		String everything="";
		try {

			BufferedReader br = new BufferedReader(new FileReader(pathwithFileName));

			StringBuilder sb = new StringBuilder();
			String line = br.readLine();

			while (line != null) {
				sb.append(line);
				sb.append(System.lineSeparator());
				line = br.readLine();
			}
			everything = sb.toString();
			System.out.println(everything);

			br.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return everything;

	}

	public void validatedownloadFile(String filename)
	{

		String path=System.getProperty("user.dir");
		String downloadedFile=readFileName(path+"\\downloadFolder", "ACH");
		String downloadFileFullPath=path+"\\downloadFolder\\"+downloadedFile;


		if(downloadFileFullPath.length()>0)
		{
			childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully validated downloaded  file "+filename+" ", ExtentColor.GREEN));

		}
		else
		{
			childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to validate downloaded file  "+filename+" ", ExtentColor.RED));


		}

	}

	public static void copyFile(String Environment,String actualFile,String expectedFile)
	{

		try {
			String path=System.getProperty("user.dir");
			String actual=path+"\\src\\main\\resources\\Assets\\"+actualFile;
			String expected=path+"\\AutomationResultReports\\"+expectedFile;
			File source = new File(actual);
			File dest = new File(expected);
			FileUtils.copyFile(source, dest);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void removeanyStringFromList(List<String> list, String valueToRemove) {

		list.removeIf(s -> valueToRemove.equals(s));

	}


	public void pressescapeKey()
	{

		try {
			Actions actions = new Actions(driver);
			actions.sendKeys(Keys.ESCAPE).perform();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


	public String getDateForDeputyTimeSheet()
	{
		String formattedDate="";


		try {
			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy HH:mm z");

			// Set the timezone to IST
			sdf.setTimeZone(TimeZone.getTimeZone("IST"));

			// Get the current date
			Date date = new Date();

			// Format the date to the desired format
			formattedDate = sdf.format(date);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return formattedDate;


	}


	public String addNumberForNewDate(String dateString,int daysToAdd)
	{

		String updatedDate="";
		try {

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			LocalDate givenDate = LocalDate.parse(dateString, formatter);
			LocalDate newDate = givenDate.plusDays(daysToAdd);
			updatedDate=newDate.toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return updatedDate;


	}



	public static String currentYearStartDate()
	{

		String date="";
		try {

			int currentYear = LocalDate.now().getYear();

			LocalDate startdate = LocalDate.of(currentYear, 01, 01);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			String formattedDate = startdate.format(formatter);
			date=formattedDate;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return date;

	}

	public static String currentYearEndDate()
	{

		String date="";
		try {

			int currentYear = LocalDate.now().getYear();

			LocalDate endDatedate = LocalDate.of(currentYear, 12, 31);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			String formattedDate = endDatedate.format(formatter);
			date=formattedDate;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return date;

	}


	public static String nextYearEndDate()
	{

		String date="";
		try {


			LocalDate today = LocalDate.now();

			LocalDate endDatedate = LocalDate.of(today.getYear() + 1, 12, 31);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			String formattedDate = endDatedate.format(formatter);
			date=formattedDate;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return date;

	}

	public static String getTimeOnly(int number) {

		String time="";
		try {
			LocalDateTime currentTime = LocalDateTime.now();

			LocalDateTime oneHourAgo = currentTime.minus(Duration.ofHours(number));

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

			time=oneHourAgo.format(formatter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return time;
	}


	public static void waitForElement(int number)
	{

		try {

			String time=String.valueOf(number)+"000";
			Thread.sleep(Integer.parseInt(time));

		} catch (Exception e) {
			e.printStackTrace();
		}

	}



	public static TreeMap<Integer, List<String>> convertToTreeMap(LinkedHashMap<Integer, List<String>> linkedHashMap) {
		return new TreeMap<Integer, List<String>>(linkedHashMap);
	}


	public static String timeSheetDate() {

		String formattedDate="";

		try {
			// Create a date formatter
			SimpleDateFormat formatter = new SimpleDateFormat("EEE. MMM dd");
			// Get the current date
			Date date = new Date();
			// Format the date
			formattedDate = formatter.format(date);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return formattedDate;
	}

	public static void refresh()
	{

		driver.navigate().refresh();
	}
}


