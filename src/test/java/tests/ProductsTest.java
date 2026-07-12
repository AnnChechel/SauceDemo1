package tests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProductsTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(ProductsTest.class);

    @Test
    public void checkGoodsAdded() {
        loginPage.openUrl();
        loginPage.login("standard_user", "secret_sauce");
        assertEquals(productsPage.getTitle(), "Products", "Заголовок страницы не соответствует");

        productsPage.addGoodsInBasket();
        assertTrue(productsPage.checkIsDisplayedCountGoodsInShoppingCart());
        assertEquals(productsPage.checkCounterValue(), "rgb(226, 35, 26)");
        assertEquals(productsPage.checkCountGoodsInShoppingCart(), "5");
    }
}
