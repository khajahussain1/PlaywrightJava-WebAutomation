package com.web.testRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@CucumberOptions(features = {"src/test/resources/features/"}, glue = {"com.web.stepDefinations", "Hooks"},
        plugin = {"pretty", "html:target/Cucumber_Reports/cucumber-htmlReports", "json:target/cucumber-reports/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}, dryRun = false, monochrome = true,
         tags = "@Login_Smoke_Test")

public class TestRunner extends AbstractTestNGCucumberTests {

    public static String browserName;
    public static Map<String,String> browsers = new ConcurrentHashMap<>();

    @BeforeClass(alwaysRun = true)
    @Parameters({"RemoteBrowser"})
    public void beforeClass(String RemoteBrowser) {
//        browserName = RemoteBrowser;
//        System.out.println("Browser from TestNG : " + RemoteBrowser);
//
        String testName = this.getClass().getSimpleName();

        browsers.put(testName, RemoteBrowser);

        System.out.println("Browser from TestNG : " + RemoteBrowser);
        //System.out.println("Browser Name from TestNG : " + browsers);

    }

    /*@BeforeClass
    @Parameters({"RemoteBrowser"})
    public void beforeClass(String browser) {

        BrowserContext.setBrowser(browser);

        System.out.println(
                "Browser = " + browser);
    }*/

    /*BeforeClass(alwaysRun = true)
    @Parameters({"RemoteBrowser"})
    public void beforeClass(String RemoteBrowser) {
        BrowserContext.setBrowser(RemoteBrowser);
        System.out.println("Browser from TestNG : " + RemoteBrowser);
        System.out.println("Runner Thread = " + Thread.currentThread().getId());

        BrowserContext.setBrowser(RemoteBrowser);

        System.out.println("Runner Browser = " + BrowserContext.getBrowser());
    }*/

    /*@BeforeClass(alwaysRun = true)
    @Parameters({"os","RemoteBrowser"})
    public void beforeClass(String os, String RemoteBrowser) throws Exception {
        //BrowserManager.setBrowser(RemoteBrowser);
        BROWSER.set(RemoteBrowser);

        System.out.println("Runner Browser: " + RemoteBrowser);
//        System.out.println("OS : " + os);
//        System.out.println("Browser : " + RemoteBrowser);
    }
    public static String getBrowser() {
        return BROWSER.get();
    }*/


    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}
