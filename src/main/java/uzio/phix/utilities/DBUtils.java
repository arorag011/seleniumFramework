package uzio.phix.utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.testng.annotations.Parameters;

/**
 * 
 * This class provides all the database utilities, DB connections and DB logics are written in this class.
 * 
 * @author Gaurav Arora
 *
 */
public class DBUtils extends Reusables {

	public static Connection con;
	/**
	 * 
	 * @param DBUrl
	 * @param DBport
	 * @param DBNAME
	 * @param DBUserName
	 * @param DBPassword
	 * 
	 * 
	 */
	
	public static void connectDB(String DBUrl, String DBport, String DBNAME, String DBUserName, String DBPassword)

	{
		try {
			Class.forName("org.postgresql.Driver"); 
			con = DriverManager.getConnection("jdbc:postgresql://"+DBUrl+":"+DBport+"/"+DBNAME, 
					DBUserName, DBPassword);
		}catch(SQLException e){
			e.printStackTrace();
		}catch(ClassNotFoundException c) {
			c.printStackTrace();
		}
	}
	/**
	 * @param Employee_email
	 * @return Registration link
	 * @throws SQLException
	 * @throws ClassNotFoundException
	 * @throws IOException
	 */
	
	@Parameters("Environment")
	public String GetRegistrationLink(String Employer_email, String Environment) {
		connectDB(DevPropReader( "DBURL",Environment), 
				DevPropReader( "port", Environment), 
				DevPropReader( "SID",Environment), 
				DevPropReader( "UserName", Environment),
				DevPropReader( "Password", Environment));
		
		String link = null ;
		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from ns_email where  ns_toemail = '"+Employer_email+"'");
			
			while (rs.next()){ 
				Blob blob = rs.getBlob("NS_BODY");
				InputStream in = blob.getBinaryStream();
				BufferedReader out = new BufferedReader(new InputStreamReader(in));
				String total="";
				String str;
				while ((str = out.readLine()) != null) {
					total += str;
				}
				Document html=	Jsoup.parse(total);
				link = html.body().getElementsByAttribute("href").attr("href");
			}
			
		}catch(SQLException e){
			e.printStackTrace();
		}catch(IOException i) {
			i.printStackTrace();
		}
		return(link);
	}
	/**
	 * @param query
	 * @param columnName
	 * @return ValueOfColumn
	 * @throws SQLException
	 */
	public static String FetchColumnValue(String query, String columnName) throws SQLException{
		String ValueOfColumn="";
		try {
			ValueOfColumn = "";
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			while(rs.next()) {
			 ValueOfColumn = rs.getString(columnName);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return(ValueOfColumn);
	}
	
	
	
	public static void executeQuery(String query) throws SQLException{
		try {
			Statement stmt = con.createStatement();
			stmt.execute(query);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	public static void executeProcedure(String query)
	
	{
		
		 boolean flag=false;
		try {
			CallableStatement cs = con.prepareCall(query);
		 flag=cs.execute();
		 if(flag)
		 {
			 System.out.println("Sucessfully Query Executed ");
 
		 }
		 else
		 {
			 
			 System.out.println(" Execute Query Finsihed Please check ");
 
		 }
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
