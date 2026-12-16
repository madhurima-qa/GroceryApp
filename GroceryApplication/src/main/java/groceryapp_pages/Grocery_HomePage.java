package groceryapp_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Grocery_HomePage {
public WebDriver driver;

public Grocery_HomePage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	
}
@FindBy(xpath="//a[@data-toggle='dropdown']")WebElement admin;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout']")WebElement logout;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']")WebElement adminmoreinfo;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-deliveryboy' and @class='small-box-footer']")WebElement deliverymoreinfo;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-page' and @class='small-box-footer']")WebElement pagesmoreinfo;

// Home Page Actions
public Grocery_HomePage clickadminbutton() {
	admin.click();
	return this;
}
public Grocery_LoginPage clicklogoutbutton() {
	logout.click();
	return new Grocery_LoginPage(driver);
}
// Navigation to Admin Users
public Grocery_AdminPage clickadminmoreinfobutton() {
	adminmoreinfo.click();
	return new Grocery_AdminPage(driver);
	}
// Navigation to Manage Delivery Boy
public Grocery_ManageDeliveryPage clickdeliverymoreinfobutton() {
	deliverymoreinfo.click();
	return new Grocery_ManageDeliveryPage(driver);
}
//Navigation to Manage Pages
public Grocery_Listpages clickpagesmoreinfobutton() {
	pagesmoreinfo.click();
	return new Grocery_Listpages(driver);
}
}

