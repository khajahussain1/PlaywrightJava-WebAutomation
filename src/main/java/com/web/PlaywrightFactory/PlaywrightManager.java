package com.web.PlaywrightFactory;

import com.microsoft.playwright.*;
import io.cucumber.java.Scenario;
import static com.web.ConfigReader.ConfigReader.ppty;

public class PlaywrightManager {

    public static  Playwright playwright;
    private static ThreadLocal<Page> TLPage = new ThreadLocal<>();
    public static ThreadLocal<BrowserContext> TLContext = new ThreadLocal<>();
    public static Scenario scenario;

    public static Page setUpPlaywright(String remotebrowser) throws Exception {
        //String browser = BrowserManager.getBrowser();
        playwright = Playwright.create();
        System.out.println("Browser in Hook = " + remotebrowser);
        String executionType = ppty.getProperty("executionType");
        String LocalBrowserName = ppty.getProperty("LocalBrowserName");

        String os = System.getProperty("os");
        //String remoteBrowser = System.getProperty("RemoteBrowser");
        //String remoteBrowser = BrowserManager.getBrowser();

        if(executionType.toUpperCase().equalsIgnoreCase("LOCAL")) {
            return CreatePlaywright.CreateLocalPlaywright(remotebrowser);

        }
        if(executionType.toUpperCase().equalsIgnoreCase("REMOTE")) {
            return CreatePlaywright.CreateRemotePlaywright(os, remotebrowser);
        }

        throw new RuntimeException("Platform not supported");
    }

    public static Page getPage() {
        return TLPage.get();
    }
    public static BrowserContext getContext() {
        return TLContext.get();
    }

}