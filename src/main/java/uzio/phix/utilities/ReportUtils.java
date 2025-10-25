package uzio.phix.utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * 
 * Extent reports are used for this framework for reporting the end results. This class has all the reporting logic written related to extent reports.
 * 
 * @author Gaurav Arora
 *
 */
public class ReportUtils
{
	public static ExtentSparkReporter htmlreporter;
	public static ExtentReports extent;
	public static ExtentTest Parenttest;
	public static ExtentTest childTest;
	public static String sysdate = getSysDate();

	public static void LaunchReport() throws IOException{
		htmlreporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/AutomationResultReports/phix "+sysdate+".html");
		extent = new ExtentReports();
		extent.attachReporter(htmlreporter);
		extent.setSystemInfo("TestingType", "Functional Testing");
		extent.setSystemInfo("Product", "Phix");
		extent.setSystemInfo("Environment", "DEV01");
		htmlreporter.config().setDocumentTitle("Automation Test Suite");
		htmlreporter.config().setReportName("UZIO Product Automation Testing Report");
	//	htmlreporter.config().setTestViewChartLocation(ChartLocation.TOP);
		htmlreporter.config().setTheme(Theme.STANDARD);
	}

	public static void FlushReport(){
		extent.flush();
	}
	public static ExtentTest Result(String methodName) {
		Parenttest = extent.createTest(methodName);
		return(Parenttest);
	}
	public static String getSysDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("ddMMM-HHmm");  
		Date date = new Date(); 
		return(formatter.format(date).toString());
	}
	
}
