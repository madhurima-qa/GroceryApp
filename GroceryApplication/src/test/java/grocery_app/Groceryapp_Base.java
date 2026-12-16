package grocery_app;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import Groceryapp_Utility.Screenshot_utility;
import constant.Constant;

public class Groceryapp_Base {
	public WebDriver driver;
	Properties propertyobj;
	FileInputStream fileinputstream;
	
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	public void initializebrowser(String browser) throws IOException {
		propertyobj=new Properties();
		fileinputstream=new FileInputStream(Constant.CONFIGFILEPATH);
		propertyobj.load(fileinputstream);
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.get(propertyobj.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException {
		if (itestresult.getStatus() == ITestResult.FAILURE) {
			Screenshot_utility screenshotutility = new Screenshot_utility();
			screenshotutility.getScreenshot(driver, itestresult.getName());
		}
		// driver.close();
		// driver.quit();
	}
}
