package com.web.Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.web.PlaywrightFactory.PlaywrightManager.getDriver;


public class WaitUtils{
    private static WebDriverWait wait;
    private static JavascriptExecutor js;

    static{
        wait = new WebDriverWait(getDriver(), Duration.ofSeconds(100));
        js = (JavascriptExecutor) getDriver();
    }

    public static void standedWait(int timeout) throws InterruptedException {

        Thread.sleep(1000*timeout);
    }

    public static void waitForElementClickable(WebElement element) throws InterruptedException {
        //wait = new WebDriverWait(getDriver(), Duration.ofSeconds(100));
         wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void VisibilityOfElement(WebElement element) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(100));
        wait.until(ExpectedConditions.visibilityOf(element));

    }

    public static void setUpImplicitWat()
    {
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    public static void javascriptWait()
    {
        js.executeScript("window.scrollBy(0,1000)");
    }

    public static void javascriptWait(int timeout)
        {
        js.executeScript("window.scrollBy(0,1000)");
        }
}
