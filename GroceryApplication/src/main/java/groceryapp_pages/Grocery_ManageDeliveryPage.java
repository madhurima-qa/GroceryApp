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
	public void clickdeliverynewbutton() {
		deliverynewbutton.click();
	}
	public void enterdeliveryboynamefield(String deliveryboyname) {
		deliveryname.sendKeys(deliveryboyname);
	}
	public void enterdeliveryboyemailfield(String deliveryboyemail) {
		deliveryemail.sendKeys(deliveryboyemail);
	}
	public void enterdeliveryboyphonefield(String deliveryboyphone) {
		deliveryphone.sendKeys(deliveryboyphone);
	}
	public void enterdeliveryboyaddressfield(String deliveryboyaddress) {
		deliveryaddress.sendKeys(deliveryboyaddress);
	}
	public void enterdeliveryboyusernamefield(String deliveryboyusername) {
		deliveryusername.sendKeys(deliveryboyusername);
	}
	public void enterdeliveryboypasswordfield(String deliveryboypassword) {
		deliverypassword.sendKeys(deliveryboypassword);
	}
	public void clickdeliveryboysavebutton() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", deliverysavebutton);
		//deliverysavebutton.click();
	}
	// Success Message - Retrieves confirmation after saving
	public String getdeliverysuccessmessage() {
		return deliverysuccessmessage.getText();
	}
	// Delivery Boy Search Methods
	public void clickdeliverysearch() {
		deliverysearch.click();
	}
	public void enterdeliverysearchnamefield(String searchname) {
		deliverysearchname.sendKeys(searchname);
		
	}
	public void enterdeliverysearchemailfield(String searchemail) {
		deliverysearchemail.sendKeys(searchemail);
	}
	public void enterdeliverysearchphonefield(String searchphone) {
		deliverysearchphone.sendKeys(searchphone);
	}
	public void clickdeliverysearchbutton() {
		deliverysearchbutton.click();
	}
	public String getdeliverysearchusernamefromtable() {
		return searchusernamecolumn.getText();
	}


}
