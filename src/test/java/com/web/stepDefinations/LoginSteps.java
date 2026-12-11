package com.web.stepDefinations;

import com.codoid.products.exception.FilloException;
import com.web.Pages.LoginPage;
import com.web.Utilities.TestContext;
import com.web.PlaywrightFactory.PlaywrightManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;


public class LoginSteps {

    private TestContext context;
    //private WebDriver driver;
     LoginPage loginPage= new LoginPage(PlaywrightManager.getDriver());
    //LoginPageObjects login;
    /*public LoginSteps(TestContext context) {
        this.context = context;
    }*/

    /*public LoginSteps(TestContext context) {
        this.context = context;

        //loginPage = context.getloginPage();

    }*/

        /*@Given("the mobile app is launched")
        public void mobileAppIsLaunched() {
            loginPage = new LoginPage(getDriver());
        }

        @When("I enter username {string}")
        public void enterUsername(String username) throws InterruptedException {
            loginPage.enterUserName(username);
        }


        @When("I enter password {string}")
        public void enterPassword(String password) throws InterruptedException {
            loginPage.enterPassword(password);
        }

        @When("I submit the login form")
        public void submitLoginForm() throws InterruptedException {
            loginPage.clickLoginButton();
        }
*/
    @When("User creates following users")
    public void create_users(DataTable table) throws InterruptedException, FilloException {
        loginPage.loginWithDataTable(table);
    }
}
