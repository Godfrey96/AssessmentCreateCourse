package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends Base {

    @Given("I am on home page")
    public void i_am_on_home_page() {
        // The browser and home page are opened in Hooks.openBrowser().
    }

    @And("I click login button")
    public void i_click_login_button() {
        homePage.clickLoginButton();
    }

    @And("I enter email (.*)$")
    public void i_enter_email(String email) {
        loginPage.enterEmail(email);
    }

    @And("I enter password (.*)$")
    public void i_enter_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click submit button")
    public void i_click_submit_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        dashboardPage.verifyLoginSuccess();
    }

    @When("I click the menu option")
    public void i_click_the_menu_option() {
        dashboardPage.clickMenuOption();
    }

    @And("I click the admin panel option")
    public void i_click_the_admin_panel_option() {
        dashboardPage.clickAdminPanelOption();
    }

    @Then("I should be taken to the admin panel")
    public void i_should_be_taken_to_the_admin_panel() {
        adminDashboard.verifyAdminDashboardSuccess();
    }

    @When("I click the course option")
    public void i_click_the_course_option() {
        adminDashboard.clickCourseButton();
    }
}
