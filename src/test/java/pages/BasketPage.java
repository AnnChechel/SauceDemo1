package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class BasketPage extends BasePage {
    private final By basketButton = By.cssSelector("[data-test='shopping-cart-link'");
    private final By goodsTitle = By.cssSelector("[data-test='inventory-item-name']");
    private final By titleName = By.xpath("//*[@class='title']");

    public BasketPage(WebDriver driver) {
        super(driver);
    }

    public void switchToBasket() {
        driver.findElement(basketButton).click();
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
}
