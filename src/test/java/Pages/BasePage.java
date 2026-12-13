package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected  BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(13));
    }

    protected void click(WebElement element) {
        wait.until(elementToBeClickable(element)).click();
    }

    protected void enterText(WebElement element, String text) {
        WebElement visibleElement = wait.until(visibilityOf(element));
        visibleElement.clear();
        visibleElement.sendKeys(text);
    }

    public boolean verifyElementIsDisplayed(WebElement element) {
        WebElement visibleElement = wait.until(visibilityOf(element));
        return visibleElement.isDisplayed();
    }

    public static void selectByVisibleText(WebElement element, String text) {
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public static void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);
    }
}
