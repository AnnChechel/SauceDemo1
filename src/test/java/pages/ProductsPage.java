package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static enums.Goods.*;

public class ProductsPage extends BasePage {
    public static final String ADD_TO_CART = "//*[text()='%s']//ancestor::div[@class='inventory_item']" +
            "//child::button[text()='Add to cart']";
    private final By counter = By.xpath(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    public List<String> goodsList = List.of(
            T_SHIRT.getGood(),
            BACKPACK.getGood(),
            BIKE_LIGHT.getGood(),
            FLEECE_JACKET.getGood(),
            ONESIE.getGood()
    );

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    private void addGoodToBasket(String goodsName) {
        By addToCart = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCart).click();
    }

    public boolean checkIsDisplayedCountGoodsInShoppingCart() {
        return driver.findElement(counter).isDisplayed();
    }

    public boolean checkCountIsEmptyInShoppingCart() {
        return driver.findElements(counter).isEmpty();
    }

    public String checkCounterValue() {
        return driver.findElement(counter).getCssValue("background-color");
    }

    public String checkCountGoodsInShoppingCart() {
        return driver.findElement(counter).getText();
    }

    public int addGoodsToBasket() {
        int count = 0;
        for(String good: goodsList) {
            addGoodToBasket(good);
            count++;
        }
        return count;
    }

    public String getColorCounter(String browser) {
        if(browser.equalsIgnoreCase("chrome")) {
            return "rgba(226, 35, 26, 1)";
        } else if(browser.equalsIgnoreCase("firefox")) {
            return "rgb(226, 35, 26)";
        }
        return null;
    }
}
