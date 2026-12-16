package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Groceryapp_Utility.Excel_Utility;
import constant.Constant;
import grocery_app.Groceryapp_Base;
import groceryapp_pages.Grocery_HomePage;
import groceryapp_pages.Grocery_LoginPage;
//Test class for Login functionality
public class Groceryapp_LoginTest extends Groceryapp_Base{
	Grocery_HomePage home;
	@Test(priority=1,description="Verify user login with valid credentials",groups={"smoke"})
	public void verifyuserloginwithvalidcred() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername).enterpasswordfield(loginpassword);
		home=login.clicksigninbutton();
		// Verify successful login by checking Dashboard visibility
		boolean dashboard=login.isdashboarddisplayed();
		Assert.assertTrue(dashboard,Constant.VALIDCREDENTIALERROR);
		
	}
	@Test(priority=2,description="Verify user login with invalid credentials",groups= {"smoke"})
	public void verifyuserloginwithinvalidcred() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(1, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(1, 1, "LoginData");
		login.enterusernamefield(loginusername).enterpasswordfield(loginpassword).clicksigninbutton();
		// Verify that the login page remains displayed
		String actualresult=login.islogodisplayed();
		String expectedresult="7rmart supermarket";
		Assert.assertEquals(actualresult, expectedresult,Constant.INVAIDCREDENTIALERROR);
	}
	@Test(priority=3,description="Verify user login with invalid username",retryAnalyzer=retrymechanism.Retry.class,dataProvider="LoginData")
	public void verifyuserloginwithinvalidusername(String loginusername,String loginpassword) throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		//String loginusername=Excel_Utility.readStringData(2, 0, "LoginData");
		//String loginpassword=Excel_Utility.readStringData(2, 1, "LoginData");
		login.enterusernamefield(loginusername).enterpasswordfield(loginpassword).clicksigninbutton();
		String actualresult=login.islogodisplayed();
		String expectedresult="7rmart supermarket";
		Assert.assertEquals(actualresult, expectedresult,Constant.INVALIDUSERNAMEERROR);
	}
	@Test(priority=4,description="Verify user login with invalid password")
	public void verifyuserloginwithinvalidpwd() throws IOException {
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(3, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(3, 1, "LoginData");
		login.enterusernamefield(loginusername).enterpasswordfield(loginpassword).clicksigninbutton();
		String actualresult=login.islogodisplayed();
		String expectedresult="7rmart supermarket";
		Assert.assertEquals(actualresult, expectedresult,Constant.INVALIDPASSWORDERROR);
	}
	@DataProvider(name="LoginData")
	public Object[][] getdatafromDataprovider(){
		return new Object[][] {
			new Object[] {"admin12","admin"},new Object[] {"admin23","admin"}
		};
	}
	

}
