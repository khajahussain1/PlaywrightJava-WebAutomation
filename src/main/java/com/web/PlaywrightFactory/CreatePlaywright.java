package com.web.PlaywrightFactory;


import com.microsoft.playwright.*;
import com.microsoft.playwright.BrowserContext;
import com.web.Utilities.CommanMethods;
import com.web.Utilities.WaitUtils;
import org.openqa.selenium.MutableCapabilities;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import static com.web.ConfigReader.ConfigReader.ppty;
import static com.web.PlaywrightFactory.PlaywrightManager.*;

public class CreatePlaywright {
    public static Browser browser;

     public static Page CreateLocalPlaywright(String LocalBrowserName) throws Exception {

         switch (LocalBrowserName.toUpperCase()){
             case "CHROME":
                 browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList(new String[]{"--start-maximized"})));
                 break;

             case "FIREFOX":
                 browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList(new String[]{"--start-maximized"})));
                 break;

             case "EDGE":
                 browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList(new String[]{"--start-maximized"})));
                 break;

             case "WEBKIT":
                 browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList(new String[]{"--start-maximized"})));
                 break;

             default:
                 throw new Exception("Driver"+LocalBrowserName+"Not Defined");
         }
         TLContext.set(browser.newContext(new Browser.NewContextOptions().setViewportSize(null)));
         CommanMethods.maximiseWindow();
         CommanMethods.loadBaseURL();
         WaitUtils.setUpImplicitWat();
         return getPage();
     }

    public static Page CreateRemotePlaywright(String os, String remoteBrowser) throws MalformedURLException {

        MutableCapabilities  options = new MutableCapabilities();
        //MutableCapabilities  options = null;
        //os
        switch (os.trim().toLowerCase()) {

            case "windows":
                options.setCapability("platformName","Windows");
                break;

            case "linux":
                options.setCapability("platformName","Linux");
                break;

            case "mac":
                options.setCapability("platformName","Mac");
                break;

            default:
                throw new RuntimeException(
                        "Unsupported OS : " + os);
        }
        /*if(os.trim().equalsIgnoreCase("windows"))
        {
            options.setCapability("platformName","Windows");
        }else if(os.equalsIgnoreCase("linux"))
        {
            options.setCapability("platformName","Linux");
        }else if(os.equalsIgnoreCase("mac"))
        {
            options.setCapability("platformName","Mac");
        }else{
            System.out.println("Unsupported Operating System");
            //return;
        }*/
        System.out.println("RemoteBrowser = " + remoteBrowser);

        switch (remoteBrowser.trim().toLowerCase())
        {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                options = chromeOptions;
                break;
//                options=new ChromeOptions();
//                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                options = firefoxOptions;
                break;
//                options=new FirefoxOptions();
//                break;

            case  "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                options = edgeOptions;
                break;
//                options=new EdgeOptions();
//                break;

            default:
                throw new IllegalArgumentException("Unsupported Browser: " + remoteBrowser);
        }
        System.out.println("Thread ID : " + Thread.currentThread().getId() + " Browser : " + remoteBrowser);
            //TLDriver.set(new RemoteWebDriver(new URL(ppty.getProperty("hubUrl")), options));
           setDriver(new Remote(new URL(ppty.getProperty("hubUrl")), options));
            CommanMethods.maximiseWindow();
            CommanMethods.loadBaseURL();
            WaitUtils.setUpImplicitWat();
        return getPage();
    }
}
