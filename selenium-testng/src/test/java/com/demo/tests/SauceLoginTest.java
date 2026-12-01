package com.demo.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.SauceLoginPage;

public class SauceLoginTest extends BaseTest{

	 private SauceLoginPage logTest;
	
	@Test(description="Valid Login", enabled=true)
	public void validLogin() throws InterruptedException{
		logTest = new SauceLoginPage(getDriver());
	    logTest.openUrl();
		Assert.assertEquals(logTest.gettitle(), "Swag Labs");
		Assert.assertEquals(logTest.getCurrentURL(), "https://www.saucedemo.com/", "Current URL is not matching");
		//Assert.assertEquals(logTest.pageSource().contains("Log"), "Login", " Acutal and Expected value of Login is not matching");
		Assert.assertTrue(logTest.pageSource().contains("Log")," Login is not available in  page source");
		Assert.assertEquals(logTest.loginBtnEnabled(), true, "Login Button is Not Enabled");
		logTest.userAndPassword("standard_user", "secret_sauce");
		Thread.sleep(10000);
		Assert.assertEquals(logTest.productTextVisibility(), true, "Product text is not visible in Home Page");
		logTest.addToCartFirst();
		logTest.cartClick();
		Thread.sleep(10000);
		logTest.backToPage();
		Thread.sleep(10000);
		Assert.assertEquals(logTest.getCurrentURL(), "https://www.saucedemo.com/inventory.html", "It is not inventory URL");
		logTest.refreshPage();
		Assert.assertEquals(logTest.getCurrentURL(), "https://www.saucedemo.com/inventory.html", "It is not inventory URL");
		logTest.forward();
		Assert.assertEquals(logTest.cartText(), "Your Cart", " Your cart text is not visible");
		Thread.sleep(3000);
		
	}
	
	@Test(description="Invalid Login, username is null", enabled=true)
	public void inValidUser()
	{
		logTest = new SauceLoginPage(getDriver());
		logTest.openUrl();
		logTest.userAndPassword("", "secret_sauce");
		Assert.assertEquals(logTest.error(), "Epic sadface : Username is required", "Username message not matching");
	}
	
	@Test(description="Invalid Login, password is null",enabled=true)
	public void inValidPass()
	{
		logTest = new SauceLoginPage(getDriver());
		logTest.openUrl();
		logTest.userAndPassword("standard_user", "");
		Assert.assertTrue(logTest.error().contains("Password is required"), "Password message not matching");
	}
	@Test(description="Username and Pssword is incorrect",enabled=true)
	public void inValidUserPass()
	{
		logTest = new SauceLoginPage(getDriver());
		logTest.openUrl();
		logTest.userAndPassword("priya", "kosh123");
		Assert.assertTrue(logTest.error().contains("Username and password do not match any user in this service"), "U & P not matching");
	}
	
}
