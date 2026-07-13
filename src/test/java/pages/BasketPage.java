package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class BasketPage extends BasePage {
    private final By goodsTitle = By.xpath(DATA_TEST_PATTERN.formatted("inventory-item-name"));
    private final By titleName = By.xpath("//*[@class='title']");
    private final By continueShopping = By.xpath(DATA_TEST_PATTERN.formatted("continue-shopping"));
    private final By removeButtonTShirt = By.id("remove-sauce-labs-bolt-t-shirt");
    private final By removeButtons = By.xpath("//*[text()='Remove']");
    private final By checkoutButton = By.xpath("//*[text()='Checkout']");

    public BasketPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return driver.findElement(titleName).getText();
    }

    public List<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(goodsTitle);
        ArrayList<String> names = new ArrayList<>();
        for(WebElement element : allProducts) {
            names.add(element.getText());
        }
        return names;
    }

    public void removeGoodsFromBasket() {
        List<WebElement> allButtonsRemove = driver.findElements(removeButtons);
        for(WebElement element : allButtonsRemove) {
            element.click();
        }
    }

    public void clickContinueShopping() {
        driver.findElement(continueShopping).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void removeTshirtFromBasket() {
        driver.findElement(removeButtonTShirt).click();
    }
}
