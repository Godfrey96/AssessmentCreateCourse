package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminDashboard extends BasePage{

    @FindBy(xpath = "//*[contains(text(),'Admin Dashboard')]")
    WebElement adminDashboardText;

    @FindBy(xpath = "//*[contains(text(),'Courses')]")
    WebElement courseBtn;

    public AdminDashboard(WebDriver driver) {
        super(driver);
    }

    public void verifyAdminDashboardSuccess() {
        boolean adminDashboardDisplayed = verifyElementIsDisplayed(adminDashboardText);
        if (!adminDashboardDisplayed) {
            throw new AssertionError("Login failed: the admin dashboard was not displayed.");
        }
    }

    public void clickCourseButton(){
        click(courseBtn);
    }
}

