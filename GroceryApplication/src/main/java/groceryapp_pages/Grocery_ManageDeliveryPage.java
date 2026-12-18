package groceryapp_pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//Page class for Manage Delivery module
public class Grocery_ManageDeliveryPage {
	public WebDriver driver;
	public Grocery_ManageDeliveryPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	 // WebElement Locators - Delivery Boy Creation and Search
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement deliverynewbutton;
	@FindBy(id="name")WebElement deliveryname;
	@FindBy(id="email")WebElement deliveryemail;
	@FindBy(id="phone")WebElement deliveryphone;
	@FindBy(id="address")WebElement deliveryaddress;
	@FindBy(id="username")WebElement deliveryusername;
	@FindBy(id="password")WebElement deliverypassword;
	@FindBy(xpath="//button[text()='Save']")WebElement deliverysavebutton;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement deliverysuccessmessage;
	@FindBy(xpath="//a[@onclick='click_button(2)']")WebElement deliverysearch;
	@FindBy(id="un")WebElement deliverysearchname;
	@FindBy(id="ut")WebElement deliverysearchemail;
	@FindBy(id="ph")WebElement deliverysearchphone;
	@FindBy(xpath="//button[@name='Search']")WebElement deliverysearchbutton;
	@FindBy(xpath="//td[text()='Madhurima']")WebElement searchusernamecolumn;
	
	
	// Delivery Boy Creation Methods
	public Grocery_ManageDeliveryPage clickdeliverynewbutton() {
		deliverynewbutton.click();
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliveryboynamefield(String deliveryboyname) {
		deliveryname.sendKeys(deliveryboyname);
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliveryboyemailfield(String deliveryboyemail) {
		deliveryemail.sendKeys(deliveryboyemail);
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliveryboyphonefield(String deliveryboyphone) {
		deliveryphone.sendKeys(deliveryboyphone);
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliveryboyaddressfield(String deliveryboyaddress) {
		deliveryaddress.sendKeys(deliveryboyaddress);
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliveryboyusernamefield(String deliveryboyusername) {
		deliveryusername.sendKeys(deliveryboyusername);
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliveryboypasswordfield(String deliveryboypassword) {
		deliverypassword.sendKeys(deliveryboypassword);
		return this;
	}
	public Grocery_ManageDeliveryPage clickdeliveryboysavebutton() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", deliverysavebutton);
	    return this;
		//deliverysavebutton.click();
	}
	// Success Message - Retrieves confirmation after saving
	public String getdeliverysuccessmessage() {
		return deliverysuccessmessage.getText();
	}
	// Delivery Boy Search Methods
	public Grocery_ManageDeliveryPage clickdeliverysearch() {
		deliverysearch.click();
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliverysearchnamefield(String searchname) {
		deliverysearchname.sendKeys(searchname);
		return this;
		
	}
	public Grocery_ManageDeliveryPage enterdeliverysearchemailfield(String searchemail) {
		deliverysearchemail.sendKeys(searchemail);
		return this;
	}
	public Grocery_ManageDeliveryPage enterdeliverysearchphonefield(String searchphone) {
		deliverysearchphone.sendKeys(searchphone);
		return this;
	}
	public Grocery_ManageDeliveryPage clickdeliverysearchbutton() {
		deliverysearchbutton.click();
		return this;
	}
	public String getdeliverysearchusernamefromtable() {
		return searchusernamecolumn.getText();
	}


}
