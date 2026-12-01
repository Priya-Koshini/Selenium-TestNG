package com.demo.tests;



import org.testng.Assert;
import org.testng.annotations.Test;
import com.demo.base.BaseTest;
import com.demo.config.ConfigReader;
import com.demo.pages.SauceLoginPageDup;

/**
 * Login feature of https://www.saucedemo.com in Page Object style.
 * (The invalid-login cases are in LoginDataDrivenTest.)
 * This class holds ONLY test steps and assertions.
 * Locators and Selenium commands live in the classes under com.demo.pages.
 *
 * Browser commands used (they are wrapped in BasePage):
 *   open()          -> driver.get(url)
 *   getBrowserTitle -> driver.getTitle()
 *   getCurrentUrl   -> driver.getCurrentUrl()
 *   getPageSource   -> driver.getPageSource()
 *   goBack/goForward/refreshPage -> driver.navigate().back()/forward()/refresh()
 *   maximizeWindow  -> driver.manage().window().maximize()
 */
public class SauceLoginTestDup extends BaseTest {

    private static final String LOGIN_URL     = ConfigReader.get("saucedemo.url");
    private static final String INVENTORY_URL = ConfigReader.get("saucedemo.inventory.url");

    private static final String VALID_USER  = ConfigReader.get("saucedemo.username");
    private static final String PASSWORD    = ConfigReader.get("saucedemo.password");

    
    // 1. The complete happy path with many steps
    @Test(description = "Valid login, refresh, and logout in one flow", enabled=false)
    public void validLoginAndLogoutFullFlow() {
    	SauceLoginPageDup log = new SauceLoginPageDup(getDriver());
    	//log.open();
    	Assert.assertEquals(log.isLoginButtonDisplayed(), true);
    	System.out.println("title: "+ log.getBrowserTitle());
    	Assert.assertEquals(log.getBrowserTitle(), "Swag Labs");
    	Assert.assertEquals(log.getCurrentUrl(), "https://www.saucedemo.com/");
    	//Assert.assertEquals(log.getPageSource().contains(VALID_USER), "standard_user");
    	Assert.assertTrue(log.getPageSource().contains("user-name"));
      }
    
    @Test(description = "Valid Login", enabled=false)
    public void validLogin()

    {
    	SauceLoginPageDup log = new SauceLoginPageDup(getDriver());
    	log.open();
    	log.enterCredentialsAndSubmit("standard_user", "secret_sauce");
    	Assert.assertEquals(log.getCurrentUrl(),"https://www.saucedemo.com/inventory.html", "URL is not matching" );
    }
    @Test(description = "Invalid Password and hit Login", enabled=false)
    public void invalidLogin()
    {
    	SauceLoginPageDup log = new SauceLoginPageDup(getDriver());
    	log.open();
    	log.loginExpectingFailure("standard_user", "kosh");
    	Assert.assertEquals(log.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
    	Assert.assertTrue(log.getErrorMessage().contains("Username and Password do not match"), "Password is not valid!!!");
    }
    @Test(description = "U & P Wrong", enabled=true)
    public void wrongUsernamandPassword()
    {
    	SauceLoginPageDup log = new SauceLoginPageDup(getDriver());
    	log.open();
    	log.enterCredentialsAndSubmit("", "");
    	Assert.assertFalse(log.errormessage().contains("me"), "Password");
    } 
}