package tests;

import org.testng.annotations.Test;

import static enums.Goods.T_SHIRT;
import static enums.TitleNaming.*;
import static org.testng.Assert.*;
import static user.UserFactory.withAdminPermission;
import static utils.Urls.*;

public class BasketTest extends BaseTest{

    @Test(description = "Проверка состава товаров корзины")
    public void checkBasket() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");
        assertEquals(basketPage.getTitle(), BASKET.getDisplayName(), "Заголовок страницы не соответствует");
        assertEquals(basketPage.getProductsNames(), productsPage.goodsList,
                "Список товаро в корзине не соответствует добавленным");
    }

    @Test(description = "Проверка кнопки возврата на страницу товаров")
    public void checkContinueShoppingButton() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");
        basketPage.clickContinueShopping();
        assertEquals(basketPage.getUrlPage(), URL_INVENTORY, "Переход на страницу Products не произошел");
        assertEquals(basketPage.getTitle(), PRODUCTS.getDisplayName(), "Заголовок страницы не соответствует");
    }

    @Test(description = "Проверка удаления товара из корзины")
    public void removeOneGoodFromBasket() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");

        int countGoodsInBasket = basketPage.getProductsNames().size();
        basketPage.removeTshirtFromBasket();
        assertEquals( basketPage.getProductsNames().size(), countGoodsInBasket - 1,
                "Количество товаров в корзине не уменьшилось");
        assertFalse(basketPage.getProductsNames().contains(T_SHIRT.getGood()), "Удаляемый товар по-прежнему в корзине");
        assertEquals(Integer.valueOf(productsPage.checkCountGoodsInShoppingCart()), countGoodsInBasket - 1,
                "Значек количества товаров в корзине не уменьшился на один");
    }

    @Test(description = "Удаление всех товаров из корзины")
    public void removeAllGoodsFromBasket() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");

        basketPage.removeGoodsFromBasket();
        assertEquals(basketPage.getProductsNames().size(), 0, "Товары остались в корзине");
        assertTrue(productsPage.checkCountIsEmptyInShoppingCart(),
                "Значек количества товаров в корзине показывает количество товаров в корзине");
    }

    @Test(description = "Проверка перехода на страницу checkout-one по кнопке Checkout")
    public void checkCheckoutButton() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");

        basketPage.clickCheckout();
        assertEquals(basketPage.getUrlPage(), URL_CHECKOUT_ONE, "Переход на страницу checkout-one не произошел");
        assertEquals(basketPage.getTitle(), CHECKOUT_INFORMATION.getDisplayName(), "Заголовок страницы не соответствует");
    }

    @Test(description = "Проверка перехода на страницу checkout-one с пустой корзиной")
    public void switchToCheckoutWithEmptyBasket() {
        loginPage.openUrl()
                .login(withAdminPermission());
        basketPage.navigationPanel.switchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");

        basketPage.clickCheckout();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу checkout-one произошел");
        assertEquals(basketPage.getTitle(), BASKET.getDisplayName(), "Заголовок страницы не соответствует");
    }
}
