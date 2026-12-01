package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

import com.demo.config.ConfigReader;

public class HeroAlertsPage extends BasePage{

	public HeroAlertsPage(WebDriver driver) {
		super(driver);
	}
	
	protected static final String url = ConfigReader.get("heroku.url");
	
	public void openUrl() {
		driver.get(url);
	}
	
	private static final By alertUrl= By.xpath("//a[text()='JavaScript Alerts']");
	private static final By clickOkAlert = By.xpath("//button[@onclick=\"jsAlert()\"]");
	private static final By clickOkCancelAlert = By.xpath("//button[contains(text(),'JS Confirm')]");
	private static final By resultsMeesageText = By.xpath("//p[@id=\"result\"]");
	private static final By clickTextOkCancelAlert = By.xpath("//button[text()='Click for JS Prompt']");
	
	public void clickOnAlertPageUrl()
	{
	 driver.findElement(alertUrl).click();
	}
	
	public void clickOnOkAlertButton()
	{
		driver.findElement(clickOkAlert).click();
	}
	public void clickOnOkCancelButton()
	{
		driver.findElement(clickOkCancelAlert).click();
	}
	public String resultsMessage()
	{
		return driver.findElement(resultsMeesageText).getText();
	}
	public boolean resultsMessageforDisplay()
	{
		return driver.findElement(resultsMeesageText).isDisplayed();
	}
	public void clickOnTextOkCancelButton()
	{
		driver.findElement(clickTextOkCancelAlert).click();
	}
	
	
	
	
}
