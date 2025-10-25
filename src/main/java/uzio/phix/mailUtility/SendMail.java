package uzio.phix.mailUtility;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import uzio.phix.listeners.EnvReaderListener;

public class SendMail {


	/**
	 * @author Anil
	 * @description : This method is used to send email to all stack holders with report attachment.
	 */
	public static String currentSystemDate = getCurrentSystemDate();



	public static void sendMailToAll() {
		// Create object of Property file
		Properties props = new Properties();
		props.put("mail.smtp.host", "email-smtp.us-east-1.amazonaws.com");
		//props.put("mail.smtp.socketFactory.port", "587");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.port", "587");

		// This will handle the complete authentication
		Session session = Session.getDefaultInstance(props,

				new javax.mail.Authenticator() {

			protected PasswordAuthentication getPasswordAuthentication() {

				return new PasswordAuthentication("AKIA3QX3UI7XQ4JXRYQZ", "BGv5SQsjB2flw3cTJUo10UDHCnemb2ta5vXfIbd1INb1");

			}

		});

		try {

			// Create object of MimeMessage class
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress("automation-team@uzio.com"));
			message.setRecipients(Message.RecipientType.TO,InternetAddress.parse("anil.mishra@uzio.com"));

			String email=System.getenv("EmailId");
			String emailidcc="";
			if(email==null)
			{
				emailidcc="shruti.singhal@uzio.com";
			}
			else
			{
				emailidcc ="shruti.singhal@uzio.com"+","+email; 
			}
			message.setRecipients(Message.RecipientType.CC,InternetAddress.parse(emailidcc));

			message.setSubject("Automation Test Report Dated "+currentSystemDate+" ");
			String enviornemnt=System.getenv("Environment"); 
			if(enviornemnt==null)
			{
				enviornemnt=EnvReaderListener.enviornment;
			}
			// Create object to add multimedia type content
			String emailMessage = "Hi Team, " + System.lineSeparator() + "\nPlease find attached Automation Report For Enviornment "+enviornemnt+"." + System.lineSeparator() +"\nCheers," + System.lineSeparator() +"Automation Team.";

			BodyPart messageBodyPart1 = new MimeBodyPart();
			messageBodyPart1.setText(emailMessage);

			//code for zip report
			ZipUtils appZip = new ZipUtils();
			String rootPath=System.getProperty("user.dir");
			appZip.generateFileList(new File(rootPath+ZipUtils.SOURCE_FOLDER));
			appZip.zipIt(rootPath+ZipUtils.OUTPUT_ZIP_FILE);

			// Create another object to add another content
			MimeBodyPart messageBodyPart2 = new MimeBodyPart();

			String filename = rootPath+ZipUtils.OUTPUT_ZIP_FILE;
			// Create data source and pass the filename
			DataSource source = new FileDataSource(filename);


			// set the handler
			messageBodyPart2.setDataHandler(new DataHandler(source));

			// set the file Automation_4.1_Employer4254_BW_12142020_1211070020183.ach
			messageBodyPart2.setFileName("AutomationReport.zip");

			// Create object of MimeMultipart class
			Multipart multipart = new MimeMultipart();

			// add body part 1
			multipart.addBodyPart(messageBodyPart2);

			// add body part 2
			multipart.addBodyPart(messageBodyPart1);
          
			//write the code to fetch Parameters from Jenkins to decide to run
           //I have to write code to create data for API in xls and update according to response
           // and copy in API Report Folder it should be handle for very method may be in after method 
           // i can update all data 
           String jenkinsapiXmlFile=System.getenv("APISuiteName");
           Map<String, String> allparameters=EnvReaderListener.parameters;
           String apikey="";
           if(allparameters.containsKey("report"))
           {
            apikey=allparameters.get("report");
           }
			if(jenkinsapiXmlFile !=null || !apikey.equals(""))
			{
				String path2=rootPath+"\\AutomationResultReports\\APIReportData.xlsx";
				MimeBodyPart messageBodyPart3 = new MimeBodyPart();
				DataSource source2 = new FileDataSource(path2);
				messageBodyPart3.setDataHandler(new DataHandler(source2));
				messageBodyPart3.setFileName("APIReport.xlsx");
				multipart.addBodyPart(messageBodyPart3);
			}
			// set the content
			message.setContent(multipart);

			// finally send the email
			Transport.send(message);

			System.out.println("=====> Email Sent Successfully!! <=====");

		} catch (MessagingException e) {

			throw new RuntimeException(e);

		}
	}
	public static String getCurrentSystemDate() {
		SimpleDateFormat formatter = null;
		Date date = null;
		try {
			formatter = new SimpleDateFormat("ddMMM-HH:mm:ss a ");  
			date = new Date();
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return(formatter.format(date).toString());
	}


}
