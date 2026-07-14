package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static enums.TitleNaming.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;
import static utils.Urls.*;

public class CheckoutTest extends BaseTest{

    @Test(description = "Проверка возврата на страницу корзины - кнопка Cancel")
    public void returnToBasket() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        basketPage.clickCheckout();
        assertEquals(checkoutPage.getTitle(), CHECKOUT_INFORMATION.getDisplayName(),
                "Заголовок страницы не соответствует");

        checkoutPage.clickCancelButton();
        assertEquals(checkoutPage.getUrlPage(), URL_CART, "Переход на страницу Корзины не произошел");
        assertEquals(checkoutPage.getTitle(), BASKET.getDisplayName(), "Заголовок страницы не соответствует");
    }

    @Test(description = "Проверка заполнения формы валидными значениями и нажатия кнопки Continue")
    public void checkFillFormValidValue() {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        basketPage.clickCheckout();
        assertEquals(checkoutPage.getTitle(), CHECKOUT_INFORMATION.getDisplayName(),
                "Заголовок страницы не соответствует");

        checkoutPage
                .setInformation("Ann", "Che", "123345")
                .clickContinueButton();
        assertEquals(checkoutPage.getUrlPage(), URL_CHECKOUT_TWO,
                "Переход на страницу Checkout-two не произошел");
        assertEquals(checkoutPage.getTitle(), CHECKOUT_OVERVIEW.getDisplayName(),
                "Заголовок страницы не соответствует");
    }

    @DataProvider(name = "invalidValueForForm")
    public Object[][] formData() {
        return new Object[][]{
                {"", "", "", "Error: First Name is required"},
                {"", "Che", "12324", "Error: First Name is required"},
                {"Ann", "", "12324", "Error: Last Name is required"},
                {"Ann", "Che", "", "Error: Postal Code is required"}
        };
    }

    @Test(description = "Проверка заполнения формы НЕвалидными значениями и нажатия кнопки Continue",
    dataProvider = "invalidValueForForm")
    public void checkFillFormInvalidValue(String name, String surname, String code, String message) {
        loginAndAddGoodsToBasketAndSwitchToBasket();
        basketPage.clickCheckout();
        assertEquals(checkoutPage.getTitle(), CHECKOUT_INFORMATION.getDisplayName(),
                "Заголовок страницы не соответствует");

        checkoutPage.setInformation(name, surname, code).clickContinueButton();
        assertTrue(checkoutPage.errorIsDisplayed(), "Текст ошибки не появился");
        assertEquals(checkoutPage.getErrorMessage(), message);
    }

    @Test(description = "Проверка перехода на страницу checkout-two с пустой корзиной")
    public void switchToCheckoutWithEmptyBasket() {
        loginPage.openUrl()
                .login(withAdminPermission());
        basketPage.navigationPanel.switchToBasket();
        assertEquals(basketPage.getUrlPage(), URL_CART, "Переход на страницу Your Cart не произошел");

        basketPage.clickCheckout();
        checkoutPage
                .setInformation("Ann", "Che", "123345")
                .clickContinueButton();
        assertEquals(checkoutPage.getUrlPage(), URL_CHECKOUT_ONE, "Переход на страницу checkout-two произошел");
        assertEquals(checkoutPage.getTitle(), CHECKOUT_INFORMATION.getDisplayName(), "Заголовок страницы не соответствует");
    }
}
