package com.web.PlaywrightFactory;

public class BrowserContext {

    private static final InheritableThreadLocal<String> browser = new InheritableThreadLocal<>();

    public static void setBrowser(String browserName) {
        browser.set(browserName);
    }

    public static String getBrowser() {
        return browser.get();
    }
}

