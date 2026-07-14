package tests;

import org.testng.annotations.Test;

import static enums.TitleNaming.*;
import static org.testng.Assert.assertEquals;
import static user.UserFactory.withAdminPermission;
import static utils.Urls.*;

public class OverviewTest extends BaseTest {

    @Test(description = "Сверка суммы стоимости товаров корзины с итоговой стоимостью корзины")
    public void compareSumPriceItemsWithTotalPrice() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        basketPage.clickCheckout();
        checkoutPage
                .setInformation("Ann", "Che", "123345")
                .clickContinueButton();
        assertEquals(overviewPage.getUrlPage(), URL_CHECKOUT_TWO, "Url страницы не соответствует");
        assertEquals(overviewPage.getTitle(), CHECKOUT_OVERVIEW.getDisplayName(),
                "Заголовок страницы не соответствует");
        assertEquals(overviewPage.getSumItemPrice(), overviewPage.getTotalPrice(),
                "Сумма цен товаров в корзине отличается от итоговой");
    }

    @Test(description = "Проверка соответствия стоимости заказа и стоимости корзины+налог")
    public void compareTotalCostWithTotalPriceWithTax() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        basketPage.clickCheckout();
        checkoutPage
                .setInformation("Ann", "Che", "123345")
                .clickContinueButton();
        assertEquals(overviewPage.getUrlPage(), URL_CHECKOUT_TWO, "Url страницы не соответствует");
        assertEquals(overviewPage.getTitle(), CHECKOUT_OVERVIEW.getDisplayName(),
                "Заголовок страницы не соответствует");
        assertEquals(overviewPage.getSumCostBasketWithTax(), overviewPage.getTotalCost(),
                "Итоговая стоимость не равна цене корзины+налог");
    }

    @Test(description = "Проверка возврата на страницу информации - кнопка Cancel")
    public void returnToInformationPage() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        basketPage.clickCheckout();
        checkoutPage
                .setInformation("Ann", "Che", "123345").
                clickContinueButton();
        overviewPage.clickCancelButton();
        assertEquals(overviewPage.getUrlPage(), URL_CHECKOUT_ONE, "Url страницы не соответствует");
        assertEquals(checkoutPage.getTitle(), CHECKOUT_INFORMATION.getDisplayName(),
                "Заголовок страницы не соответствует");
    }

    @Test(description = "Проверка кнопки Finish завершение покупки")
    public void finishBuy() {
        orderRegistration();
        assertEquals(overviewPage.getUrlPage(), URL_FINISH, "Url страницы не соответствует");
        assertEquals(overviewPage.getTitle(), CHECKOUT_COMPLETE.getDisplayName(),
                "Заголовок страницы не соответствует");
    }

    @Test(description = "Проверка офыормления заказа с пустой корзиной")
    public void switchToCheckoutWithEmptyBasket() {
        loginPage.openUrl()
                .login(withAdminPermission());
        basketPage.navigationPanel.switchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");

        basketPage.clickCheckout();
        checkoutPage.setInformation("Ann", "Che", "123345").clickContinueButton();
        overviewPage.clickFinishButton();
        assertEquals(overviewPage.getUrlPage(), URL_CHECKOUT_TWO, "Оформление заказа с пустой корзиной");
        assertEquals(overviewPage.getTitle(), CHECKOUT_COMPLETE.getDisplayName(), "Заголовок страницы не соответствует");
    }
}
