package groceryapp_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Groceryapp_Utility.PageUtility;

public class Grocery_AdminPage {
	public WebDriver driver;
	PageUtility page=new PageUtility();

	public Grocery_AdminPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	// WebElement Locators - Admin Creation and Search
	@FindBy(xpath="//a[@onclick='click_button(1)']") WebElement newButton;
	@FindBy(id="username")WebElement username;
	@FindBy(id="password")WebElement password;
	@FindBy(id="user_type")WebElement usertype;
	@FindBy(xpath="//button[@name='Create']")WebElement savebutton;
	@FindBy(xpath="//a[text()=' Search']")WebElement search;
	@FindBy(id="un")WebElement searchusername;
	@FindBy(id="ut")WebElement searchusertype;
	@FindBy(xpath="//button[@name='Search']")WebElement searchbutton;
	@FindBy(xpath="//td[text()='admin456']")WebElement usernamecolumn;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement successmessage;
	
	// Admin Creation Methods
	public Grocery_AdminPage clicknewButton() {
		newButton.click();
		return this;
	}
	public Grocery_AdminPage enterusernamefield(String adminusername) {
		username.sendKeys(adminusername);
		return this;
	}
	public Grocery_AdminPage enterpasswordfield(String adminpassword) {
		password.sendKeys(adminpassword);
		return this;
	}
	public Grocery_AdminPage selectusertype() {
		page.selectByvisibletext(usertype,"Admin");
		return this;
		//Select s=new Select(usertype);
		//s.selectByVisibleText("Admin");
	}
	public Grocery_AdminPage clicksavebutton() {
		savebutton.click();
		return this;
	}
	  // Admin Search Methods
	public Grocery_AdminPage clicksearch() {
		search.click();
		return this;
	}
	public Grocery_AdminPage entersearchusernamefield(String searchadminusername) {
		searchusername.sendKeys(searchadminusername);
		return this;
	}
	public Grocery_AdminPage selectsearchusertype() {
		page.selectByvisibletext(searchusertype, "Admin");
		return this;
		//Select s=new Select(searchusertype);
		//s.selectByVisibleText("Admin");
	}
	public Grocery_AdminPage clicksearchbutton() {
		searchbutton.click();
		return this;
	}
	public String getusernamefromtable() {
		return usernamecolumn.getText();
		
	}
	
	 // Success Message Verification
	public String getsuccessmessage() {
		return successmessage.getText();
	}
}
