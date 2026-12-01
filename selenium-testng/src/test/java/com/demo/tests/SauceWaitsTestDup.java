package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.config.ConfigReader;
import com.demo.pages.SauceWaitsPageDup;

/**
 * Examples of every kind of wait on https://www.saucedemo.com
 * The page class does the waiting; this class only checks the results.
 */
public class SauceWaitsTestDup extends BaseTest {

    private static final String USER     = ConfigReader.get("saucedemo.username");
    private static final String PASSWORD = ConfigReader.get("saucedemo.password");

    private SauceWaitsPageDup waits;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        waits = new SauceWaitsPageDup(getDriver());
        // Good habit: do not mix implicit and explicit waits, because the waiting times can add up.
        // So explicit-wait tests switch the implicit wait off. The implicit-wait test sets its own value.
        waits.setImplicitWait(0);
    }

    // ===================== 1. IMPLICIT WAIT =====================

    @Test(description = "Implicit wait: how long a missing element is searched for",enabled=false)
    public void implicitWaitControlsHowLongAMissingElementIsSearched() {
        waits.open();

        waits.setImplicitWait(2);
        long withTwoSeconds = waits.measureLookupOfMissingElementMillis();
        System.out.println("Implicit wait 2 seconds -> search took " + withTwoSeconds + " ms");
        Assert.assertTrue(withTwoSeconds >= 1500, "Should have searched for about 2 seconds");

        waits.setImplicitWait(0);
        long withZero = waits.measureLookupOfMissingElementMillis();
        System.out.println("Implicit wait 0 seconds -> search took " + withZero + " ms");
        Assert.assertTrue(withZero < 1000, "With no implicit wait the answer should be immediate");

        waits.resetImplicitWait();
    }

    // ===================== 2. EXPLICIT WAITS =====================

    @Test(description = "Explicit waits on the login screen: clickable, title, attribute",enabled=false)
    public void explicitWaitsOnLoginScreen() {
        waits.open();

        Assert.assertTrue(waits.waitForLoginButtonToBeClickable());      // elementToBeClickable
        Assert.assertTrue(waits.waitForTitleToBe("Swag Labs"));          // titleIs
        Assert.assertTrue(waits.waitForTitleToContain("Swag"));          // titleContains
        Assert.assertTrue(waits.waitForPasswordFieldTypeToBe("password"));   // attributeToBe
    }

    @Test(description = "urlContains after a valid login",enabled=false)
    public void waitForUrlAfterLogin() {
        String url = waits.open().loginAndWaitForUrlToContain(USER, PASSWORD, "inventory");

        Assert.assertTrue(url.contains("inventory"));
    }

    @Test(description = "visibilityOfElementLocated for an error message",enabled=false)
    public void waitForErrorMessage() {
        String message = waits.open().failedLoginAndWaitForErrorToBeVisible(USER, "wrong_password");

        Assert.assertTrue(message.contains("do not match any user"));
    }

    @Test(description = "ExpectedConditions.or: whichever outcome comes first",enabled=false)
    public void waitForEitherOutcome() {
        Assert.assertTrue(waits.open().loginAndWaitForAnyOutcome(USER, PASSWORD));
    }

    @Test(description = "Waits for lists of elements and for text",enabled=false)
    public void waitForProductListAndHeading() {
        waits.open().loginAndWaitForUrlToContain(USER, PASSWORD, "inventory");

        Assert.assertTrue(waits.waitForHeadingToContain("Prod"));        // textToBePresentInElementLocated
        Assert.assertEquals(waits.waitForAllProductNamesToBeVisible(), 6);   // visibilityOfAllElementsLocatedBy
        Assert.assertEquals(waits.waitForProductCountToBe(6), 6);        // numberOfElementsToBe
    }

    @Test(description = "Cart badge appears and disappears",enabled=false)
    public void waitForCartBadgeToAppearAndDisappear() {
        waits.open().loginAndWaitForUrlToContain(USER, PASSWORD, "inventory");

        Assert.assertEquals(waits.addBackpackAndWaitForBadge(), "1");    // presenceOf + textToBe
        Assert.assertTrue(waits.removeBackpackAndWaitForBadgeToDisappear());   // invisibilityOfElementLocated
    }

//    @Test(description = "stalenessOf: the old page goes away after logout",enabled=false)
//    public void waitForOldPageToDisappearAfterLogout() {
//        waits.open().loginAndWaitForUrlToContain(USER, PASSWORD, "inventory");
//
//        Assert.assertTrue(waits.logoutAndWaitForOldPageToDisappear());
//    }

    // ===================== 3. YOUR OWN CONDITION =====================

    @Test(description = "Custom wait condition written as a lambda",enabled=false)
    public void customWaitCondition() {
        waits.open().loginAndWaitForUrlToContain(USER, PASSWORD, "inventory");

        waits.addBackpackAndBikeLight();
        Assert.assertTrue(waits.waitForBadgeNumber(2));
    }

    // ===================== 4. FLUENT WAIT =====================

    @Test(description = "FluentWait with its own polling time",enabled=false)
    public void fluentWait() {
        waits.open().loginAndWaitForUrlToContain(USER, PASSWORD, "inventory");

        waits.addBackpackAndBikeLight();
        Assert.assertEquals(waits.fluentWaitForBadgeText(), "2");
    }

    // ===================== 5. PAGE LOAD AND SCRIPT TIMEOUTS =====================

    @Test(description = "Page load timeout, script timeout and the browser's ready flag",enabled=false)
    public void pageLoadAndScriptTimeouts() {
        waits.setPageLoadTimeout(30).setScriptTimeout(10);

        waits.open();

        Assert.assertTrue(waits.waitForPageToBeFullyLoaded());
        Assert.assertTrue(waits.waitForTitleToBe("Swag Labs"));
    }

    // ===================== 6. HARD SLEEP (for comparison) =====================

    @Test(description = "A hard sleep always waits the full time",enabled=true)
    public void hardSleepWaitsTheFullTime() {
        long start = System.currentTimeMillis();
        waits.hardSleep(1000);
        long elapsed = System.currentTimeMillis() - start;

        System.out.println("Hard sleep took " + elapsed + " ms, even though nothing needed to be waited for");
        Assert.assertTrue(elapsed >= 900);
    }
}