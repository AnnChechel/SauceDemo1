package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By firstName = By.name("firstName");
    private final By lastName = By.name("lastName");
    private final By postalCode = By.name("postalCode");
    private final By cancelButton = By.xpath("//button[text()='Cancel']");
    private final By continueButton = By.xpath("//input[@value='Continue']");
    public final By error = By.xpath(DATA_TEST_PATTERN.formatted("error"));

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    private void setFirstName(String name) {
        driver.findElement(firstName).sendKeys(name);
    }

    private void setLastName(String surname) {
        driver.findElement(lastName).sendKeys(surname);
    }

    private void setPostalCode(String code) {
        driver.findElement(postalCode).sendKeys(code);
    }

    public CheckoutPage setInformation(String name, String surname, String code) {
        setFirstName(name);
        setLastName(surname);
        setPostalCode(code);
        return this;
    }

    public void clickCancelButton() {
        driver.findElement(cancelButton).click();
    }

    public CheckoutPage clickContinueButton() {
        driver.findElement(continueButton).click();
        return this;
    }

    public boolean errorIsDisplayed() {
        return driver.findElement(error).isDisplayed();
    }

    public String getErrorMessage() {
        return driver.findElement(error).getText();
    }
}
