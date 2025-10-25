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


public class PayrollApproveForThirdPayCheckNJPage extends BaseTestClass {
	
	
	@FindBy(xpath = "//button[contains(text(),'Back')]")
	public WebElement backBtn;
	
	@FindBy(xpath = "//button[contains(.,'Start Regular Payroll')]")
	public WebElement startRegularPayrollBtn;
	
	@FindBy(xpath = "//div[div[contains(text(),'Deductions')]]//div[contains(text(),'No deductions for this pay period.')]")
	public WebElement erdeductionNoData_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Taxes')]][//div[contains(text(),'Federal Income Tax')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement fitzeroTaxData_txt;
	
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Taxes')]][//div[contains(text(),'FICA')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement ficazeroTaxData_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Taxes')]][//div[contains(text(),'Medicare')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement medicarezeroTaxData_txt;
	
	
	
	
	
	@FindBy(xpath = "//div[div[contains(text(),'Employer Contributions')]]//div[contains(text(),'No contributions for this pay period')]")
	public WebElement ercontributionNoData_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Employer Taxes')]][//div[contains(text(),'Employer FICA Tax')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement erficatax_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Employer Taxes')]][//div[contains(text(),'Employer Medicare Tax')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement ermedicaretax_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Employer Taxes')]][//div[contains(text(),'Federal Unemployment Tax')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement erfuttax_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Employer Taxes')]][//div[contains(text(),'NJ State Unemployment Tax')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement newjersysut_txt;
	
	@FindBy(xpath = "(//div[div[starts-with(text(),'Employer Taxes')]][//div[contains(text(),'NJ Work Force Development')]]//div[contains(text(),'$0.00')])[1]")
	public WebElement newjersyforcedevelopmentetax_txt;
	
	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	public void clickOnBackButton()
	{
		function.clickUsingJavascript(backBtn, "clicked on Back button");
	}
	
	 public boolean verifyERAndEETaxesUI()
	   {
		 boolean flag=false;
		   try {
			   
			 boolean flag1=function.isElementPresent(erdeductionNoData_txt, "Verify No deductions for this pay period. For Deductions"); 
			 boolean flag2= function.isElementPresent(fitzeroTaxData_txt, "Verify Federal Income Tax and Amount For Taxes"); 
			 boolean flag3= function.isElementPresent(ercontributionNoData_txt, "verify No contributions for this pay period for Employer Contribution"); 
			 boolean flag4=function.isElementPresent(newjersysut_txt, "Verify New Jersey State Unemployment Tax Tax And Amount $0.00"); 
			 boolean flag5=function.isElementPresent(newjersyforcedevelopmentetax_txt, "Verify NJ Work Force Developmen Tax And Amount $0.00"); 
			 boolean flag6=function.isElementPresent(erficatax_txt, "Verify Employer  Tax And Amount $0.00"); 
			 boolean flag7=function.isElementPresent(ermedicaretax_txt, "Verify Employer Medicare Tax And Amount $0.00"); 
			 boolean flag8=function.isElementPresent(erfuttax_txt, "Verify Federal Unemployment Tax And Amount $0.00"); 
			 boolean flag9=function.isElementPresent(ficazeroTaxData_txt, "Verify FICA Tax And Amount $0.00"); 
			 boolean flag10=function.isElementPresent(medicarezeroTaxData_txt, "Verify Medicare Tax And Amount $0.00"); 

			 
			 if(flag1 && flag2 && flag3 && flag4 && flag5 && flag6 && flag7 && flag8 && flag9 && flag10)
			 {
				 flag=true;
				 
			 }
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
		   
	   }
	
	public void clickonStartRegularPayrollButton()
	{
		function.clickUsingJavascript(startRegularPayrollBtn, "Start Regular Button");
	}
	
		 
   public void clickonFourthUserLink(String userName)
   {
	   try {

		   WebElement element =driver.findElement(By.xpath("//a[contains(.,'"+userName+"')]"));
			  function.clickUsingJavascript(element, "");
		   childTest.log(Status.PASS, MarkupHelper.createLabel("Sucessfully clicked on link for "+userName+"", ExtentColor.GREEN));
       
	} catch (Exception e) {
		 childTest.log(Status.FAIL, MarkupHelper.createLabel("Failed to click on link for "+userName+"", ExtentColor.RED));
		e.printStackTrace();
	}
   }
		 
   public boolean individuallEE1gridverification()
	{
		boolean flag=false;
		try {
			
		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader("EmployeePayrollGridVerificationNJ", "Third PayCheck Payroll Grid");
		Map<Integer, List<String>> uiMap=new LinkedHashMap<Integer, List<String>>();

        
		Map<Integer, List<String>> hourAndEarning=hourAndEarningUIData();
		List<String> list1=hourAndEarning.get(1);
		
		Map<Integer, List<String>> hourAndearningfooter=hourAndearningFooter();
		List<String> list2=hourAndearningfooter.get(1);
		
		Map<Integer, List<String>> taxesUI=taxesUIData();
		List<String> list4=taxesUI.get(1);
		List<String> list5=taxesUI.get(2);
		List<String> list6=taxesUI.get(3);
		List<String> list16=taxesUI.get(4);
		List<String> list19=taxesUI.get(5);
		List<String> list20=taxesUI.get(6);
		List<String> list21=taxesUI.get(7);
		List<String> list23=taxesUI.get(8);
		
		Map<Integer, List<String>> taxesfooter=taxesUIFooterData();
		List<String> list7=taxesfooter.get(1);
		
		Map<Integer, List<String>> netPayUI=netPayDistribution();
		List<String> list8=netPayUI.get(1);
		List<String> list9=netPayUI.get(2);
		List<String> list10=netPayUI.get(3);
		
		Map<Integer, List<String>> ertaxesUI=erTaxesUIData();
		List<String> list11=ertaxesUI.get(1);
		List<String> list12=ertaxesUI.get(2);
		List<String> list13=ertaxesUI.get(3);
		List<String> list14=ertaxesUI.get(4);
		List<String> list17=ertaxesUI.get(5);
		List<String> list22=ertaxesUI.get(6);
		
		Map<Integer, List<String>> ertaxesfooter=erTaxesUIFooterData();
		List<String> list15=ertaxesfooter.get(1);
		
        list9.remove(0);
        list10.remove(0);
        
       
	    

		List<String> row1 = Stream.of(list1,list2,list4,list7,list8,list9,list10,list11,list15)
               .flatMap(Collection::stream)
               .collect(Collectors.toList()); 
		uiMap.put(1, row1);
		
		List<String> row2 = Stream.of(list5,list12)
               .flatMap(Collection::stream)
               .collect(Collectors.toList()); 
		uiMap.put(2, row2);
		
		List<String> row3 = Stream.of(list6,list13)
               .flatMap(Collection::stream)
               .collect(Collectors.toList()); 
		uiMap.put(3, row3);
		
		List<String> row4 = Stream.of(list16,list14)
               .flatMap(Collection::stream)
               .collect(Collectors.toList());
		List<String> row5 = Stream.of(list19,list17)
               .flatMap(Collection::stream)
               .collect(Collectors.toList());
		List<String> row6 = Stream.of(list20,list22)
	               .flatMap(Collection::stream)
	               .collect(Collectors.toList());
		
		
		uiMap.put(4, row4);
		uiMap.put(5, row5);
		uiMap.put(6, row6);
		uiMap.put(7, list21);
		uiMap.put(8, list23);
       flag=uiMap.equals(data);
       System.out.println(uiMap);
       System.out.println(data);
       boolean deductionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No deductions for this pay period.')]")).isDisplayed();
       boolean contributionflag=driver.findElement(By.xpath("//div[@class='cardBody'][contains(.,'No contributions for this pay period')]")).isDisplayed();
	
       if(!(hourAndEarning.size()==1 && hourAndearningfooter.size()==1 &&
           	taxesUI.size()==8 && taxesfooter.size()==1 && netPayUI.size()==3 &&
           	ertaxesUI.size()==6 && ertaxesfooter.size()==1 && deductionflag && contributionflag)
           		 
           		)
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
