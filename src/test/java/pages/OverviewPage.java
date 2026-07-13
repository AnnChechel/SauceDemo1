package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

public class OverviewPage extends BasePage {
    private final By totalSummary = By.xpath(DATA_TEST_PATTERN.formatted("subtotal-label"));
    private final By tax = By.xpath(DATA_TEST_PATTERN.formatted("tax-label"));
    private final By summaryWithTax = By.xpath(DATA_TEST_PATTERN.formatted("total-label"));
    private final By itemPrice = By.xpath(DATA_TEST_PATTERN.formatted("inventory-item-price"));
    private final By cancelButton = By.name("cancel");
    private final By finishButton = By.name("finish");

    public OverviewPage(WebDriver driver) {
        super(driver);
    }

    public void clickCancelButton() {
        driver.findElement(cancelButton).click();
    }

    public void clickFinishButton() {
        driver.findElement(finishButton).click();

    }

    public BigDecimal getSumItemPrice() {
        List<WebElement> priceItems = driver.findElements(itemPrice);
        BigDecimal sum = new BigDecimal("0");
        for(WebElement element: priceItems) {
            sum = sum.add(new BigDecimal(element.getText().substring(1)));
        }
        return sum;
    }

    public BigDecimal getTotalPrice() {
        return new BigDecimal(driver.findElement(totalSummary).getText().substring(13));
    }

    public BigDecimal getTotalCost() {
        return new BigDecimal(driver.findElement(summaryWithTax).getText().substring(8));
    }

    public BigDecimal getSumCostBasketWithTax() {
        BigDecimal b = new BigDecimal(driver.findElement(tax).getText().substring(6));
        return getTotalPrice().add(b);
    }
}
