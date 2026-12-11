package com.web.stepDefinations;

import com.web.Utilities.GlobalVariables;
import com.web.Utilities.MyService;
import com.web.Utilities.MyTestResults;
import com.web.PlaywrightFactory.PlaywrightManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {


//    private TestContext testContext;
//
//    public Hooks(TestContext testContext) {
//        this.testContext = testContext;
//    }
    @Before
    public void beforeScenarioStart() throws Exception {
        String browser = System.getProperty("RemoteBrowser", "chrome");
        System.out.println("Browser Name: " + browser);

        PlaywrightManager.InitializeDriver(browser);

//        String browser = TestRunner.browserName;
//
//        System.out.println("Browser in Hook = " + browser);
//
//        WebDriverManager.InitializeDriver(browser);
    }

    /*@Before(order = 0)
    public void beforeScenarioStart() throws Exception {
        System.out.println("Hook Thread = " + Thread.currentThread().getId());

        System.out.println("Hook Browser = " + BrowserContext.getBrowser());
        String browser = BrowserContext.getBrowser();
        System.out.println("BrowserContext.getBrowser() : " + BrowserContext.getBrowser());
        testContext.setBrowser(browser);
        System.out.println("Browser from Context : " + testContext.getBrowser());
        WebDriverManager.InitializeDriver(testContext.getBrowser());

    }*/

/*@Before(order = 0)
public void beforeScenarioStart() throws Exception {

    String browser = TestRunner.getBrowser();

    System.out.println("Browser in Hook: " + browser);

    WebDriverManager.InitializeDriver(browser);
}*/

/*@Before(order = 0)
public void beforeScenarioStart() throws Exception {

    String browser = BrowserManager.getBrowser();

    System.out.println("Browser Name : " + browser);

    WebDriverManager.InitializeDriver(browser);
}*/


//    @Before(order =1)
//    public void beforeScenario() throws InterruptedException {
////        Comman_Methods.actionInit();
////        WaitUtils.webDriverWaitInit();
////        Comman_Methods.javascriptInit();
//    }

//    @After(order =0)
//    public void afterScenarioFinished() throws InterruptedException {
//        logger.info("_________End of the Scenario ___________");
//    }

    /*@After(order =1)
    public void afterScenario(Scenario scenario) throws InterruptedException {
        if(getDriver()!=null)
        {
            if(scenario.isFailed()){

                String TestCaseName = scenario.getName();
                scenario.log("Current page url is "+getDriver().getCurrentUrl());
                scenario.log(TestCaseName+" is failed "+scenario.isFailed());
                scenario.attach(embedScreenshot(), "image/png", TestCaseName);
                File currentDir = new File(System.getProperty("user.dir")+"/target/Cucumberreports/Screenshots/");
                map = new TreeMap<String, String>();

            }
            logger.info("Test case completed");
        }
        getInstance().flush(0);
        WaitUtils.standedWait(5);
    }*/

    @After
    public static void afterScenario(Scenario ss){
        GlobalVariables.ScenarioName = ss.getName();
        if(ss.isFailed()){
            MyTestResults.takescreenshot();

        }
        MyService.getInstance().flush(0);
        //WebDriverManager.quitDriver();

    }

}

