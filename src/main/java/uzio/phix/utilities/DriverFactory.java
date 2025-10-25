package uzio.phix.utilities;
import org.openqa.selenium.WebDriver;

public class DriverFactory {


public static DriverFactory instance=new DriverFactory();

    ThreadLocal<WebDriver> driver=new ThreadLocal<WebDriver>();
   
    private DriverFactory() {
   
}

public static DriverFactory getInstance()
{
return instance;

}


public WebDriver getDriver()
{
return driver.get();

}

public void setDriver(WebDriver driverParam)
{

driver.set(driverParam);
}

public void removeDriver()
{

driver.get().quit();
driver.remove();
}

}