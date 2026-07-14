package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    public static final String DATA_TEST_PATTERN = "//*[@data-test='%s']";
    private final By titleName = By.xpath("//*[@class='title']");
    WebDriver driver;
    WebDriverWait wait;
    public NavigationPanel navigationPanel;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.navigationPanel = new NavigationPanel(driver);
    }

    public String getTitle() {
        return driver.findElement(titleName).getText();
    }

    public String getUrlPage() {
        return driver.getCurrentUrl();
    }
}
