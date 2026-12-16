package testScripts;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import Groceryapp_Utility.Excel_Utility;
import Groceryapp_Utility.RandomDataUtility;
import constant.Constant;
import grocery_app.Groceryapp_Base;
import groceryapp_pages.Grocery_AdminPage;
import groceryapp_pages.Grocery_HomePage;
import groceryapp_pages.Grocery_LoginPage;

public class Grocery_AdminTest extends Groceryapp_Base {
	
	@Test
	public void verifyadmincreation() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername);
		login.enterpasswordfield(loginpassword);
		login.clicksigninbutton();
		
		Grocery_HomePage home = new Grocery_HomePage(driver);
	    home.clickadminmoreinfobutton();
	    
	    // Create a new admin using randomly generated details
		Grocery_AdminPage admin=new Grocery_AdminPage(driver);
		admin.clicknewButton();
		RandomDataUtility randomdata=new RandomDataUtility();
		String adminusername=randomdata.getRandomUsername();
		String adminpassword=randomdata.getRandompassword();
		admin.enterusernamefield(adminusername);
		admin.enterpasswordfield(adminpassword);
		admin.selectusertype();
		admin.clicksavebutton();
		String actualmessage = admin.getsuccessmessage();
        String expectedmessage = "User Created Successfully";
        Assert.assertTrue(actualmessage.contains(expectedmessage),Constant.ADMINCREATIONERROR);
		        
	
	}
	@Test
	public void verifyadminsearch() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername);
		login.enterpasswordfield(loginpassword);
		login.clicksigninbutton();
		
		Grocery_HomePage home = new Grocery_HomePage(driver);
	    home.clickadminmoreinfobutton();
	    // Search for an admin using data from Excel
		Grocery_AdminPage admin=new Grocery_AdminPage(driver);
		admin.clicksearch();
		//admin.entersearchusernamefield("admin456");
		String searchadminusername=Excel_Utility.readStringData(0, 0, "AdminData");
		admin.entersearchusernamefield(searchadminusername);
		admin.selectsearchusertype();
		admin.clicksearchbutton();
		String actualusername = admin.getusernamefromtable();
		String expectedusername="admin456";
		Assert.assertEquals(actualusername, expectedusername,Constant.ADMIMSEARCHERROR);
	}

}
