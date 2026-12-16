package Groceryapp_Utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_utility {
	
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {

		TakesScreenshot scrShot = (TakesScreenshot) driver;//casting
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");//create file in directory or create screenshot folder
		if (!f1.exists()) {

		f1.mkdirs();
		}
		//creates the complete path and filename where the screenshot should be saved.
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + 
		timeStamp + ".png";
		// String destination = f1.getPath() + "//" + failedTestCase + timeStamp +
		// ".png";
        //We are telling Java the exact file location where the screenshot needs to be stored.
		File finalDestination = new File(destination);
		FileHandler.copy(screenShot, finalDestination);
		}

}