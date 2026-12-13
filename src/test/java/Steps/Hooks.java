package Steps;

import Utils.ConfigReader;
import Utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @Before
    public void openBrowser() {
        String browser = ConfigReader.getRequired("browser");
        String url = ConfigReader.getRequired("base.url");
        DRIVER.set(DriverFactory.startBrowser(browser, url));
        pauseForDemo();
    }

    @After
    public void closeBrowser() {
        pauseForDemo();
        WebDriver driver = DRIVER.get();

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterStep
    public void addScreenshots(io.cucumber.java.Scenario scenario) {
        pauseForDemo();
        if (scenario.isFailed()) {
            byte[] screenshot = ((org.openqa.selenium.TakesScreenshot) DRIVER.get()).getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "image");
        }
    }

    private void pauseForDemo() {
        try {
            long delay = Long.parseLong(ConfigReader.getRequired("demo.delay.ms"));
            Thread.sleep(delay);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("demo.delay.ms must contain a number", exception);
        }
    }

    static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("The driver has not been started");
        }
        return driver;
    }
}
