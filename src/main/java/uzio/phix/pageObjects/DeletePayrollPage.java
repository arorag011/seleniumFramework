package uzio.phix.pageObjects;

import uzio.phix.utilities.BaseTestClass;
import uzio.phix.utilities.DBUtils;
import uzio.phix.utilities.Reusables;


public class DeletePayrollPage extends BaseTestClass {
	public static String employerName="";



	public void deletePayroll(String Environment)
	{


		try {

			String query="BEGIN\r\n"
					+ "DELETE FROM UPS_PAYCHECK_CONTRIBUTION where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "DELETE FROM UPS_PAYCHECK_DEDUCTION where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "DELETE FROM UPS_PAYCHECK_EARNING where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "DELETE FROM UPS_PAYCHECK_FEDERAL_TAX where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "delete from UPS_PAYCHECK_STATE_TAX_DETAIL where PAYCHECK_STATE_TAX_ID in (select id from UPS_PAYCHECK_STATE_TAX where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' ));\r\n"
					+ "DELETE FROM UPS_PAYCHECK_STATE_TAX where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "DELETE FROM UPS_PAYCHECK_DETAIL where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' ) ;\r\n"
					+ "delete from ups_paycheck_other_contri where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "\r\n"
					+ "delete from UPS_PAYCHECK_PTO_DETAIL where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );\r\n"
					+ "\r\n"
					+ "DELETE FROM UPS_EMPLOYER_PAYCHECK_DETAIL where EMPLOYER_ORG_EIN = '6c037bf7-a065-492f-aef9-bc575172aa01';\r\n"
					+ "\r\n"
					+ "Delete from UPS_EMP_PAYCHECK_ACCOUNT where EMPLOYEE_CODE  in (select e.EMPLOYEE_CODE from employee e\r\n"
					+ "join EMPLOYER_ORGANIZATION eo \r\n"
					+ "on e.EMPLOYER_ORGANIZATION_ID = eo.id\r\n"
					+ "where eo.ein = '6c037bf7-a065-492f-aef9-bc575172aa01' );    \r\n"
					+ "\r\n"
					+ "delete from UPS_PAYROLL_SETUP where EMPLOYER_ORG_EIN in (select ein from employer_organization where fein = '122803620') and setup_name = 'EMPLOYER_PAYROLL_SETUP';\r\n"
					+ "delete from UPS_PAYROLL_SETUP where EMPLOYER_ORG_EIN in (select ein from employer_organization where fein = '122803620') \r\n"
					+ "and setup_name = 'PRIOR_PAYROLL_HISTORY';\r\n"
					+ "COMMIT;\r\n"
					+ "END;";
			String DBUrl=Reusables.DevPropReader("DBURL", Environment);
			String DBport=Reusables.DevPropReader("port", Environment);
			String DBSID=Reusables.DevPropReader("SID", Environment);
			String DBUserName=Reusables.DevPropReader("UserName", Environment);
			String DBPassword=Reusables.DevPropReader("Password", Environment);
			DBUtils.connectDB(DBUrl, DBport, DBSID, DBUserName, DBPassword);
			DBUtils.executeProcedure(query);
			Thread.sleep(30000);
            driver.navigate().refresh();


		} catch (Exception e) {
			e.printStackTrace();

		}

	}



	







}

