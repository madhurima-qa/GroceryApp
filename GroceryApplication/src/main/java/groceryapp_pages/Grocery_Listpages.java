package groceryapp_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Grocery_Listpages {
	public WebDriver driver;

	public Grocery_Listpages(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
}
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/pages/add']")WebElement addnewpage;
	@FindBy(id="title")WebElement pagetitle;
	@FindBy(xpath="//div[@role='textbox']")WebElement description;
	@FindBy(id="page")WebElement page;
	@FindBy(xpath="//button[text()='Save']")WebElement pagesavebutton;
	@FindBy(xpath="//a[@href='javascript:void(0)']")WebElement listpagesearch;
	@FindBy(xpath="//input[@placeholder='Title']")WebElement searchpagetitle;
	@FindBy(xpath="//button[@name='Search']")WebElement searchbutton;
	@FindBy(xpath="//table//tbody/tr/td[contains(text(),'Special Weekend Offers')]")WebElement pagetitlefromtable;
	
	
	public Grocery_Listpages clicknewpage() {
		addnewpage.click();
		return this;
	}
	public Grocery_Listpages enterpagetitlefield(String title) {
		pagetitle.sendKeys(title);
		return this;
	}
	public Grocery_Listpages enterdescriptionfield(String desc) {
		description.sendKeys(desc);
		return this;
	}
	public Grocery_Listpages enterpagenamefield(String pagename) {
		page.sendKeys(pagename);
		return this;
	}
	public Grocery_Listpages clicksavebutton() {
		pagesavebutton.click();
		return this;
	}
	public Grocery_Listpages clicksearch() {
		listpagesearch.click();
		return this;
	}
	public Grocery_Listpages entersearchpagetitlefield(String title) {
		searchpagetitle.sendKeys(title);
		return this;
	}
	public Grocery_Listpages clicksearchbutton() {
		searchbutton.click();
		return this;
	}
	public String  gettitlefromtable() {
	 return pagetitlefromtable.getText();
	}
}
