package uzio.phix.pageObjects;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import uzio.phix.utilities.ApplicationCommonFunction;
import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.ExcelUtils;


public class PayrollApproveAndLastPayrollPage extends BaseTestClass {
	
	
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
	
	@FindBy(xpath = "(//div[strong[contains(.,'Pay Date')]])[1]/following-sibling::div")
	public WebElement payDate;
	
	@FindBy(xpath = "(//div[strong[contains(.,'Approved By')]])[1]/following-sibling::div")
	public WebElement approvedbyEE;
	
	@FindBy(xpath = "(//tr/td[strong[contains(.,'Total Employees')]])[1]/following-sibling::td")
	public WebElement numberofEE;
	
	@FindBy(xpath = "(//tr/td[strong[contains(.,'Gross')]])[1]/following-sibling::td/div")
	public WebElement grossPay;
	
	@FindBy(xpath = "(//tr/td[strong[contains(.,'Net')]])[1]/following-sibling::td/div")
	public WebElement netPay;
	
	@FindBy(xpath = "//p[@class='text-center ng-binding']")
	public WebElement upcomingPayrollDate;
	
	@FindBy(xpath = "(//div[strong[contains(.,'Pay Date')]])/following-sibling::div")
	public WebElement  currentpayDate;
	
	@FindBy(xpath = "//button[contains(.,'Approve Payroll')]")
	public WebElement  approvePayrollBtn;
	
	@FindBy(xpath = "//button[contains(.,'Yes')]")
	public WebElement  yesBtn;
	
	
	

	
	ApplicationCommonFunction function=new ApplicationCommonFunction();
	
	
	public void clickonPayrollMainMenuLink()
	{
		function.clickUsingJavascript(payrollMainMenuLink, "Payroll Main Menu");
	}
	public void clickonresumeRegularPayrollBtn()
	{
		function.clickUsingwait(resumeRegularPayrollBtn, "Resume Regular Payroll");
	}
	
   public void clickonApprovePayroll()
   {
	   try {
		Thread.sleep(7000);
		   function.clickUsingwait(approvePayrollBtn, "Approve Payroll button");
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
   }
	
   public void clickonYesButton()
   {
	   try {
		   Thread.sleep(12000);
		   function.clickUsingwait(yesBtn, "yes button");
		Thread.sleep(10000);
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
   }
	
   
	public List<String> getPayrollDateAndPayDate()
	{
		List<String> list=new ArrayList<String>();
		   try {
			   String currentpayrollDatetext=upcomingPayrollDate.getText();
			   String currentpayDatetext=currentpayDate.getText();
			   list.add(currentpayrollDatetext);
			   list.add(currentpayDatetext);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	public boolean lastPayrollRunGridVerificationVA(String empName,String currentpayrollDatetext,String currentpayDatetext,String xlsName)
	{
		boolean flag=false;
	 try {
		 

		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader(xlsName, "Last Payroll");
        List<String> list=data.get(1);
        
	   
		 
       String payrollDateText=payrollDate.getText();
       String payDateText=payDate.getText();
       String approvedByText=approvedbyEE.getText();
       String splitEEName[]=approvedByText.split(" ");
       String eeName=splitEEName[0].toString()+splitEEName[1].toString();
       String totalEE=numberofEE.getText();
       String grossPayText=grossPay.getText();
       String netPayText=netPay.getText();
	   

       boolean flag_currentPayrollDate=currentpayrollDatetext.equals(payrollDateText);
       boolean flag_currentPayDate=currentpayDatetext.equals(payDateText);
       boolean flag_approvedBy=eeName.equals(empName.split("@")[0].toString());
       boolean flag_totalEE=totalEE.equals("6");
       boolean flag_gross= grossPayText.equals(list.get(0).toString());
       boolean flag_net= netPayText.equals(list.get(1).toString());
       childTest.log(Status.PASS, MarkupHelper.createLabel("Current payroll"+currentpayrollDatetext+"  and "+payrollDateText+"", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Pay date"+currentpayDatetext+" and "+payDateText+" ", ExtentColor.GREEN));
	   
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Gross Pay "+grossPayText+" and "+list.get(0).toString()+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Net Pay  "+netPayText+" and "+list.get(1).toString()+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Total EE "+totalEE+"  ", ExtentColor.GREEN));

       if(flag_currentPayrollDate && flag_currentPayDate && flag_approvedBy && flag_totalEE && flag_gross && flag_net)
       {
    	  flag=true; 
       }
	 
		 
		 
		 
	} catch (Exception e) {
		e.printStackTrace();
	}
	return flag;	
		
		
	}
	public boolean lastPayrollRunGridVerification(String empName,String currentpayrollDatetext,String currentpayDatetext,String xlsName)
	{
		boolean flag=false;
	 try {
		 

		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader(xlsName, "Last Payroll");
        List<String> list=data.get(1);
        
	   
		 
       String payrollDateText=payrollDate.getText();
       String payDateText=payDate.getText();
       String approvedByText=approvedbyEE.getText();
       String splitEEName[]=approvedByText.split(" ");
       String eeName=splitEEName[0].toString()+splitEEName[1].toString();
       String totalEE=numberofEE.getText();
       String grossPayText=grossPay.getText();
       String netPayText=netPay.getText();
	   

       boolean flag_currentPayrollDate=currentpayrollDatetext.equals(payrollDateText);
       boolean flag_currentPayDate=currentpayDatetext.equals(payDateText);
       boolean flag_approvedBy=eeName.equals(empName.split("@")[0].toString());
       boolean flag_totalEE=totalEE.equals("5");
       boolean flag_gross= grossPayText.equals(list.get(0).toString());
       boolean flag_net= netPayText.equals(list.get(1).toString());
       childTest.log(Status.PASS, MarkupHelper.createLabel("Current payroll"+currentpayrollDatetext+"  and "+payrollDateText+"", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Pay date"+currentpayDatetext+" and "+payDateText+" ", ExtentColor.GREEN));
	   
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Gross Pay "+grossPayText+" and "+list.get(0).toString()+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Net Pay  "+netPayText+" and "+list.get(1).toString()+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Total EE "+totalEE+"  ", ExtentColor.GREEN));

       if(flag_currentPayrollDate && flag_currentPayDate && flag_approvedBy && flag_totalEE && flag_gross && flag_net)
       {
    	  flag=true; 
       }
	 
		 
		 
		 
	} catch (Exception e) {
		e.printStackTrace();
	}
	return flag;	
		
		
	}
	
	public boolean lastPayrollRunGridVerification_Quaterly(String empName,String currentpayrollDatetext,String currentpayDatetext,String xlsName)
	{
		boolean flag=false;
	 try {
		 

		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader(xlsName, "Last Payroll_Quaterly");
        List<String> list=data.get(1);
        
	   
		 
       String payrollDateText=payrollDate.getText();
       String payDateText=payDate.getText();
       String approvedByText=approvedbyEE.getText();
       String splitEEName[]=approvedByText.split(" ");
       String eeName=splitEEName[0].toString()+splitEEName[1].toString();
       String totalEE=numberofEE.getText();
       String grossPayText=grossPay.getText();
       String netPayText=netPay.getText();
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Gross Pay "+grossPayText+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Net Pay  "+netPayText+" ", ExtentColor.GREEN));

       boolean flag_currentPayrollDate=currentpayrollDatetext.equals(payrollDateText);
       boolean flag_currentPayDate=currentpayDatetext.equals(payDateText);
       boolean flag_approvedBy=eeName.equals(empName.split("@")[0].toString());
       boolean flag_totalEE=totalEE.equals("5");
       boolean flag_gross= grossPayText.equals(list.get(0).toString());
       boolean flag_net= netPayText.equals(list.get(1).toString());


       if(flag_currentPayrollDate && flag_currentPayDate && flag_approvedBy && flag_totalEE && flag_gross && flag_net)
       {
    	  flag=true; 
       }
	 
		 
		 
		 
	} catch (Exception e) {
		e.printStackTrace();
	}
	return flag;	
		
		
	}
	
	
	public boolean MNlastPayrollRunGridVerification(String empName,String currentpayrollDatetext,String currentpayDatetext,String xlsName)
	{
		boolean flag=false;
	 try {
		 

		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader(xlsName, "Last Payroll");
        List<String> list=data.get(1);
        
	   
		 
       String payrollDateText=payrollDate.getText();
       String payDateText=payDate.getText();
       String approvedByText=approvedbyEE.getText();
       String splitEEName[]=approvedByText.split(" ");
       String eeName=splitEEName[0].toString()+splitEEName[1].toString();
       String totalEE=numberofEE.getText();
       String grossPayText=grossPay.getText();
       String netPayText=netPay.getText();
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Gross Pay "+grossPayText+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Net Pay  "+netPayText+" ", ExtentColor.GREEN));

       boolean flag_currentPayrollDate=currentpayrollDatetext.equals(payrollDateText);
       boolean flag_currentPayDate=currentpayDatetext.equals(payDateText);
       boolean flag_approvedBy=eeName.equals(empName.split("@")[0].toString());
       boolean flag_totalEE=totalEE.equals("6");
       boolean flag_gross= grossPayText.equals(list.get(0).toString());
       boolean flag_net= netPayText.equals(list.get(1).toString());


       if(flag_currentPayrollDate && flag_currentPayDate && flag_approvedBy && flag_totalEE && flag_gross && flag_net)
       {
    	  flag=true; 
       }
	 
		 
		 
		 
	} catch (Exception e) {
		e.printStackTrace();
	}
	return flag;	
		
		
	}
	
	
	
	public boolean PAlastPayrollRunGridVerification(String empName,String currentpayrollDatetext,String currentpayDatetext,String xlsName)
	{
		boolean flag=false;
	 try {
		 

		Map<Integer, List<String>> data=ExcelUtils.readxlsAllrowDataWithoutHeader(xlsName, "Last Payroll");
        List<String> list=data.get(1);
        
	   
		 
       String payrollDateText=payrollDate.getText();
       String payDateText=payDate.getText();
       String approvedByText=approvedbyEE.getText();
       String splitEEName[]=approvedByText.split(" ");
       String eeName=splitEEName[0].toString()+splitEEName[1].toString();
       String totalEE=numberofEE.getText();
       String grossPayText=grossPay.getText();
       String netPayText=netPay.getText();
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Gross Pay "+grossPayText+" ", ExtentColor.GREEN));
	   childTest.log(Status.PASS, MarkupHelper.createLabel("Net Pay  "+netPayText+" ", ExtentColor.GREEN));

       boolean flag_currentPayrollDate=currentpayrollDatetext.equals(payrollDateText);
       boolean flag_currentPayDate=currentpayDatetext.equals(payDateText);
       boolean flag_approvedBy=eeName.equals(empName.split("@")[0].toString());
       boolean flag_totalEE=totalEE.equals("13");
       boolean flag_gross= grossPayText.equals(list.get(0).toString());
       boolean flag_net= netPayText.equals(list.get(1).toString());

	   childTest.log(Status.PASS, MarkupHelper.createLabel("Gross Pay "+flag_totalEE+" "+totalEE, ExtentColor.GREEN));

       if(flag_currentPayrollDate && flag_currentPayDate && flag_approvedBy && flag_totalEE && flag_gross && flag_net)
       {
    	  flag=true; 
       }
	 
		 
		 
		 
	} catch (Exception e) {
		e.printStackTrace();
	}
	return flag;	
		
		
	}
	
	

	
	
}
