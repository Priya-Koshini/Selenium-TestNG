package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.BasePage;
import com.demo.pages.SauceLocatorsPage;
import com.demo.pages.SauceLoginPage;

public class SauceLocatorsTest extends BaseTest{
	
	private SauceLocatorsPage locTest;
	private SauceLoginPage logL;
	private BasePage BasePageMethods;
	
	
	//Before every @Test Method this runs 
	@BeforeMethod(alwaysRun=true)
	public void initPages()
	{
		locTest= new SauceLocatorsPage(getDriver());
		logL=new SauceLoginPage(getDriver());
		BasePageMethods= new BasePage(getDriver());
	}
	
	//Execution order will be based on method name Alphabetical Order
	//Whenever we give priority to test methods like(priority=1) then it wont consider Alphabetical Order
	
	
	@Test(description="Basic Locators", enabled=false)
	public void basicLocators() throws InterruptedException
	{
		locTest.openUrl();
		Assert.assertTrue(locTest.isuserNameDisplayedById(), "UserName is not Displayed by id");
		Assert.assertEquals(locTest.passwordFieldType(), "password", "Password attribute value is not correct");
		System.out.println("Value is:" +locTest.passwordFieldType());
		Assert.assertEquals(locTest.getLogoTextUsingClassName(), "Swag Labs", "Swag Labs Text is not matching with actual");
		System.out.println("Count of div:" +locTest.getSizeUsingTagName());
		Assert.assertEquals(locTest.getSizeUsingTagName(), 14, "Div count is not matching");
		logL.userAndPassword("standard_user", "secret_sauce");
		Thread.sleep(2000);
		Assert.assertEquals(locTest.getTextUsingLinkText(), "Facebook", "Link Text is not matching");
		System.out.println("Partial Text is:" +locTest.getTextUsingPartialLinkText());
		Assert.assertEquals(locTest.getTextUsingPartialLinkText(), "Facebook", "Partial Link Text is not matching");
	}
	
	@Test(description="CSS Selector",enabled=false)
	public void cssSel() throws InterruptedException
	{
		
		locTest.openUrl();
		logL.userAndPassword("standard_user", "secret_sauce");
		System.out.println("Url is: " +locTest.getCurrentURL());
		Assert.assertEquals(locTest.getCurrentURL(), "https://www.saucedemo.com/inventory.html"," Inventory URL is not matching");
		Assert.assertEquals(locTest.cssById(),true,"Add to Card button is not enabled");
		Assert.assertEquals(locTest.cssByClassName(), "Swag Labs"," logo Text is not matching");
		System.out.println("Sub Title is the page is:" +locTest.cssByAttribute());
		Assert.assertTrue(locTest.cssByAttribute(),"Product is not Displayed");
		System.out.println("Footer Text is :" +locTest.cssByClassAndAttribute());
		Thread.sleep(3000);
		locTest.cssByStartsWith();
		Thread.sleep(3000);
		Assert.assertEquals(locTest.getCurrentURL(), "https://www.saucedemo.com/cart.html","Add to cart URL is not matching");
		//Inside Contains it is - Case Sensitive and contains methods returns boolean
		Assert.assertEquals(locTest.cssByEndsWith().contains("Descript"),true,"Desc is not matching");
		System.out.println("Checkout Button is enabled " +locTest.cssByContains());
		Assert.assertTrue(locTest.cssByContains(),"Checkout button is not enabled");
		locTest.cssByParentChild();
		Thread.sleep(2000);
		System.out.println("Current URL is " +locTest.getCurrentURL());
		
	}
	
	@Test(description="Basic Xpath", enabled=false)
	public void xpathPrac() throws InterruptedException
	{
		locTest.openUrl();
		logL.userAndPassword("standard_user", "secret_sauce");
		locTest.XpathwithText();
		Thread.sleep(1000);
		locTest.singleAttribueXpath();
		Thread.sleep(1000);
		locTest.multipleAttributesXpath();
		Thread.sleep(1000);
		locTest.xpathWithOr();
		Thread.sleep(1000);
		locTest.xpathWithContains();
		Thread.sleep(1000);
		locTest.xpathWithAnd("Koshini");
		locTest.xpathWithStartsWith("Priya123");
		Thread.sleep(1000);
		locTest.xpathUsingIndex("517234");
		Thread.sleep(1000);
		locTest.xpathUsingPartialtext();
		Thread.sleep(1000);
		locTest.xpathUsingLast();
		Thread.sleep(1000);
		
	}
	
	@Test(description="Dynamic Xpath", enabled=true)
	public void dynamicPath() throws InterruptedException
	{
		locTest.openUrl();
		logL.userAndPassword("standard_user", "secret_sauce");
		//Thread.sleep(3000);
		BasePageMethods.alertsConceptUsingWait().accept();
		//locTest.dynamicXpath("About");
		//Assert.assertEquals(locTest.gettitle(),"Sauce Labs: Cross Browser, Mobile & AI Test Automation","About Page title is not matching" );
		Thread.sleep(3000);
	}

	@Test(description="Selenium 4 Relative Locator: below and above", enabled=false)
	public void belowAndAbove() throws InterruptedException 
	{
		locTest.openUrl();
		Thread.sleep(2000);
		locTest.belowUserName("MKP","Koshini Priya");
		Thread.sleep(2000);
	}
}
