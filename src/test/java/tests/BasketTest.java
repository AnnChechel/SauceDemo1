package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class BasketTest extends BaseTest{

    @Test
    public void pokaNetNazvania() {
        loginPage.openUrl();
        loginPage.login("standard_user", "secret_sauce");
        assertEquals(productsPage.getTitle(), "Products", "Заголовок страницы не соответствует");

        productsPage.addGoodsInBasket();
        basketPage.switchToBasket();
        assertEquals(basketPage.getTitle(), "Your Cart", "Заголовок страницы не соответствует");
        assertEquals(basketPage.getProductsNames(), productsPage.goodsList);
    }
}
