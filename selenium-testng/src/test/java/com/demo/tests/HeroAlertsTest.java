package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.BasePage;
import com.demo.pages.HeroAlertsPage;
import com.demo.pages.SauceLocatorsPage;
import com.demo.pages.SauceLoginPage;

public class HeroAlertsTest extends BaseTest{
	
	private HeroAlertsPage alertPageMethods;
	private BasePage basePageMethods;
	
	@BeforeMethod(alwaysRun=true)
	public void initPages()
	{
		alertPageMethods=new HeroAlertsPage(getDriver());
		basePageMethods = new BasePage(getDriver());
		
	}
	
	@Test(description="Handling Alerts || Normal Alert with ok button", enabled=false)
	public void alertsConceptWithOk() throws InterruptedException
	{
		alertPageMethods.openUrl();
		alertPageMethods.clickOnAlertPageUrl();
		System.out.println("Current URL after Click on Alert URl: " +alertPageMethods.getCurrentURL());
		Assert.assertEquals(alertPageMethods.getCurrentURL(), "https://the-internet.herokuapp.com/javascript_alerts", "URL is not matching");
		alertPageMethods.clickOnOkAlertButton();
		System.out.println("The text inside the alert is:" +alertPageMethods.alertsConceptUsingWait().getText());
		Thread.sleep(3000);
		alertPageMethods.alertsConceptUsingWait().accept();
		Thread.sleep(3000);
	}
	
	@Test(description="Handling Alerts || Conformation Alert with ok and Cancel button", enabled=false)
	public void alertsConceptwithOkCancel() throws InterruptedException
	{
		alertPageMethods.openUrl();
		alertPageMethods.clickOnAlertPageUrl();
		alertPageMethods.clickOnOkCancelButton();
		alertPageMethods.alertsConceptUsingWait().dismiss();
		System.out.println("Result Message after clicking Cancel: " +alertPageMethods.resultsMessage());
		Assert.assertEquals(alertPageMethods.resultsMessage(), "You clicked: Cancel","Cancel Message not matching");
		
	}
	@Test(description="Handling Alerts || Prompt Alert with Text Field, ok and Cancel button", enabled=false)
	public void alertsConceptwithTextOkCancel() throws InterruptedException
	{
		alertPageMethods.openUrl();
		alertPageMethods.clickOnAlertPageUrl();
		alertPageMethods.clickOnTextOkCancelButton();
		alertPageMethods.alertsConceptUsingWait().sendKeys("Priya");
		alertPageMethods.alertsConceptUsingWait().accept();
		System.out.println("Result Message after clicking Ok: " +alertPageMethods.resultsMessage());
		Assert.assertTrue(alertPageMethods.resultsMessageforDisplay(), " Result message is not Displayed");
		
		
		
	}
	
	@Test(description="Alert is Present or not", enabled=true)
		public void checkOfAlertIsPresentOrNot() throws InterruptedException
		{
			alertPageMethods.openUrl();
			alertPageMethods.clickOnAlertPageUrl();
			alertPageMethods.clickOnOkAlertButton();
			//System.out.println(basePageMethods.isAlertPresent());
			Assert.assertTrue(basePageMethods.isAlertPresent(), "Alert is not Present");
			alertPageMethods.alertsConcept().accept();
			Thread.sleep(3000);
			alertPageMethods.clickOnOkCancelButton();
			Thread.sleep(3000);
		}
	}


