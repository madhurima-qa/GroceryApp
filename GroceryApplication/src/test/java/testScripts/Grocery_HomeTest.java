package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Groceryapp_Utility.Excel_Utility;
import constant.Constant;
import grocery_app.Groceryapp_Base;
import groceryapp_pages.Grocery_HomePage;
import groceryapp_pages.Grocery_LoginPage;

public class Grocery_HomeTest extends Groceryapp_Base {
	Grocery_HomePage admin;
	@Test(description = "Verify user logout successful")
	public void verifyuserlogoutsuccessful() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername).enterpasswordfield(loginpassword);
		admin=login.clicksigninbutton();
		login.clicksigninbutton();
		
		 // Open Admin and perform logout
		
        admin.clickadminbutton();
	    login=admin.clicklogoutbutton();
	    
	    // Verify successful logout by checking login page logo
	    String logoactualresult = login.islogodisplayed();
	    String logoexpectedresult = "7rmart supermarket";
        Assert.assertEquals(logoactualresult, logoexpectedresult,Constant.USERLOGOUTSUCCESSFULERROR);
	            
	    
	    
	}
	

}
