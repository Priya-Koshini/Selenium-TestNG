package com.demo.pages;

import com.demo.config.ConfigReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** https://www.saucedemo.com : login screen of the demo shop. */
public class SauceLoginPageDup extends BasePageDup {

    private static final String URL           = ConfigReader.get("saucedemo.url");
    private static final String INVENTORY_URL = ConfigReader.get("saucedemo.inventory.url");

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage  = By.cssSelector("[data-test='error']");

    public SauceLoginPageDup(WebDriver driver) {
        super(driver);
    }

    /** driver.get(url) for the login page. */
    public SauceLoginPageDup open() {
        driver.get(URL);
        waitForVisible(loginButton);
        return this; 
    }
 

    /** Tries to open the products page without logging in (the site sends you back to login). */
    public SauceLoginPageDup openInventoryWithoutLogin() {
        driver.get(INVENTORY_URL);
        waitForVisible(loginButton);
        return this;
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }

    // An empty text leaves that field empty, so we can test the "required" messages
    public void enterCredentialsAndSubmit(String username, String password) {
        WebElement username1 = driver.findElement(By.xpath("//input[@id='user-name']"));
        username1.sendKeys(username);
        WebElement password1 = driver.findElement(By.xpath("//input[@id='password']"));
        password1.sendKeys(password);
        driver.findElement(By.xpath("//input[@id='login-button']")).click();
    }
    
    public String errormessage()
    {
        WebElement error = driver.findElement(By.xpath("//*[contains(text(),'Epic sadface')]"));
       String text = error.getText();
       return text;
    }
     

    /** Successful login lands on the products page. */
 /*   public InventoryPage loginAs(String username, String password) {
        enterCredentialsAndSubmit(username, password);
        return new InventoryPage(driver);
    } */

    /** Use when you expect the login to fail and stay on this page. */
    public SauceLoginPageDup loginExpectingFailure(String username, String password) {
        enterCredentialsAndSubmit(username, password);
      //  driver.findElement(errorMessage);
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}