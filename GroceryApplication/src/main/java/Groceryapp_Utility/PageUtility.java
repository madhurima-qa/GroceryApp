package Groceryapp_Utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
	WebDriver driver;
    
    //dropdown methods
	public void selectbyValue(WebElement element, String value) {

		Select object=new Select(element);

		object.selectByValue(value);

		}
	public void selectDragByIndex(WebElement element, int index) {
		Select obj=new Select(element);
		obj.selectByIndex(index);
	}
	public void selectByvisibletext(WebElement element,String text) {
		Select obj=new Select(element);
		obj.selectByVisibleText(text);
	}
	// mouse actions
	public void contextClick(WebElement element) {
		Actions act = new Actions(driver);
        act.contextClick(element).perform();
    }

    public void doubleClick(WebElement element) {
    	Actions act = new Actions(driver);
        act.doubleClick(element).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
    	Actions act = new Actions(driver);
        act.dragAndDrop(source, target).perform();
    }

    public void mouseHover(WebElement element) {
    	Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }
    // javascript executer methods
    public void clickElementByJavascript(WebElement element) {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
    public void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,350)", "");
    }
}
