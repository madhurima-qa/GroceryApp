package groceryapp_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Groceryapp_Utility.WaitUtility;

//Page class for Login functionality
public class Grocery_LoginPage {
public WebDriver driver;
WaitUtility wait=new WaitUtility();
//Constructor - Initializes WebElements using PageFactory
	public Grocery_LoginPage(WebDriver driver) {
		this.driver=driver;
		//This initialises the web elements declared in this page class using PageFactory.
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(name="username")WebElement username;
	@FindBy(name="password")WebElement password;
	@FindBy(xpath="//button[@type='submit']")WebElement signin;
	@FindBy(xpath="//p[text()='Dashboard']")WebElement dashboard;
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement logo;
	
	
	// Login Actions
	
	public Grocery_LoginPage enterusernamefield(String loginusername) {
		 username.sendKeys(loginusername);
		 return this;
		}
		public  Grocery_LoginPage enterpasswordfield(String loginpassword) {
		 password.sendKeys(loginpassword);
		 return this;
		}
		public Grocery_HomePage clicksigninbutton() {
			wait.waitUntilElementToBeClickable(driver, signin);
			signin.click();
			return new Grocery_HomePage(driver);
		}
		 // Dashboard and Logo Verification
		public boolean isdashboarddisplayed() {
			return dashboard.isDisplayed();
		}
		public String islogodisplayed() {
			return logo.getText();
		}
}
