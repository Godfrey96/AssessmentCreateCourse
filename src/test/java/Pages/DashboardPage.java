package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//*[contains(normalize-space(.), 'Welcome')]")
    WebElement welcomeText;

    @FindBy(xpath = "//*[contains(text(),'Menu')]")
    WebElement menuOptionBtn;

    @FindBy(xpath = "//*[contains(text(),'Admin Panel')]")
    WebElement adminPanelOption;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void verifyLoginSuccess() {
        boolean loginSuccessful = verifyElementIsDisplayed(welcomeText);
        if (!loginSuccessful) {
            throw new AssertionError("Login failed: the dashboard Welcome message was not displayed.");
        }
    }

    public void clickMenuOption() {
        click(menuOptionBtn);
    }

    public void clickAdminPanelOption() {
        click(adminPanelOption);
    }

    public void verifyAdminPanelOpened() {
        wait.until(driver -> {
            String currentUrl = driver.getCurrentUrl().toLowerCase();
            String pageText = driver.findElement(org.openqa.selenium.By.tagName("body"))
                    .getText().toLowerCase();

            return currentUrl.contains("admin")
                    || pageText.contains("admin panel")
                    || pageText.contains("administration");
        });
    }
}
