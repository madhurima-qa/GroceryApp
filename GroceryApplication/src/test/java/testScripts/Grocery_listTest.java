package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Groceryapp_Utility.Excel_Utility;
import constant.Constant;
import grocery_app.Groceryapp_Base;
import groceryapp_pages.Grocery_HomePage;
import groceryapp_pages.Grocery_Listpages;
import groceryapp_pages.Grocery_LoginPage;

public class Grocery_listTest extends Groceryapp_Base {
@Test
	public void verifyaddnewpageinformation() throws IOException {
		
	
		Grocery_LoginPage login=new Grocery_LoginPage(driver);
		String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
		String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
		login.enterusernamefield(loginusername);
		login.enterpasswordfield(loginpassword);
		login.clicksigninbutton();
		Grocery_HomePage home = new Grocery_HomePage(driver);
		home.clickpagesmoreinfobutton();
		
		Grocery_Listpages list=new Grocery_Listpages(driver);
		list.clicknewpage();
		String pagetitle=Excel_Utility.readStringData(0, 0, "AddPageData");
		String description=Excel_Utility.readStringData(1, 0, "AddPageData");
		String pagename=Excel_Utility.readStringData(2, 0, "AddPageData");
		list.enterpagetitlefield(pagetitle);
		list.enterdescriptionfield(description);
		list.enterpagenamefield(pagename);
		list.clicksavebutton();
		String actualurl=driver.getCurrentUrl();
		String expectedurl="https://groceryapp.uniqassosiates.com/admin/page/add";
		Assert.assertEquals(actualurl, expectedurl,Constant.ADDNEWPAGEERROR);
	}
@Test
public void verifysearchpageinformation() throws IOException {
	Grocery_LoginPage login=new Grocery_LoginPage(driver);
	String loginusername=Excel_Utility.readStringData(0, 0, "LoginData");
	String loginpassword=Excel_Utility.readStringData(0, 1, "LoginData");
	login.enterusernamefield(loginusername);
	login.enterpasswordfield(loginpassword);
	login.clicksigninbutton();
	Grocery_HomePage home = new Grocery_HomePage(driver);
	home.clickpagesmoreinfobutton();
	
	Grocery_Listpages list=new Grocery_Listpages(driver);
	list.clicksearch();
	String searchpagetitle=Excel_Utility.readStringData(0, 0, "AddPageData");
	list.entersearchpagetitlefield(searchpagetitle);
	list.clicksearchbutton();;
	String actualtitle=list.gettitlefromtable();
	String expectedtitle="Special Weekend Offers";
	Assert.assertEquals(actualtitle, expectedtitle,Constant.SEARCHPAGEERROR);
}
}
