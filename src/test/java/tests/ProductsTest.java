package tests;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;

public class ProductsTest extends BaseTest {

    @Parameters("browser")
    @Test(description = "Проверка добавления товаров в корзину")
    public void checkGoodsAdded(@Optional("chrome")String browser) {
        loginPage
                .openUrl()
                .login(withAdminPermission());
        assertEquals(productsPage.getTitle(), PRODUCTS.getDisplayName(), "Заголовок страницы не соответствует");

        int count = productsPage.addGoodsToBasket();
        assertTrue(productsPage.checkIsDisplayedCountGoodsInShoppingCart(),
                "Счетчик товаров в корзине не меняется");
        assertEquals(Integer.valueOf(productsPage.checkCountGoodsInShoppingCart()), count,
                "Количество добавленных в корзину товаров не совпадает " +
                        "с числом товаров изображенным на корзине");
        assertEquals(productsPage.checkCounterValue(), productsPage.getColorCounter(browser),
                "Цвет круга на значке корзины не совпадает с шаблоном");
    }
}
