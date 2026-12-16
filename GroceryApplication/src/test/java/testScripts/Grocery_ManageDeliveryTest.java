package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Groceryapp_Utility.Excel_Utility;
import Groceryapp_Utility.RandomDataUtility;
import constant.Constant;
import grocery_app.Groceryapp_Base;
import groceryapp_pages.Grocery_HomePage;
import groceryapp_pages.Grocery_LoginPage;
import groceryapp_pages.Grocery_ManageDeliveryPage;

public class Grocery_ManageDeliveryTest extends Groceryapp_Base {
	// Test class for Delivery Boy Creation and Search
	
	@Test(description = "Verify delivery boy creation successful")
	// Test Case 1: Create a new delivery boy information using randomly generated details
	public void verifydeliveryboycreation() throws IOException {
		
		// Login using valid credentials from Excel
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername);
		login.enterpasswordfield(loginpassword);
		login.clicksigninbutton();
		
	
		Grocery_HomePage home = new Grocery_HomePage(driver);
	    home.clickdeliverymoreinfobutton();
	    
	 // Open the add new delivery boy creation form
	    Grocery_ManageDeliveryPage delivery=new Grocery_ManageDeliveryPage(driver);
	    delivery.clickdeliverynewbutton();
	    RandomDataUtility randomdata=new RandomDataUtility();
	    String deliveryboyname=randomdata.getRandomName();
	    delivery.enterdeliveryboynamefield(deliveryboyname);
	    String deliveryboyemail=randomdata.getEmail();
	    delivery.enterdeliveryboyemailfield(deliveryboyemail);
	    String deliveryboyphone=randomdata.getPhoneNumber();
	    delivery.enterdeliveryboyphonefield(deliveryboyphone);
	    String deliveryboyaddress=randomdata.getRandomAddress();
	    delivery.enterdeliveryboyaddressfield(deliveryboyaddress);
	    String deliveryboyusername=randomdata.getRandomUsername();
	    delivery.enterdeliveryboyusernamefield(deliveryboyusername);
	    String deliveryboypassword=randomdata.getRandompassword();
	    delivery.enterdeliveryboypasswordfield(deliveryboypassword);
	    delivery.clickdeliveryboysavebutton();
	 // Verify delivery boy creation success message
	    String actualmessage = delivery.getdeliverysuccessmessage();
		String expectedmessage = "Delivery Boy Details Created Successfully";
		Assert.assertTrue(actualmessage.contains(expectedmessage),Constant.DELIVERYBOYCREATIONERROR);
	    
	}
	@Test(description = "Verify delivery boy search successful")
	// Test Case 2: Search for a delivery boy using details from Excel
	public void verifydeliveryboysearch() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername);
		login.enterpasswordfield(loginpassword);
		login.clicksigninbutton();
		Grocery_HomePage home = new Grocery_HomePage(driver);
	    home.clickdeliverymoreinfobutton();
	    
	    Grocery_ManageDeliveryPage delivery=new Grocery_ManageDeliveryPage(driver);
	    delivery.clickdeliverysearch();
	    String deliveryboyname=Excel_Utility.readStringData(0, 0, "DeliveryData");
	    String deliveryboyemail=Excel_Utility.readStringData(0, 1, "DeliveryData");
	    String deliveryboyphone = Excel_Utility.readIntegerData(0, 2, "DeliveryData");
	    delivery.enterdeliverysearchnamefield(deliveryboyname);
	    delivery.enterdeliverysearchemailfield(deliveryboyemail);
	    delivery.enterdeliverysearchphonefield(deliveryboyphone);
	    delivery.clickdeliverysearchbutton();
	 // Verify the delivery boy username displayed in the search result
	    String actualusername = delivery.getdeliverysearchusernamefromtable();
	    String expectedusername="Madhurima";
	    Assert.assertEquals(actualusername, expectedusername,Constant.DELIVERYBOYSEARCHERROR);
	    
	

}
}
