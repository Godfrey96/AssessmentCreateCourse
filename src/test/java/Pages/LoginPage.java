package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "login-email")
    WebElement emailInputText;

    @FindBy(id = "login-password")
    WebElement passwordInputText;

    @FindBy(id = "login-submit")
    WebElement submitButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterEmail(String email) {
        enterText(emailInputText, email);
    }

    public void enterPassword(String password) {
        enterText(passwordInputText, password);
    }

    public void clickLoginButton() {
        click(submitButton);
    }
}
