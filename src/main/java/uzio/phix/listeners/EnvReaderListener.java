package uzio.phix.listeners;

import java.util.Map;

import org.testng.ISuite;
import org.testng.ISuiteListener;

public class EnvReaderListener implements ISuiteListener {

	public static Map<String, String> parameters;
	public static String enviornment;
	/**
	 * @author Anil
	 */
    public void onStart(ISuite suite) {
         parameters = suite.getXmlSuite().getParameters();
        for (Map.Entry<String, String> parameter : parameters.entrySet()) {
        	 String environmentValue=parameter.getKey();
        	 if(environmentValue.equals("Environment"))
        	 {
        		 enviornment=parameter.getValue();
        	 }
            String env = System.getenv(parameter.getKey());
            if (env != null && ! env.trim().isEmpty()) {
                parameter.setValue(env);
            }
        }
        System.out.println(parameters);
    }

    /**
     * @author Anil
     */
    public void onFinish(ISuite suite) {

    }
}