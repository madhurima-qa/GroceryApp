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
	
	
	public void clicknewpage() {
		addnewpage.click();
	}
	public void enterpagetitlefield(String title) {
		pagetitle.sendKeys(title);
	}
	public void enterdescriptionfield(String desc) {
		description.sendKeys(desc);
	}
	public void enterpagenamefield(String pagename) {
		page.sendKeys(pagename);
	}
	public void clicksavebutton() {
		pagesavebutton.click();
	}
	public void clicksearch() {
		listpagesearch.click();
	}
	public void entersearchpagetitlefield(String title) {
		searchpagetitle.sendKeys(title);
	}
	public void clicksearchbutton() {
		searchbutton.click();
	}
	public String  gettitlefromtable() {
	 return pagetitlefromtable.getText();
	}
}
