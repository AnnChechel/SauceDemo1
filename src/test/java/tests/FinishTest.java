package tests;

import org.testng.annotations.Test;

import static enums.TitleNaming.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static utils.Urls.URL_FINISH;
import static utils.Urls.URL_INVENTORY;

public class FinishTest extends BaseTest {
    @Test(description = "Проверка наличия сообщения на странице - благодарности о заказе")
    public void checkMessageFromFinishPage() {
        orderRegistration();
        assertEquals(finishPage.getUrlPage(), URL_FINISH, "Url страницы не соответствует");
        assertEquals(finishPage.getTitle(), CHECKOUT_COMPLETE.getDisplayName(),
                "Заголовок страницы не соответствует");
        assertEquals(finishPage.getCompleteHeaderMessage(), finishPage.completeMessage,
                "Сообщение с благодарностью за заказ соответствует");
    }

    @Test(description = "Проверка перехода на страницу выбора товаров по кнопке Back Home")
    public void clickBackHomeButton() {
        orderRegistration();
        finishPage.clickBackHomeButton();
        assertEquals(productsPage.getUrlPage(), URL_INVENTORY, "Url страницы не соответствует");
        assertEquals(productsPage.getTitle(), PRODUCTS.getDisplayName(), "Заголовок страницы не соответствует");
        assertTrue(productsPage.checkCountIsEmptyInShoppingCart(), "Корзина не пустая");
    }

    @Test(description = "Проверка смены названия кнопки Generate PDF order при нажатии")
    public void clickGeneratePDFOrderButton() {
        orderRegistration();
        finishPage.clickGeneratePDFButton();
        assertEquals(finishPage.getHeaderButtonGeneratePDF(), finishPage.generateButtonWithLoadingPDF);
    }
}
