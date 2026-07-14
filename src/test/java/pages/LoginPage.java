package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

import static utils.Urls.BASE_URL;

public class LoginPage extends BasePage {
    private final By loginInput = By.xpath("//*[@placeholder='Username']");
    private final By passwordInput = By.id("password");
    private final By submitButton = By.id("login-button");
    private final By error = By.xpath(DATA_TEST_PATTERN.formatted("error"));

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage openUrl() {
        driver.get(BASE_URL);
        return this;
    }

    public void enterLogin(String login) {
        driver.findElement(loginInput).sendKeys(login);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickSubmitButton() {
        driver.findElement(submitButton).click();
    }

    public void login(User user) {
        enterLogin(user.getName());
        enterPassword(user.getPassword());
        clickSubmitButton();
    }

    public boolean isErrorDisplayed() {
        return driver.findElement(error).isDisplayed();
    }

    public String getErrorText() {
        return driver.findElement(error).getText();
    }
}
