package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FinishPage extends BasePage {
    private final By completeHeader = By.xpath(DATA_TEST_PATTERN.formatted("complete-header"));
    private final By backHomeButton = By.xpath(DATA_TEST_PATTERN.formatted("back-to-products"));
    private final By generatePDFButton = By.xpath(DATA_TEST_PATTERN.formatted("generate-pdf-order"));
    public final String completeMessage = "Thank you for your order!";
    public final String generateButtonWithLoadingPDF= "Generating...";

    public FinishPage(WebDriver driver) {
        super(driver);
    }

    public String getCompleteHeaderMessage() {
        return driver.findElement(completeHeader).getText();
    }

    public void clickBackHomeButton() {
        driver.findElement(backHomeButton).click();
    }

    public void clickGeneratePDFButton() {
        driver.findElement(generatePDFButton).click();
    }

    public String getHeaderButtonGeneratePDF() {
        return driver.findElement(generatePDFButton).getText();
    }
}
