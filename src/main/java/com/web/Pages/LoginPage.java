package com.web.Pages;

import com.microsoft.playwright.Page;
import com.web.Utilities.CommanMethods;
import java.util.Map;

public class LoginPage {
     Page page;

    public LoginPage(Page page) {
        this.page = page;
        //PageFactory.initElements(driver, this);
    }

    //Object Repository
//    @FindBy(xpath="//div[@class='pg-nav-account pg-dd']/a")
//    private WebElement LoginPage_My_Account_button;
//
//    @FindBy(xpath = "//input[@id='input-email']")
//    private WebElement LoginPage_username_textbox;
//
//    @FindBy(xpath = "//input[@id='input-password']")
//    private WebElement LoginPage_password_textbox;
//
//    @FindBy(xpath = "//button[text()='Login']")
//    private WebElement LoginPage_signin_button;

    public void  clickMyAccountButton() throws InterruptedException {
        //LoginPage_My_Account_button.click();
        CommanMethods.click_button(LoginPage_My_Account_button);
    }

    public void enterUserName(String userName) throws InterruptedException {
        //LoginPage_username_textbox.sendKeys(userName);
        CommanMethods.enterText(LoginPage_username_textbox, userName);
    }

    public void enterPassword(String password) throws InterruptedException {
        //LoginPage_password_textbox.sendKeys(password);
        CommanMethods.enterText(LoginPage_password_textbox, password);
    }
    public void clickLoginButton() throws InterruptedException {
        //LoginPage_signin_button.click();
        CommanMethods.click_button(LoginPage_signin_button);
    }
    public boolean isLoginButtonPresent() {
        return LoginPage_signin_button.isDisplayed();
    }

    public void //loginWithDataTable(DataTable dataTable) throws InterruptedException, FilloException {
//        String username = FilloReader.readExcelValue("Login", "Username");
//        String password = FilloReader.readExcelValue("Login", "password");
        //WebDriver driver = WebDriverManager.getDriver();
        CommanMethods.click_button(LoginPage_My_Account_button);

        for(Map<String,String> row:dataTable.asMaps())
        {
            CommanMethods.enterText(LoginPage_username_textbox, row.get("username"));
            CommanMethods.enterText(LoginPage_password_textbox, row.get("password"));
            CommanMethods.click_button(LoginPage_signin_button);

            //FilloReader.updateExcelValue();
        }
    }
}
