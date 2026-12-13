package Steps;

import Pages.AdminDashboard;
import Pages.DashboardPage;
import Pages.HomePage;
import Pages.LoginPage;
import Utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    final WebDriver driver;
    final HomePage homePage;
    final LoginPage loginPage;
    final DashboardPage dashboardPage;
    final AdminDashboard adminDashboard;
    String email;
    String password;

    public Base() {
        driver = Hooks.getDriver();
        homePage = PageFactory.initElements(driver, HomePage.class);
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
        adminDashboard = PageFactory.initElements(driver, AdminDashboard.class);
        email = ConfigReader.getRequired("email");
        password = ConfigReader.getRequired("password");
    }
}
