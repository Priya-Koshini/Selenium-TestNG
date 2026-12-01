package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.demo.config.ConfigReader;

public class SauceLoginPage extends BasePage{

//Url + locators + Reusable methods

	protected static final String url = ConfigReader.get("saucedemo.url");
	private final By username = By.xpath("//input[@id='user-name']");
	private final By password = By.id("password");
	private final By loginbtn = By.id("login-button");
	private final By producttext = By.xpath("//span[text()='Products']");
	private final By errorMsg = By.xpath("//div[@class=\"error-message-container error\"]");
	
	//Constructor
	public SauceLoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void openUrl()
	{
		 driver.get(url);
		
	}
	
	
	/*public void user(String senduser)
	{
	 driver.findElement(username).sendKeys(senduser);
	} */
	
	public void userAndPassword(String senduser, String sendPassword)
	{
	 WebElement uname = driver.findElement(username);
     uname.sendKeys(senduser);
	 WebElement pword = driver.findElement(password);
	 pword.sendKeys(sendPassword);
	 driver.findElement(loginbtn).click();
	}
	
	public boolean loginBtnEnabled()
	{
		return driver.findElement(loginbtn).isEnabled();
	}
	
	public boolean productTextVisibility()
	{
		return driver.findElement(producttext).isDisplayed();
	}
	
	public void addToCartFirst()
	{
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();
	}
	
	public void cartClick()
	{
		driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();
	}
	public String error()
	{
		return driver.findElement(errorMsg).getText();
	}
	
	public String cartText()
	{
		return driver.findElement(By.xpath("//span[text()='Your Cart']")).getText();
	}
}
