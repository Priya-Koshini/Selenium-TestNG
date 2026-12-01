package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import com.demo.config.ConfigReader;

public class SauceLocatorsPage extends BasePage {

	public SauceLocatorsPage(WebDriver driver) {
		super(driver);
	}

	protected static final String url = ConfigReader.get("saucedemo.url");

	public void openUrl() {
		driver.get(url);

	}

	// -------------------Basic Locators ---------------------
	// id
	public boolean isuserNameDisplayedById() {
		return driver.findElement(By.id("user-name")).isDisplayed();

	}

	// name //getAttribute("type") - returns attribute value - here type is an
	// attribute
	public String passwordFieldType() {
		return driver.findElement(By.name("password")).getAttribute("type");

	}

	// className
	public String getLogoTextUsingClassName() {
		return driver.findElement(By.className("login_logo")).getText();

	}

	// tagName
	public int getSizeUsingTagName() {
		return driver.findElements(By.tagName("div")).size();
	}

	// linkText
	public String getTextUsingLinkText() {
		return driver.findElement(By.linkText("Facebook")).getText();
	}

	// partialLinkText
	public String getTextUsingPartialLinkText() {
		return driver.findElement(By.partialLinkText("book")).getText();
	}

	// ---------------CSS Selector---------------------------
	// tag#id
	public boolean cssById() {
		return driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-backpack")).isEnabled();
	}

	// tag.className
	public String cssByClassName() {
		return driver.findElement(By.cssSelector("div.app_logo")).getText();
	}

	// tag[attribute="value"]
	public boolean cssByAttribute() {
		return driver.findElement(By.cssSelector("span[data-test=\"title\"]")).isDisplayed();
	}

	// tag.className[attribute="value]
	public String cssByClassAndAttribute() {
		return driver.findElement(By.cssSelector("div.footer_copy[data-test=\"footer-copy\"]")).getText();
	}

	// ^= starts with
	public void cssByStartsWith() {
		driver.findElement(By.cssSelector("a[aria-label^='Cart']")).click();
	}

	// $= ends with
	public String cssByEndsWith() {
		return driver.findElement(By.cssSelector("div[class$='desc_label']")).getText();
	}

	// *= contains
	public boolean cssByContains() {
		return driver.findElement(By.cssSelector("button[data-test*='cko']")).isEnabled();
	}

	// parentcss>childcss
	public void cssByParentChild() {
		driver.findElement(By.cssSelector("div.cart_footer>button#continue-shopping")).click();
	}

	// ------------------------Xpaths---------------------------------------
	//Xpath using normalize-space() - //tagname[normalize-space()='Link or InnerText Value']
	
	
	// Xpath using text() - //tagName[text()='Link or InnerText value'] ---Exact Text

	public void XpathwithText() {
		driver.findElement(By.xpath("//div[text()='Test.allTheThings() T-Shirt (Red)']")).click();
	}

	// Single Attribute - //tagName[@attribute='value']

	public void singleAttribueXpath() {
		driver.findElement(By.xpath("//button[@class='btn btn_primary btn_small btn_inventory']")).click();
		driver.findElement(By.xpath("//button[@name='back-to-products']")).click();
	}

	// Multiple Attribute - //tagName[@attribute1='value1'][@attribute2='value2']
	public void multipleAttributesXpath() {
		driver.findElement(By.xpath(
				"//button[@class='btn btn_primary btn_small btn_inventory '][@id='add-to-cart-sauce-labs-onesie']"))
				.click();
	}
	// Xpath with or - //tagName[@attribute1='value1'or @attribute2='value2']

	public void xpathWithOr() {
		driver.findElement(By.xpath("//a[@class='shopping_cart_link' or @aria-label='Cart, 2 items']")).click();
	}

	// Xpath using contains - //tagName[contains(@attribute,"containsvalue")]

	public void xpathWithContains() {
		driver.findElement(By.xpath("//button[contains(@id,'out')]")).click();
	}

	// Xpath with and - //tagName[@attribute1='value1'and @attribute2='value2']

	public void xpathWithAnd(String UserName) {
		driver.findElement(By.xpath("//input[@aria-label='First Name' and @class='input_error form_input']"))
				.sendKeys(UserName);
	}

	// Xpath using starts-with -
	// //tagName[starts-with(@attribute,"startswithValue")]

	public void xpathWithStartsWith(String PassWord) {
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Last')]")).sendKeys(PassWord);
	}

	// Xpath using index -- (//tagName[@attribute='value'])[index]

	public void xpathUsingIndex(String ZipCode) {
		driver.findElement(By.xpath("(//input[@class='input_error form_input'])[3]")).sendKeys(ZipCode);
	}

	// Xpath using partial Text - //*[contains(text(),'partialText')]

	public void xpathUsingPartialtext() {
		driver.findElement(By.xpath("//*[contains(text(),'cel')]")).click(); // instead of cancel using cel
	}

	// Xpath using last() -----------(//input)[last()]

	public void xpathUsingLast() {
		driver.findElement(By.xpath("(//div[@class='inventory_item_name'])[last()]")).click();
	}

	// ----------------------Dynamic  Xpath-------------------------------------------
	// Link Text and Inner Text - //tagname[text()='"+variableName+"']

	public void dynamicXpath(String optionNames) {
		driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]")).click();
		driver.findElement(By.xpath("//a[text()='" + optionNames + "']")).click();
	}

	// ------Selenium 4 Relative Xpath: below and above-----------------------
	
	public void belowUserName(String Pass, String User) {
		// Identifying the Password Element
		driver.findElement(RelativeLocator.with(By.id("password")).below(By.id("user-name"))).sendKeys(Pass);

		// Identifying the UserName Element
		driver.findElement(RelativeLocator.with(By.id("user-name")).above(By.id("password"))).sendKeys(User);
	}
	
	
	// ----------------------Xpath Axes-----------------------------------------------
}