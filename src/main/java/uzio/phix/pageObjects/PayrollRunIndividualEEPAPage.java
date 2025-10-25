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

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrollRunIndividualEEPAPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//li/a/span[contains(.,'Employees')]/..")
	public WebElement eemainMenuLink;
	
		
	@FindBy(xpath = "//a/span[contains(.,'Payroll')]/..")
	public WebElement payrollMainMenuLink;
	
	@FindBy(xpath = "//button[contains(.,'Back')]")
	public WebElement backBtn;
	
	@FindBy(xpath = "//button[contains(.,'Resume Regular Payroll')]")
	public WebElement resumeRegularPayrollBtn;
	
	@FindBy(xpath = "(//p[@class='text-center ng-binding'])[1]")
	public WebElement payrollDate;
	
	

	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	
	public void clickonPayrollMainMenuLink()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	public void clickonresumeRegularPayrollBtn()
	{
		function.clickUsingwait(resumeRegularPayrollBtn, "Resume Regular Payroll");
	}
	
	public void clickonBackButton()
	{
		function.clickUsingwait(backBtn, "Back button");
	}
	public void clickuserNameLink(String userName)
	{
		try {
			int size_1_link=driver.findElements(By.xpath("//li[@class='active']/a[starts-with(text(),'1')]")).size();
			if(size_1_link==0)
			{
			driver.findElement(By.xpath("//a[starts-with(text(),'1')]")).click();
			}
			A:while(true) {
			int size=driver.findElements(By.xpath("//a[contains(.,'"+userName.split(" ")[0].toString()+"')]")).size();
			if(size>0)
			{
			driver.findElement(By.xpath("//a[contains(.,'"+userName.split(" ")[0].toString()+"')]")).click();
			Thread.sleep(5000);
			break A;
			}
			else
			{
				driver.findElement(By.xpath("//a[starts-with(text(),'Next')]")).click();
				Thread.sleep(5000);
			}
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public boolean individuallEE2gridverification() {
		
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Adam Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		List<String> list2=hourAndEarning.get(2);
		List<String> list3=hourAndEarning.get(3);
		List<String> list4=hourAndEarning.get(4);
		List<String> list5=hourAndEarning.get(5);
		List<String> list6=hourAndEarning.get(6);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list7=hourAndearningfooter.get(1);
		
		Map<Integer, List<String>> deductionsUI=deductionsUIData();
		List<String> list8=deductionsUI.get(1);
		List<String> list9=deductionsUI.get(2);
		List<String> list10=deductionsUI.get(3);
		
		Map<Integer, List<String>> deductionsfooter=deductionsUIFooterData();
		List<String> list12=deductionsfooter.get(1);
		
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list13=taxesUI.get(1);
		List<String> list14=taxesUI.get(2);
		List<String> list28=taxesUI.get(3);
		
		List<String> list29=taxesUI.get(4);
		List<String> list30=taxesUI.get(5);
		List<String> list31=taxesUI.get(6);
		List<String> list32=taxesUI.get(7);
		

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

		List<String> row1 = Stream.of(list1,list7,list8,list12,list13,list15,list16,list17,list18,list19,list22,list23,list27  )
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		uiMap.put(1, row1);
		
		List<String> row2 = Stream.of(list2,list9,list14,list20,list24)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		uiMap.put(2, row2);
		
		List<String> row3 = Stream.of(list3,list10,list28,list21,list25)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		uiMap.put(3, row3);
		
		List<String> row4 = Stream.of(list4,list29,list26)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row5 = Stream.of(list5,list30)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row6 = Stream.of(list6,list31)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		uiMap.put(4, row4);
		uiMap.put(5, row5);
		uiMap.put(6, row6);
		uiMap.put(7, list32);
        flag=uiMap.equals(data);
        

		  if(!(hourAndEarning.size()==6 && hourAndearningfooter.size()==1 &&
				  deductionsUI.size()==3 && deductionsfooter.size()==1 &&
	            	taxesUI.size()==7 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	erContributionsUI.size()==3 && erContributionsfooter.size()==1 &&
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
	
	
	public boolean individuallEE1gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Aaron Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		List<String> list20=taxesUI.get(7);
		
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		uiMap.put(7, list20);
		
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==7 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	
	public boolean individuallEE3gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Aiken Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		List<String> list20=taxesUI.get(7);
		List<String> list21=taxesUI.get(8);
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		uiMap.put(7, list20);
		uiMap.put(8, list21);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==8 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	
	
	
	
	
	
	public boolean individuallEE4gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Aldrich Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		List<String> list20=taxesUI.get(7);
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		List<String> list21=ertaxesUI.get(5);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row5 = Stream.of(list18,list21)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, row5);
		uiMap.put(6, list19);
		uiMap.put(7, list20);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==7 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==5 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}	
	
	
	
	
	public boolean individuallEE5gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Alexander Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		List<String> list18=taxesUI.get(5);
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row5 = Stream.of(list18)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, row5);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==5 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==1 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}	
	
	
	
	
	
	
	
	
	
	public boolean individuallEE8gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Chrish Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==6 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	
	
	
	
	public boolean individuallEE9gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE David Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		List<String> list20=taxesUI.get(7);
		List<String> list21=taxesUI.get(8);
		List<String> list22=taxesUI.get(9);
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		uiMap.put(7, list20);
		uiMap.put(8, list21);
		uiMap.put(9, list22);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==8 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	
	public boolean individuallEE10gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Smith Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==9 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	public boolean individuallEE11gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Mathew Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==5 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	public boolean individuallEE12gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Tim Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		List<String> list18=taxesUI.get(5);
		List<String> list19=taxesUI.get(6);
		List<String> list20=taxesUI.get(7);
		List<String> list21=taxesUI.get(8);
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list18);
		uiMap.put(6, list19);
		uiMap.put(7, list20);
		uiMap.put(8, list21);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==8 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	
	public boolean individuallEE13gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Pat Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==4 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	
	public boolean individuallEE14gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Nathan Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list12=taxesUI.get(2);
		List<String> list13=taxesUI.get(3);
		List<String> list14=taxesUI.get(4);
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list15=ertaxesUI.get(2);
		List<String> list16=ertaxesUI.get(3);
		List<String> list17=ertaxesUI.get(4);
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list11=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list11)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list12,list15)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row3 = Stream.of(list13,list16)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		List<String> row4 = Stream.of(list14,list17)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==4 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		
		
	
	}
	
	
	
	public boolean individuallEE15gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationPA", "EE Mitchel Payroll Grid");
 		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();
 
         
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list5=taxesUI.get(1);
		List<String> list11=taxesUI.get(2);
		List<String> list12=taxesUI.get(3);
		List<String> list13=taxesUI.get(4);
		List<String> list14=taxesUI.get(5);
		List<String> list15=taxesUI.get(6);
		List<String> list16=taxesUI.get(7);
		List<String> list17=taxesUI.get(8);
		
		
		
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list6=taxesfooter.get(1);
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list7=netPayUI.get(1);
		List<String> list8=netPayUI.get(2);
		List<String> list9=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list10=ertaxesUI.get(1);
		List<String> list22=ertaxesUI.get(2);
		List<String> list23=ertaxesUI.get(3);
		List<String> list24=ertaxesUI.get(4);
		
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list21=ertaxesfooter.get(1);
		
         list8.remove(0);
         list9.remove(0);
		

		List<String> row1 = Stream.of(list1,list2,list5,list6,list7,list8,list9,list10,list21)
                .flatMap(Collection::stream)
                .collect(Collectors.toList()); 
		
		List<String> row2 = Stream.of(list11,list22)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
		
		List<String> row3 = Stream.of(list12,list23)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
		List<String> row4 = Stream.of(list13,list24)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
		
		uiMap.put(1, row1);
		uiMap.put(2, row2);
		uiMap.put(3, row3);
		uiMap.put(4, row4);
		uiMap.put(5, list14);
		uiMap.put(6, list15);
		uiMap.put(7, list16);
		uiMap.put(8, list17);
		 boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
		    boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
		 	

		    if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
	            	taxesUI.size()==8 && taxesfooter.size()==1 && netPayUI.size()==3 &&
	            	ertaxesUI.size()==4 && ertaxesfooter.size()==1 && deductionflag && contributionflag  )
	            		 
	            		)		
	        {
	        	flag=false;
	        }
		
		
        flag=uiMap.equals(data);
			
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
