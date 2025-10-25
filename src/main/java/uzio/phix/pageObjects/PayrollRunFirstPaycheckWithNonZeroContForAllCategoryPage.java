package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrollRunFirstPaycheckWithNonZeroContForAllCategoryPage extends BaseTestClass {


	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;


	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;

	@FindBy(xpath = "//a[contains(text(),'Payroll')]")
	public WebElement payrollMenuforEElink;

	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startRegularPayrollBtn;

	@FindBy(xpath = "//label[@class='customCheckBox customPayrollCheckBox active']")
	public WebElement selectaallcb;

	@FindBy(xpath = "//button[contains(.,'Continue')]")
	public WebElement continueBtn;



	ApplicationCommonFunction function=new ApplicationCommonFunction();

	public void clickOnpayrollMenu()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}

	public void clickOnStartRegularPayroll()
	{
		function.clickUsingwait(startRegularPayrollBtn, "StartRegularPayroll");
	}

	@FindBy(xpath = "//li/a[contains(.,'Payroll')][@ng-click='selectTab(tab)']")
	public WebElement payrollTabLink;

	@FindBy(xpath = "//a[contains(@href,'/deductions')]")
	public WebElement deductionsLink;


	@FindBy(xpath = "//a[contains(@href,'/contributions')]")
	public WebElement contributionsLink;

	@FindBy(xpath = "//a[contains(.,'Automation Dental Pre-tax')]")
	public WebElement dentalpretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Dependent Care Assistance Plan (DCAP) Pre-tax')]")
	public WebElement DCAPpretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Health Savings Account(HSA) Pre-tax')]")
	public WebElement HSApretaxlink;


	@FindBy(xpath = "//a[contains(.,'Automation Limited Purpose FSA (LPFSA) Pre-tax')]")
	public WebElement LPFSApretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Medical Pre-tax')]")
	public WebElement medicalpretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Vision Pre-tax')]")
	public WebElement visionpretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Voluntary AD&D Pre-tax')]")
	public WebElement voluntryADandDpretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Voluntary Life Pre-tax')]")
	public WebElement voluntrylifepretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Voluntary LTD Pre-tax')]")
	public WebElement LTDPretaxlink;

	@FindBy(xpath = "//a[contains(.,'Automation Voluntary STD Pre-tax')]")
	public WebElement STDpretaxlink;


	@FindBy(xpath = "//a[contains(.,'Contribution Basic Life and AD&D')]")
	public WebElement basiclifeADandDlink;

	@FindBy(xpath = "//a[contains(.,'Contribution Employer-paid LTD')]")
	public WebElement LTDcontprelink;

	@FindBy(xpath = "//a[contains(.,'Contribution Employer-paid STD')]")
	public WebElement STDcontrprelink;

	@FindBy(xpath = "//a[contains(.,'Contribution Health Reimbursement Arrangement (HRA) Pre-tax')]")
	public WebElement HRAContrprelink;

	@FindBy(xpath = "//a[contains(.,'Contribution Health Savings Account(HSA) Pre-tax')]")
	public WebElement HSAContrprelink;

	@FindBy(xpath = "(//a[contains(text(),'Edit Deduction')])[2]")
	public WebElement editdeductionLink;

	@FindBy(xpath = "(//a[contains(text(),'Edit Contribution')])[2]")
	public WebElement editcontributionLink;

	@FindBy(xpath = "(//a[contains(text(),'Cancel')])[1]")
	public WebElement cancelLink;

	@FindBy(xpath = "//a[contains(.,'Contribution Limited Purpose FSA (LPFSA) Pre-tax')]")
	public WebElement LPFSAcontprelink;
	@FindBy(xpath = "//a[contains(.,'Contribution Medical Pre-tax')]")
	public WebElement medicalcontprelink;
	@FindBy(xpath = "//a[contains(.,'Contribution Vision Pre-tax')]")
	public WebElement visioncontprelink;
	@FindBy(xpath = "//a[contains(.,'Contribution Voluntary STD Pre-tax')]")
	public WebElement voluntrySTDcontprelink;
	@FindBy(xpath = "//a[contains(.,'Contribution Voluntary LTD Pre-tax')]")
	public WebElement voluntryLTDcontprelink;
	
	@FindBy(xpath = "//a[contains(.,'Contribution Basic Life and AD&D')]")
	public WebElement basiclifecontprelink;
	@FindBy(xpath = "//a[contains(.,'Contribution Dental Pre-tax')]")
	public WebElement dentalcontprelink;
	@FindBy(xpath = "//a[contains(.,'Contribution Dependent Care Assistance Plan (DCAP) Pre-tax')]")
	public WebElement DCAPcontprelink;
	public void checkEEProfileDeductionAndContribution()
	{

		try {

			Thread.sleep(180000);
			function.clickUsingJavascript(eemainMenuLink, "Employee Main Menu Link");
			WebElement eeLink=driver.findElement(By.xpath("//a[contains(@href,'/employee')][contains(.,'uzio')]"));
			function.clickUsingJavascript(eeLink, "Employee Link");
			function.clickUsingJavascript(payrollTabLink, "Payroll Tab Link");
			function.clickUsingJavascript(deductionsLink, "Deductions Link");

			function.isElementPresent(dentalpretaxlink, "Automation Dental Pre-tax");
			function.isElementPresent(medicalpretaxlink, "Automation Medical Pre-tax");
			function.isElementPresent(visionpretaxlink, "Automation Vision Pre-tax Link");
			function.isElementPresent(voluntryADandDpretaxlink, "Automation Voluntary AD&D Pre-tax Link");
			function.isElementPresent(voluntrylifepretaxlink, "Automation Voluntary Life Pre-tax Link");

			function.clickUsingJavascript(contributionsLink, "Contribution Link");

			function.isElementPresent(basiclifecontprelink, "Contribution Basic Life and AD&D");
			function.isElementPresent(dentalcontprelink, "Contribution Dental Pre-tax");
			function.isElementPresent(DCAPcontprelink, "Contribution Dependent Care Assistance Plan (DCAP) Pre-tax");
			
			function.isElementPresent(LTDcontprelink, "Contribution Employer-paid LTD Link");
			function.isElementPresent(STDcontrprelink, "Contribution Employer-paid STD Link");
			function.isElementPresent(HRAContrprelink, "Contribution Health Reimbursement Arrangement (HRA) Pre-tax Link");
			function.isElementPresent(HSAContrprelink, "Contribution Health Savings Account(HSA) Pre-tax Link");
			
			function.isElementPresent(LPFSAcontprelink, "Contribution Limited Purpose FSA (LPFSA) Pre-tax");
			function.isElementPresent(medicalcontprelink, "Contribution Medical Pre-tax");
			function.isElementPresent(visioncontprelink, "Contribution Vision Pre-tax");
			function.isElementPresent(voluntrySTDcontprelink, "Contribution Voluntary STD Pre-tax");
			function.isElementPresent(voluntryLTDcontprelink, "Contribution Voluntary LTD Pre-tax");
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}

	}




	public void ValidateEditDeductionAndContributionAmount()
	{



		try {
			function.clickUsingJavascript(editdeductionLink, "Edit Deduction Link");
			Thread.sleep(15000);
			List<WebElement> amountdeductionList=driver.findElements(By.xpath("//input[contains(@name,'amount')]"));
			List<WebElement> headerdeductionList=driver.findElements(By.xpath("//div[contains(text(),'Automation')]"));
			List<String> dedHeaderList=new ArrayList<String>();
			for(int i=0;i<headerdeductionList.size();i++)
			{

				dedHeaderList.add(headerdeductionList.get(i).getText().toString());
			}

			List<String> dedamountList=new ArrayList<String>();
			for(int i=0;i<amountdeductionList.size();i++)
			{

				dedamountList.add(amountdeductionList.get(i).getAttribute("value").toString());
			}

			Map<Integer, List<String>> uideductionMap=new LinkedHashMap<Integer, List<String>>();

			int deductionsize=driver.findElements(By.xpath("//div[@class='input-group-addon input-prev']")).size();

			if(deductionsize==10)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated  $ symbol ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate  $ symbol", ExtentColor.RED));

			}
			for(int i=0;i<amountdeductionList.size();i++)
			{
				List<String> list1=new ArrayList<String>();
				list1.add( dedHeaderList.get(i));
				list1.add(dedamountList.get(i));
				uideductionMap.put(i+1,list1);

			}
			Map<Integer, List<String>> xlsdeductionmap = ExcelUtils.readxlsAllrowDataWithoutHeader("ProposalCreationWithAllCategoryTestData","FirstPayNonZeroDeductionList");                                                                            

			if (uideductionMap.equals(xlsdeductionmap)) {

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated  Deduction Amount ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate  Deduction Amount from ui "+uideductionMap+" to "+xlsdeductionmap+"", ExtentColor.RED));

			}

			function.clickUsingJavascript(cancelLink, "Cancel Link");

			Thread.sleep(9000);
			function.clickUsingJavascript(editcontributionLink, "Edit Contribution Link");
			Thread.sleep(5000);
			Map<Integer, List<String>> contributionmap = ExcelUtils.readxlsAllrowDataWithoutHeader("ProposalCreationWithAllCategoryTestData","FirstPayNonZeroContributionList");   

			List<WebElement> amountcontributionList=driver.findElements(By.xpath("//input[contains(@name,'amount')]"));
			List<WebElement> headercontributionList=driver.findElements(By.xpath("//div[contains(text(),'Contribution')]"));

			int contributionize=driver.findElements(By.xpath("//div[@class='input-group-addon input-prev']")).size();

			if(contributionize==24)
			{
				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated  $ symbol ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate  $ symbol", ExtentColor.RED));

			}
			List<String> contHeaderList=new ArrayList<String>();
			for(int i=0;i<headercontributionList.size();i++)
			{

				contHeaderList.add(headercontributionList.get(i).getText().toString());
			}

			List<String> contramountList=new ArrayList<String>();
			for(int i=0;i<amountcontributionList.size();i++)
			{

				contramountList.add(amountcontributionList.get(i).getAttribute("value").toString());
			}

			Map<Integer, List<String>> uidecontributionMap=new LinkedHashMap<Integer, List<String>>();
			for(int i=0;i<amountcontributionList.size();i++)
			{
				List<String> list1=new ArrayList<String>();
				list1.add( contHeaderList.get(i));
				list1.add(contramountList.get(i));
				uidecontributionMap.put(i+1,list1);

			}

			if (uidecontributionMap.equals(contributionmap)) {

				childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully Validated Contribution Amount ", ExtentColor.GREEN));

			}
			else
			{
				childTest.log(Status.FAIL, MarkupHelper.createLabel("Unable to Validate Contribution  Amount from UI "+uidecontributionMap+" To data "+contributionmap+"", ExtentColor.RED));

			}



			function.clickUsingJavascript(cancelLink, "Cancel Link");




		} catch (Exception e) {
			e.printStackTrace();
		}



	}




	public void clickonEELink()
	{

		WebElement element=driver.findElement(By.xpath("//td/a[contains(.,'uzio')]"));
		function.clickUsingJavascript(element, "click on EE link");


	}




	public boolean individuallEEgridverification() {

		boolean flag=false;
		try {

			Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("ProposalCreationWithAllCategoryTestData", "FirstPayNonZeroEETax");
			Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();

			Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
			List<String> list1=hourAndEarning.get(1);

			Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
			List<String> list7=hourAndearningfooter.get(1);

			Map<Integer, List<String>> deductionsUI=deductionsUIData();
			List<String> list8=deductionsUI.get(1);
			List<String> list9=deductionsUI.get(2);
			List<String> list10=deductionsUI.get(3);
			List<String> list31=deductionsUI.get(4);
			List<String> list32=deductionsUI.get(5);

			Map<Integer, List<String>> deductionsfooter=deductionsUIFooterData();
			List<String> list12=deductionsfooter.get(1);

			Map<Integer, List<String>> taxesUI=taxesUIData();
			List<String> list13=taxesUI.get(1);
			List<String> list14=taxesUI.get(2);
			List<String> list28=taxesUI.get(3);
			List<String> list29=taxesUI.get(4);

			Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
			List<String> list15=taxesfooter.get(1);

			Map<Integer, List<String>> netPayUI=netPayDistribution();
			List<String> list16=netPayUI.get(1);
			List<String> list17=netPayUI.get(2);
			List<String> list18=netPayUI.get(3);

			Map<Integer, List<String>> erContributionsUI=erContributionsUIData();
			List<String> list19=erContributionsUI.get(1);
			List<String> list20=erContributionsUI.get(2);
			List<String> list21=erContributionsUI.get(3);
			List<String> list41=erContributionsUI.get(4);
			List<String> list42=erContributionsUI.get(5);
			List<String> list43=erContributionsUI.get(6);
			List<String> list44=erContributionsUI.get(7);
			List<String> list49=erContributionsUI.get(8);
			List<String> list45=erContributionsUI.get(9);
			List<String> list46=erContributionsUI.get(10);
			List<String> list47=erContributionsUI.get(11);
			List<String> list48=erContributionsUI.get(12);

			Map<Integer, List<String>> erContributionsfooter=erContributionsUIFooterData();
			List<String> list22=erContributionsfooter.get(1);

			Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
			List<String> list23=ertaxesUI.get(1);
			List<String> list24=ertaxesUI.get(2);
			List<String> list25=ertaxesUI.get(3);
			List<String> list26=ertaxesUI.get(4);
			Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
			List<String> list27=ertaxesfooter.get(1);





			list17.remove(0);
			list18.remove(0);

			List<String> row1 = Stream.of(list1,list7,list8,list12,list13,list15,list16,list17,list18,list19,list22,list23,list27)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(1, row1);

			List<String> row2 = Stream.of(list9,list14,list20,list24)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(2, row2);

			List<String> row3 = Stream.of(list10,list28,list21,list25)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(3, row3);

			List<String> row4 = Stream.of(list31,list29,list41,list26)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			List<String> row5 = Stream.of(list32,list42)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 

			uiMap.put(4, row4);
			uiMap.put(5, row5);
			uiMap.put(6, list43);
			uiMap.put(7, list44);
			uiMap.put(8, list49);
			uiMap.put(9, list45);
			uiMap.put(10, list46);
			uiMap.put(11, list47);
			uiMap.put(12, list48);
			flag=uiMap.equals(data);
			childTest.log(Status.INFO, MarkupHelper.createLabel(" UI "+uiMap+" To data "+data+"", ExtentColor.GREEN));


			if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
					deductionsUI.size()==5 && deductionsfooter.size()==1 &&
					taxesUI.size()==4 && taxesfooter.size()==1 && netPayUI.size()==3 &&
					erContributionsUI.size()==12 && erContributionsfooter.size()==1 &&
					ertaxesUI.size()==4 && ertaxesfooter.size()==1 )

					)
			{
				flag=false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;


	} 

	public boolean individuallEESecondPaycheckgridverification() {

		boolean flag=false;
		try {

			Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("ProposalCreationWithAllCategoryTestData", "SecondPayNonZeroEETax");
			Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();

			Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
			List<String> list1=hourAndEarning.get(1);

			Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
			List<String> list7=hourAndearningfooter.get(1);

			Map<Integer, List<String>> deductionsUI=deductionsUIData();
			List<String> list8=deductionsUI.get(1);
			List<String> list9=deductionsUI.get(2);
			List<String> list10=deductionsUI.get(3);
			List<String> list31=deductionsUI.get(4);
			List<String> list32=deductionsUI.get(5);

			Map<Integer, List<String>> deductionsfooter=deductionsUIFooterData();
			List<String> list12=deductionsfooter.get(1);

			Map<Integer, List<String>> taxesUI=taxesUIData();
			List<String> list13=taxesUI.get(1);
			List<String> list14=taxesUI.get(2);
			List<String> list28=taxesUI.get(3);
			List<String> list29=taxesUI.get(4);

			Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
			List<String> list15=taxesfooter.get(1);

			Map<Integer, List<String>> netPayUI=netPayDistribution();
			List<String> list16=netPayUI.get(1);
			List<String> list17=netPayUI.get(2);
			List<String> list18=netPayUI.get(3);

			Map<Integer, List<String>> erContributionsUI=erContributionsUIData();
			List<String> list19=erContributionsUI.get(1);
			List<String> list20=erContributionsUI.get(2);
			List<String> list21=erContributionsUI.get(3);
			List<String> list41=erContributionsUI.get(4);
			List<String> list42=erContributionsUI.get(5);
			List<String> list43=erContributionsUI.get(6);
			List<String> list44=erContributionsUI.get(7);
			List<String> list49=erContributionsUI.get(8);
			List<String> list45=erContributionsUI.get(9);
			List<String> list46=erContributionsUI.get(10);
			List<String> list47=erContributionsUI.get(11);
			List<String> list48=erContributionsUI.get(12);

			Map<Integer, List<String>> erContributionsfooter=erContributionsUIFooterData();
			List<String> list22=erContributionsfooter.get(1);

			Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
			List<String> list23=ertaxesUI.get(1);
			List<String> list24=ertaxesUI.get(2);
			List<String> list25=ertaxesUI.get(3);
			List<String> list26=ertaxesUI.get(4);
			Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
			List<String> list27=ertaxesfooter.get(1);





			list17.remove(0);
			list18.remove(0);

			List<String> row1 = Stream.of(list1,list7,list8,list12,list13,list15,list16,list17,list18,list19,list22,list23,list27)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(1, row1);

			List<String> row2 = Stream.of(list9,list14,list20,list24)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(2, row2);

			List<String> row3 = Stream.of(list10,list28,list21,list25)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			uiMap.put(3, row3);

			List<String> row4 = Stream.of(list31,list29,list41,list26)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 
			List<String> row5 = Stream.of(list32,list42)
					.flatMap(Collection::stream)
					.collect(Collectors.toList()); 

			uiMap.put(4, row4);
			uiMap.put(5, row5);
			uiMap.put(6, list43);
			uiMap.put(7, list44);
			uiMap.put(8, list49);
			uiMap.put(9, list45);
			uiMap.put(10, list46);
			uiMap.put(11, list47);
			uiMap.put(12, list48);
			flag=uiMap.equals(data);


			if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
					deductionsUI.size()==5 && deductionsfooter.size()==1 &&
					taxesUI.size()==4 && taxesfooter.size()==1 && netPayUI.size()==3 &&
					erContributionsUI.size()==12 && erContributionsfooter.size()==1 &&
					ertaxesUI.size()==4 && ertaxesfooter.size()==1 )

					)
			{
				flag=false;
			}
			int size=driver.findElements(By.xpath("//i[@class='fa fa-exclamation-triangle green offsetT2']")).size();
	        if(size==17)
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
	



	public Map<Integer, List<String>> hourAndEarningUIData()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {

			int totalrownumber=driver.findElements(By.xpath("(//div[@class='cardBody'])[1]/div/div/..")).size();
			int colsize=driver.findElements(By.xpath("((//div[@class='cardBody'])[1]/div[@class='row ng-scope'])[1]/div")).size();
			for(int k=1;k<=totalrownumber;k++)
			{
				List<String> list=new ArrayList<String>();

				for(int i=1;i<=colsize;i++)
				{

					if(i==2)
					{

						int hoursAndrate=driver.findElements(By.xpath("(((//div[@class='cardBody'])[1]/div[@class='row ng-scope'])["+k+"]/div/span)")).size();
						for(int j=1;j<=hoursAndrate;j++)
						{
							String data=driver.findElement(By.xpath("(((//div[@class='cardBody'])[1]/div[@class='row ng-scope'])["+k+"]/div/span)["+j+"]")).getText();
							if(!data.equals(""))
							{
								list.add(data);
							}
						}

					}
					if(i==1 || i==4 || i==5)
					{

						String data=driver.findElement(By.xpath("(((//div[@class='cardBody'])[1]/div[@class='row ng-scope'])["+k+"]/div)["+i+"]")).getText();
						list.add(data);
					}
				}
				map.put(k, list);
			}



		} catch (Exception e) {

			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> hourAndearningFooter()
	{

		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		List<String> list=new ArrayList<String>();

		try {

			List<WebElement> footerRow=driver.findElements(By.xpath("((//div[@class='cardFooter'])[1]/div/div)"));

			for(int j=1;j<footerRow.size();j++)
			{

				String data=footerRow.get(j).getText();
				if(!data.equals(""))
				{
					list.add(data);
				}

			}

			map.put(1, list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}



	public Map<Integer, List<String>> deductionsUIData()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {

			int totalrownumber=driver.findElements(By.xpath("(//div[@class='cardBody'])[2]/div/div/..")).size();
			int colsize=driver.findElements(By.xpath("((//div[@class='cardBody'])[2]/div[@class='row ng-scope'])[1]/div")).size();
			for(int k=1;k<=totalrownumber;k++)
			{
				List<String> list=new ArrayList<String>();

				for(int i=1;i<=colsize;i++)
				{



					String data=driver.findElement(By.xpath("(((//div[@class='cardBody'])[2]/div[@class='row ng-scope'])["+k+"]/div)["+i+"]")).getText();
					if(!data.equals(""))
					{
						list.add(data);
					}
				}
				map.put(k, list);
			}



		} catch (Exception e) {

			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> deductionsUIFooterData()
	{

		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		List<String> list=new ArrayList<String>();

		try {

			List<WebElement> footerRow=driver.findElements(By.xpath("((//div[@class='cardFooter'])[2]/div/div)"));

			for(int j=1;j<footerRow.size();j++)
			{

				String data=footerRow.get(j).getText();
				list.add(data);

			}

			map.put(1, list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}




	public Map<Integer, List<String>> taxesUIData()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {

			int totalrownumber=driver.findElements(By.xpath("(//div[@class='cardBody'])[3]/div/div/..")).size();
			int colsize=driver.findElements(By.xpath("((//div[@class='cardBody'])[3]/div[@class='row ng-scope'])[1]/div")).size();
			for(int k=1;k<=totalrownumber;k++)
			{
				List<String> list=new ArrayList<String>();

				for(int i=1;i<=colsize;i++)
				{



					String data=driver.findElement(By.xpath("(((//div[@class='cardBody'])[3]/div[@class='row ng-scope'])["+k+"]/div)["+i+"]")).getText();
					if(!data.equals(""))
					{
						list.add(data);
					}
				}
				map.put(k, list);
			}



		} catch (Exception e) {

			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> taxesUIFooterData()
	{

		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		List<String> list=new ArrayList<String>();

		try {

			List<WebElement> footerRow=driver.findElements(By.xpath("((//div[@class='cardFooter'])[3]/div/div)"));

			for(int j=1;j<footerRow.size();j++)
			{

				String data=footerRow.get(j).getText();
				list.add(data);

			}

			map.put(1, list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}




	public Map<Integer, List<String>> erContributionsUIData()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {

			int totalrownumber=driver.findElements(By.xpath("(//div[@class='cardBody'])[4]/div/div/..")).size();
			int colsize=driver.findElements(By.xpath("((//div[@class='cardBody'])[4]/div[@class='row ng-scope'])[1]/div")).size();
			for(int k=1;k<=totalrownumber;k++)
			{
				List<String> list=new ArrayList<String>();

				for(int i=1;i<=colsize;i++)
				{



					String data=driver.findElement(By.xpath("(((//div[@class='cardBody'])[4]/div[@class='row ng-scope'])["+k+"]/div)["+i+"]")).getText();
					if(!data.equals(""))
					{
						list.add(data);
					}
				}
				map.put(k, list);
			}



		} catch (Exception e) {

			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> erContributionsUIFooterData()
	{

		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		List<String> list=new ArrayList<String>();

		try {

			List<WebElement> footerRow=driver.findElements(By.xpath("((//div[@class='cardFooter'])[4]/div/div)"));

			for(int j=1;j<footerRow.size();j++)
			{

				String data=footerRow.get(j).getText();
				list.add(data);

			}

			map.put(1, list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}







	public Map<Integer, List<String>> erTaxesUIData()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {

			int totalrownumber=driver.findElements(By.xpath("(//div[@class='cardBody'])[5]/div/div/..")).size();
			int colsize=driver.findElements(By.xpath("((//div[@class='cardBody'])[5]/div[@class='row ng-scope'])[1]/div")).size();
			for(int k=1;k<=totalrownumber;k++)
			{
				List<String> list=new ArrayList<String>();

				for(int i=1;i<=colsize;i++)
				{



					String data=driver.findElement(By.xpath("(((//div[@class='cardBody'])[5]/div[@class='row ng-scope'])["+k+"]/div)["+i+"]")).getText();
					if(!data.equals(""))
					{
						list.add(data);
					}
				}
				map.put(k, list);
			}



		} catch (Exception e) {

			e.printStackTrace();
		}
		return map;

	}

	public Map<Integer, List<String>> erTaxesUIFooterData()
	{

		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();
		List<String> list=new ArrayList<String>();

		try {

			List<WebElement> footerRow=driver.findElements(By.xpath("((//div[@class='cardFooter'])[5]/div/div)"));

			for(int j=1;j<footerRow.size();j++)
			{

				String data=footerRow.get(j).getText();
				list.add(data);

			}

			map.put(1, list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}



	public Map<Integer, List<String>> netPayDistribution()
	{
		Map<Integer, List<String>> map=new LinkedHashMap<Integer, List<String>>();

		try {


			int rowsize=driver.findElements(By.xpath("//div[contains(@class,'gutter10 ng-scope')]")).size();

			for(int i=1;i<=rowsize;i++)
			{
				List<String> list=new ArrayList<String>();
				int colsize=driver.findElements(By.xpath("(//div[contains(@class,'gutter10 ng-scope')])["+i+"]/div/div")).size();


				for(int j=1;j<=colsize;j++)
				{


					String text=driver.findElement(By.xpath("(//div[contains(@class,'gutter10 ng-scope')])["+i+"]/div/div["+j+"]")).getText();	
					list.add(text);	
				}
				map.put(i, list);



			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;


	}



}
