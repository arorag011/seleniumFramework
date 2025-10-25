package uzio.phix.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

/**
 * 
 * This class provides utilities to access excel sheets which will be used throughout the test steps.
 * 
 * @author Gaurav Arora
 *
 */
public class ExcelUtils extends Reusables
{
	/**
	 * 
	 * Add employee Email(randomly generated) and SSNs(randomly generated) to the Employee census file.
	 * 	
	 */
	public static void AddEmployeesDataToCensus()    {
		try {
			String fileName = root+"/src/main/resources/Assets/Employee_Census_TimeOff.xlsm";
			List<String> employeelist1 = ExcelUtils.getMultipleRowsFromExcel("EmployeePaySetup", "FedTaxWithholdingDataPrior_PA").get("Employee Name");
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			List<String> emaillist=new ArrayList<String>();
			List<String> lastname=new ArrayList<String>();
			for(int i=0;i<employeelist1.size();i++)
			{
			int randomnumber=function.generateRandomNumber();
			String finalemailid="uzioemployee"+String.valueOf(randomnumber)+"@test.com";
			String lastnameEE="employee"+String.valueOf(randomnumber);
			  ExcelUtils.setExcelSingleCellValue("TimeOffTestData", "EEData",i+1, 0, finalemailid);
			  emaillist.add(finalemailid);
			  lastname.add(lastnameEE);
			
			}
			FileInputStream fileIn = new FileInputStream(new File(fileName));
			Workbook wb;
			wb = new XSSFWorkbook(OPCPackage.open(fileIn));
			Sheet sh =  wb.getSheetAt(1);
			Cell cl = null;
			String currentdate=function.firstDayOfMonth();
			//ArrayList<String> EmployeeEmail = generateEmployeeEmail();
			//ArrayList<String> SSN = generateEmployeeSSN();
			for(int i = 0;i<employeelist1.size();i++) {
				cl = sh.getRow(i+4).getCell(12);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(4);
				cl.setCellValue(lastname.get(i));
				cl = sh.getRow(i+4).getCell(20);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(34);
				cl.setCellValue(emaillist.get(i));
			}
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fileName));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(IOException e) {
			e.printStackTrace();	
		}catch(InvalidFormatException i) {
			i.printStackTrace();
		}
	}

	
	public static void modifyEmployeesDataToCensus(String filename,int eeCount,String storeEEIDXls,String EEDatasheetname)    {
		try {
			String fileName = root+"/src/main/resources/Assets/"+filename+".xlsm";
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			List<String> emaillist=new ArrayList<String>();
			List<String> lastname=new ArrayList<String>();
			for(int i=0;i<eeCount;i++)
			{
			int randomnumber=function.generateRandomNumber();
			String finalemailid="uzioemployee"+String.valueOf(randomnumber)+"@mailinator.com";
			String lastnameEE="employee"+String.valueOf(randomnumber);
			  ExcelUtils.setExcelSingleCellValue(storeEEIDXls, EEDatasheetname,i+1, 0, finalemailid);
			  emaillist.add(finalemailid);
			  lastname.add(lastnameEE);
			
			}
			FileInputStream fileIn = new FileInputStream(new File(fileName));
			Workbook wb;
			wb = new XSSFWorkbook(OPCPackage.open(fileIn));
			Sheet sh =  wb.getSheetAt(1);
			Cell cl = null;
			String currentdate=function.firstDayOfMonth();
			//ArrayList<String> EmployeeEmail = generateEmployeeEmail();
			//ArrayList<String> SSN = generateEmployeeSSN();
			for(int i = 0;i<eeCount;i++) {
				cl = sh.getRow(i+4).getCell(12);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(4);
				cl.setCellValue(lastname.get(i));
				
				cl = sh.getRow(i+4).getCell(2);
				cl.setCellValue("uzio");
				
				cl = sh.getRow(i+4).getCell(20);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(34);
				cl.setCellValue(emaillist.get(i));
			}
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fileName));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(IOException e) {
			e.printStackTrace();	
		}catch(InvalidFormatException i) {
			i.printStackTrace();
		}
	}

	
	public static void modifyEmployeesBenefitDataToCensus(String filename,int eeCount,String storeEEIDXls,String EEDatasheetname)    {
		try {
			String fileName = root+"/src/main/resources/Assets/"+filename+".xlsm";
			ApplicationCommonFunction function=new ApplicationCommonFunction();
			List<String> emaillist=new ArrayList<String>();
			List<String> lastname=new ArrayList<String>();
			for(int i=0;i<eeCount;i++)
			{
			int randomnumber=function.generateRandomNumber();
			String finalemailid="uzioemployee"+String.valueOf(randomnumber)+"@mailinator.com";
			String lastnameEE="employee"+String.valueOf(randomnumber);
			  ExcelUtils.setExcelSingleCellValue(storeEEIDXls, EEDatasheetname,i+1, 11, finalemailid);
			  emaillist.add(finalemailid);
			  lastname.add(lastnameEE);
			
			}
			FileInputStream fileIn = new FileInputStream(new File(fileName));
			Workbook wb;
			wb = new XSSFWorkbook(OPCPackage.open(fileIn));
			Sheet sh =  wb.getSheetAt(1);
			Cell cl = null;
			String currentdate=function.firstDayOfMonth();
			//ArrayList<String> EmployeeEmail = generateEmployeeEmail();
			//ArrayList<String> SSN = generateEmployeeSSN();
			for(int i = 0;i<eeCount;i++) {
				cl = sh.getRow(i+4).getCell(12);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(4);
				cl.setCellValue(lastname.get(i));
				
				cl = sh.getRow(i+4).getCell(10);
				cl.setCellValue("PA"+emaillist.get(i).replace("uzioemployee", "").replace("@mailinator.com", ""));
				
				cl = sh.getRow(i+4).getCell(2);
				cl.setCellValue("uzio");
				
				cl = sh.getRow(i+4).getCell(20);
				cl.setCellValue(currentdate);
				cl = sh.getRow(i+4).getCell(34);
				cl.setCellValue(emaillist.get(i));
			}
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fileName));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(IOException e) {
			e.printStackTrace();	
		}catch(InvalidFormatException i) {
			i.printStackTrace();
		}
	}

	
	/**
	 * 
	 * Add employee Email(randomly generated) and SSNs(randomly generated) to the Employee census file.
	 * 	
	 */
	public static void setExcelSingleCellValue(String xlsName,String SheetName,int rowNumber,int cellNumber,String erName)    {
		try {
			String fileName = root+"/src/main/resources/Assets/"+xlsName+".xlsx";
			FileInputStream fileIn = new FileInputStream(fileName);
			Workbook wb=WorkbookFactory.create(fileIn);
			
			Sheet sheet =  wb.getSheet(SheetName);
			System.out.println(sheet.getLastRowNum());
			Cell cell = sheet.getRow(rowNumber).getCell(cellNumber);
			cell.setCellValue(erName);
			
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fileName));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(Exception i) {
			i.printStackTrace();
		}
	}

	
	public static void setExcelAPISingleCellValue(String Enviornment,String xlsName,String SheetName,int rowNumber,int cellNumber,String erName)    {
		try {
			String fileName = root+"/APITestDataFolder/"+Enviornment+"/"+xlsName+".xlsx";
			FileInputStream fileIn = new FileInputStream(fileName);
			Workbook wb=WorkbookFactory.create(fileIn);
			
			Sheet sheet =  wb.getSheet(SheetName);
			System.out.println(sheet.getLastRowNum());
			Cell cell = sheet.getRow(rowNumber).getCell(cellNumber);
			cell.setCellValue(erName);
			
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fileName));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(Exception i) {
			i.printStackTrace();
		}
	}
	
	
	/**
	 * 
	 * Add employee Email(randomly generated) and SSNs(randomly generated) to the Employee census file.
	 * 	
	 */
	public static void setExcelSinglTemplateeCellValue(String fullxlspath,String SheetName,int rowNumber,int cellNumber,String erName)    {
		try {
			FileInputStream fileIn = new FileInputStream(fullxlspath);
			Workbook wb=WorkbookFactory.create(fileIn);
			
			Sheet sheet =  wb.getSheet(SheetName);
			System.out.println(sheet.getLastRowNum());
			Cell cell = sheet.getRow(rowNumber).getCell(cellNumber);
			cell.setCellValue(erName);
			
			fileIn.close();
			FileOutputStream output_file =new FileOutputStream(new File(fullxlspath));  
			wb.write(output_file);
			wb.close();
			output_file.close();
		}catch(Exception i) {
			i.printStackTrace();
		}
	}
	
	/**
	 * This method will add the current running test case to the sheet with description.
	 * 
	 * @param Filepath
	 * @param methodName
	 * @param Description
	 * 
	 * @throws IOException
	 * 
	 */
	public void addTestCaseToSheet(String Filepath, String methodName, String Description) throws IOException {
		FileInputStream file = new FileInputStream(new File(Filepath));
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sh =  wb.getSheet("StateTaxData");
		Map<String, Object[]> data = new TreeMap<String, Object[]>(); 
		data.put("1", new Object[]{methodName, Description}); 
		Set<String> keyset = data.keySet(); 
		int getRowCount = sh.getLastRowNum();
		int rownum = getRowCount+1; 
		for (String key : keyset) { 
			// this creates a new row in the sheet 
			Row row = sh.createRow(rownum++); 
			Object[] objArr = data.get(key); 
			int cellnum = 0; 
			for (Object obj : objArr) { 
				// this line creates a cell in the next column of that row 
				Cell cell = row.createCell(cellnum++); 
				cell.setCellValue((String)obj); 
			}
		}
		FileOutputStream out = new FileOutputStream(new File(Filepath)); 
		wb.write(out); 
		wb.close();
	}
	/**
	 * This method checks weather the running test case is already added to the sheet or not.
	 * 
	 * @param Filepath
	 * @param TestMethodName
	 * 
	 * @return True if test case is available in the sheet and false if not.
	 * 
	 * @throws IOException
	 */
	public boolean isTestCasePresent(String filePath, String TestMethodName) throws IOException {
		boolean flag = false;
		ArrayList<String> data = new ArrayList<String>(); 
		FileInputStream file = new FileInputStream(new File(filePath));
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sh =  wb.getSheetAt(0);
		int rowCount = sh.getLastRowNum()-sh.getFirstRowNum()+1; 
		for(int i=0;i<rowCount;i++) {
			data.add(sh.getRow(i).getCell(0).getStringCellValue());
		}
		for(int j= 0;j<data.size();j++) {
			if(data.get(j).equalsIgnoreCase(TestMethodName)) {
				flag = true;
				break;
			}
		}
		wb.close();
		return(flag);
	}

	/**
	 * This method fetches the company info data from payroll setup data file.
	 * 
	 * @return Hash map with field names as key and their values.
	 * 
	 */

	public static Map<String, String> getPayrollSetupData(String xlsName,String sheetName) {
		Map<String, String> map = new HashMap<String, String>();
		String path = root+"/src/main/resources/Assets/"+xlsName+".xlsx";
		try {
			FileInputStream file = new FileInputStream(new File(path));
			DataFormatter formatter = new DataFormatter();

			XSSFWorkbook wb = new XSSFWorkbook(file);
			XSSFSheet sh =  wb.getSheet(sheetName);
			Row fr = sh.getRow(0);
			Row SecondRow = sh.getRow(1);
			int cellCount = fr.getLastCellNum()-fr.getFirstCellNum();
			for(int i=0;i<cellCount;i++) {
				map.put(formatter.formatCellValue(fr.getCell(i)),formatter.formatCellValue(SecondRow.getCell(i)));
			}
			wb.close();
		}
		catch(IOException i) {
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createLabel("file not found see below exception "+"/r/n", ExtentColor.RED));
		}
		return(map);
	}

	
	
	
	
	/**
	 * 
	 * This method reads employee census data.
	 *
	 * @return Map with heading of the field as key and list of values associated with that heading.
	 * 
	 */
	public static Map<String, List<String>> getCensusData(String censusFileName) {

		Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
		try {
			String path = root+"/src/main/resources/Assets/"+censusFileName+".xlsm";
			FileInputStream fileIn = new FileInputStream(new File(path));
			Workbook wb = new XSSFWorkbook(OPCPackage.open(fileIn));
			Sheet sh = wb.getSheet("Employee Details");
			Row firstRow = sh.getRow(3);
			Cell cl ; 
			List <String> li ; 
			for(int i=0;i<firstRow.getLastCellNum();i++) {
				li = new ArrayList<String>();
				for(int j=4;j<14;j++) {
					cl =sh.getRow(j).getCell(i);
					if(cl==null) {
						continue;
					}else {
						if(sh.getRow(j).getCell(i).getCellType().toString().equalsIgnoreCase("Numeric")) {
							if(!cl.toString().equals("")) {
							li.add(cl.toString());	
							}
						}
						else
						{
							if(!sh.getRow(j).getCell(i).getStringCellValue().equals("")) {
						li.add(sh.getRow(j).getCell(i).getStringCellValue());	
							}
					}
					}
				}
				if(!li.isEmpty())
				{
				map.put(firstRow.getCell(i).getStringCellValue(), li);
				}
			}
			wb.close();
		}catch (Exception e) {
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createCodeBlock("The employee census is invalid."));
		}
		return map;
	}
	
	
	/**
	 * 
	 * This method reads employee census data.
	 *
	 * @return Map with heading of the field as key and list of values associated with that heading.
	 * 
	 */
	public static Map<String, List<String>> getCensusData() {

		Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
		try {
			String path = root+"/src/main/resources/Assets/Employee_Census.xlsm";
			FileInputStream fileIn = new FileInputStream(new File(path));
			Workbook wb = new XSSFWorkbook(OPCPackage.open(fileIn));
			Sheet sh = wb.getSheet("Employee Details");
			Row firstRow = sh.getRow(3);
			Cell cl ; 
			List <String> li ; 
			for(int i=0;i<firstRow.getLastCellNum();i++) {
				li = new ArrayList<String>();
				for(int j=4;j<14;j++) {
					cl =sh.getRow(j).getCell(i);
					if(cl==null) {
						continue;
					}else {
						if(sh.getRow(j).getCell(i).getCellType().toString().equalsIgnoreCase("Numeric")) {
							continue;
						}
						li.add(sh.getRow(j).getCell(i).getStringCellValue());	
					}
				}
				map.put(firstRow.getCell(i).getStringCellValue(), li);
			}
			wb.close();
		}catch (Exception e) {
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createCodeBlock("The employee census is invalid."));
		}
		return map;
	}	
	
	/**
	 * 
	 * This method reads the excel book and sheet given as parameter and returns a map with first rows column names as keys and list of values. 
	 * 
	 * @param bookName
	 * @param sheetName
	 * @return map<String, List<String>> type hash map with keys as heading provided in first row and values in a string type list
	 * 
	 */
	public static Map<String, List<String>> getMultipleRowsFromExcel(String bookName, String sheetName) {

		Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
		try {
			String path = root+"/src/main/resources/Assets/"+bookName+".xlsx";
			FileInputStream file = new FileInputStream(new File(path));
			XSSFWorkbook wb = new XSSFWorkbook(file);
			XSSFSheet sh =  wb.getSheet(sheetName);
			Row firstRow = sh.getRow(0);
			int totalRows = sh.getLastRowNum()-sh.getFirstRowNum()+1;
			List <String> li ;
			for(int i=0;i<firstRow.getLastCellNum();i++) {
				li = new ArrayList<String>();
				for(int j=1;j<totalRows;j++) {
					if(sh.getRow(j).getCell(i).getCellType().toString().equalsIgnoreCase("Numeric")) {
						double tempDoubleValue = sh.getRow(j).getCell(i).getNumericCellValue();
						String tempStringValue = Long.toString(Math.round(tempDoubleValue));
						li.add(tempStringValue);
					}else {
						li.add(sh.getRow(j).getCell(i).getStringCellValue());
					}
				}
				map.put(firstRow.getCell(i).getStringCellValue(), li);
			}
			wb.close();
		}catch(Exception i) {
			i.printStackTrace();
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createLabel("File input is either invalid or not found", ExtentColor.RED));
		}
		return(map);
	}
	
	/**
	 * 
	 * This method reads the excel book and sheet given as parameter and returns a map with first rows column names as keys and list of values. 
	 * 
	 * @param bookName
	 * @param sheetName
	 * @return map<String, List<String>> type hash map with keys as heading provided in first row and values in a string type list
	 * 
	 */
	public static Map<String, List<String>> getMultipleRowsFromCensus(String bookName, String sheetName) {

		Map<String, List<String>> map = new HashMap<String, List<String>>();
		try {
			String path = root+"/src/main/resources/Assets/"+bookName+".xlsm";
			FileInputStream file = new FileInputStream(new File(path));
			XSSFWorkbook wb = new XSSFWorkbook(file);
			XSSFSheet sh =  wb.getSheet(sheetName);
			Row firstRow = sh.getRow(0);
			int totalRows = sh.getLastRowNum()-sh.getFirstRowNum()+1;
			List <String> li ;
			for(int i=0;i<firstRow.getLastCellNum();i++) {
				li = new ArrayList<String>();
				for(int j=1;j<totalRows;j++) {
					if(sh.getRow(j).getCell(i).getCellType().toString().equalsIgnoreCase("Numeric")) {
						double tempDoubleValue = sh.getRow(j).getCell(i).getNumericCellValue();
						String tempStringValue = Long.toString(Math.round(tempDoubleValue));
						li.add(tempStringValue);
					}else {
						li.add(sh.getRow(j).getCell(i).getStringCellValue());
					}
				}
				map.put(firstRow.getCell(i).getStringCellValue(), li);
			}
			wb.close();
		}
		catch(Exception i) {
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createLabel("File input is either invalid or not found", ExtentColor.RED));
		}
		return(map);
	}
	
	
	/**
	 * 
	 * @param xlsfilename
	 * @param sheetname
	 * @return
	 */
	
	public static Map<Integer, List<String>>  readxlsAllrowDataWithoutHeader(String xlsfilename,String sheetname)
	{
		
	Map<Integer, List<String>> map=new HashMap<Integer, List<String>>();
	try {
	 
	 
	List<String> list = null;
	 
	String path = root+"/src/main/resources/Assets/"+xlsfilename+".xlsx";
	 
	FileInputStream file=new FileInputStream(path);
	 
	 
	Workbook workbook=WorkbookFactory.create(file);
	 
	Sheet sheet=workbook.getSheet(sheetname);
	
	
	Iterator<Row> row=sheet.rowIterator();
	int count=0;
	while(row.hasNext())
	{
		
		
		Row rowvalue=row.next();
		
		Iterator<Cell> cellitr=rowvalue.cellIterator();
		
		list=new ArrayList<String>();
		
		while(cellitr.hasNext())
		{
			
			
			
			Cell cellvalue=cellitr.next();
			
			
			
			switch (cellvalue.getCellType()) {
			
			case STRING:
				list.add(cellvalue.getStringCellValue());
				break;
            case NUMERIC:
            	String value=String.valueOf(cellvalue.getNumericCellValue());
				
				  String mainValue[]=value.split("\\.");
				  if(mainValue[1].toString().equals("0"))
				  {
					  list.add(mainValue[0].toString());
				  } 
				  else { 
					  list.add(value);
				  }
            	
				break;
				
            case FORMULA:
            	list.add(cellvalue.getCellFormula());
				break;
				
            case BOOLEAN:
            	list.add(String.valueOf(cellvalue.getBooleanCellValue()));
            	break;
            	
            case BLANK:
            	break;
            

			default:
				System.out.println("Please check your sheet");
				break;
	
			}
		}
		if(count>0) {
		map.put(count, list);
		}
		count++;
	}
	 
	
	
	 
	 
	} catch (Exception e) {
	 
	e.printStackTrace();
	 
	}
	return map;
	}

	
	/**
	 * 
	 * @param xlsfilename
	 * @param sheetname
	 * @return
	 */
	
	public static Map<Integer, List<String>>  readxlsAllrowData(String xlsfilename,String sheetname)
	{
		
	Map<Integer, List<String>> map=new HashMap<Integer, List<String>>();
	try {
	 
	 
	List<String> list = null;
	 
	String path = root+"/src/main/resources/Assets/"+xlsfilename+".xlsx";
	 
	FileInputStream file=new FileInputStream(path);
	 
	 
	Workbook workbook=WorkbookFactory.create(file);
	 
	Sheet sheet=workbook.getSheet(sheetname);
	
	
	Iterator<Row> row=sheet.rowIterator();
	int count=1;
	while(row.hasNext())
	{
		
		
		Row rowvalue=row.next();
		
		Iterator<Cell> cellitr=rowvalue.cellIterator();
		
		list=new ArrayList<String>();
		
		while(cellitr.hasNext())
		{
			
			
			
			Cell cellvalue=cellitr.next();
			
			
			switch (cellvalue.getCellType()) {
			
			case STRING:
				list.add(cellvalue.getStringCellValue());
				break;
            case NUMERIC:
            	String value=String.valueOf(cellvalue.getNumericCellValue());
				  
				  String mainValue[]=value.split("\\.");
				  if(mainValue[1].toString().equals("0"))
				  {
					  list.add(mainValue[0].toString());
				  } 
				  else { 
					  list.add(value);
				  }
				break;
				
            case FORMULA:
            	list.add(cellvalue.getCellFormula());
				break;
				
            case BOOLEAN:
            	list.add(String.valueOf(cellvalue.getBooleanCellValue()));
            	break;
            	
            case BLANK:
            	list.add("Blank Cell");
            	break;
            

			default:
				System.out.println("Please check your sheet");
				break;
	
			}
		}
		map.put(count, list);
		count++;
	}
	 
	
	
	 
	 
	} catch (Exception e) {
	 
	e.printStackTrace();
	 
	}
	return map;
	}
	
	public static Map<Integer, List<String>>  readxlsAllrowDataReport(String xlsfilename,String sheetname)
	{
		
	Map<Integer, List<String>> map=new HashMap<Integer, List<String>>();
	try {
	 
	 
	List<String> list = null;
	 
	String path = root+"/src/main/resources/Assets/"+xlsfilename+".xlsx";
	 
	FileInputStream file=new FileInputStream(path);
	 
	 
	Workbook workbook=WorkbookFactory.create(file);
	 
	Sheet sheet=workbook.getSheet(sheetname);
	
	
	Iterator<Row> row=sheet.rowIterator();
	int count=1;
	while(row.hasNext())
	{
		
		
		Row rowvalue=row.next();
		
		Iterator<Cell> cellitr=rowvalue.cellIterator();
		
		list=new ArrayList<String>();
		
		while(cellitr.hasNext())
		{
			
			
			
			Cell cellvalue=cellitr.next();
			
			 String formatstring = cellvalue.getCellStyle().getDataFormatString();
			System.out.println(formatstring);
			
			if(formatstring.equals("mm/dd/yyyy"))
			{
				
			}
			else
			{
			switch (cellvalue.getCellType()) {
			
			case STRING:
				list.add(cellvalue.getStringCellValue());
				break;
            case NUMERIC:
            	String value=String.valueOf(cellvalue.getNumericCellValue());
				   System.out.println(value);
				  String mainValue[]=value.split("\\.");
				  if(mainValue[1].toString().equals("0"))
				  {
					  list.add(mainValue[0].toString());
				  } 
				  else { 
					  list.add(value);
				  }
				break;
				
            case FORMULA:
            	list.add(cellvalue.getCellFormula());
				break;
				
            case BOOLEAN:
            	list.add(String.valueOf(cellvalue.getBooleanCellValue()));
            	break;
            	
            case BLANK:
            	list.add("Blank Cell");
            	break;
            

			default:
				System.out.println("Please check your sheet");
				break;
	
			}
			}
		}
		map.put(count, list);
		count++;
	}
	 
	
	
	 
	 
	} catch (Exception e) {
	 
	e.printStackTrace();
	 
	}
	return map;
	}
	
	public static Map<Integer, List<String>>  readxlsAllrowDataReportwithoutPath(String xlsfilenamewithPath,String sheetname)
	{
		
	Map<Integer, List<String>> map=new HashMap<Integer, List<String>>();
	try {
	 
	 
	List<String> list = null;
	 
	 
	FileInputStream file=new FileInputStream(xlsfilenamewithPath);
	 
	 
	Workbook workbook=WorkbookFactory.create(file);
	 
	Sheet sheet=workbook.getSheet(sheetname);
	
	
	Iterator<Row> row=sheet.rowIterator();
	int count=1;
	while(row.hasNext())
	{
		
		
		Row rowvalue=row.next();
		
		Iterator<Cell> cellitr=rowvalue.cellIterator();
		
		list=new ArrayList<String>();
		
		while(cellitr.hasNext())
		{
			
			
			
			Cell cellvalue=cellitr.next();
			
			 String formatstring = cellvalue.getCellStyle().getDataFormatString();
			System.out.println(formatstring);
			
			if(formatstring.equals("mm/dd/yyyy"))
			{
				
			}
			else
			{
			switch (cellvalue.getCellType()) {
			
			case STRING:
				list.add(cellvalue.getStringCellValue());
				break;
            case NUMERIC:
            	String value=String.valueOf(cellvalue.getNumericCellValue());
				   System.out.println(value);
				  String mainValue[]=value.split("\\.");
				  if(mainValue[1].toString().equals("0"))
				  {
					  list.add(mainValue[0].toString());
				  } 
				  else { 
					  list.add(value);
				  }
				break;
				
            case FORMULA:
            	list.add(cellvalue.getCellFormula());
				break;
				
            case BOOLEAN:
            	list.add(String.valueOf(cellvalue.getBooleanCellValue()));
            	break;
            	
            case BLANK:
            	list.add("Blank Cell");
            	break;
            

			default:
				System.out.println("Please check your sheet");
				break;
	
			}
			}
		}
		map.put(count, list);
		count++;
	}
	 
	
	
	 
	 
	} catch (Exception e) {
	 
	e.printStackTrace();
	 
	}
	return map;
	}
	
	public static Map<String, List<String>> getWorkLocations(String bookName, String sheetName) {

		Map<String, List<String>> map = new TreeMap<String, List<String>>();
		try {
			String path = root+"/src/main/resources/Assets/"+bookName+".xlsx";
			FileInputStream file = new FileInputStream(new File(path));
			XSSFWorkbook wb = new XSSFWorkbook(file);
			XSSFSheet sh =  wb.getSheet(sheetName);
			int totalRows = sh.getLastRowNum()-sh.getFirstRowNum()+1;
			List <String> li ;
			for(int i=1;i<totalRows;i++) {
				li = new ArrayList<String>();
				for(int j=1;j<sh.getRow(i).getLastCellNum();j++) {
					if(sh.getRow(i).getCell(j).getCellType().toString().equalsIgnoreCase("Numeric")) {
						double tempDoubleValue = sh.getRow(i).getCell(j).getNumericCellValue();
						String tempStringValue = Long.toString(Math.round(tempDoubleValue));
						li.add(tempStringValue);
					}else {
						li.add(sh.getRow(i).getCell(j).getStringCellValue());
					}
				}
				map.put(sh.getRow(i).getCell(0).getStringCellValue(), li);
			}
			wb.close();
		}catch(IOException i) {
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createLabel("File input is either invalid or not found", ExtentColor.RED));
		}
		return(map);
	}
	
	public static Map<String, List<String>> getMultipleRowsFromAPIExcel(String Enviornment,String bookName, String sheetName) {

		Map<String, List<String>> map = new LinkedHashMap<String, List<String>>();
		try {
			String path = root+"/APITestDataFolder/"+Enviornment.toLowerCase()+"/"+bookName+".xlsx";
			FileInputStream file = new FileInputStream(new File(path));
			XSSFWorkbook wb = new XSSFWorkbook(file);
			XSSFSheet sh =  wb.getSheet(sheetName);
			Row firstRow = sh.getRow(0);
			int totalRows = sh.getLastRowNum()-sh.getFirstRowNum()+1;
			List <String> li ;
			for(int i=0;i<firstRow.getLastCellNum();i++) {
				li = new ArrayList<String>();
				for(int j=1;j<totalRows;j++) {
					if(sh.getRow(j).getCell(i).getCellType().toString().equalsIgnoreCase("Numeric")) {
						double tempDoubleValue = sh.getRow(j).getCell(i).getNumericCellValue();
						String tempStringValue = Long.toString(Math.round(tempDoubleValue));
						li.add(tempStringValue);
					}else {
						li.add(sh.getRow(j).getCell(i).getStringCellValue());
					}
				}
				map.put(firstRow.getCell(i).getStringCellValue(), li);
			}
			wb.close();
		}catch(Exception i) {
			i.printStackTrace();
			ReportUtils.childTest.log(Status.FAIL, MarkupHelper.createLabel("File input is either invalid or not found", ExtentColor.RED));
		}
		return(map);
	}
	
	public static Map<Integer, List<String>> getAllRowsFromAPIExcel(String Enviornment,String bookName, String sheetName) {
		
	Map<Integer, List<String>> map=new HashMap<Integer, List<String>>();
	try {
	 
	 
	List<String> list = null;
	 
	String path = root+"/APITestDataFolder/"+Enviornment.toLowerCase()+"/"+bookName+".xlsx";
	 
	FileInputStream file=new FileInputStream(path);
	 
	 
	Workbook workbook=WorkbookFactory.create(file);
	 
	Sheet sheet=workbook.getSheet(sheetName);
	
	
	Iterator<Row> row=sheet.rowIterator();
	int count=0;
	while(row.hasNext())
	{
		
		
		Row rowvalue=row.next();
		
		Iterator<Cell> cellitr=rowvalue.cellIterator();
		
		list=new ArrayList<String>();
		
		while(cellitr.hasNext())
		{
			
			
			
			Cell cellvalue=cellitr.next();
			
			
			switch (cellvalue.getCellType()) {
			
			case STRING:
				list.add(cellvalue.getStringCellValue());
				break;
            case NUMERIC:
            	
            	list.add(String.valueOf(cellvalue.getNumericCellValue()));
				break;
				
            case FORMULA:
            	list.add(cellvalue.getCellFormula());
				break;
				
            case BOOLEAN:
            	list.add(String.valueOf(cellvalue.getBooleanCellValue()));
            	break;
            	
            case BLANK:
            	//list.add("Blank Cell");
            	break;
            

			default:
				System.out.println("Please check your sheet");
				break;
	
			}
		}
		map.put(count, list);
		count++;
	}
	 map.remove(0);
	
	
	 
	 
	} catch (Exception e) {
	 
	e.printStackTrace();
	 
	}
	return map;
	}
	
}