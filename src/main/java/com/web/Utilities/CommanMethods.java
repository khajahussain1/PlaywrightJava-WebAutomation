package com.web.Utilities;


import io.appium.java_client.AppiumBy;
import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;
import java.awt.datatransfer.StringSelection;

import static com.web.ConfigReader.ConfigReader.ppty;
import static com.web.PlaywrightFactory.PlaywrightManager.getDriver;


public class CommanMethods {
    public static WaitUtils waitUtils;
    public static JavascriptExecutor jscript;
    public static Actions actions;
    public Logger logger = Logger.getLogger(CommanMethods.class);

    static {
        jscript=(JavascriptExecutor) getDriver();
        actions=new Actions(getDriver());
    }

    public static byte[] embedScreenshot(){
        byte[] srcBytes = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
        return srcBytes;
    }

    public static void click_drop_down(WebElement element) throws InterruptedException {
        waitUtils.waitForElementClickable(element);
        element.click();

           }
    public static void enterText(WebElement element, String value ) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        element.clear();
        element.sendKeys(value);

    }

    public static void click_button(WebElement element) throws InterruptedException {
        waitUtils.waitForElementClickable(element);
        element.click();
    }

    public static boolean isDisplayed_dropdown_menu(WebElement element) throws InterruptedException {
        try {
            WaitUtils.VisibilityOfElement(element);
            if (element.isDisplayed()) {
                return true;
            }
        }catch(Exception e)
        {
           System.out.println(e+" drop down menu is not displayed");
            //return false;
        }

        return false;
    }

    public static void click_dropdown_Domain(WebElement element) throws InterruptedException {
        waitUtils.waitForElementClickable(element);
        element.click();
    }

    public static void selectCountry(String CountryName)
    {
        getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\""+CountryName+"\"))"));
        getDriver().findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\""+CountryName+"\")")).click();
    }

    public static void maximiseWindow()
    {
     getDriver().manage().window().maximize();
    }

    public static void loadBaseURL()
    {
        try{
            String env =ppty.getProperty("environment");
            switch (env.toUpperCase()){
                case "QA":
                     getDriver().get(ppty.getProperty("QA_URL"));
                     break;

                case "PROD":
                    getDriver().get(ppty.getProperty("PROD_URL"));
                    break;

                case "DEV":
                    getDriver().get(ppty.getProperty("DEV_URL"));
                    break;

                case "TEST":
                    getDriver().get(ppty.getProperty("TEST_URL"));
                    break;

                case "UAT":
                    getDriver().get(ppty.getProperty("UAT_URL"));
                    break;

                default:
                    getDriver().get(ppty.getProperty("baseUrl"));
                    break;
            }

        }catch(Exception e)
            {
            System.out.println(e);
            }
    }

    public static void scrollElement(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        jscript.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public static void scrollToElement(WebElement element) throws InterruptedException {
        WaitUtils.VisibilityOfElement(element);
        jscript.executeScript("arguments[0].click();", element);
    }

    public static  void fileUpload(String filePath) throws InterruptedException {
       // WaitUtils.VisibilityOfElement(element);
        StringSelection src = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(src, null);



    }
}
