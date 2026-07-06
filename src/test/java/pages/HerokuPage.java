package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HerokuPage extends BasePage {
    public static final String BASE_URL_HEROKUAPP = "https://the-internet.herokuapp.com/%s";
    private final By box = By.id("hot-spot");
    private final By columnA = By.id("column-a");
    private final By columnB = By.id("column-b");
    private final By headerColumnA = By.cssSelector("#column-a > header");
    private final By iframe = By.id("mce_0_ifr");
    private final By textFrame = By.cssSelector("#tinymce > p");
    Actions actions = new Actions(driver);

    public HerokuPage(WebDriver driver) {
        super(driver);
    }

    public void openUrlHeroku(String endpoint) {
        driver.get(BASE_URL_HEROKUAPP.formatted(endpoint));
    }

    public void clickToBox() {
        WebElement el = driver.findElement(box);
        actions.moveToElement(el).contextClick().perform();
    }

    public boolean isEnabledBox() {
        return driver.findElement(box).isEnabled();
    }

    private void moveColumns(By locatorA, By locatorB) {
        actions.dragAndDrop(driver.findElement(locatorA), driver.findElement(locatorB)).perform();
    }

    public void moveColumnsAToB() {
        moveColumns(columnA, columnB);
    }

    public void moveColumnsBToA() {
        moveColumns(columnB, columnA);
    }

    public void moveToFrame() {
        driver.switchTo().frame(driver.findElement(iframe));
    }

    public String getTextFromFrame() {
        return driver.findElement(textFrame).getText();
    }

    public String getHeaderColumnA() {
        return driver.findElement(headerColumnA).getText();
    }
}
